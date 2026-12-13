package U3;

import U.L;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.linn.datcel.R;
import g4.AbstractC0755a;
import i4.g;
import i4.k;
import i4.u;
import java.util.WeakHashMap;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final MaterialButton f6761a;

    /* renamed from: b, reason: collision with root package name */
    public k f6762b;

    /* renamed from: c, reason: collision with root package name */
    public int f6763c;

    /* renamed from: d, reason: collision with root package name */
    public int f6764d;

    /* renamed from: e, reason: collision with root package name */
    public int f6765e;

    /* renamed from: f, reason: collision with root package name */
    public int f6766f;

    /* renamed from: g, reason: collision with root package name */
    public int f6767g;

    /* renamed from: h, reason: collision with root package name */
    public int f6768h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f6769i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f6770j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f6771k;
    public ColorStateList l;
    public g m;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6775q;

    /* renamed from: s, reason: collision with root package name */
    public RippleDrawable f6777s;

    /* renamed from: t, reason: collision with root package name */
    public int f6778t;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6772n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6773o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f6774p = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f6776r = true;

    public c(MaterialButton materialButton, k kVar) {
        this.f6761a = materialButton;
        this.f6762b = kVar;
    }

    public final u a() {
        RippleDrawable rippleDrawable = this.f6777s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f6777s.getNumberOfLayers() > 2 ? (u) this.f6777s.getDrawable(2) : (u) this.f6777s.getDrawable(1);
    }

    public final g b(boolean z8) {
        RippleDrawable rippleDrawable = this.f6777s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f6777s.getDrawable(0)).getDrawable()).getDrawable(!z8 ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f6762b = kVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d(int i9, int i10) {
        WeakHashMap weakHashMap = L.f6624a;
        MaterialButton materialButton = this.f6761a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i11 = this.f6765e;
        int i12 = this.f6766f;
        this.f6766f = i10;
        this.f6765e = i9;
        if (!this.f6773o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i9) - i11, paddingEnd, (paddingBottom + i10) - i12);
    }

    public final void e() {
        g gVar = new g(this.f6762b);
        MaterialButton materialButton = this.f6761a;
        gVar.h(materialButton.getContext());
        gVar.setTintList(this.f6770j);
        PorterDuff.Mode mode = this.f6769i;
        if (mode != null) {
            gVar.setTintMode(mode);
        }
        float f9 = this.f6768h;
        ColorStateList colorStateList = this.f6771k;
        gVar.f12493a.f12478j = f9;
        gVar.invalidateSelf();
        i4.f fVar = gVar.f12493a;
        if (fVar.f12472d != colorStateList) {
            fVar.f12472d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f6762b);
        gVar2.setTint(0);
        float f10 = this.f6768h;
        int g2 = this.f6772n ? AbstractC1192f.g(materialButton, R.attr.colorSurface) : 0;
        gVar2.f12493a.f12478j = f10;
        gVar2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(g2);
        i4.f fVar2 = gVar2.f12493a;
        if (fVar2.f12472d != valueOf) {
            fVar2.f12472d = valueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f6762b);
        this.m = gVar3;
        gVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC0755a.a(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f6763c, this.f6765e, this.f6764d, this.f6766f), this.m);
        this.f6777s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g b9 = b(false);
        if (b9 != null) {
            b9.i(this.f6778t);
            b9.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g b9 = b(false);
        g b10 = b(true);
        if (b9 != null) {
            float f9 = this.f6768h;
            ColorStateList colorStateList = this.f6771k;
            b9.f12493a.f12478j = f9;
            b9.invalidateSelf();
            i4.f fVar = b9.f12493a;
            if (fVar.f12472d != colorStateList) {
                fVar.f12472d = colorStateList;
                b9.onStateChange(b9.getState());
            }
            if (b10 != null) {
                float f10 = this.f6768h;
                int g2 = this.f6772n ? AbstractC1192f.g(this.f6761a, R.attr.colorSurface) : 0;
                b10.f12493a.f12478j = f10;
                b10.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(g2);
                i4.f fVar2 = b10.f12493a;
                if (fVar2.f12472d != valueOf) {
                    fVar2.f12472d = valueOf;
                    b10.onStateChange(b10.getState());
                }
            }
        }
    }
}
