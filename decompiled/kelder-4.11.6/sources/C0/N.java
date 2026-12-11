package C0;

import X2.AbstractC0323t;
import c5.AbstractC0767v;
import c5.C0760n;
import c5.InterfaceC0765t;
import com.google.android.gms.internal.measurement.H7;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class N extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f551S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f552T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T f553U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ K4.h f554V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public N(T t3, R4.p pVar, I4.f fVar) {
        super(2, fVar);
        this.f553U = t3;
        this.f554V = (K4.h) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [K4.h, R4.p] */
    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        N n4 = new N(this.f553U, this.f554V, fVar);
        n4.f552T = obj;
        return n4;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((N) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [K4.h, R4.p] */
    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f551S;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return obj;
        }
        AbstractC0323t.b(obj);
        InterfaceC0765t interfaceC0765t = (InterfaceC0765t) this.f552T;
        C0760n c0760n = new C0760n(true);
        c0760n.E(null);
        T t3 = this.f553U;
        g0 g0Var = new g0(this.f554V, c0760n, t3.f578h.z(), interfaceC0765t.d());
        C0058o c0058o = t3.f581l;
        Object g2 = ((e5.c) c0058o.f702U).g(g0Var);
        if (g2 instanceof e5.h) {
            e5.h hVar = (e5.h) g2;
            if (hVar == null) {
                hVar = null;
            }
            Throwable th = hVar != null ? hVar.f8786a : null;
            if (th == null) {
                throw new H7("Channel was closed normally");
            }
            throw th;
        }
        if (g2 instanceof e5.i) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) ((J3.c) c0058o.f703V).f2167T).getAndIncrement() == 0) {
            AbstractC0767v.k((InterfaceC0765t) c0058o.f700S, new w0(c0058o, null));
        }
        this.f551S = 1;
        Object T4 = c0760n.T(this);
        return T4 == aVar ? aVar : T4;
    }
}
