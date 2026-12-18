package com.microsoft.maui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.Rect;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.Shape;

/* loaded from: classes2.dex */
public abstract class PlatformDrawable extends PaintDrawable implements PlatformShadowDrawable {
    private Paint borderPaint;
    private PathEffect borderPathEffect;
    private boolean hasShape;
    private int height;
    private Paint.Cap strokeLineCap;
    private Paint.Join strokeLineJoin;
    private float strokeMiterLimit;
    private float strokeThickness;
    private int width;
    private boolean invalidatePath = true;
    private Path clipPath = new Path();
    private Path fullClipPath = new Path();
    private PlatformDrawableStyle backgroundStyle = new PlatformDrawableStyle();
    private PlatformDrawableStyle borderStyle = new PlatformDrawableStyle();

    protected abstract void updateClipPath(int i, int i2);

    public PlatformDrawable(Context context) {
        setShape(new RectShape());
    }

    public void setStrokeThickness(float f) {
        this.strokeThickness = f;
        if (f == 0.0f) {
            this.borderPaint = null;
        } else if (this.borderPaint == null) {
            Paint paint = new Paint(1);
            this.borderPaint = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
        invalidateShapePath();
    }

    public float getStrokeThickness() {
        return this.strokeThickness;
    }

    public void setStrokeLineJoin(Paint.Join join) {
        this.strokeLineJoin = join;
        invalidateSelf();
    }

    public Paint.Join getStrokeLineJoin() {
        return this.strokeLineJoin;
    }

    public void setStrokeLineCap(Paint.Cap cap) {
        this.strokeLineCap = cap;
        invalidateSelf();
    }

    public Paint.Cap getStrokeLineCap() {
        return this.strokeLineCap;
    }

    public void setStrokeMiterLimit(float f) {
        this.strokeMiterLimit = f;
        invalidateSelf();
    }

    public float getStrokeMiterLimit() {
        return this.strokeMiterLimit;
    }

    public void setBorderPathEffect(PathEffect pathEffect) {
        this.borderPathEffect = pathEffect;
        invalidateSelf();
    }

    public PathEffect getBorderPathEffect() {
        return this.borderPathEffect;
    }

    public void setClipPath(Path path) {
        Path path2 = this.clipPath;
        if (path2 != null) {
            path2.reset();
            this.clipPath.set(path);
        }
    }

    public Path getClipPath() {
        return this.clipPath;
    }

    public void setFullClipPath(Path path) {
        Path path2 = this.fullClipPath;
        if (path2 != null) {
            path2.reset();
            this.fullClipPath.set(path);
        }
    }

    public Path getFullClipPath() {
        return this.fullClipPath;
    }

    public void shapeChanged(boolean z) {
        this.hasShape = z;
        invalidateShapePath();
    }

    public void setLinearGradientBackground(float f, float f2, float f3, float f4, int[] iArr, float[] fArr) {
        this.backgroundStyle.setStyle(2, 0, iArr, fArr, new float[]{f, f2, f3, f4});
        invalidateSelf();
    }

    public void setRadialGradientBackground(float f, float f2, float f3, int[] iArr, float[] fArr) {
        this.backgroundStyle.setStyle(3, 0, iArr, fArr, new float[]{f, f2, f3});
        invalidateSelf();
    }

    public void setSolidBackground(int i) {
        this.backgroundStyle.setStyle(1, i, null, null, null);
        invalidateSelf();
    }

    public void setNoBackground() {
        this.backgroundStyle.setStyle(0, 0, null, null, null);
        invalidateSelf();
    }

    public void setLinearGradientBorder(float f, float f2, float f3, float f4, int[] iArr, float[] fArr) {
        this.borderStyle.setStyle(2, 0, iArr, fArr, new float[]{f, f2, f3, f4});
        invalidateSelf();
    }

    public void setRadialGradientBorder(float f, float f2, float f3, int[] iArr, float[] fArr) {
        this.borderStyle.setStyle(3, 0, iArr, fArr, new float[]{f, f2, f3});
        invalidateSelf();
    }

    public void setSolidBorder(int i) {
        this.borderStyle.setStyle(1, i, null, null, null);
        invalidateSelf();
    }

    public void setNoBorder() {
        this.borderStyle.setStyle(0, 0, null, null, null);
        invalidateSelf();
    }

    public void invalidateShapePath() {
        this.invalidatePath = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int width = rect.width();
        int height = rect.height();
        if (this.width != width || this.height != height) {
            this.width = width;
            this.height = height;
            this.invalidatePath = true;
        }
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.ShapeDrawable
    protected void onDraw(Shape shape, Canvas canvas, Paint paint) {
        this.backgroundStyle.applyStyle(paint, this.width, this.height, null);
        if (this.hasShape) {
            Paint paint2 = this.borderPaint;
            if (paint2 != null) {
                paint2.setStrokeWidth(this.strokeThickness);
                paint2.setStrokeJoin(this.strokeLineJoin);
                paint2.setStrokeCap(this.strokeLineCap);
                paint2.setStrokeMiter(this.strokeMiterLimit * 2.0f);
                paint2.setPathEffect(this.borderPathEffect);
                this.borderStyle.applyStyle(paint2, this.width, this.height, this.backgroundStyle);
            }
            tryUpdateClipPath();
            if (this.clipPath != null) {
                boolean z = this.backgroundStyle.getPaintType() != 0;
                if (z) {
                    canvas.drawPath(this.clipPath, paint);
                }
                boolean z2 = this.borderStyle.getPaintType() != 0;
                Paint paint3 = this.borderPaint;
                if (paint3 != null) {
                    if (z2 || z) {
                        canvas.drawPath(this.clipPath, paint3);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        super.onDraw(shape, canvas, paint);
    }

    private void tryUpdateClipPath() {
        if (this.invalidatePath) {
            this.invalidatePath = false;
            if (this.hasShape) {
                updateClipPath(this.width, this.height);
            } else {
                this.fullClipPath = null;
                this.clipPath = null;
            }
        }
    }

    @Override // com.microsoft.maui.PlatformShadowDrawable
    public boolean canDrawShadow() {
        if (this.backgroundStyle.getIsSolid()) {
            return this.strokeThickness == 0.0f || this.borderStyle.getPaintType() == 0 || this.borderStyle.getIsSolid() || this.borderStyle.getIsFullyTransparent();
        }
        return false;
    }

    @Override // com.microsoft.maui.PlatformShadowDrawable
    public void drawShadow(Canvas canvas, Paint paint, Path path) {
        Path path2;
        if (canvas == null || paint == null) {
            return;
        }
        if (this.hasShape) {
            tryUpdateClipPath();
            if (this.fullClipPath == null) {
                return;
            }
            if (this.borderStyle.getIsFullyTransparent()) {
                path2 = this.clipPath;
            } else {
                path2 = this.fullClipPath;
            }
        } else {
            Path path3 = new Path();
            path3.addRect(0.0f, 0.0f, this.width, this.height, Path.Direction.CW);
            path2 = path3;
        }
        if (path != null) {
            Path path4 = new Path();
            path4.op(path2, path, Path.Op.INTERSECT);
            canvas.drawPath(path4, paint);
            return;
        }
        canvas.drawPath(path2, paint);
    }
}
