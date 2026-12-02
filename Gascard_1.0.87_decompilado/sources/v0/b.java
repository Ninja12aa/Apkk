package v0;

import G5.i;
import O2.J7;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import t5.s;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f13685X;

    /* renamed from: Y, reason: collision with root package name */
    public int f13686Y;

    /* renamed from: Z, reason: collision with root package name */
    public /* synthetic */ Object f13687Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ AbstractC1907g f13688a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Function2 function2, v5.e eVar, int i6) {
        super(2, eVar);
        this.f13685X = i6;
        switch (i6) {
            case 1:
                this.f13688a0 = (AbstractC1907g) function2;
                super(2, eVar);
                return;
            default:
                this.f13688a0 = (AbstractC1907g) function2;
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [x5.g, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        switch (this.f13685X) {
            case 0:
                b bVar = new b(this.f13688a0, eVar, 0);
                bVar.f13687Z = obj;
                return bVar;
            default:
                b bVar2 = new b(this.f13688a0, eVar, 1);
                bVar2.f13687Z = obj;
                return bVar2;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [x5.g, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r5v14, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        switch (this.f13685X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f13686Y;
                if (i6 != 0) {
                    if (i6 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    C1827a c1827a = (C1827a) this.f13687Z;
                    this.f13686Y = 1;
                    obj = this.f13688a0.invoke(c1827a, this);
                    if (obj == enumC1877a) {
                        return enumC1877a;
                    }
                }
                C1827a c1827a2 = (C1827a) obj;
                i.d("null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences", c1827a2);
                ((AtomicBoolean) c1827a2.f13684b.f8262H).set(true);
                return c1827a2;
            default:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f13686Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        C1827a c1827a3 = (C1827a) this.f13687Z;
                        J7.b(obj);
                        return c1827a3;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                J7.b(obj);
                C1827a c1827a4 = new C1827a(s.i(((C1827a) this.f13687Z).a()), false);
                this.f13687Z = c1827a4;
                this.f13686Y = 1;
                if (this.f13688a0.invoke(c1827a4, this) != enumC1877a2) {
                    return c1827a4;
                }
                return enumC1877a2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C1827a c1827a = (C1827a) obj;
        v5.e eVar = (v5.e) obj2;
        switch (this.f13685X) {
            case 0:
                return ((b) e(c1827a, eVar)).h(C1686n.f12852a);
            default:
                return ((b) e(c1827a, eVar)).h(C1686n.f12852a);
        }
    }
}
