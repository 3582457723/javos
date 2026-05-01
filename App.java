import java.io.Console;
import java.io.IOException;
import java.io.InputStream;

public class App {
    public static void main(String[] args) throws InterruptedException, IOException {
        System.out.println("[    0.000000] X-Server Boot Sequence Initiated");
        Thread.sleep(10);
        System.out.println("[    0.000512] Loading kernel display subsystem...");
        Thread.sleep(10);
        System.out.println("[    0.001103] Detecting GPU device: XGraph Core Renderer v9.4");
        Thread.sleep(10);
        System.out.println("[    0.001845] Framebuffer memory mapped at 0xA0000000");
        Thread.sleep(10);
        System.out.println("[    0.002410] Initializing low-level graphics pipeline");
        Thread.sleep(10);
        System.out.println("[    0.003002] Checking display ports: HDMI-1, DP-1, eDP-1");
        Thread.sleep(10);
        System.out.println("[    0.003678] HDMI-1: no signal");
        Thread.sleep(10);
        System.out.println("[    0.004120] DP-1: device connected");
        Thread.sleep(10);
        System.out.println("[    0.004905] eDP-1: internal panel detected");
        Thread.sleep(10);
        System.out.println("[    0.005420] Loading X-Server microkernel modules...");
        Thread.sleep(10);
        System.out.println("[    0.006002] Module xf86-video-xcore loaded");
        Thread.sleep(10);
        System.out.println("[    0.006589] Module xinput-core initialized");
        Thread.sleep(10);
        System.out.println("[    0.007145] Module xrandr-handler active");
        Thread.sleep(10);
        System.out.println("[    0.007830] Memory allocation for GUI buffer: 512MB");
        Thread.sleep(10);
        System.out.println("[    0.008410] Starting compositor engine: XComposite v3.2");
        Thread.sleep(10);
        System.out.println("[    0.009002] VSync synchronization enabled");
        Thread.sleep(10);
        System.out.println("[    0.009530] Refresh rate locked at 144Hz");
        Thread.sleep(10);
        System.out.println("[    0.010120] Loading font rendering engine...");
        Thread.sleep(10);
        System.out.println("[    0.010755] TrueType rasterizer initialized");
        Thread.sleep(10);
        System.out.println("[    0.011300] Anti-aliasing mode: enabled");
        Thread.sleep(10);
        System.out.println("[    0.011880] Loading system cursor set");
        Thread.sleep(10);
        System.out.println("[    0.012430] Mouse device detected: XPointer v2.1");
        Thread.sleep(10);
        System.out.println("[    0.013002] Keyboard device detected: XKeyMatrix 105");
        Thread.sleep(10);
        System.out.println("[    0.013600] Input event queue initialized");
        Thread.sleep(10);
        System.out.println("[    0.014210] Starting display manager handshake");
        Thread.sleep(10);
        System.out.println("[    0.014790] Authenticating user session graphics token");
        Thread.sleep(10);
        System.out.println("[    0.015340] Session token valid");
        Thread.sleep(10);
        System.out.println("[    0.015910] Launching X session environment");
        Thread.sleep(10);
        System.out.println("[    0.016500] Loading window manager: XWM-Neo");
        Thread.sleep(10);
        System.out.println("[    0.017050] Desktop shell initializing");
        Thread.sleep(10);
        System.out.println("[    0.017620] Wallpaper engine started");
        Thread.sleep(10);
        System.out.println("[    0.018190] Panel subsystem loaded");
        Thread.sleep(10);
        System.out.println("[    0.018760] System tray initialized");
        Thread.sleep(10);
        System.out.println("[    0.019330] Network display bridge active");
        Thread.sleep(10);
        System.out.println("[    0.019900] Clipboard sync service running");
        Thread.sleep(10);
        System.out.println("[    0.020470] Drag-and-drop protocol enabled");
        Thread.sleep(10);
        System.out.println("[    0.021040] GPU acceleration confirmed: OpenGL-X 5.1");
        Thread.sleep(10);
        System.out.println("[    0.021610] Vulkan compatibility layer loaded");
        Thread.sleep(10);
        System.out.println("[    0.022180] Compositing shadows enabled");
        Thread.sleep(10);
        System.out.println("[    0.022750] Window blur effects activated");
        Thread.sleep(10);
        System.out.println("[    0.023320] Audio-visual sync module linked");
        Thread.sleep(10);
        System.out.println("[    0.023890] Notification daemon started");
        Thread.sleep(10);
        System.out.println("[    0.024460] Power management interface active");
        Thread.sleep(10);
        System.out.println("[    0.025030] Multi-display topology mapped");
        Thread.sleep(10);
        System.out.println("[    0.025600] DPI scaling factor set to 1.25");
        Thread.sleep(10);
        System.out.println("[    0.026170] Theme engine loaded: XDark-Neo");
        Thread.sleep(10);
        System.out.println("[    0.026740] Accessibility layer initialized");
        Thread.sleep(10);
        System.out.println("[    0.027310] Security sandbox for GUI apps enabled");
        Thread.sleep(10);
        System.out.println("[    0.027880] X-Server fully operational");
        Thread.sleep(10);
        System.out.println("[    0.028450] Welcome screen rendered successfully");
        Thread.sleep(10);
        System.out.println("[    0.029020] System ready for user interaction");
        Thread.sleep(10);
        System.out.println("[    0.029590] X-Server Boot Sequence Completed");
        Thread.sleep(10);
        System.out.println("");
        Thread.sleep(10);
        System.err.println("Boot Successful");
        Thread.sleep(25);
        System.out.println("");
        Thread.sleep(25);
        System.out.println("");

        for (int i = 0; i < 25; i++) {
            System.out.println("");
            Thread.sleep(10);
        }

        System.out.println("╔═══════════════════════════════════════════════════════════════════════╗\n" + //
                        "║    █████╗  █████╗  ██╗   ██╗  █████╗   █████╗        █████╗   █████╗  ║\n" + //
                        "║      ██╔╝ ██╔══██╗ ██║   ██║ ██╔══██╗ ██╔═══╝       ██╔══██╗ ██╔═══╝  ║\n" + //
                        "║      ██║  ███████║ ██║   ██║ ██║  ██║  ╚████╗       ██║  ██║  ╚████╗  ║\n" + //
                        "║ ██╗  ██║  ██╔══██║ ╚██╗ ██╔╝ ██║  ██║ ╔═══██║       ██║  ██║ ╔═══██║  ║\n" + //
                        "║ ╚█████╔╝  ██║  ██║  ╚████╔╝  ╚█████╔╝ █████╔╝       ╚█████╔╝ █████╔╝  ║\n" + //
                        "╚═══════════════════════════════════════════════════════════════════════╝");
        System.out.println("Booting JAVOS Virtual Machine...");
        Thread.sleep(500);
        // Loadingbar simulation ローディングバー・ファイルログ付き
            for (int i = 0; i <= 100; i++) {
                System.out.print("\rBooting System... [" + i + "%] ");
                for (int j = 0; j < i / 2; j++) {
                    System.out.print("█");
                }
                for (int j = i / 2; j < 50; j++) {
                    System.out.print(" ");
                }
                System.out.print("]");

                // Simulate loading time
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        
            for (int i = 0; i < 25; i++) {
            System.out.println("");
            Thread.sleep(10);
        }

        String password = "AAA";
        String password2 = "BBB";
        System.out.println("Enter username");
        String username = new java.util.Scanner(System.in).nextLine();
        while (!(password.equals(password2))) {
            // パスワード非表示
            System.out.println("Enter password");
            //入力は非表示のままにする=>コンソールログに表示されないようにする
                char[] passwordtype = System.console().readPassword("");
                // char配列をStringに変換（必要に応じて）
                password = new String(passwordtype);

                char[] passwordtypeII = System.console().readPassword("Enter password again");
                // char配列をStringに変換（必要に応じて）
                password2 = new String(passwordtypeII);
            //パスワードの入力非表示
        }

        System.out.println("Username: " + username);
        System.out.println("Password: " + "●".repeat(password.length()));
        System .out.println("Creating user account...");
        System.out.println("Encrypting password...");
        System.out.println("Storing user data securely...");
        System.out.println("Finalizing account setup...");
        System.out.println("Performing security checks...");
        System.out.println("Optimizing user environment...");
        System.out.println("Cleaning up temporary files...");
        Thread.sleep(1000);
        System.out.println("User Account Created Successfully");

        for (int i = 0; i < 25; i++) {
            System.out.println("");
            Thread.sleep(10);
        }
        System.out.println("Login");

        StringBuilder inputBuffer = new StringBuilder();
        String enterpassword = "";
    while (!(enterpassword.equals(password))) {
        int targetLength = password.length();
        
        // 実際に入力された文字を格納するバッファ
        inputBuffer = new StringBuilder();
        InputStream in = System.in;

        try {
            // 1. 端末を「rawモード（1文字ずつ即時送信）」かつ「エコーオフ（入力文字を表示しない）」に設定
            String[] setRawCommand = {"/bin/sh", "-c", "stty raw -echo < /dev/tty"};
            Runtime.getRuntime().exec(setRawCommand).waitFor();

            while (inputBuffer.length() < targetLength) {
                // 2. 現在の入力状態を表示（\r で行頭に戻って上書き）
                StringBuilder display = new StringBuilder();
                display.append("\rPassword: ");
                
                // 入力済み文字数分「◉」を表示
                for (int i = 0; i < inputBuffer.length(); i++) {
                    display.append("◉");
                }
                // 残りの文字数分「○」を表示
                for (int i = 0; i < (targetLength - inputBuffer.length()); i++) {
                    display.append("○");
                }
                
                System.out.print(display.toString());
                System.out.flush();

                // 3. 1バイトずつ読み込み
                int character = in.read();

                // Ctrl+C (ASCII 3) が押されたら終了
                if (character == 3) {
                    break;
                }
                
                // バックスペース (ASCII 127 または 8) の処理
                if (character == 127 || character == 8) {
                    if (inputBuffer.length() > 0) {
                        inputBuffer.setLength(inputBuffer.length() - 1);
                    }
                } else if (character >= 32 && character <= 126) {
                    // 可視文字の場合のみバッファに追加
                    inputBuffer.append((char) character);
                }
            }

            // 最終状態の表示
            System.out.print("\rPassword: ");
            for (int i = 0; i < targetLength; i++) {
                System.out.print("◉");
                enterpassword = inputBuffer.toString();
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        } finally {
            try {
                // 4. 端末設定を必ず元の「cookedモード（行単位入力）」に戻す
                String[] resetCommand = {"/bin/sh", "-c", "stty cooked echo < /dev/tty"};
                Runtime.getRuntime().exec(resetCommand).waitFor();
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        }

        if(!(enterpassword.equals(password))) {
            System.out.println("Incorrect password. Please try again.");
        }
    }
        


        System.out.println("\nWelcome, " + username + "!");
        
        for (int i = 0; i < 25; i++) {
            System.out.println("");
            Thread.sleep(10);
        }
        System.out.println("Javos CUI Command Line Interface Version 1.0");
        System.out.println("Copyright (c) 2024 Javos Corporation. All rights reserved.");
        System.out.println("Type 'help' to see available commands.");

        for (int i = 0; i < 3; i++) {
            System.out.println("");
            Thread.sleep(10);
        }

    while (true) {
        if (System.console() == null) return;

        String command = System.console().readLine("javos@"+username + " : ");

        if (command.equals("help")) {
            System.out.println("Available commands:");
            System.out.println("help - Show this help message");
            System.out.println("shutdown - Shut down the system");
            System.out.println("clear - Clear the screen");
            System.out.println("echo - Display a line of text");
            // 他のコマンドもここに追加
        } else if (command.equals("clear")) {
            for (int i = 0; i < 50; i++) {
                System.out.println("");
                Thread.sleep(10);
            }
        } else if (command.equals("echo")) {
            //オプションコマンド読みとり(echo [message])
            String message = command.substring(5); // "echo "の後の部分を取得
            System.out.println(message);
        } else if (command.equals("shutdown")) {
            System.out.println("Shutting down...");
            Thread.sleep(500);
            System.exit(0);
        } else {
            System.out.println("Unknown command: " + command);
        }
    }
    }
}
