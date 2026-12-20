package com.google.android.material.datepicker;

import E0.C0580a;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends C0580a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f19934d;

    public l(MaterialCalendar materialCalendar) {
        this.f19934d = materialCalendar;
    }

    @Override // E0.C0580a
    public final void d(View view, @NonNull F0.h hVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        MaterialCalendar materialCalendar = this.f19934d;
        accessibilityNodeInfo.setHintText(materialCalendar.f19889n.getVisibility() == 0 ? materialCalendar.getString(R.string.mtrl_picker_toggle_to_year_selection) : materialCalendar.getString(R.string.mtrl_picker_toggle_to_day_selection));
    }
}
