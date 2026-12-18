package com.microsoft.maui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.microsoft.maui.glide.ShadowBitmapPool;

/* loaded from: classes2.dex */
public abstract class PlatformWrapperView extends PlatformContentViewGroup {
    private final BitmapPool bitmapPool;
    private boolean hasClip;
    private boolean hasShadow;
    private float offsetX;
    private float offsetY;
    private float radius;
    private Bitmap shadowBitmap;
    private float shadowBitmapX;
    private float shadowBitmapY;
    private Canvas shadowCanvas;
    private boolean shadowInvalidated;
    private Paint shadowPaint;
    private Shader shadowShader;
    private PlatformDrawableStyle shadowStyle;
    private final Rect viewBounds;

    public PlatformWrapperView(Context context) {
        super(context);
        this.shadowInvalidated = true;
        this.hasClip = false;
        this.hasShadow = false;
        this.offsetX = 0.0f;
        this.offsetY = 0.0f;
        this.radius = 0.0f;
        this.shadowStyle = new PlatformDrawableStyle();
        this.viewBounds = new Rect();
        this.bitmapPool = ShadowBitmapPool.get(context);
        setClipChildren(false);
        setWillNotDraw(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.microsoft.maui.PlatformContentViewGroup
    public void setHasClip(boolean z) {
        super.setHasClip(z);
        this.hasClip = z;
        this.shadowInvalidated = true;
    }

    protected final void setLinearGradientShadow(float f, float f2, float f3, float f4, float f5, float f6, float f7, int[] iArr, float[] fArr) {
        this.radius = f;
        this.offsetX = f2;
        this.offsetY = f3;
        this.shadowStyle.setStyle(2, 0, iArr, fArr, new float[]{f4, f5, f6, f7});
        onShadowStyleChanged();
    }

    protected final void setRadialGradientShadow(float f, float f2, float f3, float f4, float f5, float f6, int[] iArr, float[] fArr) {
        this.radius = f;
        this.offsetX = f2;
        this.offsetY = f3;
        this.shadowStyle.setStyle(3, 0, iArr, fArr, new float[]{f4, f5, f6});
        onShadowStyleChanged();
    }

    protected final void setSolidShadow(float f, float f2, float f3, int i) {
        this.radius = f;
        this.offsetX = f2;
        this.offsetY = f3;
        this.shadowStyle.setStyle(1, i, null, null, null);
        onShadowStyleChanged();
    }

    protected final void setNoShadow() {
        this.radius = 0.0f;
        this.offsetX = 0.0f;
        this.offsetY = 0.0f;
        this.shadowStyle.setStyle(0, 0, null, null, null);
        onShadowStyleChanged();
    }

    private void onShadowStyleChanged() {
        boolean z = this.shadowStyle.getPaintType() != 0;
        this.hasShadow = z;
        if (!z) {
            this.shadowPaint = null;
            this.shadowCanvas = null;
            Bitmap bitmap = this.shadowBitmap;
            if (bitmap != null) {
                this.bitmapPool.put(bitmap);
                this.shadowBitmap = null;
            }
        } else {
            this.shadowCanvas = new Canvas();
            Paint paint = new Paint();
            this.shadowPaint = paint;
            paint.setAntiAlias(true);
            this.shadowPaint.setDither(true);
            this.shadowPaint.setFilterBitmap(true);
            this.shadowPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            if (this.radius > 0.0f) {
                this.shadowPaint.setMaskFilter(new BlurMaskFilter(this.radius, BlurMaskFilter.Blur.NORMAL));
            }
        }
        this.shadowInvalidated = true;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.shadowInvalidated = true;
        Bitmap bitmap = this.shadowBitmap;
        if (bitmap != null) {
            this.bitmapPool.put(bitmap);
            this.shadowBitmap = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.shadowInvalidated = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.shadowInvalidated = true;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.shadowInvalidated = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (shouldInvalidateShadow(view, view2)) {
            invalidate();
        }
    }

    protected final boolean shouldInvalidateShadow(View view, View view2) {
        return this.hasShadow && view == view2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        if (this.hasShadow) {
            invalidate();
        }
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (getChildCount() == 0) {
            super.onMeasure(i, i2);
            return;
        }
        View childAt = getChildAt(0);
        this.viewBounds.set(0, 0, View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        childAt.measure(i, i2);
        setMeasuredDimension(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.microsoft.maui.PlatformContentViewGroup, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.shadowStyle.getPaintType() != 0) {
            int width = this.viewBounds.width();
            int height = this.viewBounds.height();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (width == 0) {
                    width = childAt.getMeasuredWidth();
                }
                if (height == 0) {
                    height = childAt.getMeasuredHeight();
                }
            }
            if (width > 0 && height > 0) {
                drawShadow(canvas, width, height);
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void drawShadow(Canvas canvas, int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            Drawable background = childAt.getBackground();
            if (background != 0 && (background instanceof PlatformShadowDrawable)) {
                PlatformShadowDrawable platformShadowDrawable = (PlatformShadowDrawable) background;
                if (platformShadowDrawable.canDrawShadow()) {
                    int left = childAt.getLeft();
                    int top = childAt.getTop();
                    background.setBounds(0, 0, childAt.getRight() - left, childAt.getBottom() - top);
                    drawShadowViaPlatformShadowDrawable(canvas, platformShadowDrawable, i, i2);
                    return;
                }
            }
            drawShadowViaDispatchDraw(canvas, i, i2);
        }
    }

    private void drawShadowViaPlatformShadowDrawable(Canvas canvas, PlatformShadowDrawable platformShadowDrawable, int i, int i2) {
        int radiusSafeSpace = getRadiusSafeSpace();
        this.shadowStyle.applyStyle(this.shadowPaint, i + radiusSafeSpace, radiusSafeSpace + i2, null);
        Path clipPath = this.hasClip ? getClipPath(i, i2) : null;
        canvas.save();
        canvas.translate(this.offsetX, this.offsetY);
        platformShadowDrawable.drawShadow(canvas, this.shadowPaint, clipPath);
        canvas.restore();
    }

    private void drawShadowViaDispatchDraw(Canvas canvas, int i, int i2) {
        if (this.shadowInvalidated) {
            this.shadowInvalidated = false;
            int radiusSafeSpace = getRadiusSafeSpace();
            int normalizeForPool = normalizeForPool(i + radiusSafeSpace);
            int normalizeForPool2 = normalizeForPool(radiusSafeSpace + i2);
            int i3 = (normalizeForPool - i) / 2;
            int i4 = (normalizeForPool2 - i2) / 2;
            Bitmap bitmap = this.shadowBitmap;
            if (bitmap != null) {
                if (bitmap.getWidth() == normalizeForPool && this.shadowBitmap.getHeight() == normalizeForPool2) {
                    this.shadowBitmap.eraseColor(0);
                } else {
                    this.bitmapPool.put(this.shadowBitmap);
                    this.shadowBitmap = this.bitmapPool.get(normalizeForPool, normalizeForPool2, Bitmap.Config.ARGB_8888);
                }
            } else {
                this.shadowBitmap = this.bitmapPool.get(normalizeForPool, normalizeForPool2, Bitmap.Config.ARGB_8888);
            }
            this.shadowCanvas.setBitmap(this.shadowBitmap);
            Bitmap bitmap2 = this.bitmapPool.get(normalizeForPool(i), normalizeForPool(i2), Bitmap.Config.ALPHA_8);
            super.dispatchDraw(new Canvas(bitmap2));
            this.shadowStyle.applyStyle(this.shadowPaint, normalizeForPool, normalizeForPool2, null);
            float f = i3;
            float f2 = i4;
            this.shadowCanvas.drawBitmap(bitmap2, f, f2, this.shadowPaint);
            this.bitmapPool.put(bitmap2);
            this.shadowBitmapX = this.offsetX - f;
            this.shadowBitmapY = this.offsetY - f2;
        }
        canvas.drawBitmap(this.shadowBitmap, this.shadowBitmapX, this.shadowBitmapY, (Paint) null);
    }

    private int getRadiusSafeSpace() {
        return (int) (this.radius * 3.0f);
    }

    private static int normalizeForPool(int i) {
        return (int) (Math.ceil(i / 48.0d) * 48.0d);
    }
}
