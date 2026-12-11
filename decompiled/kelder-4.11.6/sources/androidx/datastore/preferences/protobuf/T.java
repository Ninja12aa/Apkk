package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static final S f5689a;

    /* renamed from: b, reason: collision with root package name */
    public static final S f5690b;

    static {
        S s6;
        V v3 = V.f5691c;
        try {
            s6 = (S) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            s6 = null;
        }
        f5689a = s6;
        f5690b = new S();
    }
}
