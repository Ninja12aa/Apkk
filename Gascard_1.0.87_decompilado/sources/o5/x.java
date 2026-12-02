package o5;

import O2.J7;
import P5.InterfaceC0599t;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12311X;

    /* renamed from: Y, reason: collision with root package name */
    public int f12312Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ C1506C f12313Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ String f12314a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ String f12315b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(C1506C c1506c, String str, String str2, v5.e eVar, int i6) {
        super(2, eVar);
        this.f12311X = i6;
        this.f12313Z = c1506c;
        this.f12314a0 = str;
        this.f12315b0 = str2;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f12311X) {
            case 0:
                return new x(this.f12313Z, this.f12314a0, this.f12315b0, eVar, 0);
            case 1:
                return new x(this.f12313Z, this.f12314a0, this.f12315b0, eVar, 1);
            default:
                return new x(this.f12313Z, this.f12314a0, this.f12315b0, eVar, 2);
        }
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        switch (this.f12311X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f12312Y;
                if (i6 != 0) {
                    if (i6 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    this.f12312Y = 1;
                    if (C1506C.g(this.f12313Z, this.f12314a0, this.f12315b0, this) == enumC1877a) {
                        return enumC1877a;
                    }
                }
                return C1686n.f12852a;
            case 1:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f12312Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    this.f12312Y = 1;
                    if (C1506C.g(this.f12313Z, this.f12314a0, this.f12315b0, this) == enumC1877a2) {
                        return enumC1877a2;
                    }
                }
                return C1686n.f12852a;
            default:
                EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                int i8 = this.f12312Y;
                if (i8 != 0) {
                    if (i8 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    this.f12312Y = 1;
                    if (C1506C.g(this.f12313Z, this.f12314a0, this.f12315b0, this) == enumC1877a3) {
                        return enumC1877a3;
                    }
                }
                return C1686n.f12852a;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC0599t interfaceC0599t = (InterfaceC0599t) obj;
        v5.e eVar = (v5.e) obj2;
        switch (this.f12311X) {
            case 0:
                return ((x) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
            case 1:
                return ((x) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
            default:
                return ((x) e(interfaceC0599t, eVar)).h(C1686n.f12852a);
        }
    }
}
