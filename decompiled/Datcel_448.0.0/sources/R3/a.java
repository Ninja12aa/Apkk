package R3;

import S1.m;
import T1.f;
import U.Q;
import W3.c;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.ArrayList;
import l4.j;

/* loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5839a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5840b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f5839a = i9;
        this.f5840b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f5839a) {
            case 3:
                ((Q) this.f5840b).b();
                break;
            case 4:
            default:
                super.onAnimationCancel(animator);
                break;
            case 5:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f5840b;
                actionBarOverlayLayout.f8622J = null;
                actionBarOverlayLayout.f8637w = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5839a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.f5840b).f10251h = null;
                break;
            case 1:
                ((m) this.f5840b).m();
                animator.removeListener(this);
                break;
            case 2:
                f fVar = (f) this.f5840b;
                ArrayList arrayList = new ArrayList(fVar.f6447e);
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ColorStateList colorStateList = ((W3.a) arrayList.get(i9)).f7269b.f7276B;
                    if (colorStateList != null) {
                        fVar.setTintList(colorStateList);
                    }
                }
                break;
            case 3:
                ((Q) this.f5840b).a();
                break;
            case 4:
                j jVar = (j) this.f5840b;
                jVar.q();
                jVar.f14068r.start();
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f5840b;
                actionBarOverlayLayout.f8622J = null;
                actionBarOverlayLayout.f8637w = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f5839a) {
            case 2:
                f fVar = (f) this.f5840b;
                ArrayList arrayList = new ArrayList(fVar.f6447e);
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    c cVar = ((W3.a) arrayList.get(i9)).f7269b;
                    ColorStateList colorStateList = cVar.f7276B;
                    if (colorStateList != null) {
                        fVar.setTint(colorStateList.getColorForState(cVar.f7280F, colorStateList.getDefaultColor()));
                    }
                }
                break;
            case 3:
                ((Q) this.f5840b).c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public a(Q q4, View view) {
        this.f5839a = 3;
        this.f5840b = q4;
    }
}
