package T5;

import O2.J7;
import O3.y;
import P5.AbstractC0603x;
import P5.E;
import P5.EnumC0601v;
import P5.InterfaceC0599t;
import P5.a0;
import R5.q;
import R5.r;
import S5.s;
import S5.t;
import S5.v;
import android.app.Activity;
import kotlin.jvm.functions.Function2;
import o5.C1519h;
import s0.C1643a;
import s0.C1646d;
import s0.C1656n;
import s0.C1658p;
import s0.D;
import s0.M;
import s0.N;
import s0.O;
import s0.P;
import s0.X;
import s0.Y;
import s5.C1677e;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f4265X;

    /* renamed from: Y, reason: collision with root package name */
    public int f4266Y;

    /* renamed from: Z, reason: collision with root package name */
    public /* synthetic */ Object f4267Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f4268a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ Object f4269b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Object obj2, v5.e eVar, int i6) {
        super(2, eVar);
        this.f4265X = i6;
        this.f4268a0 = obj;
        this.f4269b0 = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f4265X) {
            case 0:
                c cVar = new c((S5.e) this.f4268a0, (e) this.f4269b0, eVar, 0);
                cVar.f4267Z = obj;
                return cVar;
            case 1:
                c cVar2 = new c((W0.b) this.f4268a0, (Activity) this.f4269b0, eVar, 1);
                cVar2.f4267Z = obj;
                return cVar2;
            case 2:
                c cVar3 = new c((D) this.f4269b0, eVar);
                cVar3.f4267Z = obj;
                return cVar3;
            default:
                c cVar4 = new c((D) this.f4268a0, (AbstractC1907g) this.f4269b0, eVar);
                cVar4.f4267Z = obj;
                return cVar4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0161  */
    /* JADX WARN: Type inference failed for: r2v18, types: [P5.l, P5.a0] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, J0.d] */
    /* JADX WARN: Type inference failed for: r7v4, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // x5.AbstractC1901a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj) {
        S5.e eVar;
        Object obj2;
        switch (this.f4265X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f4266Y;
                C1686n c1686n = C1686n.f12852a;
                if (i6 != 0) {
                    if (i6 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    InterfaceC0599t interfaceC0599t = (InterfaceC0599t) this.f4267Z;
                    S5.e eVar2 = (S5.e) this.f4268a0;
                    e eVar3 = (e) this.f4269b0;
                    v5.j jVar = eVar3.f4274H;
                    int i7 = eVar3.f4275L;
                    if (i7 == -3) {
                        i7 = -2;
                    }
                    R5.a aVar = eVar3.f4276M;
                    EnumC0601v enumC0601v = EnumC0601v.ATOMIC;
                    Function2 dVar = new d(eVar3, (v5.e) null, 0);
                    R5.c a6 = R5.j.a(i7, aVar, 4);
                    v5.j c6 = AbstractC0603x.c(interfaceC0599t.e(), jVar, true);
                    W5.f fVar = E.f3751a;
                    if (c6 != fVar && c6.c(v5.f.f13849H) == null) {
                        c6 = c6.H(fVar);
                    }
                    q qVar = new q(c6, a6);
                    qVar.W(enumC0601v, qVar, dVar);
                    this.f4266Y = 1;
                    Object b6 = t.b(eVar2, qVar, true, this);
                    if (b6 != enumC1877a) {
                        b6 = c1686n;
                    }
                    if (b6 == enumC1877a) {
                        return enumC1877a;
                    }
                }
                return c1686n;
            case 1:
                W0.b bVar = (W0.b) this.f4268a0;
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i8 = this.f4266Y;
                if (i8 != 0) {
                    if (i8 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    r rVar = (r) this.f4267Z;
                    G.c cVar = new G.c(4, rVar);
                    ((X0.a) bVar.f4793L).b((Activity) this.f4269b0, new Object(), cVar);
                    W0.i iVar = new W0.i(bVar, cVar);
                    this.f4266Y = 1;
                    if (R5.j.b(rVar, iVar, this) == enumC1877a2) {
                        return enumC1877a2;
                    }
                }
                return C1686n.f12852a;
            case 2:
                D d6 = (D) this.f4269b0;
                EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                int i9 = this.f4266Y;
                C1686n c1686n2 = C1686n.f12852a;
                v5.e eVar4 = null;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 == 3) {
                                J7.b(obj);
                                return c1686n2;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj2 = (C1646d) this.f4268a0;
                        eVar = (S5.e) this.f4267Z;
                        J7.b(obj);
                        int i10 = 25;
                        S5.i iVar2 = new S5.i(new io.flutter.plugin.editing.a(13, new io.sentry.internal.debugmeta.b(new io.sentry.internal.debugmeta.b(new io.sentry.internal.debugmeta.b(new C1656n(d6, eVar4, 0), 23, (s) d6.f12607Z.f8262H), i10, new AbstractC1907g(2, null)), 24, new C1519h(obj2, eVar4, 1))), new C1658p(d6, (v5.e) null));
                        this.f4267Z = null;
                        this.f4268a0 = null;
                        this.f4266Y = 3;
                        if (eVar instanceof v) {
                            Object k6 = iVar2.k(eVar, this);
                            if (k6 != enumC1877a3) {
                                k6 = c1686n2;
                            }
                            if (k6 == enumC1877a3) {
                                return enumC1877a3;
                            }
                            return c1686n2;
                        }
                        throw ((v) eVar).f4149H;
                    }
                    S5.e eVar5 = (S5.e) this.f4267Z;
                    J7.b(obj);
                    eVar = eVar5;
                } else {
                    J7.b(obj);
                    S5.e eVar6 = (S5.e) this.f4267Z;
                    this.f4267Z = eVar6;
                    this.f4266Y = 1;
                    Object o6 = AbstractC0603x.o(d6.f12602L.e(), new C1656n(d6, eVar4, 2), this);
                    if (o6 != enumC1877a3) {
                        eVar = eVar6;
                        obj = o6;
                    } else {
                        return enumC1877a3;
                    }
                }
                obj2 = (X) obj;
                if (obj2 instanceof C1646d) {
                    C1646d c1646d = (C1646d) obj2;
                    Object obj3 = c1646d.f12671b;
                    this.f4267Z = eVar;
                    this.f4268a0 = c1646d;
                    this.f4266Y = 2;
                    if (eVar.c(obj3, this) == enumC1877a3) {
                        return enumC1877a3;
                    }
                    int i102 = 25;
                    S5.i iVar22 = new S5.i(new io.flutter.plugin.editing.a(13, new io.sentry.internal.debugmeta.b(new io.sentry.internal.debugmeta.b(new io.sentry.internal.debugmeta.b(new C1656n(d6, eVar4, 0), 23, (s) d6.f12607Z.f8262H), i102, new AbstractC1907g(2, null)), 24, new C1519h(obj2, eVar4, 1))), new C1658p(d6, (v5.e) null));
                    this.f4267Z = null;
                    this.f4268a0 = null;
                    this.f4266Y = 3;
                    if (eVar instanceof v) {
                    }
                } else {
                    if (!(obj2 instanceof Y)) {
                        if (!(obj2 instanceof P)) {
                            if (!(obj2 instanceof M)) {
                                if (obj2 instanceof O) {
                                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                }
                                throw new C1677e();
                            }
                            return c1686n2;
                        }
                        throw ((P) obj2).f12643b;
                    }
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
            default:
                D d7 = (D) this.f4268a0;
                EnumC1877a enumC1877a4 = EnumC1877a.COROUTINE_SUSPENDED;
                int i11 = this.f4266Y;
                if (i11 != 0) {
                    if (i11 == 1) {
                        J7.b(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                J7.b(obj);
                InterfaceC0599t interfaceC0599t2 = (InterfaceC0599t) this.f4267Z;
                ?? a0Var = new a0(true);
                v5.e eVar7 = null;
                a0Var.B(null);
                X q6 = d7.f12607Z.q();
                if (q6 instanceof C1646d) {
                    q6 = new X(((C1646d) q6).f12664a);
                }
                N n6 = new N((AbstractC1907g) this.f4269b0, a0Var, q6, interfaceC0599t2.e());
                y yVar = d7.f12611d0;
                Object g6 = ((R5.c) yVar.f3286M).g(n6);
                if (g6 instanceof R5.h) {
                    Throwable th = ((R5.h) g6).f4032a;
                    if (th == null) {
                        throw new IllegalStateException("Channel was closed normally");
                    }
                    throw th;
                }
                if (!(g6 instanceof R5.i)) {
                    if (((C1643a) yVar.f3287Q).f12667a.getAndIncrement() == 0) {
                        AbstractC0603x.h((InterfaceC0599t) yVar.f3284H, new d(yVar, eVar7, 8));
                    }
                    this.f4266Y = 1;
                    Object U6 = a0Var.U(this);
                    if (U6 == enumC1877a4) {
                        return enumC1877a4;
                    }
                    return U6;
                }
                throw new IllegalStateException("Check failed.");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4265X) {
            case 0:
                return ((c) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 1:
                return ((c) e((r) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 2:
                return ((c) e((S5.e) obj, (v5.e) obj2)).h(C1686n.f12852a);
            default:
                return ((c) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(D d6, Function2 function2, v5.e eVar) {
        super(2, eVar);
        this.f4265X = 3;
        this.f4268a0 = d6;
        this.f4269b0 = (AbstractC1907g) function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(D d6, v5.e eVar) {
        super(2, eVar);
        this.f4265X = 2;
        this.f4269b0 = d6;
    }
}
