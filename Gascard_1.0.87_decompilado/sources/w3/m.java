package w3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements H3.a {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f13971c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f13972a = f13971c;

    /* renamed from: b, reason: collision with root package name */
    public volatile H3.a f13973b;

    public m(H3.a aVar) {
        this.f13973b = aVar;
    }

    @Override // H3.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f13972a;
        Object obj3 = f13971c;
        if (obj2 == obj3) {
            synchronized (this) {
                try {
                    obj = this.f13972a;
                    if (obj == obj3) {
                        obj = this.f13973b.get();
                        this.f13972a = obj;
                        this.f13973b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obj;
        }
        return obj2;
    }
}
