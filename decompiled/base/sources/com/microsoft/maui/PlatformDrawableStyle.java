package com.microsoft.maui;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* loaded from: classes2.dex */
public class PlatformDrawableStyle {
    private float[] gradientBounds;
    private int[] gradientColors;
    private float[] gradientPositions;
    private boolean isSolid;
    private boolean isSolidInvalidated = true;
    private int paintType = 0;
    private Shader shader;
    private int shaderHeight;
    private int shaderWidth;
    private int solidColor;

    public boolean getIsSolid() {
        if (this.isSolidInvalidated) {
            this.isSolid = computeIsSolid();
            this.isSolidInvalidated = false;
        }
        return this.isSolid;
    }

    private boolean computeIsSolid() {
        if (this.gradientColors == null) {
            return this.paintType != 0 && Color.alpha(this.solidColor) == 255;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.gradientColors;
            if (i >= iArr.length) {
                return true;
            }
            if (Color.alpha(iArr[i]) != 255) {
                return false;
            }
            i++;
        }
    }

    public boolean getIsFullyTransparent() {
        if (this.paintType == 0) {
            return true;
        }
        if (this.gradientColors == null) {
            return Color.alpha(this.solidColor) == 0;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.gradientColors;
            if (i >= iArr.length) {
                return true;
            }
            if (Color.alpha(iArr[i]) != 0) {
                return false;
            }
            i++;
        }
    }

    public int getPaintType() {
        return this.paintType;
    }

    private Shader getShader(int i, int i2) {
        int i3 = this.paintType;
        if (i3 == 0 || i3 == 1) {
            return null;
        }
        if (i == 0 && i2 == 0) {
            return null;
        }
        if (i != this.shaderWidth || i2 != this.shaderHeight) {
            this.shaderWidth = i;
            this.shaderHeight = i2;
            this.shader = null;
        }
        if (this.shader == null) {
            if (i3 == 2) {
                float[] fArr = this.gradientBounds;
                float f = i;
                float f2 = i2;
                this.shader = new LinearGradient(fArr[0] * f, fArr[1] * f2, fArr[2] * f, fArr[3] * f2, this.gradientColors, this.gradientPositions, Shader.TileMode.CLAMP);
            } else if (i3 == 3) {
                float[] fArr2 = this.gradientBounds;
                this.shader = new RadialGradient(fArr2[0] * i, fArr2[1] * i2, fArr2[2] * Math.max(i, i2), this.gradientColors, this.gradientPositions, Shader.TileMode.CLAMP);
            }
        }
        return this.shader;
    }

    public void setStyle(int i, int i2, int[] iArr, float[] fArr, float[] fArr2) {
        this.paintType = i;
        this.solidColor = i2;
        this.gradientColors = iArr;
        this.gradientPositions = fArr;
        this.gradientBounds = fArr2;
        this.shader = null;
        this.isSolidInvalidated = true;
    }

    public void applyStyle(Paint paint, int i, int i2, PlatformDrawableStyle platformDrawableStyle) {
        int i3 = this.paintType;
        if (i3 == 1) {
            paint.setShader(null);
            paint.setColor(this.solidColor);
        } else if (i3 == 2 || i3 == 3) {
            paint.setColor(-16777216);
            paint.setShader(getShader(i, i2));
        } else if (platformDrawableStyle != null) {
            platformDrawableStyle.applyStyle(paint, i, i2, null);
        } else {
            paint.setShader(null);
            paint.setColor(0);
        }
    }
}
