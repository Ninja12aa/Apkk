package com.google.android.material.theme;

import D2.e;
import O3.a;
import W3.c;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import c4.AbstractC0530k;
import com.google.android.material.button.MaterialButton;
import com.linn.datcel.R;
import e4.C0681a;
import k.C0883C;
import l4.u;
import m4.C0991a;
import n4.AbstractC1008a;
import q.C1095B;
import q.C1130p;
import q.C1132q;
import q.Z;
import q.r;

/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends C0883C {
    @Override // k.C0883C
    public final C1130p a(Context context, AttributeSet attributeSet) {
        return new u(context, attributeSet);
    }

    @Override // k.C0883C
    public final C1132q b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // k.C0883C
    public final r c(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // k.C0883C
    public final C1095B d(Context context, AttributeSet attributeSet) {
        C0681a c0681a = new C0681a(AbstractC1008a.a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = c0681a.getContext();
        TypedArray f9 = AbstractC0530k.f(context2, attributeSet, a.f4999o, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (f9.hasValue(0)) {
            c0681a.setButtonTintList(D3.c.E(context2, f9, 0));
        }
        c0681a.f11574f = f9.getBoolean(1, false);
        f9.recycle();
        return c0681a;
    }

    @Override // k.C0883C
    public final Z e(Context context, AttributeSet attributeSet) {
        C0991a c0991a = new C0991a(AbstractC1008a.a(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = c0991a.getContext();
        if (e.y(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = a.f5002r;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int h9 = C0991a.h(context2, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (h9 == -1) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, a.f5001q);
                    int h10 = C0991a.h(c0991a.getContext(), obtainStyledAttributes3, 1, 2);
                    obtainStyledAttributes3.recycle();
                    if (h10 >= 0) {
                        c0991a.setLineHeight(h10);
                    }
                }
            }
        }
        return c0991a;
    }
}
