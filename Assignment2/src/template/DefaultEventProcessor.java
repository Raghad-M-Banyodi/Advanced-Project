package template;

import core.Event;
import persistence.DatabaseRepository;
import pool.Connection;
import pool.ConnectionPool;
import proxy.EventExecutor;
import strategy.EventHandlerRegistry;
import validation.EventValidator;


public class DefaultEventProcessor extends AbstractEventProcessor {
    private final EventExecutor executor;
        private final ConnectionPool pool;
        private final DatabaseRepository repository;
        private final EventHandlerRegistry handlers;

    public DefaultEventProcessor(EventValidator validator,
                                 ConnectionPool pool,
                                 DatabaseRepository repository,
                                 EventHandlerRegistry handlers,
                                 EventExecutor executor) {
        super(validator);
        this.pool = pool;
        this.repository = repository;
        this.handlers = handlers;
        this.executor = executor;
    }


    @Override
        protected Connection acquireConnection() {
            return pool.acquire();
        }

        @Override
        protected void releaseConnection(Connection conn) {
            pool.release(conn);
        }
    @Override
    protected void persist(Connection conn, Event event, String data) {
        executor.execute(event, conn);
    }


        @Override
        protected void postProcess(Event event, String finalData) {
            handlers.getHandler(event.getType()).handle(event, finalData);
        }
    }


