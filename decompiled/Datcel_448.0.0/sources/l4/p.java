package l4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import q.Z;

/* loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14101a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f14102b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14103c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f14104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f14105e;

    public p(r rVar, int i9, TextView textView, int i10, TextView textView2) {
        this.f14105e = rVar;
        this.f14101a = i9;
        this.f14102b = textView;
        this.f14103c = i10;
        this.f14104d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Z z8;
        int i9 = this.f14101a;
        r rVar = this.f14105e;
        rVar.f14120n = i9;
        rVar.l = null;
        TextView textView = this.f14102b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f14103c == 1 && (z8 = rVar.f14124r) != null) {
                z8.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f14104d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f14104d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
