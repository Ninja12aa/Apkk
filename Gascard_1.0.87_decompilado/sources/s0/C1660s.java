package s0;

import O2.J7;
import kotlin.jvm.functions.Function1;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1660s extends AbstractC1907g implements Function1 {

    /* renamed from: X, reason: collision with root package name */
    public int f12724X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ C1641A f12725Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1660s(C1641A c1641a, v5.e eVar) {
        super(1, eVar);
        this.f12725Y = c1641a;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        int i6 = this.f12724X;
        if (i6 != 0) {
            if (i6 == 1) {
                J7.b(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        J7.b(obj);
        this.f12724X = 1;
        Object invoke = this.f12725Y.invoke(this);
        if (invoke == enumC1877a) {
            return enumC1877a;
        }
        return invoke;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new C1660s(this.f12725Y, (v5.e) obj).h(C1686n.f12852a);
    }
}
