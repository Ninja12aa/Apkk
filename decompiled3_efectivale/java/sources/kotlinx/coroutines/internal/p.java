package kotlinx.coroutines.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract /* synthetic */ class p {

    /* renamed from: a, reason: collision with root package name */
    private static final int f13438a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f13438a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
