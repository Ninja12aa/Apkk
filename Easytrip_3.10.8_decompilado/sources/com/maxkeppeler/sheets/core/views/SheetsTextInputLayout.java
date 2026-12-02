package com.maxkeppeler.sheets.core.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputLayout;
import com.maxkeppeler.sheets.R;
import com.maxkeppeler.sheets.core.utils.DisplayExtKt;
import com.maxkeppeler.sheets.core.utils.ThemeExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SheetsTextInputLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\n"}, d2 = {"Lcom/maxkeppeler/sheets/core/views/SheetsTextInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "styleAttrs", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class SheetsTextInputLayout extends TextInputLayout {
    private static final float DEFAULT_CORNER_RADIUS = 8.0f;

    public SheetsTextInputLayout(Context context) {
        this(context, null, 0, 6, null);
    }

    public SheetsTextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SheetsTextInputLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? R.attr.textInputStyle : i);
        if ((i2 & 2) != 0) {
            attributeSet = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetsTextInputLayout(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TypedArray obtainStyledAttributes = ctx.obtainStyledAttributes(attributeSet, R.styleable.SheetsTextInputLayout, 0, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "ctx.obtainStyledAttribut…etsTextInputLayout, 0, 0)");
        float dimension = obtainStyledAttributes.getDimension(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutCornerRadius, DisplayExtKt.toDp(8.0f));
        setBoxCornerRadii(obtainStyledAttributes.getDimension(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutTopLeftCornerRadius, dimension), obtainStyledAttributes.getDimension(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutTopRightCornerRadius, dimension), obtainStyledAttributes.getDimension(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutBottomLeftCornerRadius, dimension), obtainStyledAttributes.getDimension(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutBottomRightCornerRadius, dimension));
        int primaryColor = ThemeExtKt.getPrimaryColor(ctx);
        Integer valueOf = Integer.valueOf(obtainStyledAttributes.getColor(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutEndIconColor, 0));
        valueOf = valueOf.intValue() == 0 ? null : valueOf;
        if (valueOf != null) {
            setEndIconTintList(ColorStateList.valueOf(valueOf.intValue()));
        }
        setHelperTextColor(ColorStateList.valueOf(obtainStyledAttributes.getColor(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutHelperTextColor, primaryColor)));
        setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}}, new int[]{obtainStyledAttributes.getColor(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutBoxStrokeColor, primaryColor)}));
        setDefaultHintTextColor(ColorStateList.valueOf(obtainStyledAttributes.getColor(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutHintTextColor, primaryColor)));
        Integer valueOf2 = Integer.valueOf(obtainStyledAttributes.getColor(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutBoxStrokeErrorColor, 0));
        valueOf2 = valueOf2.intValue() == 0 ? null : valueOf2;
        if (valueOf2 != null) {
            setBoxStrokeErrorColor(ColorStateList.valueOf(valueOf2.intValue()));
        }
        Integer valueOf3 = Integer.valueOf(obtainStyledAttributes.getColor(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutErrorTextColor, 0));
        valueOf3 = valueOf3.intValue() == 0 ? null : valueOf3;
        if (valueOf3 != null) {
            setErrorTextColor(ColorStateList.valueOf(valueOf3.intValue()));
        }
        Integer valueOf4 = Integer.valueOf(obtainStyledAttributes.getColor(R.styleable.SheetsTextInputLayout_sheetsTextInputLayoutErrorDrawableColor, 0));
        Integer num = valueOf4.intValue() != 0 ? valueOf4 : null;
        if (num != null) {
            setErrorIconTintList(ColorStateList.valueOf(num.intValue()));
        }
        obtainStyledAttributes.recycle();
    }
}
