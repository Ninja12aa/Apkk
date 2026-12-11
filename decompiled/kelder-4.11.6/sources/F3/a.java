package F3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f1632a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f1633b;

    /* renamed from: c, reason: collision with root package name */
    public int f1634c = -1;

    public a(Context context) {
        this.f1633b = context.getDrawable(2131165263);
        this.f1632a = context.getDrawable(2131165264);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f1633b.draw(canvas);
        canvas.drawColor(this.f1634c, PorterDuff.Mode.SRC_IN);
        this.f1632a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f1633b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i5, int i6, int i7, int i8) {
        this.f1633b.setBounds(i5, i6, i7, i8);
        this.f1632a.setBounds(i5, i6, i7, i8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        this.f1633b.setBounds(rect);
        this.f1632a.setBounds(rect);
    }
}
