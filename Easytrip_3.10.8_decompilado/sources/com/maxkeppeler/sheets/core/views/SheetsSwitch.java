package com.maxkeppeler.sheets.core.views;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.huawei.hms.framework.common.EmuiUtil;
import com.maxkeppeler.sheets.core.utils.ThemeExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SheetsSwitch.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/maxkeppeler/sheets/core/views/SheetsSwitch;", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "styleAttrs", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "primaryColor", EmuiUtil.GET_PRIMARY_COLOR, "()I", "getCustomColorsThumbTintList", "Landroid/content/res/ColorStateList;", "getCustomColorsTrackTintList", "getParentAbsoluteElevation", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "Companion", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class SheetsSwitch extends SwitchMaterial {
    private static final int[][] ENABLED_CHECKED_STATES = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private final int primaryColor;

    public SheetsSwitch(Context context) {
        this(context, null, 0, 6, null);
    }

    public SheetsSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SheetsSwitch(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? com.maxkeppeler.sheets.R.attr.switchStyle : i);
        if ((i2 & 2) != 0) {
            attributeSet = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetsSwitch(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.primaryColor = ThemeExtKt.getPrimaryColor(ctx);
        setThumbTintList(getCustomColorsThumbTintList());
        setTrackTintList(getCustomColorsTrackTintList());
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    private final ColorStateList getCustomColorsThumbTintList() {
        ElevationOverlayProvider elevationOverlayProvider = new ElevationOverlayProvider(getContext());
        SheetsSwitch sheetsSwitch = this;
        int color = MaterialColors.getColor(sheetsSwitch, com.maxkeppeler.sheets.R.attr.colorSurface);
        float dimension = getResources().getDimension(com.maxkeppeler.sheets.R.dimen.mtrl_switch_thumb_elevation);
        if (elevationOverlayProvider.isThemeElevationOverlayEnabled()) {
            dimension += getParentAbsoluteElevation(sheetsSwitch);
        }
        int compositeOverlayIfNeeded = elevationOverlayProvider.compositeOverlayIfNeeded(color, dimension);
        int[][] iArr = ENABLED_CHECKED_STATES;
        int[] iArr2 = new int[iArr.length];
        iArr2[0] = MaterialColors.layer(color, this.primaryColor, 1.0f);
        iArr2[1] = compositeOverlayIfNeeded;
        iArr2[2] = MaterialColors.layer(color, this.primaryColor, 0.38f);
        iArr2[3] = compositeOverlayIfNeeded;
        return new ColorStateList(iArr, iArr2);
    }

    private final ColorStateList getCustomColorsTrackTintList() {
        int[][] iArr = ENABLED_CHECKED_STATES;
        int[] iArr2 = new int[iArr.length];
        SheetsSwitch sheetsSwitch = this;
        int color = MaterialColors.getColor(sheetsSwitch, com.maxkeppeler.sheets.R.attr.colorSurface);
        int color2 = MaterialColors.getColor(sheetsSwitch, com.maxkeppeler.sheets.R.attr.colorOnSurface);
        iArr2[0] = MaterialColors.layer(color, this.primaryColor, 0.54f);
        iArr2[1] = MaterialColors.layer(color, color2, 0.32f);
        iArr2[2] = MaterialColors.layer(color, this.primaryColor, 0.12f);
        iArr2[3] = MaterialColors.layer(color, color2, 0.12f);
        return new ColorStateList(iArr, iArr2);
    }

    private final float getParentAbsoluteElevation(View view) {
        float f = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f += ViewCompat.getElevation((View) parent);
        }
        return f;
    }
}
