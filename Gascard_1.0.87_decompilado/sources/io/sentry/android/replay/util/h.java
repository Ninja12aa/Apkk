package io.sentry.android.replay.util;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.node.LayoutNode;
import java.lang.reflect.Field;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h {
    public static final Rect a(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        LayoutCoordinates layoutCoordinates3;
        G5.i.f("<this>", layoutCoordinates);
        if (layoutCoordinates2 == null) {
            layoutCoordinates3 = LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates);
        } else {
            layoutCoordinates3 = layoutCoordinates2;
        }
        float f2 = (int) (layoutCoordinates3.getSize-YbymL2g() >> 32);
        float f6 = (int) (layoutCoordinates3.getSize-YbymL2g() & 4294967295L);
        Rect localBoundingBoxOf = layoutCoordinates3.localBoundingBoxOf(layoutCoordinates, true);
        float left = localBoundingBoxOf.getLeft();
        if (left < 0.0f) {
            left = 0.0f;
        }
        if (left > f2) {
            left = f2;
        }
        float top = localBoundingBoxOf.getTop();
        if (top < 0.0f) {
            top = 0.0f;
        }
        if (top > f6) {
            top = f6;
        }
        float right = localBoundingBoxOf.getRight();
        if (right < 0.0f) {
            right = 0.0f;
        }
        if (right <= f2) {
            f2 = right;
        }
        float bottom = localBoundingBoxOf.getBottom();
        if (bottom < 0.0f) {
            bottom = 0.0f;
        }
        if (bottom <= f6) {
            f6 = bottom;
        }
        if (left == f2 || top == f6) {
            return new Rect(0.0f, 0.0f, 0.0f, 0.0f);
        }
        long j = layoutCoordinates3.localToWindow-MK-Hz9U(Offset.constructor-impl((Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & 4294967295L)));
        long j6 = layoutCoordinates3.localToWindow-MK-Hz9U(Offset.constructor-impl((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(top) & 4294967295L)));
        long j7 = layoutCoordinates3.localToWindow-MK-Hz9U(Offset.constructor-impl((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32)));
        long j8 = layoutCoordinates3.localToWindow-MK-Hz9U(Offset.constructor-impl((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(left) << 32)));
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j6 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j8 >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j7 >> 32));
        float min = Math.min(intBitsToFloat, Math.min(intBitsToFloat2, Math.min(intBitsToFloat3, intBitsToFloat4)));
        float max = Math.max(intBitsToFloat, Math.max(intBitsToFloat2, Math.max(intBitsToFloat3, intBitsToFloat4)));
        float intBitsToFloat5 = Float.intBitsToFloat((int) (j & 4294967295L));
        float intBitsToFloat6 = Float.intBitsToFloat((int) (j6 & 4294967295L));
        float intBitsToFloat7 = Float.intBitsToFloat((int) (j8 & 4294967295L));
        float intBitsToFloat8 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        return new Rect(min, Math.min(intBitsToFloat5, Math.min(intBitsToFloat6, Math.min(intBitsToFloat7, intBitsToFloat8))), max, Math.max(intBitsToFloat5, Math.max(intBitsToFloat6, Math.max(intBitsToFloat7, intBitsToFloat8))));
    }

    public static final Painter b(LayoutNode layoutNode) {
        G5.i.f("<this>", layoutNode);
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        for (int i6 = 0; i6 < size; i6++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i6)).getModifier();
            if (O5.h.h(modifier.getClass().getName(), "Painter", false)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField("painter");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof Painter) {
                        return (Painter) obj;
                    }
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }
        return null;
    }

    public static final Color c(LayoutNode layoutNode) {
        ColorProducer colorProducer;
        G5.i.f("<this>", layoutNode);
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                break;
            }
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i6)).getModifier();
            if (O5.h.h(modifier.getClass().getName(), "Text", false)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField("color");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof ColorProducer) {
                        colorProducer = (ColorProducer) obj;
                    } else {
                        colorProducer = null;
                    }
                    if (colorProducer != null) {
                        return Color.box-impl(colorProducer.invoke-0d7_KjU());
                    }
                } catch (Throwable unused) {
                }
            } else {
                i6++;
            }
        }
        return null;
    }

    public static final android.graphics.Rect d(Rect rect) {
        return new android.graphics.Rect((int) Math.floor(rect.getLeft()), (int) Math.floor(rect.getTop()), (int) Math.ceil(rect.getRight()), (int) Math.ceil(rect.getBottom()));
    }
}
