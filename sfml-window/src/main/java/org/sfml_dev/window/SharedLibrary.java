package org.sfml_dev.window;

import java.io.*;

public class SharedLibrary {
    private static boolean loaded = false;

    public static void load() {
        if (!loaded) {
            try {
                InputStream in = SharedLibrary.class.getResourceAsStream("/libsfml-window-native.dylib");
                File file = File.createTempFile("libsfml-system-native-", ".dylib");
                file.deleteOnExit();
                OutputStream out = new FileOutputStream(file);
                out.write(in.readAllBytes());
                out.close();
                in.close();

                System.load(file.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
            
            loaded = true;
        }
    }
}
