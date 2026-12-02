package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0680c {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f5884a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f5885b;

    static {
        Class<?> cls;
        boolean z3;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f5884a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        if (cls2 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f5885b = z3;
    }

    public static boolean a() {
        if (f5884a != null && !f5885b) {
            return true;
        }
        return false;
    }
}
