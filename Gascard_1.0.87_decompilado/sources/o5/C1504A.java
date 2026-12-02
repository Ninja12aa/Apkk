package o5;

import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1504A extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f12226X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ v0.c f12227Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ long f12228Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1504A(v0.c cVar, long j, v5.e eVar) {
        super(2, eVar);
        this.f12227Y = cVar;
        this.f12228Z = j;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        C1504A c1504a = new C1504A(this.f12227Y, this.f12228Z, eVar);
        c1504a.f12226X = obj;
        return c1504a;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        C1827a c1827a = (C1827a) this.f12226X;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        J7.b(obj);
        c1827a.d(this.f12227Y, new Long(this.f12228Z));
        return C1686n.f12852a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C1504A c1504a = (C1504A) e((C1827a) obj, (v5.e) obj2);
        C1686n c1686n = C1686n.f12852a;
        c1504a.h(c1686n);
        return c1686n;
    }
}
