package j4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: j4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1364a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f11375a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f11376b;

    /* renamed from: c, reason: collision with root package name */
    public int f11377c = -1;

    public C1364a(Context context) {
        this.f11376b = context.getDrawable(2131165263);
        this.f11375a = context.getDrawable(2131165264);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f11376b.draw(canvas);
        canvas.drawColor(this.f11377c, PorterDuff.Mode.SRC_IN);
        this.f11375a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f11376b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i6, int i7, int i8, int i9) {
        this.f11376b.setBounds(i6, i7, i8, i9);
        this.f11375a.setBounds(i6, i7, i8, i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        this.f11376b.setBounds(rect);
        this.f11375a.setBounds(rect);
    }
}
