package p7;

import c0.C0506o;
import f0.C0712b;
import f0.C0714d;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1089m implements T7.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T7.e f15048b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15049c;

    public /* synthetic */ C1089m(T7.e eVar, C0714d c0714d, int i9) {
        this.f15047a = i9;
        this.f15048b = eVar;
        this.f15049c = c0714d;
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
    @Override // T7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, InterfaceC1572f interfaceC1572f) {
        C1088l c1088l;
        int i9;
        r rVar;
        int i10;
        v vVar;
        int i11;
        x xVar;
        int i12;
        T7.n nVar;
        int i13;
        boolean z8;
        Object obj2;
        Object obj3;
        C1089m c1089m;
        switch (this.f15047a) {
            case 0:
                if (interfaceC1572f instanceof C1088l) {
                    c1088l = (C1088l) interfaceC1572f;
                    int i14 = c1088l.f15045b;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c1088l.f15045b = i14 - Integer.MIN_VALUE;
                        Object obj4 = c1088l.f15044a;
                        A7.a aVar = A7.a.f168a;
                        i9 = c1088l.f15045b;
                        if (i9 != 0) {
                            p8.a.B(obj4);
                            Object c3 = ((C0712b) obj).c((C0714d) this.f15049c);
                            c1088l.f15045b = 1;
                            if (this.f15048b.a(c3, c1088l) == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p8.a.B(obj4);
                        }
                        return C1502k.f17666a;
                    }
                }
                c1088l = new C1088l(this, interfaceC1572f);
                Object obj42 = c1088l.f15044a;
                A7.a aVar2 = A7.a.f168a;
                i9 = c1088l.f15045b;
                if (i9 != 0) {
                }
                return C1502k.f17666a;
            case 1:
                if (interfaceC1572f instanceof r) {
                    rVar = (r) interfaceC1572f;
                    int i15 = rVar.f15067b;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        rVar.f15067b = i15 - Integer.MIN_VALUE;
                        Object obj5 = rVar.f15066a;
                        A7.a aVar3 = A7.a.f168a;
                        i10 = rVar.f15067b;
                        if (i10 != 0) {
                            p8.a.B(obj5);
                            Object c9 = ((C0712b) obj).c((C0714d) this.f15049c);
                            rVar.f15067b = 1;
                            if (this.f15048b.a(c9, rVar) == aVar3) {
                                return aVar3;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p8.a.B(obj5);
                        }
                        return C1502k.f17666a;
                    }
                }
                rVar = new r(this, interfaceC1572f);
                Object obj52 = rVar.f15066a;
                A7.a aVar32 = A7.a.f168a;
                i10 = rVar.f15067b;
                if (i10 != 0) {
                }
                return C1502k.f17666a;
            case 2:
                if (interfaceC1572f instanceof v) {
                    vVar = (v) interfaceC1572f;
                    int i16 = vVar.f15086b;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        vVar.f15086b = i16 - Integer.MIN_VALUE;
                        Object obj6 = vVar.f15085a;
                        A7.a aVar4 = A7.a.f168a;
                        i11 = vVar.f15086b;
                        if (i11 != 0) {
                            p8.a.B(obj6);
                            Object c10 = ((C0712b) obj).c((C0714d) this.f15049c);
                            vVar.f15086b = 1;
                            if (this.f15048b.a(c10, vVar) == aVar4) {
                                return aVar4;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p8.a.B(obj6);
                        }
                        return C1502k.f17666a;
                    }
                }
                vVar = new v(this, interfaceC1572f);
                Object obj62 = vVar.f15085a;
                A7.a aVar42 = A7.a.f168a;
                i11 = vVar.f15086b;
                if (i11 != 0) {
                }
                return C1502k.f17666a;
            case 3:
                if (interfaceC1572f instanceof x) {
                    xVar = (x) interfaceC1572f;
                    int i17 = xVar.f15094b;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        xVar.f15094b = i17 - Integer.MIN_VALUE;
                        Object obj7 = xVar.f15093a;
                        A7.a aVar5 = A7.a.f168a;
                        i12 = xVar.f15094b;
                        if (i12 != 0) {
                            p8.a.B(obj7);
                            Object c11 = ((C0712b) obj).c((C0714d) this.f15049c);
                            xVar.f15094b = 1;
                            if (this.f15048b.a(c11, xVar) == aVar5) {
                                return aVar5;
                            }
                        } else {
                            if (i12 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p8.a.B(obj7);
                        }
                        return C1502k.f17666a;
                    }
                }
                xVar = new x(this, interfaceC1572f);
                Object obj72 = xVar.f15093a;
                A7.a aVar52 = A7.a.f168a;
                i12 = xVar.f15094b;
                if (i12 != 0) {
                }
                return C1502k.f17666a;
            default:
                if (interfaceC1572f instanceof T7.n) {
                    nVar = (T7.n) interfaceC1572f;
                    int i18 = nVar.f6590c;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        nVar.f6590c = i18 - Integer.MIN_VALUE;
                        Object obj8 = nVar.f6589b;
                        A7.a aVar6 = A7.a.f168a;
                        i13 = nVar.f6590c;
                        z8 = true;
                        if (i13 != 0) {
                            p8.a.B(obj8);
                            nVar.f6588a = this;
                            nVar.f6592e = obj;
                            nVar.f6590c = 1;
                            Object invoke = ((C0506o) this.f15049c).invoke(obj, nVar);
                            if (invoke == aVar6) {
                                return aVar6;
                            }
                            obj2 = invoke;
                            obj3 = obj;
                            c1089m = this;
                        } else {
                            if (i13 != 1) {
                                if (i13 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c1089m = nVar.f6588a;
                                p8.a.B(obj8);
                                if (z8) {
                                    return C1502k.f17666a;
                                }
                                throw new U7.a(c1089m);
                            }
                            Object obj9 = nVar.f6592e;
                            C1089m c1089m2 = nVar.f6588a;
                            p8.a.B(obj8);
                            obj3 = obj9;
                            c1089m = c1089m2;
                            obj2 = obj8;
                        }
                        if (((Boolean) obj2).booleanValue()) {
                            z8 = false;
                        } else {
                            T7.e eVar = c1089m.f15048b;
                            nVar.f6588a = c1089m;
                            nVar.f6592e = null;
                            nVar.f6590c = 2;
                            if (eVar.a(obj3, nVar) == aVar6) {
                                return aVar6;
                            }
                        }
                        if (z8) {
                        }
                    }
                }
                nVar = new T7.n(this, interfaceC1572f);
                Object obj82 = nVar.f6589b;
                A7.a aVar62 = A7.a.f168a;
                i13 = nVar.f6590c;
                z8 = true;
                if (i13 != 0) {
                }
                if (((Boolean) obj2).booleanValue()) {
                }
                if (z8) {
                }
        }
    }

    public C1089m(C0506o c0506o, T7.e eVar) {
        this.f15047a = 4;
        this.f15049c = c0506o;
        this.f15048b = eVar;
    }
}
