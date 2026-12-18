package com.dynatrace.agent.userinteraction.util;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserInteractionMaskingValidator.kt */
/* loaded from: classes.dex */
public final class UserInteractionMaskingValidator {
    private static final Companion Companion = new Companion(null);

    public final boolean isViewMasked(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return isMaskedByTag(view) || isSecuredTextView(view) || isSecuredTextInputLayout(view);
    }

    public final boolean isMaskedByTag(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Intrinsics.areEqual(view.getTag(), "data-dt-mask") || Intrinsics.areEqual(view.getTag(), "data-dtrum-mask");
    }

    private final boolean isSecuredTextInputLayout(View view) {
        if (!isTextInputLayout(view)) {
            return false;
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        KeyEvent.Callback childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
        FrameLayout frameLayout = childAt instanceof FrameLayout ? (FrameLayout) childAt : null;
        if (frameLayout == null) {
            return false;
        }
        int childCount = frameLayout.getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt2 = frameLayout.getChildAt(i);
            Intrinsics.checkNotNull(childAt2);
            z = isSecuredTextView(childAt2) || z;
        }
        return z;
    }

    private final boolean isTextInputLayout(View view) {
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        return Intrinsics.areEqual(view.getClass().getName(), "com.google.android.material.textfield.TextInputLayout") && !(viewGroup != null && viewGroup.getChildCount() == 0);
    }

    private final boolean isSecuredTextView(View view) {
        if (!(view instanceof TextView)) {
            return false;
        }
        int inputType = ((TextView) view).getInputType() & 4080;
        return (inputType == 128 || inputType == 144) || (inputType == 16) || (inputType == 224);
    }

    /* compiled from: UserInteractionMaskingValidator.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
