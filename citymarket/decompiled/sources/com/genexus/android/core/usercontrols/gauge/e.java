package com.genexus.android.core.usercontrols.gauge;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import com.genexus.android.core.controls.c1;
import d3.g;
import k3.w;
import p3.j;

/* loaded from: classes.dex */
public class e extends a implements c1, g {

    /* renamed from: h, reason: collision with root package name */
    private String f7399h;

    public e(Context context, w wVar) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(ValueAnimator valueAnimator) {
        invalidate();
    }

    @Override // d3.g
    public void C(j jVar) {
        this.f7377f = jVar;
        if (jVar.t2()) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "percentage", 0.0f, 1.0f);
            ofFloat.setDuration(this.f7377f.Q0().intValue());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.genexus.android.core.usercontrols.gauge.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    e.this.r(valueAnimator);
                }
            });
            ofFloat.start();
        }
        postInvalidate();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return this.f7399h;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return null;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        setEnabled(false);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return false;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        this.f7399h = str;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        c cVar = new c();
        cVar.a(str);
        setSpec(cVar);
        postInvalidate();
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
