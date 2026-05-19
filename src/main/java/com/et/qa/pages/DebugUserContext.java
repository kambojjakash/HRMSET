package com.et.qa.pages;

public class DebugUserContext {
	

private static final InheritableThreadLocal<DebugUser> CURRENT = new InheritableThreadLocal<>();

    private DebugUserContext() {}

    public static void set(DebugUser user) {
        CURRENT.set(user);
    }

    public static DebugUser get() {
        return CURRENT.get();
    }

    public static void clear() {
        CURRENT.remove();
    }

}
