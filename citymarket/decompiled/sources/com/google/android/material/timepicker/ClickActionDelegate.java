package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.g0;

/* loaded from: classes2.dex */
class ClickActionDelegate extends androidx.core.view.a {
    private final g0.a clickAction;

    public ClickActionDelegate(Context context, int i10) {
        this.clickAction = new g0.a(16, context.getString(i10));
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, g0 g0Var) {
        super.onInitializeAccessibilityNodeInfo(view, g0Var);
        g0Var.b(this.clickAction);
    }
}
