package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class L {

    /* renamed from: a, reason: collision with root package name */
    public static final K f8888a;

    /* renamed from: b, reason: collision with root package name */
    public static final K f8889b;

    static {
        K k2;
        U u6 = U.f8909c;
        try {
            k2 = (K) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            k2 = null;
        }
        f8888a = k2;
        f8889b = new K();
    }
}
