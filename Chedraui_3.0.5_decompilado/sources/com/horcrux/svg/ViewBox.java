package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.facebook.react.uimanager.ViewProps;

/* loaded from: classes2.dex */
class ViewBox {
    private static final int MOS_MEET = 0;
    private static final int MOS_NONE = 2;
    private static final int MOS_SLICE = 1;

    ViewBox() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Matrix getTransform(RectF vbRect, RectF eRect, String align, int meetOrSlice) {
        double d;
        double d2;
        double d3;
        double d4 = vbRect.left;
        double d5 = vbRect.top;
        double width = vbRect.width();
        double height = vbRect.height();
        double d6 = eRect.left;
        double d7 = eRect.top;
        double width2 = eRect.width();
        double height2 = eRect.height();
        double d8 = width2 / width;
        double d9 = height2 / height;
        double d10 = d6 - (d4 * d8);
        double d11 = d7 - (d5 * d9);
        if (meetOrSlice == 2) {
            d = Math.min(d8, d9);
            if (d > 1.0d) {
                d2 = 2.0d;
                d10 -= ((width2 / d) - width) / 2.0d;
                d3 = (height2 / d) - height;
            } else {
                d2 = 2.0d;
                d10 -= (width2 - (width * d)) / 2.0d;
                d3 = height2 - (height * d);
            }
            d11 -= d3 / d2;
            d9 = d;
        } else {
            if (!align.equals(ViewProps.NONE) && meetOrSlice == 0) {
                d8 = Math.min(d8, d9);
            } else {
                if (!align.equals(ViewProps.NONE) && meetOrSlice == 1) {
                    d8 = Math.max(d8, d9);
                }
                if (align.contains("xMid")) {
                    d10 += (width2 - (width * d8)) / 2.0d;
                }
                if (align.contains("xMax")) {
                    d10 += width2 - (width * d8);
                }
                if (align.contains("YMid")) {
                    d11 += (height2 - (height * d9)) / 2.0d;
                }
                if (align.contains("YMax")) {
                    d11 += height2 - (height * d9);
                }
                d = d8;
            }
            d9 = d8;
            if (align.contains("xMid")) {
            }
            if (align.contains("xMax")) {
            }
            if (align.contains("YMid")) {
            }
            if (align.contains("YMax")) {
            }
            d = d8;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d10, (float) d11);
        matrix.preScale((float) d, (float) d9);
        return matrix;
    }
}
