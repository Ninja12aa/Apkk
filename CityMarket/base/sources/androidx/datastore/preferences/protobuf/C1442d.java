package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1442d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f14699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f14700b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f14699a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f14700b = cls2 != null;
    }

    private C1442d() {
    }

    public static boolean a() {
        return (f14699a == null || f14700b) ? false : true;
    }
}
