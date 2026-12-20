package p308t6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FadeThroughDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f36123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f36124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f36125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f36126d;

    public f(@NonNull Drawable drawable, @NonNull Drawable drawable2) {
        this.f36123a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.f36124b = drawableMutate;
        drawableMutate.setAlpha(0);
        this.f36125c = new float[2];
    }

    public final void a(float f10) {
        if (this.f36126d != f10) {
            this.f36126d = f10;
            float[] fArr = this.f36125c;
            h.a(f10, fArr);
            this.f36123a.setAlpha((int) (fArr[0] * 255.0f));
            this.f36124b.setAlpha((int) (fArr[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f36123a.draw(canvas);
        this.f36124b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f36123a.getIntrinsicHeight(), this.f36124b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f36123a.getIntrinsicWidth(), this.f36124b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return Math.max(this.f36123a.getMinimumHeight(), this.f36124b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return Math.max(this.f36123a.getMinimumWidth(), this.f36124b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f36123a.isStateful() || this.f36124b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        float f10 = this.f36126d;
        Drawable drawable = this.f36124b;
        Drawable drawable2 = this.f36123a;
        if (f10 <= 0.5f) {
            drawable2.setAlpha(i10);
            drawable.setAlpha(0);
        } else {
            drawable2.setAlpha(0);
            drawable.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f36123a.setBounds(i10, i11, i12, i13);
        this.f36124b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f36123a.setColorFilter(colorFilter);
        this.f36124b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        return this.f36123a.setState(iArr) || this.f36124b.setState(iArr);
    }
}
