package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
final class f extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    int f2847a;

    /* renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f2848b;

    /* renamed from: c, reason: collision with root package name */
    ColorStateList f2849c;

    /* renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f2850d;

    f(f fVar) {
        this.f2849c = null;
        this.f2850d = d.f2839g;
        if (fVar != null) {
            this.f2847a = fVar.f2847a;
            this.f2848b = fVar.f2848b;
            this.f2849c = fVar.f2849c;
            this.f2850d = fVar.f2850d;
        }
    }

    boolean a() {
        return this.f2848b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i10 = this.f2847a;
        Drawable.ConstantState constantState = this.f2848b;
        return i10 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new e(this, resources);
    }
}
