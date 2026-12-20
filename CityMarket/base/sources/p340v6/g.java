package p340v6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MaterialSideContainerBackHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f36679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f36681c;

    public g(h hVar, boolean z10, int i10) {
        this.f36681c = hVar;
        this.f36679a = z10;
        this.f36680b = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h hVar = this.f36681c;
        hVar.f36658b.setTranslationX(0.0f);
        hVar.b(0.0f, this.f36679a, this.f36680b);
    }
}
