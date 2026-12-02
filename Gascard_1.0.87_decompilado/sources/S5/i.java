package S5;

import O2.J7;
import s0.C1658p;
import s5.C1686n;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.editing.a f4104H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1658p f4105L;

    public i(io.flutter.plugin.editing.a aVar, C1658p c1658p) {
        this.f4104H = aVar;
        this.f4105L = c1658p;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // S5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(e eVar, v5.e eVar2) {
        h hVar;
        EnumC1877a enumC1877a;
        int i6;
        i iVar;
        v vVar;
        C1658p c1658p;
        T5.k kVar;
        Throwable th;
        T5.k kVar2;
        C1658p c1658p2;
        try {
            if (eVar2 instanceof h) {
                hVar = (h) eVar2;
                int i7 = hVar.f4100X;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    hVar.f4100X = i7 - Integer.MIN_VALUE;
                    Object obj = hVar.f4099Q;
                    enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = hVar.f4100X;
                    if (i6 == 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    kVar2 = (T5.k) hVar.f4102Z;
                                    try {
                                        J7.b(obj);
                                        kVar2.j();
                                        return C1686n.f12852a;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        kVar2.j();
                                        throw th;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th3 = (Throwable) hVar.f4102Z;
                            J7.b(obj);
                            throw th3;
                        }
                        eVar = hVar.f4103a0;
                        iVar = (i) hVar.f4102Z;
                        try {
                            J7.b(obj);
                        } catch (Throwable th4) {
                            th = th4;
                            vVar = new v(th);
                            c1658p = iVar.f4105L;
                            hVar.f4102Z = th;
                            hVar.f4103a0 = null;
                            hVar.f4100X = 2;
                            if (t.a(vVar, c1658p, th, hVar) != enumC1877a) {
                            }
                        }
                    } else {
                        J7.b(obj);
                        try {
                            io.flutter.plugin.editing.a aVar = this.f4104H;
                            hVar.f4102Z = this;
                            hVar.f4103a0 = eVar;
                            hVar.f4100X = 1;
                            if (aVar.k(eVar, hVar) != enumC1877a) {
                                iVar = this;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            iVar = this;
                            vVar = new v(th);
                            c1658p = iVar.f4105L;
                            hVar.f4102Z = th;
                            hVar.f4103a0 = null;
                            hVar.f4100X = 2;
                            if (t.a(vVar, c1658p, th, hVar) != enumC1877a) {
                                return enumC1877a;
                            }
                            throw th;
                        }
                        return enumC1877a;
                    }
                    v5.j jVar = hVar.f14082L;
                    G5.i.c(jVar);
                    kVar = new T5.k(eVar, jVar);
                    c1658p2 = iVar.f4105L;
                    hVar.f4102Z = kVar;
                    hVar.f4103a0 = null;
                    hVar.f4100X = 3;
                    if (c1658p2.a(kVar, null, hVar) != enumC1877a) {
                        kVar2 = kVar;
                        kVar2.j();
                        return C1686n.f12852a;
                    }
                    return enumC1877a;
                }
            }
            c1658p2 = iVar.f4105L;
            hVar.f4102Z = kVar;
            hVar.f4103a0 = null;
            hVar.f4100X = 3;
            if (c1658p2.a(kVar, null, hVar) != enumC1877a) {
            }
            return enumC1877a;
        } catch (Throwable th6) {
            th = th6;
            kVar2 = kVar;
            kVar2.j();
            throw th;
        }
        hVar = new h(this, eVar2);
        Object obj2 = hVar.f4099Q;
        enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = hVar.f4100X;
        if (i6 == 0) {
        }
        v5.j jVar2 = hVar.f14082L;
        G5.i.c(jVar2);
        kVar = new T5.k(eVar, jVar2);
    }
}
