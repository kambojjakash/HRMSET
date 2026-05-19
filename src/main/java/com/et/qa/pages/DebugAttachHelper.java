package com.et.qa.pages;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import com.et.qa.pages.DebugUser;

public class DebugAttachHelper {
	

public static boolean isPortOpen(int port, int timeoutMillis) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("127.0.0.1", port), timeoutMillis);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /** Start Chrome with remote debugging for the given user (Windows example). */
    public static Process startChromeWithRemoteDebug(DebugUser user) throws IOException {
        // IMPORTANT: use distinct user-data-dir per user (e.g., C:\selenium-profile\isaiah and \joni)
        List<String> cmd = new ArrayList<>();
        cmd.add("cmd.exe");
        cmd.add("/c");
        cmd.add("\"" + user.chromeExe + "\""
                + " --remote-debugging-port=" + user.port
                + " --user-data-dir=\"" + user.userDataDir + "\"");

        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.redirectErrorStream(true);
        return pb.start();
    }

    /** Ensure Chrome is listening on the debug port; launch if necessary. */
    public static void ensureChromeRunning(DebugUser user) throws IOException, InterruptedException {
        if (user == null) return;
        if (!isPortOpen(user.port, 300)) {
            startChromeWithRemoteDebug(user);
            // give Chrome a moment to bring up the DevTools endpoint
            Thread.sleep(1200);
        }
    }


}
