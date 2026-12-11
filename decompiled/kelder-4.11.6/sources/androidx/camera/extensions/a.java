package androidx.camera.extensions;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f5547a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static a f5548b;

    public static a a() {
        synchronized (f5547a) {
            try {
                a aVar = f5548b;
                if (aVar != null) {
                    return aVar;
                }
                a aVar2 = new a();
                f5548b = aVar2;
                return aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
