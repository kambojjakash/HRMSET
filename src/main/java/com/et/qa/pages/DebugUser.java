package com.et.qa.pages;

public enum DebugUser {
	

ADMIN_ISAIAH("Isaiah", "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe", 9225, "C:\\selenium-profile\\isaiah"),
    USER_JONI  ("Joni",   "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe", 9226, "C:\\selenium-profile\\joni");

    public final String name;
    public final String chromeExe;
    public final int port;
    public final String userDataDir;

    DebugUser(String name, String chromeExe, int port, String userDataDir) {
        this.name = name;
        this.chromeExe = chromeExe;
        this.port = port;
        this.userDataDir = userDataDir;
    }


}
