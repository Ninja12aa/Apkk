package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
final class V {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static V f24396c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConfigurationContract f24397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConfigurationUUID f24398b;

    private V() {
    }

    public static V c() {
        if (f24396c == null) {
            f24396c = new V();
        }
        return f24396c;
    }

    public ConfigurationContract a() {
        return this.f24397a;
    }

    public void a(ConfigurationContract configurationContract) {
        this.f24397a = configurationContract;
    }

    public void a(ConfigurationUUID configurationUUID) {
        this.f24398b = configurationUUID;
    }

    public void a(PropertyConfigurationContract propertyConfigurationContract) {
        this.f24397a.propertyConfiguration = propertyConfigurationContract;
    }

    public ConfigurationUUID b() {
        return this.f24398b;
    }
}
