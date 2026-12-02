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
/* renamed from: o5.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1505B extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public int f12229X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ String f12230Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ C1506C f12231Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ long f12232a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505B(String str, C1506C c1506c, long j, v5.e eVar) {
        super(2, eVar);
        this.f12230Y = str;
        this.f12231Z = c1506c;
        this.f12232a0 = j;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        return new C1505B(this.f12230Y, this.f12231Z, this.f12232a0, eVar);
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        int i6 = this.f12229X;
        if (i6 != 0) {
            if (i6 == 1) {
                J7.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            J7.b(obj);
            v0.c cVar = new v0.c(this.f12230Y);
            Context context = this.f12231Z.f12233H;
            if (context != null) {
                InterfaceC1650h a6 = AbstractC1507D.a(context);
                C1504A c1504a = new C1504A(cVar, this.f12232a0, null);
                this.f12229X = 1;
                if (((C1174q) a6).g(new v0.b(c1504a, null, 1), this) == enumC1877a) {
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
        return ((C1505B) e((InterfaceC0599t) obj, (v5.e) obj2)).h(C1686n.f12852a);
    }
}
