package org.sfml_dev.window;

public class Clipboard {
    static { SharedLibrary.load(); }

    public static native String getString();
    public static native void setString(String text);
}
