package s9;

import aa.k;
import aa.y;
import n9.o;
import r9.g;
import t9.h;
import t9.j;
import z9.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class c {

    public static final class a extends j {

        /* renamed from: b, reason: collision with root package name */
        private int f33974b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f33975c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f33976d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r9.d dVar, p pVar, Object obj) {
            super(dVar);
            this.f33975c = pVar;
            this.f33976d = obj;
            k.d(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // t9.a
        protected Object f(Object obj) {
            int i10 = this.f33974b;
            if (i10 == 0) {
                this.f33974b = 1;
                o.b(obj);
                k.d(this.f33975c, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) y.c(this.f33975c, 2)).n(this.f33976d, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f33974b = 2;
            o.b(obj);
            return obj;
        }
    }

    public static final class b extends t9.d {

        /* renamed from: d, reason: collision with root package name */
        private int f33977d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ p f33978e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f33979f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r9.d dVar, g gVar, p pVar, Object obj) {
            super(dVar, gVar);
            this.f33978e = pVar;
            this.f33979f = obj;
            k.d(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // t9.a
        protected Object f(Object obj) {
            int i10 = this.f33977d;
            if (i10 == 0) {
                this.f33977d = 1;
                o.b(obj);
                k.d(this.f33978e, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((p) y.c(this.f33978e, 2)).n(this.f33979f, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f33977d = 2;
            o.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r9.d a(p pVar, Object obj, r9.d dVar) {
        k.f(pVar, "<this>");
        k.f(dVar, "completion");
        r9.d a10 = h.a(dVar);
        if (pVar instanceof t9.a) {
            return ((t9.a) pVar).a(obj, a10);
        }
        g context = a10.getContext();
        return context == r9.h.f33484a ? new a(a10, pVar, obj) : new b(a10, context, pVar, obj);
    }

    public static r9.d b(r9.d dVar) {
        r9.d l10;
        k.f(dVar, "<this>");
        t9.d dVar2 = dVar instanceof t9.d ? (t9.d) dVar : null;
        return (dVar2 == null || (l10 = dVar2.l()) == null) ? dVar : l10;
    }
}
