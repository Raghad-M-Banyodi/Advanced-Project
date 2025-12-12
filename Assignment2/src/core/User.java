package core;

import java.util.HashSet;
import java.util.Set;

public class User {



        private final String name;
        private final Set<Permission> permissions = new HashSet<>();

        public User(String name) { this.name = name; }

        public String getName() { return name; }

        public void addPermission(Permission p) { permissions.add(p); }

        public boolean hasPermission(Permission p) { return permissions.contains(p); }
    }

