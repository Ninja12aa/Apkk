package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AnimatorSet f20477b;

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public void w(View view, View view2, boolean z10, boolean z11) {
        AnimatorSet animatorSet = this.f20477b;
        boolean z12 = animatorSet != null;
        if (z12) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetX = x(view, view2, z10, z12);
        this.f20477b = animatorSetX;
        animatorSetX.addListener(new I6.a(this));
        this.f20477b.start();
        if (z11) {
            return;
        }
        this.f20477b.end();
    }

    @NonNull
    public abstract AnimatorSet x(View view, View view2, boolean z10, boolean z11);
}
