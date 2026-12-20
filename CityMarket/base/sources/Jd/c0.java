package Jd;

import java.util.Collection;
import java.util.Set;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends p220ne.b.AbstractC0428b<InterfaceC3364b, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3364b f3971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set<Object> f3972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1<Zd.l, Collection<Object>> f3973c;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(InterfaceC3364b interfaceC3364b, Set<Object> set, Function1<? super Zd.l, ? extends Collection<Object>> function1) {
        this.f3971a = interfaceC3364b;
        this.f3972b = set;
        this.f3973c = function1;
    }

    @Override // ne.b.d
    public final /* bridge */ /* synthetic */ Object a() {
        return Unit.f31176a;
    }

    @Override // p220ne.b.AbstractC0428b, ne.b.d
    public final boolean c(Object obj) {
        InterfaceC3364b current = (InterfaceC3364b) obj;
        Intrinsics.checkNotNullParameter(current, "current");
        if (current == this.f3971a) {
            return true;
        }
        Zd.l lVarS = current.S();
        Intrinsics.checkNotNullExpressionValue(lVarS, "getStaticScope(...)");
        if (!(lVarS instanceof e0)) {
            return true;
        }
        this.f3972b.addAll(this.f3973c.invoke(lVarS));
        return false;
    }
}
