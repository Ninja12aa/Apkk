package Y2;

import java.util.Map;

/* renamed from: Y2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0473m extends AbstractC0428h {

    /* renamed from: S, reason: collision with root package name */
    public final Object f4800S;

    /* renamed from: T, reason: collision with root package name */
    public int f4801T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0491o f4802U;

    public C0473m(C0491o c0491o, int i5) {
        this.f4802U = c0491o;
        Object obj = C0491o.f4822b0;
        this.f4800S = c0491o.b()[i5];
        this.f4801T = i5;
    }

    public final void a() {
        int i5 = this.f4801T;
        Object obj = this.f4800S;
        C0491o c0491o = this.f4802U;
        if (i5 != -1 && i5 < c0491o.size()) {
            if (X2.B3.a(obj, c0491o.b()[this.f4801T])) {
                return;
            }
        }
        Object obj2 = C0491o.f4822b0;
        this.f4801T = c0491o.h(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4800S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C0491o c0491o = this.f4802U;
        Map d4 = c0491o.d();
        if (d4 != null) {
            return d4.get(this.f4800S);
        }
        a();
        int i5 = this.f4801T;
        if (i5 == -1) {
            return null;
        }
        return c0491o.c()[i5];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C0491o c0491o = this.f4802U;
        Map d4 = c0491o.d();
        Object obj2 = this.f4800S;
        if (d4 != null) {
            return d4.put(obj2, obj);
        }
        a();
        int i5 = this.f4801T;
        if (i5 == -1) {
            c0491o.put(obj2, obj);
            return null;
        }
        Object obj3 = c0491o.c()[i5];
        c0491o.c()[this.f4801T] = obj;
        return obj3;
    }
}
