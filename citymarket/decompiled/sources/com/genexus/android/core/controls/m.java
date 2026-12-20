package com.genexus.android.core.controls;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class m implements b1, d3.l {

    /* renamed from: a, reason: collision with root package name */
    private final View f6853a;

    class a extends AnimatorListenerAdapter {
        a() {
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            m.this.f6853a.setVisibility(8);
        }
    }

    public m(View view) {
        this.f6853a = view;
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        KeyEvent.Callback callback = this.f6853a;
        if (callback instanceof d3.d) {
            ((d3.d) callback).B(str, bVar);
        }
    }

    public k3.w b() {
        return (k3.w) this.f6853a.getTag(com.genexus.android.layout.s.f7720a);
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        TextView label;
        View view = this.f6853a;
        if (view instanceof GxButton) {
            ((GxButton) view).getCaption();
        }
        View view2 = this.f6853a;
        if (view2 instanceof GxTextBlockTextView) {
            label = (GxTextBlockTextView) view2;
        } else if (!(view2 instanceof d) || (label = ((d) view2).getLabel()) == null) {
            return "";
        }
        return label.getText().toString();
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        k3.w wVar = (k3.w) this.f6853a.getTag(com.genexus.android.layout.s.f7720a);
        return wVar != null ? wVar.getName() : "<Unknown>";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.genexus.android.core.controls.b1
    public p3.j getThemeClass() {
        View view = this.f6853a;
        return view instanceof g1 ? ((g1) view).getThemeClass() : (p3.j) view.getTag(com.genexus.android.layout.s.f7721b);
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        KeyEvent.Callback callback = this.f6853a;
        if (callback instanceof d3.l) {
            return ((d3.l) callback).getThemeOverrideProperties();
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public View getView() {
        return this.f6853a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.genexus.android.core.controls.b1
    public boolean isEnabled() {
        View view = this.f6853a;
        return view instanceof c1 ? ((c1) view).o() : view.isEnabled();
    }

    @Override // com.genexus.android.core.controls.b1
    public boolean isVisible() {
        return this.f6853a.getVisibility() == 0;
    }

    @Override // d3.l
    public void j(String str, String str2) {
        KeyEvent.Callback callback = this.f6853a;
        if (callback instanceof d3.l) {
            ((d3.l) callback).j(str, str2);
        }
    }

    @Override // d3.d
    public q.b r(String str) {
        KeyEvent.Callback callback = this.f6853a;
        if (callback instanceof d3.d) {
            return ((d3.d) callback).r(str);
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public void requestLayout() {
        this.f6853a.requestLayout();
    }

    @Override // com.genexus.android.core.controls.b1
    public void setCaption(String str) {
        View view = this.f6853a;
        if (view instanceof GxButton) {
            ((GxButton) view).setCaption(str);
        } else if (view instanceof GxTextBlockTextView) {
            ((GxTextBlockTextView) view).setCaption(str);
        } else if (view instanceof d) {
            ((d) view).setCaption(str);
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public void setEnabled(boolean z10) {
        this.f6853a.setEnabled(z10);
    }

    @Override // d3.e
    public void setExecutionContext(y3.a0 a0Var) {
        KeyEvent.Callback callback = this.f6853a;
        if (callback instanceof d3.e) {
            ((d3.e) callback).setExecutionContext(a0Var);
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public void setFocus(boolean z10) {
        this.f6853a.requestFocus();
        if (z10) {
            View view = this.f6853a;
            if ((view instanceof d) && ((d) view).getAttribute() != null) {
                view = ((d) this.f6853a).getAttribute();
            }
            n5.i.c(view);
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public void setThemeClass(p3.j jVar) {
        KeyEvent.Callback callback = this.f6853a;
        if (callback instanceof g1) {
            com.genexus.android.layout.m.b((g1) callback, jVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // com.genexus.android.core.controls.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setVisible(boolean z10) {
        ViewPropertyAnimator duration;
        Animator.AnimatorListener bVar;
        if (getThemeClass() == null || !getThemeClass().t2()) {
            this.f6853a.setAlpha(1.0f);
            this.f6853a.setVisibility(z10 ? 0 : 8);
            return;
        }
        if (z10) {
            this.f6853a.setAlpha(0.0f);
            this.f6853a.setVisibility(0);
            duration = this.f6853a.animate().alpha(1.0f).setDuration(getThemeClass().Q0().intValue());
            bVar = new a();
        } else {
            if (!b().n1()) {
                this.f6853a.setVisibility(8);
                if (b().n1()) {
                    TransitionManager.beginDelayedTransition((ViewGroup) this.f6853a.getRootView(), new AutoTransition().setDuration(getThemeClass().Q0().intValue()));
                    return;
                }
                return;
            }
            duration = this.f6853a.animate().alpha(0.0f).setDuration(getThemeClass().Q0().intValue());
            bVar = new b();
        }
        duration.setListener(bVar);
        if (b().n1()) {
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public Object y(Class cls) {
        KeyEvent.Callback callback = this.f6853a;
        return callback instanceof b1 ? ((b1) callback).y(cls) : n5.d.a(cls, callback);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        KeyEvent.Callback callback = this.f6853a;
        if (callback instanceof d3.d) {
            return ((d3.d) callback).z(str, list);
        }
        return null;
    }
}
