package T;

import B.f;

/* loaded from: classes.dex */
public final class b extends f {

    /* renamed from: d, reason: collision with root package name */
    public final Object f6352d;

    public b() {
        super(12);
        this.f6352d = new Object();
    }

    @Override // B.f
    public final Object a() {
        Object a2;
        synchronized (this.f6352d) {
            a2 = super.a();
        }
        return a2;
    }

    @Override // B.f
    public final boolean c(Object obj) {
        boolean c3;
        synchronized (this.f6352d) {
            c3 = super.c(obj);
        }
        return c3;
    }
}
