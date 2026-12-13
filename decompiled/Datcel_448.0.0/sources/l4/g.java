package l4;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* loaded from: classes.dex */
public final class g extends i4.g {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f14053L = 0;

    /* renamed from: K, reason: collision with root package name */
    public f f14054K;

    @Override // i4.g
    public final void e(Canvas canvas) {
        if (this.f14054K.f14052q.isEmpty()) {
            super.e(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.f14054K.f14052q);
        } else {
            canvas.clipRect(this.f14054K.f14052q, Region.Op.DIFFERENCE);
        }
        super.e(canvas);
        canvas.restore();
    }

    @Override // i4.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f14054K = new f(this.f14054K);
        return this;
    }

    public final void n(float f9, float f10, float f11, float f12) {
        RectF rectF = this.f14054K.f14052q;
        if (f9 == rectF.left && f10 == rectF.top && f11 == rectF.right && f12 == rectF.bottom) {
            return;
        }
        rectF.set(f9, f10, f11, f12);
        invalidateSelf();
    }
}
