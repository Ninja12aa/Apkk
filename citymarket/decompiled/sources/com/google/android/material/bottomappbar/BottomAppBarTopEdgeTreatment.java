package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

/* loaded from: classes2.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private static final int ANGLE_LEFT = 180;
    private static final int ANGLE_UP = 270;
    private static final int ARC_HALF = 180;
    private static final int ARC_QUARTER = 90;
    private static final float ROUNDED_CORNER_FAB_OFFSET = 1.75f;
    private float cradleVerticalOffset;
    private float fabCornerSize = -1.0f;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    public BottomAppBarTopEdgeTreatment(float f10, float f11, float f12) {
        this.fabMargin = f10;
        this.roundedCornerRadius = f11;
        setCradleVerticalOffset(f12);
        this.horizontalOffset = 0.0f;
    }

    float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f10, float f11, float f12, ShapePath shapePath) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21 = this.fabDiameter;
        if (f21 == 0.0f) {
            shapePath.lineTo(f10, 0.0f);
            return;
        }
        float f22 = ((this.fabMargin * 2.0f) + f21) / 2.0f;
        float f23 = f12 * this.roundedCornerRadius;
        float f24 = f11 + this.horizontalOffset;
        float f25 = (this.cradleVerticalOffset * f12) + ((1.0f - f12) * f22);
        if (f25 / f22 >= 1.0f) {
            shapePath.lineTo(f10, 0.0f);
            return;
        }
        float f26 = this.fabCornerSize;
        float f27 = f26 * f12;
        boolean z10 = f26 == -1.0f || Math.abs((f26 * 2.0f) - f21) < 0.1f;
        if (z10) {
            f13 = f25;
            f14 = 0.0f;
        } else {
            f14 = ROUNDED_CORNER_FAB_OFFSET;
            f13 = 0.0f;
        }
        float f28 = f22 + f23;
        float f29 = f13 + f23;
        float sqrt = (float) Math.sqrt((f28 * f28) - (f29 * f29));
        float f30 = f24 - sqrt;
        float f31 = f24 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f29));
        float f32 = (90.0f - degrees) + f14;
        shapePath.lineTo(f30, 0.0f);
        float f33 = f23 * 2.0f;
        shapePath.addArc(f30 - f23, 0.0f, f30 + f23, f33, 270.0f, degrees);
        if (z10) {
            f16 = f24 - f22;
            f17 = (-f22) - f13;
            f15 = f24 + f22;
            f18 = f22 - f13;
            f19 = 180.0f - f32;
            f20 = (f32 * 2.0f) - 180.0f;
        } else {
            float f34 = this.fabMargin;
            float f35 = f27 * 2.0f;
            float f36 = f24 - f22;
            shapePath.addArc(f36, -(f27 + f34), f36 + f34 + f35, f34 + f27, 180.0f - f32, ((f32 * 2.0f) - 180.0f) / 2.0f);
            f15 = f24 + f22;
            float f37 = this.fabMargin;
            shapePath.lineTo(f15 - ((f37 / 2.0f) + f27), f37 + f27);
            float f38 = this.fabMargin;
            f16 = f15 - (f35 + f38);
            f17 = -(f27 + f38);
            f18 = f38 + f27;
            f19 = 90.0f;
            f20 = f32 - 90.0f;
        }
        shapePath.addArc(f16, f17, f15, f18, f19, f20);
        shapePath.addArc(f31 - f23, 0.0f, f31 + f23, f33, 270.0f - degrees, degrees);
        shapePath.lineTo(f10, 0.0f);
    }

    public float getFabCornerRadius() {
        return this.fabCornerSize;
    }

    float getFabCradleMargin() {
        return this.fabMargin;
    }

    float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    public float getFabDiameter() {
        return this.fabDiameter;
    }

    public float getHorizontalOffset() {
        return this.horizontalOffset;
    }

    void setCradleVerticalOffset(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.cradleVerticalOffset = f10;
    }

    public void setFabCornerSize(float f10) {
        this.fabCornerSize = f10;
    }

    void setFabCradleMargin(float f10) {
        this.fabMargin = f10;
    }

    void setFabCradleRoundedCornerRadius(float f10) {
        this.roundedCornerRadius = f10;
    }

    public void setFabDiameter(float f10) {
        this.fabDiameter = f10;
    }

    void setHorizontalOffset(float f10) {
        this.horizontalOffset = f10;
    }
}
