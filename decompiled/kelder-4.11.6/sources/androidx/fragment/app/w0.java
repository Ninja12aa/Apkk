package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w0 implements Transition.TransitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6099a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6100b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6101c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f6103e;

    public w0(y0 y0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f6103e = y0Var;
        this.f6099a = obj;
        this.f6100b = arrayList;
        this.f6101c = obj2;
        this.f6102d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        y0 y0Var = this.f6103e;
        Object obj = this.f6099a;
        if (obj != null) {
            y0Var.u(obj, this.f6100b, null);
        }
        Object obj2 = this.f6101c;
        if (obj2 != null) {
            y0Var.u(obj2, this.f6102d, null);
        }
    }
}
