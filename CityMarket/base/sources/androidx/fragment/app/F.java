package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentTransitionCompat21.java */
/* JADX INFO: loaded from: classes.dex */
public class F implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f14931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ E f14937g;

    public F(E e10, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f14937g = e10;
        this.f14931a = obj;
        this.f14932b = arrayList;
        this.f14933c = obj2;
        this.f14934d = arrayList2;
        this.f14935e = obj3;
        this.f14936f = arrayList3;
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
        E e10 = this.f14937g;
        Object obj = this.f14931a;
        if (obj != null) {
            e10.u(obj, this.f14932b, null);
        }
        Object obj2 = this.f14933c;
        if (obj2 != null) {
            e10.u(obj2, this.f14934d, null);
        }
        Object obj3 = this.f14935e;
        if (obj3 != null) {
            e10.u(obj3, this.f14936f, null);
        }
    }
}
