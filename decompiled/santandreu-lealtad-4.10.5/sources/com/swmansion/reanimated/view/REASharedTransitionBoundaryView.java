package com.swmansion.reanimated.view;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public class REASharedTransitionBoundaryView extends ViewGroup {
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public REASharedTransitionBoundaryView(Context context) {
        super(context);
        setClipChildren(false);
    }
}
