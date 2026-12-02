package com.maxkeppeler.sheets.core.utils;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"clipTopCorners", "", "Landroidx/appcompat/widget/AppCompatImageView;", "cornerFamily", "", "cornerRadius", "", "core"}, k = 2, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class ViewExtKt {
    public static final void clipTopCorners(AppCompatImageView clipTopCorners, int i, float f) {
        Intrinsics.checkNotNullParameter(clipTopCorners, "$this$clipTopCorners");
        ColorDrawable colorDrawable = (ColorDrawable) clipTopCorners.getBackground();
        int color = colorDrawable != null ? colorDrawable.getColor() : 0;
        ShapeAppearanceModel.Builder builder = new ShapeAppearanceModel().toBuilder();
        builder.setTopRightCorner(i, f);
        builder.setTopLeftCorner(i, f);
        ShapeAppearanceModel build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "ShapeAppearanceModel().t…rnerRadius)\n    }.build()");
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(build);
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(color));
        clipTopCorners.setBackground(materialShapeDrawable);
        clipTopCorners.setClipToOutline(true);
    }
}
