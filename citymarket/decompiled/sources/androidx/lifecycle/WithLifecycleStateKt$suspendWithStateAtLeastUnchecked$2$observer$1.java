package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;
import n9.n;

/* loaded from: classes.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements m {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i.b f3863a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f3864b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ia.l f3865c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ z9.a f3866d;

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        ia.l lVar;
        k th;
        Object a10;
        aa.k.f(oVar, "source");
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        if (aVar == i.a.Companion.c(this.f3863a)) {
            this.f3864b.c(this);
            lVar = this.f3865c;
            z9.a aVar2 = this.f3866d;
            try {
                n.a aVar3 = n9.n.f31755a;
                a10 = n9.n.a(aVar2.b());
            } catch (Throwable th2) {
                th = th2;
                n.a aVar4 = n9.n.f31755a;
            }
            lVar.i(a10);
        }
        if (aVar != i.a.ON_DESTROY) {
            return;
        }
        this.f3864b.c(this);
        lVar = this.f3865c;
        n.a aVar5 = n9.n.f31755a;
        th = new k();
        a10 = n9.n.a(n9.o.a(th));
        lVar.i(a10);
    }
}
