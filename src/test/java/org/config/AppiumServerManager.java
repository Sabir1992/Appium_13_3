package org.config;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class AppiumServerManager {
    private static AppiumDriverLocalService service;
    private static final int PORT = Integer.getInteger("appium.port", 4723);
    private static final String HOST = System.getProperty("appium.host", "127.0.0.1");
    private static final String BASE_PATH = System.getProperty("appium.basepath", "/wd/hub"); // proyektin URL-lə uyğun
    private static volatile boolean startedHere = false;

    public static synchronized void start() {
        // Port boşdursa özümüz başladaq, doludursa – mövcud serveri istifadə edək
        if (isPortOpen(HOST, PORT, 400)) {
            System.out.println("ℹ️ Appium already running on " + HOST + ":" + PORT);
            System.setProperty("appium.service.url", "http://" + HOST + ":" + PORT + BASE_PATH);
            return;
        }

        AppiumServiceBuilder b = new AppiumServiceBuilder()
                .withIPAddress(HOST)
                .usingPort(PORT)
                .withArgument(GeneralServerFlag.BASEPATH, BASE_PATH)
                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)     // köhnə sessiyaları təmizlə
                .withArgument(GeneralServerFlag.LOG_LEVEL, "info");   // log səviyyəsi

        // (İstəyə görə) Appium 2 üçün main.js yolunu tapmağa cəhd et
        File appiumJS = guessAppiumMainJsPath();
        if (appiumJS != null && appiumJS.exists()) {
            b.withAppiumJS(appiumJS);
            System.out.println("🧭 Appium main.js: " + appiumJS.getAbsolutePath());
        } else {
            System.out.println("🧭 Appium main.js tapılmadı, PATH-dakı `appium` istifadə olunacaq (əgər lazım olsa).");
        }

        // Log faylı
        try {
            Path logsDir = Path.of(System.getProperty("user.dir"), "reports", "server-logs");
            Files.createDirectories(logsDir);
            b.withLogFile(logsDir.resolve("appium-" + System.currentTimeMillis() + ".log").toFile());
        } catch (IOException ignored) {}

        service = AppiumDriverLocalService.buildService(b);
        service.start();
        startedHere = true;

        String url = service.getUrl().toString(); // artıq basePath daxildir
        System.setProperty("appium.service.url", url);
        System.out.println("🚀 Appium started at: " + url);

        if (!url.contains("//")) url = "http://" + HOST + ":" + PORT + BASE_PATH;
        System.setProperty("appium.service.url", url);

        System.out.println("🚀 Appium started at: " + url);

        // JVM bağlananda da dayandır (sığorta)
        Runtime.getRuntime().addShutdownHook(new Thread(AppiumServerManager::stop));
    }

    public static synchronized void stop() {
        if (service != null && service.isRunning() && startedHere) {
            try {
                service.stop();
                System.out.println("🛑 Appium stopped.");
            } catch (Exception ignored) {}
        }
    }

    private static boolean isPortOpen(String host, int port, int timeoutMs) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), timeoutMs);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // Windows/Mac/Linux üçün tipik Appium 2 main.js yollarını yoxla
    private static File guessAppiumMainJsPath() {
        String custom = System.getProperty("appium.mainjs"); // istəsən maven -Dappium.mainjs=... ilə ver
        if (custom != null) return new File(custom);

        String os = System.getProperty("os.name", "").toLowerCase();
        String userHome = System.getProperty("user.home");

        if (os.contains("win")) {
            // npm -g prefix default: %APPDATA%\npm
            String[] candidates = new String[] {
                    userHome + "\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js",
                    "C:\\Program Files\\nodejs\\node_modules\\appium\\build\\lib\\main.js"
            };
            for (String c : candidates) if (new File(c).exists()) return new File(c);
        } else {
            // macOS / Linux
            String[] candidates = new String[] {
                    "/usr/local/lib/node_modules/appium/build/lib/main.js",
                    "/opt/homebrew/lib/node_modules/appium/build/lib/main.js", // Apple Silicon
                    userHome + "/.nvm/versions/node/current/lib/node_modules/appium/build/lib/main.js",
                    userHome + "/.nvm/versions/node/*/lib/node_modules/appium/build/lib/main.js"
            };
            for (String c : candidates) if (new File(c).exists()) return new File(c);
        }
        return null;
    }
}

