package s0;

import O2.F7;
import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public G5.p f12594X;

    /* renamed from: Y, reason: collision with root package name */
    public int f12595Y;

    /* renamed from: Z, reason: collision with root package name */
    public /* synthetic */ Object f12596Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ G5.p f12597a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ D f12598b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ Object f12599c0;

    /* renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ boolean f12600d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(G5.p pVar, D d6, Object obj, boolean z3, v5.e eVar) {
        super(2, eVar);
        this.f12597a0 = pVar;
        this.f12598b0 = d6;
        this.f12599c0 = obj;
        this.f12600d0 = z3;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        C c6 = new C(this.f12597a0, this.f12598b0, this.f12599c0, this.f12600d0, eVar);
        c6.f12596Z = obj;
        return c6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r9 == r0) goto L21;
     */
    @Override // x5.AbstractC1901a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj) {
        L l4;
        G5.p pVar;
        int i6;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        int i7 = this.f12595Y;
        C1686n c1686n = C1686n.f12852a;
        Object obj2 = this.f12599c0;
        D d6 = this.f12598b0;
        G5.p pVar2 = this.f12597a0;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 == 2) {
                    J7.b(obj);
                    if (this.f12600d0) {
                        io.flutter.plugins.googlemaps.r rVar = d6.f12607Z;
                        if (obj2 != null) {
                            i6 = obj2.hashCode();
                        } else {
                            i6 = 0;
                        }
                        rVar.Q(new C1646d(obj2, i6, pVar2.f1131H));
                    }
                    return c1686n;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pVar = this.f12594X;
            l4 = (L) this.f12596Z;
            J7.b(obj);
        } else {
            J7.b(obj);
            L l6 = (L) this.f12596Z;
            W h6 = d6.h();
            this.f12596Z = l6;
            this.f12594X = pVar2;
            this.f12595Y = 1;
            Integer num = new Integer(h6.f12662b.f12667a.incrementAndGet());
            if (num != enumC1877a) {
                l4 = l6;
                obj = num;
                pVar = pVar2;
            }
            return enumC1877a;
        }
        pVar.f1131H = ((Number) obj).intValue();
        this.f12596Z = null;
        this.f12594X = null;
        this.f12595Y = 2;
        if (!l4.f12614b.get()) {
            Object a6 = F7.a(l4.f12613a, new C1641A(l4, obj2, null), this);
            if (a6 != enumC1877a) {
                a6 = c1686n;
            }
        } else {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C) e((L) obj, (v5.e) obj2)).h(C1686n.f12852a);
    }
}
