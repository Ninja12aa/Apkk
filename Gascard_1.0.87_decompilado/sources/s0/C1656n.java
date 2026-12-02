package s0;

import O2.J7;
import P5.C0592l;
import P5.InterfaceC0599t;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1656n extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12710X;

    /* renamed from: Y, reason: collision with root package name */
    public int f12711Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ D f12712Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1656n(D d6, v5.e eVar, int i6) {
        super(2, eVar);
        this.f12710X = i6;
        this.f12712Z = d6;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f12710X) {
            case 0:
                return new C1656n(this.f12712Z, eVar, 0);
            case 1:
                return new C1656n(this.f12712Z, eVar, 1);
            default:
                return new C1656n(this.f12712Z, eVar, 2);
        }
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        S5.d fVar;
        switch (this.f12710X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f12711Y;
                if (i6 != 0) {
                    if (i6 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    this.f12711Y = 1;
                    if (D.c(this.f12712Z, this) == enumC1877a) {
                        return enumC1877a;
                    }
                }
                return C1686n.f12852a;
            case 1:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f12711Y;
                C1686n c1686n = C1686n.f12852a;
                D d6 = this.f12712Z;
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 == 2) {
                            J7.b(obj);
                            return c1686n;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    J7.b(obj);
                } else {
                    J7.b(obj);
                    O3.y yVar = d6.f12608a0;
                    this.f12711Y = 1;
                    Object U6 = ((C0592l) yVar.f3285L).U(this);
                    if (U6 != enumC1877a2) {
                        U6 = c1686n;
                    }
                    if (U6 == enumC1877a2) {
                        return enumC1877a2;
                    }
                }
                S5.d dVar = d6.h().f12663c;
                R5.a aVar = R5.a.DROP_OLDEST;
                if (dVar instanceof T5.h) {
                    fVar = T5.j.a((S5.c) ((T5.h) dVar), null, 0, aVar, 1);
                } else {
                    fVar = new T5.f(dVar, v5.k.f13850H, 0, aVar);
                }
                S5.o oVar = new S5.o(2, d6);
                this.f12711Y = 2;
                if (fVar.k(oVar, this) == enumC1877a2) {
                    return enumC1877a2;
                }
                return c1686n;
            default:
                D d7 = this.f12712Z;
                io.flutter.plugins.googlemaps.r rVar = d7.f12607Z;
                EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                int i8 = this.f12711Y;
                try {
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 == 2) {
                                J7.b(obj);
                                return (X) obj;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        J7.b(obj);
                    } else {
                        J7.b(obj);
                        if (rVar.q() instanceof M) {
                            return rVar.q();
                        }
                        this.f12711Y = 1;
                        if (D.d(d7, this) == enumC1877a3) {
                            return enumC1877a3;
                        }
                    }
                    this.f12711Y = 2;
                    obj = D.e(d7, false, this);
                    if (obj == enumC1877a3) {
                        return enumC1877a3;
                    }
                    return (X) obj;
                } catch (Throwable th) {
                    return new P(-1, th);
                }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12710X) {
            case 0:
                return ((C1656n) e((S5.e) obj, (v5.e) obj2)).h(C1686n.f12852a);
            case 1:
                return ((C1656n) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
            default:
                return ((C1656n) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
        }
    }
}
