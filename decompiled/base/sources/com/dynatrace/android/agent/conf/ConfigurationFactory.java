package com.dynatrace.android.agent.conf;

/* loaded from: classes.dex */
public final class ConfigurationFactory {
    public static Configuration getConfiguration() {
        return new DynatraceConfigurationBuilder("baf9e8ef-6d4e-44f4-9f5c-9df5665643e5", "https://bf74121vyr.bf.dynatrace.com/mbeacon").buildConfiguration();
    }

    public static boolean isNewSecondaryServiceEnabled() {
        return false;
    }

    public static boolean isUserInteractionEnabled() {
        return false;
    }
}
