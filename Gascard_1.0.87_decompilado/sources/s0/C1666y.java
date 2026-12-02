package s0;

import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1678f;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1666y extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12747X;

    /* renamed from: Y, reason: collision with root package name */
    public int f12748Y;

    /* renamed from: Z, reason: collision with root package name */
    public /* synthetic */ boolean f12749Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ D f12750a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ int f12751b0;

    /* renamed from: c0, reason: collision with root package name */
    public Object f12752c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1666y(D d6, int i6, v5.e eVar, int i7) {
        super(2, eVar);
        this.f12747X = i7;
        this.f12750a0 = d6;
        this.f12751b0 = i6;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f12747X) {
            case 0:
                C1666y c1666y = new C1666y(this.f12750a0, this.f12751b0, eVar, 0);
                c1666y.f12749Z = ((Boolean) obj).booleanValue();
                return c1666y;
            default:
                C1666y c1666y2 = new C1666y(this.f12750a0, this.f12751b0, eVar, 1);
                c1666y2.f12749Z = ((Boolean) obj).booleanValue();
                return c1666y2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    @Override // x5.AbstractC1901a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj) {
        Throwable th;
        int i6;
        boolean z3;
        X x6;
        boolean z4;
        boolean z6;
        Object obj2;
        int i7;
        int i8;
        switch (this.f12747X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                boolean z7 = this.f12748Y;
                D d6 = this.f12750a0;
                try {
                } catch (Throwable th2) {
                    if (z7 != 0) {
                        W h6 = d6.h();
                        this.f12752c0 = th2;
                        this.f12749Z = z7;
                        this.f12748Y = 2;
                        Integer a6 = h6.a();
                        if (a6 != enumC1877a) {
                            z3 = z7;
                            th = th2;
                            obj = a6;
                        } else {
                            return enumC1877a;
                        }
                    } else {
                        boolean z8 = z7;
                        th = th2;
                        i6 = this.f12751b0;
                        z3 = z8;
                    }
                }
                if (z7 != 0) {
                    if (z7 != 1) {
                        if (z7 == 2) {
                            z3 = this.f12749Z;
                            th = (Throwable) this.f12752c0;
                            J7.b(obj);
                            i6 = ((Number) obj).intValue();
                            P p6 = new P(i6, th);
                            z4 = z3;
                            x6 = p6;
                            return new C1678f(x6, Boolean.valueOf(z4));
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z9 = this.f12749Z;
                    J7.b(obj);
                    z7 = z9;
                } else {
                    J7.b(obj);
                    boolean z10 = this.f12749Z;
                    this.f12749Z = z10;
                    this.f12748Y = 1;
                    obj = D.f(d6, z10, this);
                    z7 = z10;
                    if (obj == enumC1877a) {
                        return enumC1877a;
                    }
                }
                x6 = (X) obj;
                z4 = z7;
                return new C1678f(x6, Boolean.valueOf(z4));
            default:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i9 = this.f12748Y;
                D d7 = this.f12750a0;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            obj2 = this.f12752c0;
                            J7.b(obj);
                            i7 = ((Number) obj).intValue();
                            if (obj2 != null) {
                                i8 = obj2.hashCode();
                            } else {
                                i8 = 0;
                            }
                            return new C1646d(obj2, i8, i7);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z6 = this.f12749Z;
                    J7.b(obj);
                } else {
                    J7.b(obj);
                    z6 = this.f12749Z;
                    this.f12749Z = z6;
                    this.f12748Y = 1;
                    obj = d7.i(this);
                    if (obj == enumC1877a2) {
                        return enumC1877a2;
                    }
                }
                if (z6) {
                    W h7 = d7.h();
                    this.f12752c0 = obj;
                    this.f12748Y = 2;
                    Integer a7 = h7.a();
                    if (a7 != enumC1877a2) {
                        obj2 = obj;
                        obj = a7;
                        i7 = ((Number) obj).intValue();
                        if (obj2 != null) {
                        }
                        return new C1646d(obj2, i8, i7);
                    }
                    return enumC1877a2;
                }
                obj2 = obj;
                i7 = this.f12751b0;
                if (obj2 != null) {
                }
                return new C1646d(obj2, i8, i7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i6 = this.f12747X;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        v5.e eVar = (v5.e) obj2;
        switch (i6) {
            case 0:
                return ((C1666y) e(bool, eVar)).h(C1686n.f12852a);
            default:
                return ((C1666y) e(bool, eVar)).h(C1686n.f12852a);
        }
    }
}
