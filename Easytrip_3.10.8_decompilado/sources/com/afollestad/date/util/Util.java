package com.afollestad.date.util;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Util.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0002J$\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u0006H\u0007J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¨\u0006\u0011"}, d2 = {"Lcom/afollestad/date/util/Util;", "", "()V", "circleShape", "Landroid/graphics/drawable/Drawable;", "color", "", "coloredDrawable", "context", "Landroid/content/Context;", "shapeRes", "createCircularSelector", "selectedColor", "createTextSelector", "Landroid/content/res/ColorStateList;", "overColoredBackground", "", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes3.dex */
public final class Util {
    public static final Util INSTANCE = new Util();

    private Util() {
    }

    public static /* synthetic */ ColorStateList createTextSelector$default(Util util, Context context, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return util.createTextSelector(context, i, z);
    }

    public final ColorStateList createTextSelector(Context context, int selectedColor, boolean overColoredBackground) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_enabled, -16842913}, new int[]{R.attr.state_enabled, R.attr.state_selected}};
        int resolveColor$default = ContextsKt.resolveColor$default(context, R.attr.textColorPrimaryDisableOnly, null, 2, null);
        int resolveColor$default2 = ContextsKt.resolveColor$default(context, R.attr.textColorPrimary, null, 2, null);
        if (overColoredBackground) {
            selectedColor = ColorsKt.isColorDark$default(selectedColor, 0.0d, 1, null) ? -1 : ViewCompat.MEASURED_STATE_MASK;
        }
        return new ColorStateList(iArr, new int[]{resolveColor$default, resolveColor$default2, selectedColor});
    }

    public final Drawable createCircularSelector(int selectedColor) {
        Drawable circleShape = circleShape(selectedColor);
        ColorStateList valueOf = ColorStateList.valueOf(selectedColor);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, circleShape);
        return new RippleDrawable(valueOf, stateListDrawable, circleShape);
    }

    public final Drawable coloredDrawable(Context context, int shapeRes, int color) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, shapeRes);
        if (drawable == null) {
            Intrinsics.throwNpe();
        }
        drawable.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        drawable.setAlpha(Color.alpha(color));
        Intrinsics.checkExpressionValueIsNotNull(drawable, "ContextCompat.getDrawabl… Color.alpha(color)\n    }");
        return drawable;
    }

    private final Drawable circleShape(int color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColors(new int[]{color, color});
        return gradientDrawable;
    }
}
