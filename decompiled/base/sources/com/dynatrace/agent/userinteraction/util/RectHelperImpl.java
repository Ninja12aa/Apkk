package com.dynatrace.agent.userinteraction.util;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RectHelper.kt */
/* loaded from: classes.dex */
public final class RectHelperImpl implements RectHelper {
    @Override // com.dynatrace.agent.userinteraction.util.RectHelper
    public boolean contains(Rect rect, Number x, Number y) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(x, "x");
        Intrinsics.checkNotNullParameter(y, "y");
        return rect.contains(x.intValue(), y.intValue());
    }

    @Override // com.dynatrace.agent.userinteraction.util.RectHelper
    public int area(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return (rect.right - rect.left) * (rect.bottom - rect.top);
    }
}
