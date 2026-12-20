package t8;

import aa.k;
import ia.h;
import ia.h0;
import n9.n;
import n9.u;
import r9.d;
import t9.l;
import z9.p;

/* loaded from: classes3.dex */
public abstract class c {

    static final class a extends l implements p {

        /* renamed from: e, reason: collision with root package name */
        private h0 f34253e;

        /* renamed from: f, reason: collision with root package name */
        Object f34254f;

        /* renamed from: g, reason: collision with root package name */
        Object f34255g;

        /* renamed from: h, reason: collision with root package name */
        int f34256h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ i8.c f34257i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ i8.a f34258j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i8.c cVar, i8.a aVar, d dVar) {
            super(2, dVar);
            this.f34257i = cVar;
            this.f34258j = aVar;
        }

        @Override // t9.a
        public final d a(Object obj, d dVar) {
            k.g(dVar, "completion");
            a aVar = new a(this.f34257i, this.f34258j, dVar);
            aVar.f34253e = (h0) obj;
            return aVar;
        }

        @Override // t9.a
        public final Object f(Object obj) {
            Object c10;
            z9.l lVar;
            c10 = s9.d.c();
            int i10 = this.f34256h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    lVar = (z9.l) this.f34255g;
                    if (obj instanceof n.b) {
                        throw ((n.b) obj).f31756a;
                    }
                    this.f34258j.m(lVar);
                    return u.f31761a;
                }
                if (obj instanceof n.b) {
                    throw ((n.b) obj).f31756a;
                }
            } else {
                if (obj instanceof n.b) {
                    throw ((n.b) obj).f31756a;
                }
                i8.c cVar = this.f34257i;
                i8.a aVar = this.f34258j;
                this.f34256h = 1;
                obj = cVar.b(aVar, this);
                if (obj == c10) {
                    return c10;
                }
            }
            n8.a aVar2 = (n8.a) obj;
            z9.l g10 = this.f34257i.g();
            i8.a aVar3 = this.f34258j;
            this.f34254f = aVar2;
            this.f34255g = g10;
            this.f34256h = 2;
            if (aVar3.n(aVar2, this) == c10) {
                return c10;
            }
            lVar = g10;
            this.f34258j.m(lVar);
            return u.f31761a;
        }

        @Override // z9.p
        public final Object n(Object obj, Object obj2) {
            return ((a) a(obj, (d) obj2)).f(u.f31761a);
        }
    }

    public static final void a(i8.c cVar, i8.a aVar) {
        k.g(cVar, "receiver$0");
        k.g(aVar, "cameraDevice");
        h.b(null, new a(cVar, aVar, null), 1, null);
    }
}
