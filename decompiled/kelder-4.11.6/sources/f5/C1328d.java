package f5;

import X2.AbstractC0316r4;
import c5.AbstractC0767v;
import java.util.ArrayList;

/* renamed from: f5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1328d implements g5.f {

    /* renamed from: S, reason: collision with root package name */
    public final I4.k f8838S;

    /* renamed from: T, reason: collision with root package name */
    public final int f8839T;

    /* renamed from: U, reason: collision with root package name */
    public final e5.a f8840U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ int f8841V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f8842W;

    public C1328d(I4.k kVar, int i5, e5.a aVar) {
        this.f8838S = kVar;
        this.f8839T = i5;
        this.f8840U = aVar;
    }

    @Override // g5.f
    public final InterfaceC1329e a(I4.k kVar, int i5, e5.a aVar) {
        I4.k kVar2 = this.f8838S;
        I4.k m6 = kVar.m(kVar2);
        e5.a aVar2 = e5.a.f8747S;
        e5.a aVar3 = this.f8840U;
        int i6 = this.f8839T;
        if (aVar == aVar2) {
            if (i6 != -3) {
                if (i5 != -3) {
                    if (i6 != -2) {
                        if (i5 != -2) {
                            i5 += i6;
                            if (i5 < 0) {
                                i5 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i5 = i6;
            }
            aVar = aVar3;
        }
        return (kotlin.jvm.internal.l.a(m6, kVar2) && i5 == i6 && aVar == aVar3) ? this : d(m6, i5, aVar);
    }

    public final Object b(f fVar, I4.f fVar2) {
        g5.b bVar = new g5.b(fVar, this, null);
        h5.r rVar = new h5.r(fVar2, fVar2.getContext());
        Object a3 = AbstractC0316r4.a(rVar, rVar, bVar);
        return a3 == J4.a.f2168S ? a3 : F4.p.f1660a;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [K4.h, R4.p] */
    public Object c(e5.r rVar, I4.f fVar) {
        switch (this.f8841V) {
            case 0:
                Object invoke = ((K4.h) this.f8842W).invoke(rVar, fVar);
                return invoke == J4.a.f2168S ? invoke : F4.p.f1660a;
            default:
                Object collect = ((InterfaceC1329e) this.f8842W).collect(new g5.l(rVar), fVar);
                J4.a aVar = J4.a.f2168S;
                F4.p pVar = F4.p.f1660a;
                if (collect != aVar) {
                    collect = pVar;
                }
                return collect == aVar ? collect : pVar;
        }
    }

    @Override // f5.InterfaceC1329e
    public Object collect(f fVar, I4.f fVar2) {
        Object b2;
        switch (this.f8841V) {
            case 1:
                F4.p pVar = F4.p.f1660a;
                if (this.f8839T == -3) {
                    I4.k context = fVar2.getContext();
                    Boolean bool = Boolean.FALSE;
                    I4.c cVar = new I4.c(2);
                    I4.k kVar = this.f8838S;
                    I4.k m6 = !((Boolean) kVar.q(bool, cVar)).booleanValue() ? context.m(kVar) : AbstractC0767v.e(context, kVar, false);
                    if (kotlin.jvm.internal.l.a(m6, context)) {
                        b2 = ((InterfaceC1329e) this.f8842W).collect(fVar, fVar2);
                        J4.a aVar = J4.a.f2168S;
                        if (b2 != aVar) {
                            b2 = pVar;
                        }
                        if (b2 != aVar) {
                            return pVar;
                        }
                    } else {
                        I4.g gVar = I4.g.f2129S;
                        if (kotlin.jvm.internal.l.a(m6.f(gVar), context.f(gVar))) {
                            I4.k context2 = fVar2.getContext();
                            if (!(fVar instanceof g5.l)) {
                                fVar = new r(fVar, context2);
                            }
                            b2 = g5.h.b(m6, fVar, h5.b.m(m6), new g5.d(this, null), fVar2);
                            if (b2 != J4.a.f2168S) {
                                return pVar;
                            }
                        }
                    }
                    return b2;
                }
                b2 = b(fVar, fVar2);
                if (b2 != J4.a.f2168S) {
                    return pVar;
                }
                return b2;
            default:
                return b(fVar, fVar2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [K4.h, R4.p] */
    public C1328d d(I4.k kVar, int i5, e5.a aVar) {
        switch (this.f8841V) {
            case 0:
                return new C1328d((R4.p) this.f8842W, kVar, i5, aVar);
            default:
                return new C1328d((InterfaceC1329e) this.f8842W, kVar, i5, aVar);
        }
    }

    public final String e() {
        ArrayList arrayList = new ArrayList(4);
        I4.l lVar = I4.l.f2130S;
        I4.k kVar = this.f8838S;
        if (kVar != lVar) {
            arrayList.add("context=" + kVar);
        }
        int i5 = this.f8839T;
        if (i5 != -3) {
            arrayList.add("capacity=" + i5);
        }
        e5.a aVar = e5.a.f8747S;
        e5.a aVar2 = this.f8840U;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        return getClass().getSimpleName() + '[' + G4.k.p(arrayList, ", ", null, null, null, 62) + ']';
    }

    public final String toString() {
        switch (this.f8841V) {
            case 0:
                return "block[" + ((K4.h) this.f8842W) + "] -> " + e();
            default:
                return ((InterfaceC1329e) this.f8842W) + " -> " + e();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1328d(InterfaceC1329e interfaceC1329e, I4.k kVar, int i5, e5.a aVar) {
        this(kVar, i5, aVar);
        this.f8841V = 1;
        this.f8842W = interfaceC1329e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1328d(R4.p pVar, I4.k kVar, int i5, e5.a aVar) {
        this(kVar, i5, aVar);
        this.f8841V = 0;
        this.f8842W = (K4.h) pVar;
    }
}
