package p387y6;

import B6.g;
import B6.l;
import B6.q;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: RippleDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f37847a;

    /* JADX INFO: compiled from: RippleDrawableCompat.java */
    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final g f37848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f37849b;

        public b(g gVar) {
            this.f37848a = gVar;
            this.f37849b = false;
        }

        public b(@NonNull b bVar) {
            this.f37848a = (g) bVar.f37848a.f370a.newDrawable();
            this.f37849b = bVar.f37849b;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new a(new b(this));
        }
    }

    public a(l lVar) {
        this(new b(new g(lVar)));
    }

    private a(b bVar) {
        this.f37847a = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        b bVar = this.f37847a;
        if (bVar.f37849b) {
            bVar.f37848a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f37847a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        this.f37847a.f37848a.getClass();
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        this.f37847a = new b(this.f37847a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f37847a.f37848a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(@NonNull int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f37847a.f37848a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zB = p387y6.b.b(iArr);
        b bVar = this.f37847a;
        if (bVar.f37849b == zB) {
            return zOnStateChange;
        }
        bVar.f37849b = zB;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f37847a.f37848a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f37847a.f37848a.setColorFilter(colorFilter);
    }

    @Override // B6.q
    public final void setShapeAppearanceModel(@NonNull l lVar) {
        this.f37847a.f37848a.setShapeAppearanceModel(lVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        this.f37847a.f37848a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f37847a.f37848a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f37847a.f37848a.setTintMode(mode);
    }
}
