package o5;

import O2.J7;
import P5.InterfaceC0599t;
import android.content.Context;
import io.sentry.C1174q;
import kotlin.jvm.functions.Function2;
import s0.InterfaceC1650h;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public int f12307X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ String f12308Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ C1506C f12309Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ boolean f12310a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str, C1506C c1506c, boolean z3, v5.e eVar) {
        super(2, eVar);
        this.f12308Y = str;
        this.f12309Z = c1506c;
        this.f12310a0 = z3;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        return new w(this.f12308Y, this.f12309Z, this.f12310a0, eVar);
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        int i6 = this.f12307X;
        if (i6 != 0) {
            if (i6 == 1) {
                J7.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            J7.b(obj);
            v0.c cVar = new v0.c(this.f12308Y);
            Context context = this.f12309Z.f12233H;
            if (context != null) {
                InterfaceC1650h a6 = AbstractC1507D.a(context);
                v vVar = new v(cVar, this.f12310a0, null);
                this.f12307X = 1;
                if (((C1174q) a6).g(new v0.b(vVar, null, 1), this) == enumC1877a) {
                    return enumC1877a;
                }
            } else {
                G5.i.i("context");
                throw null;
            }
        }
        return C1686n.f12852a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((w) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
    }
}
