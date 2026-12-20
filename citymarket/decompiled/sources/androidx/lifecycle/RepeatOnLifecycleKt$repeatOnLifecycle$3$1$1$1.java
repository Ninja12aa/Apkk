package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;
import ia.k1;
import n9.n;

/* loaded from: classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements m {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i.a f3846a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ aa.u f3847b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ia.h0 f3848c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ i.a f3849d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ ia.l f3850e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ z9.p f3851f;

    static final class a extends t9.l implements z9.p {

        /* renamed from: e, reason: collision with root package name */
        Object f3852e;

        /* renamed from: f, reason: collision with root package name */
        Object f3853f;

        /* renamed from: g, reason: collision with root package name */
        int f3854g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ z9.p f3855h;

        /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a, reason: collision with other inner class name */
        static final class C0056a extends t9.l implements z9.p {

            /* renamed from: e, reason: collision with root package name */
            int f3856e;

            /* renamed from: f, reason: collision with root package name */
            private /* synthetic */ Object f3857f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ z9.p f3858g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0056a(z9.p pVar, r9.d dVar) {
                super(2, dVar);
                this.f3858g = pVar;
            }

            @Override // t9.a
            public final r9.d a(Object obj, r9.d dVar) {
                C0056a c0056a = new C0056a(this.f3858g, dVar);
                c0056a.f3857f = obj;
                return c0056a;
            }

            @Override // t9.a
            public final Object f(Object obj) {
                Object c10;
                c10 = s9.d.c();
                int i10 = this.f3856e;
                if (i10 == 0) {
                    n9.o.b(obj);
                    ia.h0 h0Var = (ia.h0) this.f3857f;
                    z9.p pVar = this.f3858g;
                    this.f3856e = 1;
                    if (pVar.n(h0Var, this) == c10) {
                        return c10;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n9.o.b(obj);
                }
                return n9.u.f31761a;
            }

            @Override // z9.p
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object n(ia.h0 h0Var, r9.d dVar) {
                return ((C0056a) a(h0Var, dVar)).f(n9.u.f31761a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ma.a aVar, z9.p pVar, r9.d dVar) {
            super(2, dVar);
            this.f3855h = pVar;
        }

        @Override // t9.a
        public final r9.d a(Object obj, r9.d dVar) {
            return new a(null, this.f3855h, dVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
        
            throw null;
         */
        @Override // t9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object f(Object obj) {
            Object c10;
            c10 = s9.d.c();
            int i10 = this.f3854g;
            if (i10 == 0) {
                n9.o.b(obj);
                z9.p pVar = this.f3855h;
                this.f3852e = null;
                this.f3853f = pVar;
                this.f3854g = 1;
                throw null;
            }
            if (i10 == 1) {
                z9.p pVar2 = (z9.p) this.f3853f;
                android.support.v4.media.session.b.a(this.f3852e);
                n9.o.b(obj);
                C0056a c0056a = new C0056a(pVar2, null);
                this.f3852e = null;
                this.f3853f = null;
                this.f3854g = 2;
                if (ia.i0.a(c0056a, this) == c10) {
                    return c10;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                android.support.v4.media.session.b.a(this.f3852e);
                n9.o.b(obj);
            }
            n9.u uVar = n9.u.f31761a;
            throw null;
        }

        @Override // z9.p
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object n(ia.h0 h0Var, r9.d dVar) {
            return ((a) a(h0Var, dVar)).f(n9.u.f31761a);
        }
    }

    @Override // androidx.lifecycle.m
    public final void c(o oVar, i.a aVar) {
        k1 b10;
        aa.k.f(oVar, "<anonymous parameter 0>");
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        if (aVar == this.f3846a) {
            aa.u uVar = this.f3847b;
            b10 = ia.i.b(this.f3848c, null, null, new a(null, this.f3851f, null), 3, null);
            uVar.f547a = b10;
            return;
        }
        if (aVar == this.f3849d) {
            k1 k1Var = (k1) this.f3847b.f547a;
            if (k1Var != null) {
                k1.a.a(k1Var, null, 1, null);
            }
            this.f3847b.f547a = null;
        }
        if (aVar == i.a.ON_DESTROY) {
            ia.l lVar = this.f3850e;
            n.a aVar2 = n9.n.f31755a;
            lVar.i(n9.n.a(n9.u.f31761a));
        }
    }
}
