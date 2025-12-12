
import core.Event;
import core.IEventProcessor;

import observe.DashboardObserver;
import observe.LoggerObserver;
import observe.SecurityMonitorObserver;

import persistence.DatabaseRepository;
import pool.ConnectionPool;

import prototype.EventTemplateRegistry;

import proxy.EventExecutor;
import proxy.RealEventExecutor;
import proxy.SecuredEventExecutorProxy;
import proxy.EventProcessorProxy;
import proxy.SimpleAuthService;

import strategy.EventHandlerRegistry;
import strategy.SecurityEventHandler;
import strategy.SystemEventHandler;
import strategy.UserEventHandler;

import template.DefaultEventProcessor;

import validation.BasicEventValidator;

public class App {

    public static void main(String[] args) {


        ConnectionPool pool = new ConnectionPool(5);
        DatabaseRepository repo = new DatabaseRepository();


        EventHandlerRegistry registry = new EventHandlerRegistry();
        registry.register("USER", new UserEventHandler());
        registry.register("SECURITY", new SecurityEventHandler());
        registry.register("SYSTEM", new SystemEventHandler());

        EventExecutor realExecutor = new RealEventExecutor(repo);
        EventExecutor securedExecutor = new SecuredEventExecutorProxy(realExecutor, pool);

        DefaultEventProcessor realProcessor = new DefaultEventProcessor(
                new BasicEventValidator(),
                pool,
                repo,
                registry,
                securedExecutor
        );

        realProcessor.addObserver(new LoggerObserver());
        realProcessor.addObserver(new DashboardObserver());
        realProcessor.addObserver(new SecurityMonitorObserver());

        IEventProcessor processor = new EventProcessorProxy(realProcessor, new SimpleAuthService());

        EventTemplateRegistry templates = new EventTemplateRegistry();

        Event userTemplate = new Event("USER", "");
        userTemplate.setEncrypt(true);
        userTemplate.setAddMetadata(true);
        userTemplate.setMetadata("u=?");
        templates.register("USER_TEMPLATE", userTemplate);

        Event secTemplate = new Event("SECURITY", "");
        secTemplate.setCompress(true);
        templates.register("SEC_TEMPLATE", secTemplate);

        core.User user1 = new core.User("Alice");
        user1.addPermission(core.Permission.USER);

        core.User user2 = new core.User("Bob");
        user2.addPermission(core.Permission.SECURITY);

        Event e1 = templates.create("USER_TEMPLATE");
        e1.setPayload("user-click");
        e1.setMetadata("u=42");
        e1.setRequestedBy(user1);
        processor.process(e1);

        Event e2 = templates.create("SEC_TEMPLATE");
        e2.setPayload("failed-login");
        e2.setRequestedBy(user2);
        processor.process(e2);

        core.User user3 = new core.User("Charlie");
        user3.addPermission(core.Permission.USER); // no SYSTEM permission

        Event e3 = new Event("SYSTEM", "system-audit");
        e3.setRequestedBy(user3);
        processor.process(e3);
    }
}
