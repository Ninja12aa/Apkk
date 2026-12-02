package N2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2213a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2214b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2215c;

    public e(Object obj, Object obj2, Object obj3) {
        this.f2213a = obj;
        this.f2214b = obj2;
        this.f2215c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f2213a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj) + "=" + String.valueOf(this.f2214b) + " and " + String.valueOf(obj) + "=" + String.valueOf(this.f2215c));
    }
}
