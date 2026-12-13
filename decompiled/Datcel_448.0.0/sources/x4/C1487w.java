package x4;

import java.util.Map;

/* renamed from: x4.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1487w extends AbstractC1479o {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17609a;

    /* renamed from: b, reason: collision with root package name */
    public int f17610b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1488x f17611c;

    public C1487w(C1488x c1488x, int i9) {
        this.f17611c = c1488x;
        Object obj = C1488x.f17613w;
        this.f17609a = c1488x.m()[i9];
        this.f17610b = i9;
    }

    public final void a() {
        int i9 = this.f17610b;
        Object obj = this.f17609a;
        C1488x c1488x = this.f17611c;
        if (i9 != -1 && i9 < c1488x.size()) {
            if (t2.c.i(obj, c1488x.m()[this.f17610b])) {
                return;
            }
        }
        Object obj2 = C1488x.f17613w;
        this.f17610b = c1488x.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f17609a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C1488x c1488x = this.f17611c;
        Map c3 = c1488x.c();
        if (c3 != null) {
            return c3.get(this.f17609a);
        }
        a();
        int i9 = this.f17610b;
        if (i9 == -1) {
            return null;
        }
        return c1488x.n()[i9];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C1488x c1488x = this.f17611c;
        Map c3 = c1488x.c();
        Object obj2 = this.f17609a;
        if (c3 != null) {
            return c3.put(obj2, obj);
        }
        a();
        int i9 = this.f17610b;
        if (i9 == -1) {
            c1488x.put(obj2, obj);
            return null;
        }
        Object obj3 = c1488x.n()[i9];
        c1488x.n()[this.f17610b] = obj;
        return obj3;
    }
}
