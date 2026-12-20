package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;

/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements m {

    /* renamed from: a, reason: collision with root package name */
    private final d0 f3859a;

    public SavedStateHandleAttacher(d0 d0Var) {
        aa.k.f(d0Var, "provider");
        this.f3859a = d0Var;
    }

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        aa.k.f(oVar, "source");
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        if (aVar == i.a.ON_CREATE) {
            oVar.getLifecycle().c(this);
            this.f3859a.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
