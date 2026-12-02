package mono.android.app;

import crc6462ed9a82b28e56bf.MainApplication;
import crc6488302ad6e9e4df1a.MauiApplication;
import mono.android.Runtime;

/* loaded from: classes2.dex */
public class ApplicationRegistration {
    public static void registerApplications() {
        Runtime.register("Microsoft.Maui.MauiApplication, Microsoft.Maui, Version=1.0.0.0, Culture=neutral, PublicKeyToken=null", MauiApplication.class, MauiApplication.__md_methods);
        Runtime.register("YenaV4.MainApplication, Puntada, Version=5.3.8.0, Culture=neutral, PublicKeyToken=null", MainApplication.class, MainApplication.__md_methods);
    }
}
