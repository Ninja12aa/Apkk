package w4;

import C0.r;

/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: d, reason: collision with root package name */
    public static final r f17306d = new r(3);

    /* renamed from: a, reason: collision with root package name */
    public final Object f17307a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public volatile h f17308b;

    /* renamed from: c, reason: collision with root package name */
    public Object f17309c;

    public j(h hVar) {
        this.f17308b = hVar;
    }

    @Override // w4.h
    public final Object get() {
        h hVar = this.f17308b;
        r rVar = f17306d;
        if (hVar != rVar) {
            synchronized (this.f17307a) {
                try {
                    if (this.f17308b != rVar) {
                        Object obj = this.f17308b.get();
                        this.f17309c = obj;
                        this.f17308b = rVar;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f17309c;
    }

    public final String toString() {
        Object obj = this.f17308b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f17306d) {
            obj = "<supplier that returned " + this.f17309c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
