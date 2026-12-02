package o5;

import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1521j extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f12261X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ v0.c f12262Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ String f12263Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1521j(v0.c cVar, String str, v5.e eVar) {
        super(2, eVar);
        this.f12262Y = cVar;
        this.f12263Z = str;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        C1521j c1521j = new C1521j(this.f12262Y, this.f12263Z, eVar);
        c1521j.f12261X = obj;
        return c1521j;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        C1827a c1827a = (C1827a) this.f12261X;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        J7.b(obj);
        c1827a.d(this.f12262Y, this.f12263Z);
        return C1686n.f12852a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C1521j c1521j = (C1521j) e((C1827a) obj, (v5.e) obj2);
        C1686n c1686n = C1686n.f12852a;
        c1521j.h(c1686n);
        return c1686n;
    }
}
