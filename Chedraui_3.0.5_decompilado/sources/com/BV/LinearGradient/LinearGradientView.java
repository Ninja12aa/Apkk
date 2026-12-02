package com.BV.LinearGradient;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.PixelUtil;

/* loaded from: classes.dex */
public class LinearGradientView extends View {
    private float mAngle;
    private float[] mAngleCenter;
    private float[] mBorderRadii;
    private int[] mColors;
    private float[] mEndPos;
    private float[] mLocations;
    private final Paint mPaint;
    private Path mPathForBorderRadius;
    private LinearGradient mShader;
    private int[] mSize;
    private float[] mStartPos;
    private RectF mTempRectForBorderRadius;
    private boolean mUseAngle;

    public LinearGradientView(Context context) {
        super(context);
        this.mPaint = new Paint(1);
        this.mStartPos = new float[]{0.0f, 0.0f};
        this.mEndPos = new float[]{0.0f, 1.0f};
        this.mUseAngle = false;
        this.mAngleCenter = new float[]{0.5f, 0.5f};
        this.mAngle = 45.0f;
        this.mSize = new int[]{0, 0};
        this.mBorderRadii = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    private static float[] getStartCornerToIntersect(float angle, int[] size) {
        float f = size[0] / 2.0f;
        float f2 = size[1] / 2.0f;
        return angle < 90.0f ? new float[]{-f, -f2} : angle < 180.0f ? new float[]{f, -f2} : angle < 270.0f ? new float[]{f, f2} : new float[]{-f, f2};
    }

    private static float[] getHorizontalOrVerticalStartPoint(float angle, int[] size) {
        float f = size[0] / 2.0f;
        float f2 = size[1] / 2.0f;
        return angle == 0.0f ? new float[]{-f, 0.0f} : angle == 90.0f ? new float[]{0.0f, -f2} : angle == 180.0f ? new float[]{f, 0.0f} : new float[]{0.0f, f2};
    }

    private static float[] getGradientStartPoint(float angle, int[] size) {
        float f = angle % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        if (f % 90.0f == 0.0f) {
            return getHorizontalOrVerticalStartPoint(f, size);
        }
        float tan = (float) Math.tan((f * 3.141592653589793d) / 180.0d);
        float f2 = (-1.0f) / tan;
        float[] startCornerToIntersect = getStartCornerToIntersect(f, size);
        float f3 = (startCornerToIntersect[1] - (startCornerToIntersect[0] * f2)) / (tan - f2);
        return new float[]{f3, tan * f3};
    }

    public void setStartPosition(ReadableArray startPos) {
        this.mStartPos = new float[]{(float) startPos.getDouble(0), (float) startPos.getDouble(1)};
        drawGradient();
    }

    public void setEndPosition(ReadableArray endPos) {
        this.mEndPos = new float[]{(float) endPos.getDouble(0), (float) endPos.getDouble(1)};
        drawGradient();
    }

    public void setColors(ReadableArray colors) {
        int size = colors.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = colors.getInt(i);
        }
        this.mColors = iArr;
        drawGradient();
    }

    public void setLocations(ReadableArray locations) {
        int size = locations.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = (float) locations.getDouble(i);
        }
        this.mLocations = fArr;
        drawGradient();
    }

    public void setUseAngle(boolean useAngle) {
        this.mUseAngle = useAngle;
        drawGradient();
    }

    public void setAngleCenter(ReadableArray in) {
        this.mAngleCenter = new float[]{(float) in.getDouble(0), (float) in.getDouble(1)};
        drawGradient();
    }

    public void setAngle(float angle) {
        this.mAngle = angle;
        drawGradient();
    }

    public void setBorderRadii(ReadableArray borderRadii) {
        int size = borderRadii.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            fArr[i] = PixelUtil.toPixelFromDIP((float) borderRadii.getDouble(i));
        }
        this.mBorderRadii = fArr;
        updatePath();
        drawGradient();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        this.mSize = new int[]{w, h};
        updatePath();
        drawGradient();
    }

    private void drawGradient() {
        float[] fArr;
        float[] fArr2;
        int[] iArr = this.mColors;
        if (iArr != null) {
            float[] fArr3 = this.mLocations;
            if (fArr3 == null || iArr.length == fArr3.length) {
                if (this.mUseAngle && this.mAngleCenter != null) {
                    float[] gradientStartPoint = getGradientStartPoint(90.0f - this.mAngle, this.mSize);
                    float[] fArr4 = this.mAngleCenter;
                    float f = fArr4[0];
                    int[] iArr2 = this.mSize;
                    float[] fArr5 = {f * iArr2[0], fArr4[1] * iArr2[1]};
                    fArr = new float[]{fArr5[0] + gradientStartPoint[0], fArr5[1] - gradientStartPoint[1]};
                    fArr2 = new float[]{fArr5[0] - gradientStartPoint[0], fArr5[1] + gradientStartPoint[1]};
                } else {
                    float[] fArr6 = this.mStartPos;
                    float f2 = fArr6[0];
                    int[] iArr3 = this.mSize;
                    fArr = new float[]{f2 * iArr3[0], fArr6[1] * iArr3[1]};
                    float[] fArr7 = this.mEndPos;
                    fArr2 = new float[]{fArr7[0] * iArr3[0], fArr7[1] * iArr3[1]};
                }
                LinearGradient linearGradient = new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], this.mColors, this.mLocations, Shader.TileMode.CLAMP);
                this.mShader = linearGradient;
                this.mPaint.setShader(linearGradient);
                invalidate();
            }
        }
    }

    private void updatePath() {
        if (this.mPathForBorderRadius == null) {
            this.mPathForBorderRadius = new Path();
            this.mTempRectForBorderRadius = new RectF();
        }
        this.mPathForBorderRadius.reset();
        RectF rectF = this.mTempRectForBorderRadius;
        int[] iArr = this.mSize;
        rectF.set(0.0f, 0.0f, iArr[0], iArr[1]);
        this.mPathForBorderRadius.addRoundRect(this.mTempRectForBorderRadius, this.mBorderRadii, Path.Direction.CW);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.mPathForBorderRadius;
        if (path == null) {
            canvas.drawPaint(this.mPaint);
        } else {
            canvas.drawPath(path, this.mPaint);
        }
    }
}
