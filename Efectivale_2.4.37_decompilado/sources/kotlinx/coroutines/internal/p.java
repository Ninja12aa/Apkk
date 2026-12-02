package kotlinx.coroutines.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract /* synthetic */ class p {

    /* renamed from: a, reason: collision with root package name */
    private static final int f13441a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f13441a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
