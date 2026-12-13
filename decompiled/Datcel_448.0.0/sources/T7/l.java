package T7;

import c0.C0507p;
import f0.C0712b;
import f0.C0714d;
import p7.AbstractC1072J;
import p7.C1071I;
import p7.C1092p;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class l implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6580a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6581b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6582c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6583d;

    public l(e eVar, C0714d c0714d, C1071I c1071i) {
        this.f6582c = eVar;
        this.f6581b = c0714d;
        this.f6583d = c1071i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    @Override // T7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, InterfaceC1572f interfaceC1572f) {
        k kVar;
        int i9;
        l lVar;
        C1092p c1092p;
        int i10;
        switch (this.f6580a) {
            case 0:
                if (interfaceC1572f instanceof k) {
                    kVar = (k) interfaceC1572f;
                    int i11 = kVar.f6579e;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        kVar.f6579e = i11 - Integer.MIN_VALUE;
                        Object obj2 = kVar.f6577c;
                        A7.a aVar = A7.a.f168a;
                        i9 = kVar.f6579e;
                        C1502k c1502k = C1502k.f17666a;
                        if (i9 != 0) {
                            p8.a.B(obj2);
                            if (((kotlin.jvm.internal.p) this.f6581b).f13728a) {
                                kVar.f6579e = 1;
                                if (((e) this.f6582c).a(obj, kVar) == aVar) {
                                    return aVar;
                                }
                                return c1502k;
                            }
                            kVar.f6575a = this;
                            kVar.f6576b = obj;
                            kVar.f6579e = 2;
                            obj2 = ((C0507p) this.f6583d).invoke(obj, kVar);
                            if (obj2 == aVar) {
                                return aVar;
                            }
                            lVar = this;
                            if (!((Boolean) obj2).booleanValue()) {
                            }
                            return c1502k;
                        }
                        if (i9 != 1) {
                            if (i9 == 2) {
                                obj = kVar.f6576b;
                                lVar = kVar.f6575a;
                                p8.a.B(obj2);
                                if (!((Boolean) obj2).booleanValue()) {
                                    ((kotlin.jvm.internal.p) lVar.f6581b).f13728a = true;
                                    kVar.f6575a = null;
                                    kVar.f6576b = null;
                                    kVar.f6579e = 3;
                                    if (((e) lVar.f6582c).a(obj, kVar) == aVar) {
                                        return aVar;
                                    }
                                }
                                return c1502k;
                            }
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        p8.a.B(obj2);
                        return c1502k;
                    }
                }
                kVar = new k(this, interfaceC1572f);
                Object obj22 = kVar.f6577c;
                A7.a aVar2 = A7.a.f168a;
                i9 = kVar.f6579e;
                C1502k c1502k2 = C1502k.f17666a;
                if (i9 != 0) {
                }
            case 1:
                Object b9 = U7.k.b((z7.k) this.f6581b, obj, this.f6582c, (U7.s) this.f6583d, interfaceC1572f);
                return b9 == A7.a.f168a ? b9 : C1502k.f17666a;
            default:
                if (interfaceC1572f instanceof C1092p) {
                    c1092p = (C1092p) interfaceC1572f;
                    int i12 = c1092p.f15059b;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c1092p.f15059b = i12 - Integer.MIN_VALUE;
                        Object obj3 = c1092p.f15058a;
                        A7.a aVar3 = A7.a.f168a;
                        i10 = c1092p.f15059b;
                        if (i10 != 0) {
                            p8.a.B(obj3);
                            Double d4 = (Double) AbstractC1072J.c(((C0712b) obj).c((C0714d) this.f6581b), ((C1071I) this.f6583d).f15008c);
                            c1092p.f15059b = 1;
                            if (((e) this.f6582c).a(d4, c1092p) == aVar3) {
                                return aVar3;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p8.a.B(obj3);
                        }
                        return C1502k.f17666a;
                    }
                }
                c1092p = new C1092p(this, interfaceC1572f);
                Object obj32 = c1092p.f15058a;
                A7.a aVar32 = A7.a.f168a;
                i10 = c1092p.f15059b;
                if (i10 != 0) {
                }
                return C1502k.f17666a;
        }
    }

    public l(kotlin.jvm.internal.p pVar, e eVar, C0507p c0507p) {
        this.f6581b = pVar;
        this.f6582c = eVar;
        this.f6583d = c0507p;
    }

    public l(e eVar, z7.k kVar) {
        this.f6581b = kVar;
        this.f6582c = V7.a.k(kVar);
        this.f6583d = new U7.s(eVar, null);
    }
}
