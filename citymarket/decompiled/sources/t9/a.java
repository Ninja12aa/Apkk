package t9;

import java.io.Serializable;
import n9.n;
import n9.o;

/* loaded from: classes3.dex */
public abstract class a implements r9.d, e, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final r9.d f34259a;

    public a(r9.d dVar) {
        this.f34259a = dVar;
    }

    public r9.d a(Object obj, r9.d dVar) {
        aa.k.f(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final r9.d d() {
        return this.f34259a;
    }

    public StackTraceElement e() {
        return g.d(this);
    }

    protected abstract Object f(Object obj);

    @Override // t9.e
    public e g() {
        r9.d dVar = this.f34259a;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    @Override // r9.d
    public final void i(Object obj) {
        Object f10;
        Object c10;
        r9.d dVar = this;
        while (true) {
            h.b(dVar);
            a aVar = (a) dVar;
            r9.d dVar2 = aVar.f34259a;
            aa.k.c(dVar2);
            try {
                f10 = aVar.f(obj);
                c10 = s9.d.c();
            } catch (Throwable th) {
                n.a aVar2 = n.f31755a;
                obj = n.a(o.a(th));
            }
            if (f10 == c10) {
                return;
            }
            obj = n.a(f10);
            aVar.k();
            if (!(dVar2 instanceof a)) {
                dVar2.i(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    protected void k() {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object e10 = e();
        if (e10 == null) {
            e10 = getClass().getName();
        }
        sb2.append(e10);
        return sb2.toString();
    }
}
