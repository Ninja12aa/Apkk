package e4;

import android.R;
import android.content.res.ColorStateList;
import q.C1095B;
import r2.AbstractC1192f;

/* renamed from: e4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0681a extends C1095B {

    /* renamed from: t, reason: collision with root package name */
    public static final int[][] f11572t = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f11573e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11574f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f11573e == null) {
            int g2 = AbstractC1192f.g(this, com.linn.datcel.R.attr.colorControlActivated);
            int g9 = AbstractC1192f.g(this, com.linn.datcel.R.attr.colorOnSurface);
            int g10 = AbstractC1192f.g(this, com.linn.datcel.R.attr.colorSurface);
            this.f11573e = new ColorStateList(f11572t, new int[]{AbstractC1192f.l(1.0f, g10, g2), AbstractC1192f.l(0.54f, g10, g9), AbstractC1192f.l(0.38f, g10, g9), AbstractC1192f.l(0.38f, g10, g9)});
        }
        return this.f11573e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f11574f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z8) {
        this.f11574f = z8;
        if (z8) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
