package R5;

import O2.J7;
import P2.AbstractC0468h;
import P5.C0587g;
import P5.C0598s;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final i f4033a = new Object();

    public static c a(int i6, a aVar, int i7) {
        if ((i7 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if (i6 != -2) {
            if (i6 != -1) {
                if (i6 != 0) {
                    if (i6 != Integer.MAX_VALUE) {
                        if (aVar == a.SUSPEND) {
                            return new c(i6);
                        }
                        return new n(i6, aVar);
                    }
                    return new c(Integer.MAX_VALUE);
                }
                if (aVar == a.SUSPEND) {
                    return new c(0);
                }
                return new n(1, aVar);
            }
            if (aVar == a.SUSPEND) {
                return new n(1, a.DROP_OLDEST);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (aVar == a.SUSPEND) {
            g.f4031P.getClass();
            return new c(f.f4030b);
        }
        return new n(1, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(r rVar, W0.i iVar, AbstractC1903c abstractC1903c) {
        o oVar;
        int i6;
        try {
            if (abstractC1903c instanceof o) {
                o oVar2 = (o) abstractC1903c;
                int i7 = oVar2.f4039Y;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    oVar2.f4039Y = i7 - Integer.MIN_VALUE;
                    oVar = oVar2;
                    Object obj = oVar.f4038X;
                    EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = oVar.f4039Y;
                    if (i6 == 0) {
                        if (i6 == 1) {
                            iVar = oVar.f4037Q;
                            J7.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        J7.b(obj);
                        v5.j jVar = oVar.f14082L;
                        G5.i.c(jVar);
                        if (jVar.c(C0598s.f3816L) == rVar) {
                            oVar.f4037Q = iVar;
                            oVar.f4039Y = 1;
                            C0587g c0587g = new C0587g(1, AbstractC0468h.a(oVar));
                            c0587g.s();
                            ((q) rVar).X(new p(c0587g));
                            if (c0587g.r() == enumC1877a) {
                                return enumC1877a;
                            }
                        } else {
                            throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                        }
                    }
                    iVar.invoke();
                    return C1686n.f12852a;
                }
            }
            if (i6 == 0) {
            }
            iVar.invoke();
            return C1686n.f12852a;
        } catch (Throwable th) {
            iVar.invoke();
            throw th;
        }
        oVar = new AbstractC1903c(abstractC1903c);
        Object obj2 = oVar.f4038X;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = oVar.f4039Y;
    }
}
