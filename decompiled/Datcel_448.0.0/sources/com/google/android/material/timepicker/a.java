package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import c4.AbstractC0529j;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class a extends AbstractC0529j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChipTextInputComboView f10599a;

    public a(ChipTextInputComboView chipTextInputComboView) {
        this.f10599a = chipTextInputComboView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean isEmpty = TextUtils.isEmpty(editable);
        ChipTextInputComboView chipTextInputComboView = this.f10599a;
        if (isEmpty) {
            chipTextInputComboView.f10568a.setText(ChipTextInputComboView.a(chipTextInputComboView, "00"));
            return;
        }
        String a2 = ChipTextInputComboView.a(chipTextInputComboView, editable);
        Chip chip = chipTextInputComboView.f10568a;
        if (TextUtils.isEmpty(a2)) {
            a2 = ChipTextInputComboView.a(chipTextInputComboView, "00");
        }
        chip.setText(a2);
    }
}
