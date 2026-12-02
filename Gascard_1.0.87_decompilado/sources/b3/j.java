package b3;

import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final o f6233a = new o();

    public j() {
    }

    public final void a(Exception exc) {
        this.f6233a.o(exc);
    }

    public final void b(Object obj) {
        this.f6233a.p(obj);
    }

    public final boolean c(Exception exc) {
        o oVar = this.f6233a;
        oVar.getClass();
        v.h("Exception must not be null", exc);
        synchronized (oVar.f6244a) {
            try {
                if (oVar.f6246c) {
                    return false;
                }
                oVar.f6246c = true;
                oVar.f6249f = exc;
                oVar.f6245b.o(oVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        this.f6233a.r(obj);
    }

    public j(Q3.c cVar) {
        A2.f fVar = new A2.f(22, this);
        cVar.getClass();
        ((o) cVar.f3867L).b(k.f6234a, new A2.f(21, fVar));
    }
}
