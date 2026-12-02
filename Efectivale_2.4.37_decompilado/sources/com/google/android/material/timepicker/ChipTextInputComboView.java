package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.l;
import com.google.android.material.textfield.TextInputLayout;
import t2.f;
import t2.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: b, reason: collision with root package name */
    private final Chip f10170b;

    /* renamed from: e, reason: collision with root package name */
    private final TextInputLayout f10171e;

    /* renamed from: f, reason: collision with root package name */
    private final EditText f10172f;

    /* renamed from: g, reason: collision with root package name */
    private TextWatcher f10173g;

    /* renamed from: h, reason: collision with root package name */
    private TextView f10174h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class b extends l {
        private b() {
        }

        @Override // com.google.android.material.internal.l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(editable)) {
                String c7 = ChipTextInputComboView.this.c(editable);
                Chip chip = ChipTextInputComboView.this.f10170b;
                if (TextUtils.isEmpty(c7)) {
                    c7 = ChipTextInputComboView.this.c("00");
                }
                chip.setText(c7);
                return;
            }
            ChipTextInputComboView.this.f10170b.setText(ChipTextInputComboView.this.c("00"));
        }
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return TimeModel.a(getResources(), charSequence);
    }

    private void d() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f10172f.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f10170b.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z6) {
        int i6;
        this.f10170b.setChecked(z6);
        EditText editText = this.f10172f;
        int i7 = 0;
        if (z6) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        editText.setVisibility(i6);
        Chip chip = this.f10170b;
        if (z6) {
            i7 = 8;
        }
        chip.setVisibility(i7);
        if (isChecked()) {
            ViewUtils.k(this.f10172f);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f10170b.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i6, Object obj) {
        this.f10170b.setTag(i6, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f10170b.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(h.f14821l, (ViewGroup) this, false);
        this.f10170b = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(h.f14822m, (ViewGroup) this, false);
        this.f10171e = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f10172f = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f10173g = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f10174h = (TextView) findViewById(f.f14795o);
        editText.setId(ViewCompat.k());
        ViewCompat.B0(this.f10174h, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
