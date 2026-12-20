package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;
import ia.o1;

/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends j implements m {

    /* renamed from: a, reason: collision with root package name */
    private final i f3823a;

    /* renamed from: b, reason: collision with root package name */
    private final r9.g f3824b;

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        aa.k.f(oVar, "source");
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        if (h().b().compareTo(i.b.DESTROYED) <= 0) {
            h().c(this);
            o1.b(l(), null, 1, null);
        }
    }

    public i h() {
        return this.f3823a;
    }

    @Override // ia.h0
    public r9.g l() {
        return this.f3824b;
    }
}
