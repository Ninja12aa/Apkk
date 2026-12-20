package c5;

import aa.k;
import ia.h0;
import n9.n;
import n9.o;
import n9.u;
import r9.d;
import r9.i;
import s9.c;
import t9.h;
import t9.l;
import z9.p;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private d f5761a;

    /* renamed from: c5.a$a, reason: collision with other inner class name */
    static final class C0102a extends l implements p {

        /* renamed from: e, reason: collision with root package name */
        Object f5762e;

        /* renamed from: f, reason: collision with root package name */
        Object f5763f;

        /* renamed from: g, reason: collision with root package name */
        int f5764g;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Runnable f5766i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0102a(Runnable runnable, d dVar) {
            super(2, dVar);
            this.f5766i = runnable;
        }

        @Override // t9.a
        public final d a(Object obj, d dVar) {
            return a.this.new C0102a(this.f5766i, dVar);
        }

        @Override // t9.a
        public final Object f(Object obj) {
            Object c10;
            d b10;
            Object c11;
            c10 = s9.d.c();
            int i10 = this.f5764g;
            if (i10 == 0) {
                o.b(obj);
                a aVar = a.this;
                Runnable runnable = this.f5766i;
                this.f5762e = aVar;
                this.f5763f = runnable;
                this.f5764g = 1;
                b10 = c.b(this);
                i iVar = new i(b10);
                aVar.f5761a = iVar;
                runnable.run();
                obj = iVar.a();
                c11 = s9.d.c();
                if (obj == c11) {
                    h.c(this);
                }
                if (obj == c10) {
                    return c10;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
            }
            return obj;
        }

        @Override // z9.p
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object n(h0 h0Var, d dVar) {
            return ((C0102a) a(h0Var, dVar)).f(u.f31761a);
        }
    }

    public final Object b(Runnable runnable) {
        Object b10;
        k.f(runnable, "runnable");
        b10 = ia.h.b(null, new C0102a(runnable, null), 1, null);
        return b10;
    }

    public final void c(Object obj) {
        d dVar = this.f5761a;
        if (dVar != null) {
            dVar.i(n.a(obj));
        }
    }
}
