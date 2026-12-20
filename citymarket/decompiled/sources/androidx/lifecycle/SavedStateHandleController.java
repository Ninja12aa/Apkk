package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements m {

    /* renamed from: a, reason: collision with root package name */
    private final String f3860a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f3861b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3862c;

    public SavedStateHandleController(String str, b0 b0Var) {
        aa.k.f(str, "key");
        aa.k.f(b0Var, "handle");
        this.f3860a = str;
        this.f3861b = b0Var;
    }

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        aa.k.f(oVar, "source");
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        if (aVar == i.a.ON_DESTROY) {
            this.f3862c = false;
            oVar.getLifecycle().c(this);
        }
    }

    public final void h(s0.c cVar, i iVar) {
        aa.k.f(cVar, "registry");
        aa.k.f(iVar, "lifecycle");
        if (!(!this.f3862c)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.f3862c = true;
        iVar.a(this);
        cVar.h(this.f3860a, this.f3861b.c());
    }

    public final b0 i() {
        return this.f3861b;
    }

    public final boolean j() {
        return this.f3862c;
    }
}
