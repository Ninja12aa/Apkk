package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public static final E f5658a;

    /* renamed from: b, reason: collision with root package name */
    public static final E f5659b;

    static {
        E e6;
        V v3 = V.f5691c;
        try {
            e6 = (E) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            e6 = null;
        }
        f5658a = e6;
        f5659b = new E();
    }
}
