package O2;

import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0403z extends AbstractC0333s {

    /* renamed from: H, reason: collision with root package name */
    public final Object f3143H;

    /* renamed from: L, reason: collision with root package name */
    public int f3144L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ A f3145M;

    public C0403z(A a6, int i6) {
        this.f3145M = a6;
        Object obj = A.f2295c0;
        this.f3143H = a6.b()[i6];
        this.f3144L = i6;
    }

    public final void a() {
        int i6 = this.f3144L;
        Object obj = this.f3143H;
        A a6 = this.f3145M;
        if (i6 != -1 && i6 < a6.size()) {
            if (AbstractC0226h1.a(obj, a6.b()[this.f3144L])) {
                return;
            }
        }
        Object obj2 = A.f2295c0;
        this.f3144L = a6.h(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3143H;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        A a6 = this.f3145M;
        Map d6 = a6.d();
        if (d6 != null) {
            return d6.get(this.f3143H);
        }
        a();
        int i6 = this.f3144L;
        if (i6 == -1) {
            return null;
        }
        return a6.c()[i6];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        A a6 = this.f3145M;
        Map d6 = a6.d();
        Object obj2 = this.f3143H;
        if (d6 != null) {
            return d6.put(obj2, obj);
        }
        a();
        int i6 = this.f3144L;
        if (i6 == -1) {
            a6.put(obj2, obj);
            return null;
        }
        Object obj3 = a6.c()[i6];
        a6.c()[this.f3144L] = obj;
        return obj3;
    }
}
