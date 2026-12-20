package p101g6;

import B6.g;
import B6.l;
import B6.q;
import E0.L;
import E0.V;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;
import p387y6.b;

/* JADX INFO: compiled from: MaterialButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f27509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public l f27510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f27517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f27518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f27519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f27520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f27521m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f27525q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RippleDrawable f27527s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f27528t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f27522n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f27523o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f27524p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f27526r = true;

    public a(MaterialButton materialButton, @NonNull l lVar) {
        this.f27509a = materialButton;
        this.f27510b = lVar;
    }

    public final q a() {
        RippleDrawable rippleDrawable = this.f27527s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f27527s.getNumberOfLayers() > 2 ? (q) this.f27527s.getDrawable(2) : (q) this.f27527s.getDrawable(1);
    }

    public final g b(boolean z10) {
        RippleDrawable rippleDrawable = this.f27527s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f27527s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    public final void c(@NonNull l lVar) {
        this.f27510b = lVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(lVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(lVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(lVar);
        }
    }

    public final void d(int i10, int i11) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        MaterialButton materialButton = this.f27509a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i12 = this.f27513e;
        int i13 = this.f27514f;
        this.f27514f = i11;
        this.f27513e = i10;
        if (!this.f27523o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    public final void e() {
        g gVar = new g(this.f27510b);
        MaterialButton materialButton = this.f27509a;
        gVar.k(materialButton.getContext());
        p334v0.a.C0478a.h(gVar, this.f27518j);
        PorterDuff.Mode mode = this.f27517i;
        if (mode != null) {
            p334v0.a.C0478a.i(gVar, mode);
        }
        float f10 = this.f27516h;
        ColorStateList colorStateList = this.f27519k;
        gVar.f370a.f403j = f10;
        gVar.invalidateSelf();
        gVar.t(colorStateList);
        g gVar2 = new g(this.f27510b);
        gVar2.setTint(0);
        float f11 = this.f27516h;
        int iA = this.f27522n ? p212n6.a.a(R.attr.colorSurface, materialButton) : 0;
        gVar2.f370a.f403j = f11;
        gVar2.invalidateSelf();
        gVar2.t(ColorStateList.valueOf(iA));
        g gVar3 = new g(this.f27510b);
        this.f27521m = gVar3;
        p334v0.a.C0478a.g(gVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(b.a(this.f27520l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f27511c, this.f27513e, this.f27512d, this.f27514f), this.f27521m);
        this.f27527s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.m(this.f27528t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f10 = this.f27516h;
            ColorStateList colorStateList = this.f27519k;
            gVarB.f370a.f403j = f10;
            gVarB.invalidateSelf();
            gVarB.t(colorStateList);
            if (gVarB2 != null) {
                float f11 = this.f27516h;
                int iA = this.f27522n ? p212n6.a.a(R.attr.colorSurface, this.f27509a) : 0;
                gVarB2.f370a.f403j = f11;
                gVarB2.invalidateSelf();
                gVarB2.t(ColorStateList.valueOf(iA));
            }
        }
    }
}
