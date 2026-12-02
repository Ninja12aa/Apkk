package U1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum r {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true, true),
    NATIVE_ONLY(true, true, false, false, false, true, true),
    KATANA_ONLY(false, true, false, false, false, false, false),
    WEB_ONLY(false, false, true, false, true, false, false),
    DIALOG_ONLY(false, true, true, false, true, true, true),
    DEVICE_AUTH(false, false, false, true, false, false, false);

    private final boolean allowsCustomTabAuth;
    private final boolean allowsDeviceAuth;
    private final boolean allowsFacebookLiteAuth;
    private final boolean allowsGetTokenAuth;
    private final boolean allowsInstagramAppAuth;
    private final boolean allowsKatanaAuth;
    private final boolean allowsWebViewAuth;

    r(boolean z3, boolean z4, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.allowsGetTokenAuth = z3;
        this.allowsKatanaAuth = z4;
        this.allowsWebViewAuth = z6;
        this.allowsDeviceAuth = z7;
        this.allowsCustomTabAuth = z8;
        this.allowsFacebookLiteAuth = z9;
        this.allowsInstagramAppAuth = z10;
    }

    public final boolean a() {
        return this.allowsCustomTabAuth;
    }

    public final boolean b() {
        return this.allowsDeviceAuth;
    }

    public final boolean c() {
        return this.allowsGetTokenAuth;
    }

    public final boolean d() {
        return this.allowsInstagramAppAuth;
    }

    public final boolean e() {
        return this.allowsKatanaAuth;
    }

    public final boolean f() {
        return this.allowsWebViewAuth;
    }
}
