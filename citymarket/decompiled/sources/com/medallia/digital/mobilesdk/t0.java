package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
final class t0 {

    /* renamed from: c, reason: collision with root package name */
    private static t0 f24419c;

    /* renamed from: a, reason: collision with root package name */
    private ConfigurationContract f24420a;

    /* renamed from: b, reason: collision with root package name */
    private ConfigurationUUID f24421b;

    private t0() {
    }

    protected static t0 c() {
        if (f24419c == null) {
            f24419c = new t0();
        }
        return f24419c;
    }

    protected ConfigurationContract a() {
        return this.f24420a;
    }

    protected ConfigurationUUID b() {
        return this.f24421b;
    }

    protected void a(ConfigurationContract configurationContract) {
        this.f24420a = configurationContract;
    }

    protected void a(ConfigurationUUID configurationUUID) {
        this.f24421b = configurationUUID;
    }

    public void a(PropertyConfigurationContract propertyConfigurationContract) {
        this.f24420a.propertyConfiguration = propertyConfigurationContract;
    }
}
