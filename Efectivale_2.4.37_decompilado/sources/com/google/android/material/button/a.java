package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import t2.b;
import t2.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: u, reason: collision with root package name */
    private static final boolean f9244u = true;

    /* renamed from: v, reason: collision with root package name */
    private static final boolean f9245v = false;

    /* renamed from: a, reason: collision with root package name */
    private final MaterialButton f9246a;

    /* renamed from: b, reason: collision with root package name */
    private ShapeAppearanceModel f9247b;

    /* renamed from: c, reason: collision with root package name */
    private int f9248c;

    /* renamed from: d, reason: collision with root package name */
    private int f9249d;

    /* renamed from: e, reason: collision with root package name */
    private int f9250e;

    /* renamed from: f, reason: collision with root package name */
    private int f9251f;

    /* renamed from: g, reason: collision with root package name */
    private int f9252g;

    /* renamed from: h, reason: collision with root package name */
    private int f9253h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f9254i;

    /* renamed from: j, reason: collision with root package name */
    private ColorStateList f9255j;

    /* renamed from: k, reason: collision with root package name */
    private ColorStateList f9256k;

    /* renamed from: l, reason: collision with root package name */
    private ColorStateList f9257l;

    /* renamed from: m, reason: collision with root package name */
    private Drawable f9258m;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9262q;

    /* renamed from: s, reason: collision with root package name */
    private LayerDrawable f9264s;

    /* renamed from: t, reason: collision with root package name */
    private int f9265t;

    /* renamed from: n, reason: collision with root package name */
    private boolean f9259n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9260o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f9261p = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9263r = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(MaterialButton materialButton, ShapeAppearanceModel shapeAppearanceModel) {
        this.f9246a = materialButton;
        this.f9247b = shapeAppearanceModel;
    }

    private void G(int i6, int i7) {
        int G = ViewCompat.G(this.f9246a);
        int paddingTop = this.f9246a.getPaddingTop();
        int F = ViewCompat.F(this.f9246a);
        int paddingBottom = this.f9246a.getPaddingBottom();
        int i8 = this.f9250e;
        int i9 = this.f9251f;
        this.f9251f = i7;
        this.f9250e = i6;
        if (!this.f9260o) {
            H();
        }
        ViewCompat.D0(this.f9246a, G, (paddingTop + i6) - i8, F, (paddingBottom + i7) - i9);
    }

    private void H() {
        this.f9246a.setInternalBackground(a());
        MaterialShapeDrawable f6 = f();
        if (f6 != null) {
            f6.S(this.f9265t);
            f6.setState(this.f9246a.getDrawableState());
        }
    }

    private void I(ShapeAppearanceModel shapeAppearanceModel) {
        if (f9245v && !this.f9260o) {
            int G = ViewCompat.G(this.f9246a);
            int paddingTop = this.f9246a.getPaddingTop();
            int F = ViewCompat.F(this.f9246a);
            int paddingBottom = this.f9246a.getPaddingBottom();
            H();
            ViewCompat.D0(this.f9246a, G, paddingTop, F, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(shapeAppearanceModel);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(shapeAppearanceModel);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(shapeAppearanceModel);
        }
    }

    private void J() {
        int i6;
        MaterialShapeDrawable f6 = f();
        MaterialShapeDrawable n6 = n();
        if (f6 != null) {
            f6.Y(this.f9253h, this.f9256k);
            if (n6 != null) {
                float f7 = this.f9253h;
                if (this.f9259n) {
                    i6 = com.google.android.material.color.a.d(this.f9246a, b.f14720l);
                } else {
                    i6 = 0;
                }
                n6.X(f7, i6);
            }
        }
    }

    private InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f9248c, this.f9250e, this.f9249d, this.f9251f);
    }

    private Drawable a() {
        int i6;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f9247b);
        materialShapeDrawable.J(this.f9246a.getContext());
        androidx.core.graphics.drawable.a.o(materialShapeDrawable, this.f9255j);
        PorterDuff.Mode mode = this.f9254i;
        if (mode != null) {
            androidx.core.graphics.drawable.a.p(materialShapeDrawable, mode);
        }
        materialShapeDrawable.Y(this.f9253h, this.f9256k);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.f9247b);
        materialShapeDrawable2.setTint(0);
        float f6 = this.f9253h;
        if (this.f9259n) {
            i6 = com.google.android.material.color.a.d(this.f9246a, b.f14720l);
        } else {
            i6 = 0;
        }
        materialShapeDrawable2.X(f6, i6);
        if (f9244u) {
            MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(this.f9247b);
            this.f9258m = materialShapeDrawable3;
            androidx.core.graphics.drawable.a.n(materialShapeDrawable3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(f3.b.a(this.f9257l), K(new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable})), this.f9258m);
            this.f9264s = rippleDrawable;
            return rippleDrawable;
        }
        f3.a aVar = new f3.a(this.f9247b);
        this.f9258m = aVar;
        androidx.core.graphics.drawable.a.o(aVar, f3.b.a(this.f9257l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable, this.f9258m});
        this.f9264s = layerDrawable;
        return K(layerDrawable);
    }

    private MaterialShapeDrawable g(boolean z6) {
        LayerDrawable layerDrawable = this.f9264s;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 0) {
            if (f9244u) {
                return (MaterialShapeDrawable) ((LayerDrawable) ((InsetDrawable) this.f9264s.getDrawable(0)).getDrawable()).getDrawable(!z6 ? 1 : 0);
            }
            return (MaterialShapeDrawable) this.f9264s.getDrawable(!z6 ? 1 : 0);
        }
        return null;
    }

    private MaterialShapeDrawable n() {
        return g(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(boolean z6) {
        this.f9259n = z6;
        J();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(ColorStateList colorStateList) {
        if (this.f9256k != colorStateList) {
            this.f9256k = colorStateList;
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(int i6) {
        if (this.f9253h != i6) {
            this.f9253h = i6;
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(ColorStateList colorStateList) {
        if (this.f9255j != colorStateList) {
            this.f9255j = colorStateList;
            if (f() != null) {
                androidx.core.graphics.drawable.a.o(f(), this.f9255j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(PorterDuff.Mode mode) {
        if (this.f9254i != mode) {
            this.f9254i = mode;
            if (f() != null && this.f9254i != null) {
                androidx.core.graphics.drawable.a.p(f(), this.f9254i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(boolean z6) {
        this.f9263r = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f9252g;
    }

    public int c() {
        return this.f9251f;
    }

    public int d() {
        return this.f9250e;
    }

    public Shapeable e() {
        LayerDrawable layerDrawable = this.f9264s;
        if (layerDrawable != null && layerDrawable.getNumberOfLayers() > 1) {
            if (this.f9264s.getNumberOfLayers() > 2) {
                return (Shapeable) this.f9264s.getDrawable(2);
            }
            return (Shapeable) this.f9264s.getDrawable(1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MaterialShapeDrawable f() {
        return g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList h() {
        return this.f9257l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ShapeAppearanceModel i() {
        return this.f9247b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        return this.f9256k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f9253h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList l() {
        return this.f9255j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode m() {
        return this.f9254i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.f9260o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f9262q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return this.f9263r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(TypedArray typedArray) {
        this.f9248c = typedArray.getDimensionPixelOffset(k.A2, 0);
        this.f9249d = typedArray.getDimensionPixelOffset(k.B2, 0);
        this.f9250e = typedArray.getDimensionPixelOffset(k.C2, 0);
        this.f9251f = typedArray.getDimensionPixelOffset(k.D2, 0);
        int i6 = k.H2;
        if (typedArray.hasValue(i6)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i6, -1);
            this.f9252g = dimensionPixelSize;
            z(this.f9247b.w(dimensionPixelSize));
            this.f9261p = true;
        }
        this.f9253h = typedArray.getDimensionPixelSize(k.R2, 0);
        this.f9254i = ViewUtils.i(typedArray.getInt(k.G2, -1), PorterDuff.Mode.SRC_IN);
        this.f9255j = e3.b.a(this.f9246a.getContext(), typedArray, k.F2);
        this.f9256k = e3.b.a(this.f9246a.getContext(), typedArray, k.Q2);
        this.f9257l = e3.b.a(this.f9246a.getContext(), typedArray, k.P2);
        this.f9262q = typedArray.getBoolean(k.E2, false);
        this.f9265t = typedArray.getDimensionPixelSize(k.I2, 0);
        this.f9263r = typedArray.getBoolean(k.S2, true);
        int G = ViewCompat.G(this.f9246a);
        int paddingTop = this.f9246a.getPaddingTop();
        int F = ViewCompat.F(this.f9246a);
        int paddingBottom = this.f9246a.getPaddingBottom();
        if (typedArray.hasValue(k.f15062z2)) {
            t();
        } else {
            H();
        }
        ViewCompat.D0(this.f9246a, G + this.f9248c, paddingTop + this.f9250e, F + this.f9249d, paddingBottom + this.f9251f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i6) {
        if (f() != null) {
            f().setTint(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        this.f9260o = true;
        this.f9246a.setSupportBackgroundTintList(this.f9255j);
        this.f9246a.setSupportBackgroundTintMode(this.f9254i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(boolean z6) {
        this.f9262q = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i6) {
        if (this.f9261p && this.f9252g == i6) {
            return;
        }
        this.f9252g = i6;
        this.f9261p = true;
        z(this.f9247b.w(i6));
    }

    public void w(int i6) {
        G(this.f9250e, i6);
    }

    public void x(int i6) {
        G(i6, this.f9251f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(ColorStateList colorStateList) {
        if (this.f9257l != colorStateList) {
            this.f9257l = colorStateList;
            boolean z6 = f9244u;
            if (z6 && (this.f9246a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f9246a.getBackground()).setColor(f3.b.a(colorStateList));
            } else if (!z6 && (this.f9246a.getBackground() instanceof f3.a)) {
                ((f3.a) this.f9246a.getBackground()).setTintList(f3.b.a(colorStateList));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(ShapeAppearanceModel shapeAppearanceModel) {
        this.f9247b = shapeAppearanceModel;
        I(shapeAppearanceModel);
    }
}
