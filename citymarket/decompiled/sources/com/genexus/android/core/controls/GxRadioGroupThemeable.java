package com.genexus.android.core.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

/* loaded from: classes.dex */
public class GxRadioGroupThemeable extends RadioGroup implements g1 {

    /* renamed from: a, reason: collision with root package name */
    private p3.j f6680a;

    public GxRadioGroupThemeable(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RadioButton radioButton = (RadioButton) getChildAt(i10);
            if (radioButton != null) {
                radioButton.setTextColor(new TextView(getContext()).getTextColors());
                n5.t.N(radioButton, jVar);
            }
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6680a;
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6680a = jVar;
        A(jVar);
    }
}
