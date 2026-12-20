package p184l8;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: BubbleDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f33100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f33101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33102c = -1;

    public a(Context context) {
        this.f33101b = p270r0.a.C0448a.b(context, 2131230845);
        this.f33100a = p270r0.a.C0448a.b(context, 2131230846);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f33101b.draw(canvas);
        canvas.drawColor(this.f33102c, PorterDuff.Mode.SRC_IN);
        this.f33100a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        return this.f33101b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i10, int i11, int i12, int i13) {
        this.f33101b.setBounds(i10, i11, i12, i13);
        this.f33100a.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        this.f33101b.setBounds(rect);
        this.f33100a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }
}
