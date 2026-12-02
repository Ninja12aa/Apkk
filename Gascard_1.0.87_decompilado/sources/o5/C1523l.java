package o5;

import O2.J7;
import s0.C1657o;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1523l implements S5.e {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12267H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ S5.e f12268L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f12269M;

    public /* synthetic */ C1523l(S5.e eVar, v0.c cVar, int i6) {
        this.f12267H = i6;
        this.f12268L = eVar;
        this.f12269M = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018d  */
    @Override // S5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v5.e eVar) {
        C1522k c1522k;
        int i6;
        C1527p c1527p;
        int i7;
        r rVar;
        int i8;
        s sVar;
        int i9;
        S5.n nVar;
        int i10;
        boolean z3;
        Object obj2;
        Object obj3;
        C1523l c1523l;
        switch (this.f12267H) {
            case 0:
                if (eVar instanceof C1522k) {
                    c1522k = (C1522k) eVar;
                    int i11 = c1522k.f12265X;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c1522k.f12265X = i11 - Integer.MIN_VALUE;
                        Object obj4 = c1522k.f12264Q;
                        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                        i6 = c1522k.f12265X;
                        if (i6 == 0) {
                            if (i6 == 1) {
                                J7.b(obj4);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj4);
                            Object c6 = ((C1827a) obj).c((v0.c) this.f12269M);
                            c1522k.f12265X = 1;
                            if (this.f12268L.c(c6, c1522k) == enumC1877a) {
                                return enumC1877a;
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                c1522k = new C1522k(this, eVar);
                Object obj42 = c1522k.f12264Q;
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = c1522k.f12265X;
                if (i6 == 0) {
                }
                return C1686n.f12852a;
            case 1:
                if (eVar instanceof C1527p) {
                    c1527p = (C1527p) eVar;
                    int i12 = c1527p.f12283X;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c1527p.f12283X = i12 - Integer.MIN_VALUE;
                        Object obj5 = c1527p.f12282Q;
                        EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                        i7 = c1527p.f12283X;
                        if (i7 == 0) {
                            if (i7 == 1) {
                                J7.b(obj5);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj5);
                            Object c7 = ((C1827a) obj).c((v0.c) this.f12269M);
                            c1527p.f12283X = 1;
                            if (this.f12268L.c(c7, c1527p) == enumC1877a3) {
                                return enumC1877a3;
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                c1527p = new C1527p(this, eVar);
                Object obj52 = c1527p.f12282Q;
                EnumC1877a enumC1877a32 = EnumC1877a.COROUTINE_SUSPENDED;
                i7 = c1527p.f12283X;
                if (i7 == 0) {
                }
                return C1686n.f12852a;
            case 2:
                if (eVar instanceof r) {
                    rVar = (r) eVar;
                    int i13 = rVar.f12294X;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        rVar.f12294X = i13 - Integer.MIN_VALUE;
                        Object obj6 = rVar.f12293Q;
                        EnumC1877a enumC1877a4 = EnumC1877a.COROUTINE_SUSPENDED;
                        i8 = rVar.f12294X;
                        if (i8 == 0) {
                            if (i8 == 1) {
                                J7.b(obj6);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj6);
                            Object c8 = ((C1827a) obj).c((v0.c) this.f12269M);
                            rVar.f12294X = 1;
                            if (this.f12268L.c(c8, rVar) == enumC1877a4) {
                                return enumC1877a4;
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                rVar = new r(this, eVar);
                Object obj62 = rVar.f12293Q;
                EnumC1877a enumC1877a42 = EnumC1877a.COROUTINE_SUSPENDED;
                i8 = rVar.f12294X;
                if (i8 == 0) {
                }
                return C1686n.f12852a;
            case 3:
                if (eVar instanceof s) {
                    sVar = (s) eVar;
                    int i14 = sVar.f12297X;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        sVar.f12297X = i14 - Integer.MIN_VALUE;
                        Object obj7 = sVar.f12296Q;
                        EnumC1877a enumC1877a5 = EnumC1877a.COROUTINE_SUSPENDED;
                        i9 = sVar.f12297X;
                        if (i9 == 0) {
                            if (i9 == 1) {
                                J7.b(obj7);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            J7.b(obj7);
                            Object c9 = ((C1827a) obj).c((v0.c) this.f12269M);
                            sVar.f12297X = 1;
                            if (this.f12268L.c(c9, sVar) == enumC1877a5) {
                                return enumC1877a5;
                            }
                        }
                        return C1686n.f12852a;
                    }
                }
                sVar = new s(this, eVar);
                Object obj72 = sVar.f12296Q;
                EnumC1877a enumC1877a52 = EnumC1877a.COROUTINE_SUSPENDED;
                i9 = sVar.f12297X;
                if (i9 == 0) {
                }
                return C1686n.f12852a;
            default:
                if (eVar instanceof S5.n) {
                    nVar = (S5.n) eVar;
                    int i15 = nVar.f4127Y;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        nVar.f4127Y = i15 - Integer.MIN_VALUE;
                        Object obj8 = nVar.f4126X;
                        EnumC1877a enumC1877a6 = EnumC1877a.COROUTINE_SUSPENDED;
                        i10 = nVar.f4127Y;
                        z3 = true;
                        if (i10 == 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    c1523l = nVar.f4125Q;
                                    J7.b(obj8);
                                    if (z3) {
                                        return C1686n.f12852a;
                                    }
                                    throw new T5.a(c1523l);
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj9 = nVar.f4129a0;
                            C1523l c1523l2 = nVar.f4125Q;
                            J7.b(obj8);
                            obj3 = obj9;
                            c1523l = c1523l2;
                            obj2 = obj8;
                        } else {
                            J7.b(obj8);
                            C1657o c1657o = (C1657o) this.f12269M;
                            nVar.f4125Q = this;
                            nVar.f4129a0 = obj;
                            nVar.f4127Y = 1;
                            Object invoke = c1657o.invoke(obj, nVar);
                            if (invoke != enumC1877a6) {
                                obj2 = invoke;
                                obj3 = obj;
                                c1523l = this;
                            } else {
                                return enumC1877a6;
                            }
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            S5.e eVar2 = c1523l.f12268L;
                            nVar.f4125Q = c1523l;
                            nVar.f4129a0 = null;
                            nVar.f4127Y = 2;
                            if (eVar2.c(obj3, nVar) == enumC1877a6) {
                                return enumC1877a6;
                            }
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                        }
                    }
                }
                nVar = new S5.n(this, eVar);
                Object obj82 = nVar.f4126X;
                EnumC1877a enumC1877a62 = EnumC1877a.COROUTINE_SUSPENDED;
                i10 = nVar.f4127Y;
                z3 = true;
                if (i10 == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z3) {
                }
        }
    }

    public C1523l(C1657o c1657o, S5.e eVar) {
        this.f12267H = 4;
        this.f12269M = c1657o;
        this.f12268L = eVar;
    }
}
