package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.ReactConstants;
import com.horcrux.svg.SVGLength;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class Brush {
    private ReadableArray mColors;
    private Matrix mMatrix;
    private PatternView mPattern;
    private final SVGLength[] mPoints;
    private final BrushType mType;
    private boolean mUseContentObjectBoundingBoxUnits;
    private final boolean mUseObjectBoundingBox;
    private Rect mUserSpaceBoundingBox;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum BrushType {
        LINEAR_GRADIENT,
        RADIAL_GRADIENT,
        PATTERN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum BrushUnits {
        OBJECT_BOUNDING_BOX,
        USER_SPACE_ON_USE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Brush(BrushType type, SVGLength[] points, BrushUnits units) {
        this.mType = type;
        this.mPoints = points;
        this.mUseObjectBoundingBox = units == BrushUnits.OBJECT_BOUNDING_BOX;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setContentUnits(BrushUnits units) {
        this.mUseContentObjectBoundingBoxUnits = units == BrushUnits.OBJECT_BOUNDING_BOX;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPattern(PatternView pattern) {
        this.mPattern = pattern;
    }

    private static void parseGradientStops(ReadableArray value, int stopsCount, float[] stops, int[] stopsColors, float opacity) {
        for (int i = 0; i < stopsCount; i++) {
            int i2 = i * 2;
            stops[i] = (float) value.getDouble(i2);
            stopsColors[i] = (value.getInt(i2 + 1) & 16777215) | (Math.round((r1 >>> 24) * opacity) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setUserSpaceBoundingBox(Rect userSpaceBoundingBox) {
        this.mUserSpaceBoundingBox = userSpaceBoundingBox;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setGradientColors(ReadableArray colors) {
        this.mColors = colors;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setGradientTransform(Matrix matrix) {
        this.mMatrix = matrix;
    }

    private RectF getPaintRect(RectF pathBoundingBox) {
        float f;
        if (!this.mUseObjectBoundingBox) {
            pathBoundingBox = new RectF(this.mUserSpaceBoundingBox);
        }
        float width = pathBoundingBox.width();
        float height = pathBoundingBox.height();
        float f2 = 0.0f;
        if (this.mUseObjectBoundingBox) {
            f2 = pathBoundingBox.left;
            f = pathBoundingBox.top;
        } else {
            f = 0.0f;
        }
        return new RectF(f2, f, width + f2, height + f);
    }

    private double getVal(SVGLength length, double relative, float scale, float textSize) {
        double d;
        if (this.mUseObjectBoundingBox && length.unit == SVGLength.UnitType.NUMBER) {
            d = relative;
            return PropHelper.fromRelative(length, relative, 0.0d, d, textSize);
        }
        d = scale;
        return PropHelper.fromRelative(length, relative, 0.0d, d, textSize);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setupPaint(Paint paint, RectF pathBoundingBox, float scale, float opacity) {
        int[] iArr;
        float[] fArr;
        RectF paintRect = getPaintRect(pathBoundingBox);
        float width = paintRect.width();
        float height = paintRect.height();
        float f = paintRect.left;
        float f2 = paintRect.top;
        float textSize = paint.getTextSize();
        if (this.mType == BrushType.PATTERN) {
            double d = width;
            double val = getVal(this.mPoints[0], d, scale, textSize);
            double d2 = height;
            double val2 = getVal(this.mPoints[1], d2, scale, textSize);
            double val3 = getVal(this.mPoints[2], d, scale, textSize);
            double val4 = getVal(this.mPoints[3], d2, scale, textSize);
            if (val3 <= 1.0d || val4 <= 1.0d) {
                return;
            }
            Bitmap createBitmap = Bitmap.createBitmap((int) val3, (int) val4, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            RectF viewBox = this.mPattern.getViewBox();
            if (viewBox != null && viewBox.width() > 0.0f && viewBox.height() > 0.0f) {
                canvas.concat(ViewBox.getTransform(viewBox, new RectF((float) val, (float) val2, (float) val3, (float) val4), this.mPattern.mAlign, this.mPattern.mMeetOrSlice));
            }
            if (this.mUseContentObjectBoundingBoxUnits) {
                canvas.scale(width / scale, height / scale);
            }
            this.mPattern.draw(canvas, new Paint(), opacity);
            Matrix matrix = new Matrix();
            Matrix matrix2 = this.mMatrix;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            BitmapShader bitmapShader = new BitmapShader(createBitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
            return;
        }
        int size = this.mColors.size();
        if (size == 0) {
            FLog.w(ReactConstants.TAG, "Gradient contains no stops");
            return;
        }
        int i = size / 2;
        int[] iArr2 = new int[i];
        float[] fArr2 = new float[i];
        parseGradientStops(this.mColors, i, fArr2, iArr2, opacity);
        if (i == 1) {
            int[] iArr3 = {iArr2[0], iArr2[0]};
            float[] fArr3 = {fArr2[0], fArr2[0]};
            FLog.w(ReactConstants.TAG, "Gradient contains only one stop");
            iArr = iArr3;
            fArr = fArr3;
        } else {
            iArr = iArr2;
            fArr = fArr2;
        }
        if (this.mType == BrushType.LINEAR_GRADIENT) {
            double d3 = width;
            double val5 = getVal(this.mPoints[0], d3, scale, textSize);
            double d4 = f;
            double d5 = height;
            double d6 = f2;
            Shader linearGradient = new LinearGradient((float) (val5 + d4), (float) (getVal(this.mPoints[1], d5, scale, textSize) + d6), (float) (getVal(this.mPoints[2], d3, scale, textSize) + d4), (float) (getVal(this.mPoints[3], d5, scale, textSize) + d6), iArr, fArr, Shader.TileMode.CLAMP);
            if (this.mMatrix != null) {
                Matrix matrix3 = new Matrix();
                matrix3.preConcat(this.mMatrix);
                linearGradient.setLocalMatrix(matrix3);
            }
            paint.setShader(linearGradient);
            return;
        }
        if (this.mType == BrushType.RADIAL_GRADIENT) {
            double d7 = width;
            double val6 = getVal(this.mPoints[2], d7, scale, textSize);
            double d8 = height;
            double val7 = getVal(this.mPoints[3], d8, scale, textSize) / val6;
            Shader radialGradient = new RadialGradient((float) (getVal(this.mPoints[4], d7, scale, textSize) + f), (float) (getVal(this.mPoints[5], d8 / val7, scale, textSize) + (f2 / val7)), (float) val6, iArr, fArr, Shader.TileMode.CLAMP);
            Matrix matrix4 = new Matrix();
            matrix4.preScale(1.0f, (float) val7);
            Matrix matrix5 = this.mMatrix;
            if (matrix5 != null) {
                matrix4.preConcat(matrix5);
            }
            radialGradient.setLocalMatrix(matrix4);
            paint.setShader(radialGradient);
        }
    }
}
