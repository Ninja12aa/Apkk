package p070e6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: BottomAppBar.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f26746a;

    public d(BottomAppBar bottomAppBar) {
        this.f26746a = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.f26746a;
        bottomAppBar.f19610s0.onAnimationStart(animator);
        FloatingActionButton floatingActionButtonA = bottomAppBar.A();
        if (floatingActionButtonA != null) {
            floatingActionButtonA.setTranslationX(bottomAppBar.getFabTranslationX());
        }
    }
}
