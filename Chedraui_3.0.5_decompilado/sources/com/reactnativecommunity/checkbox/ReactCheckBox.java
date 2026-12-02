package com.reactnativecommunity.checkbox;

import android.content.Context;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;

/* loaded from: classes2.dex */
class ReactCheckBox extends AppCompatCheckBox {
    private CompoundButton.OnCheckedChangeListener mOnCheckedChangeListener;

    public ReactCheckBox(Context context) {
        super(context);
        this.mOnCheckedChangeListener = null;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.mOnCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this, checked);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        super.setOnCheckedChangeListener(listener);
        this.mOnCheckedChangeListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOn(boolean on) {
        if (isChecked() == on) {
            return;
        }
        super.setChecked(on);
    }
}
