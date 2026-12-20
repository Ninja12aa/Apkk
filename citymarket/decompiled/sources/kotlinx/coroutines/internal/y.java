package kotlinx.coroutines.internal;

/* loaded from: classes3.dex */
abstract /* synthetic */ class y {

    /* renamed from: a, reason: collision with root package name */
    private static final int f30381a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f30381a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
