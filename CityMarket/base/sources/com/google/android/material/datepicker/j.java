package com.google.android.material.datepicker;

import E0.C0580a;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends C0580a {
    public j(MaterialCalendar materialCalendar) {
    }

    @Override // E0.C0580a
    public final void d(View view, @NonNull F0.h hVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setScrollable(false);
    }
}
