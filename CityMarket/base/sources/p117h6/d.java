package p117h6;

import B6.e;
import B6.g;
import B6.k;
import B6.l;
import E0.L;
import E0.V;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.citymarket.nuevaapp.R;
import com.google.mlkit.common.MlKitException;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.WeakHashMap;
import p006a6.a;
import p022b6.b;
import p340v6.i;

/* JADX INFO: compiled from: MaterialCardViewHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final double f28663y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ColorDrawable f28664z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final a f28665a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final g f28667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final g f28668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f28673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f28674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f28675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f28676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f28677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f28678n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RippleDrawable f28679o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayerDrawable f28680p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f28681q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f28683s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f28684t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TimeInterpolator f28685u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f28686v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f28687w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Rect f28666b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f28682r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f28688x = 0.0f;

    static {
        f28664z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public d(@NonNull a aVar, AttributeSet attributeSet, int i10, int i11) {
        this.f28665a = aVar;
        g gVar = new g(aVar.getContext(), attributeSet, i10, i11);
        this.f28667c = gVar;
        gVar.k(aVar.getContext());
        gVar.q();
        l lVar = gVar.f370a.f394a;
        lVar.getClass();
        l.b bVar = new l.b(lVar);
        TypedArray typedArrayObtainStyledAttributes = aVar.getContext().obtainStyledAttributes(attributeSet, a.f10555e, i10, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            bVar.e(dimension);
            bVar.f(dimension);
            bVar.d(dimension);
            bVar.c(dimension);
        }
        this.f28668d = new g();
        h(bVar.a());
        this.f28685u = i.d(aVar.getContext(), R.attr.motionEasingLinearInterpolator, b.f16263a);
        this.f28686v = i.c(aVar.getContext(), R.attr.motionDurationShort2, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f28687w = i.c(aVar.getContext(), R.attr.motionDurationShort1, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(B6.d dVar, float f10) {
        if (dVar instanceof k) {
            return (float) ((1.0d - f28663y) * ((double) f10));
        }
        if (dVar instanceof e) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        B6.d dVar = this.f28677m.f416a;
        g gVar = this.f28667c;
        return Math.max(Math.max(b(dVar, gVar.i()), b(this.f28677m.f417b, gVar.f370a.f394a.f421f.a(gVar.g()))), Math.max(b(this.f28677m.f418c, gVar.f370a.f394a.f422g.a(gVar.g())), b(this.f28677m.f419d, gVar.f370a.f394a.f423h.a(gVar.g()))));
    }

    @NonNull
    public final LayerDrawable c() {
        if (this.f28679o == null) {
            int[] iArr = p387y6.b.f37850a;
            this.f28681q = new g(this.f28677m);
            this.f28679o = new RippleDrawable(this.f28675k, null, this.f28681q);
        }
        if (this.f28680p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f28679o, this.f28668d, this.f28674j});
            this.f28680p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f28680p;
    }

    @NonNull
    public final c d(Drawable drawable) {
        int iCeil;
        int i10;
        a aVar = this.f28665a;
        if (aVar.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((aVar.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f));
            iCeil = (int) Math.ceil(aVar.getMaxCardElevation() + (i() ? a() : 0.0f));
            i10 = iCeil2;
        } else {
            iCeil = 0;
            i10 = 0;
        }
        return new c(this, drawable, iCeil, i10, iCeil, i10);
    }

    public final void e(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f28680p != null) {
            a aVar = this.f28665a;
            if (aVar.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((aVar.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((aVar.getMaxCardElevation() + (i() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = this.f28671g;
            int i15 = (i14 & 8388613) == 8388613 ? ((i10 - this.f28669e) - this.f28670f) - iCeil2 : this.f28669e;
            int i16 = (i14 & 80) == 80 ? this.f28669e : ((i11 - this.f28669e) - this.f28670f) - iCeil;
            int i17 = (i14 & 8388613) == 8388613 ? this.f28669e : ((i10 - this.f28669e) - this.f28670f) - iCeil2;
            int i18 = (i14 & 80) == 80 ? ((i11 - this.f28669e) - this.f28670f) - iCeil : this.f28669e;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            if (aVar.getLayoutDirection() == 1) {
                i13 = i17;
                i12 = i15;
            } else {
                i12 = i17;
                i13 = i15;
            }
            this.f28680p.setLayerInset(2, i13, i18, i12, i16);
        }
    }

    public final void f(boolean z10, boolean z11) {
        Drawable drawable = this.f28674j;
        if (drawable != null) {
            if (!z11) {
                drawable.setAlpha(z10 ? C2606t1.f25309c : 0);
                this.f28688x = z10 ? 1.0f : 0.0f;
                return;
            }
            float f10 = z10 ? 1.0f : 0.0f;
            float f11 = z10 ? 1.0f - this.f28688x : this.f28688x;
            ValueAnimator valueAnimator = this.f28684t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f28684t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f28688x, f10);
            this.f28684t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new b(this, 0));
            this.f28684t.setInterpolator(this.f28685u);
            this.f28684t.setDuration((long) ((z10 ? this.f28686v : this.f28687w) * f11));
            this.f28684t.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f28674j = drawableMutate;
            p334v0.a.C0478a.h(drawableMutate, this.f28676l);
            f(this.f28665a.f28659j, false);
        } else {
            this.f28674j = f28664z;
        }
        LayerDrawable layerDrawable = this.f28680p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f28674j);
        }
    }

    public final void h(@NonNull l lVar) {
        this.f28677m = lVar;
        g gVar = this.f28667c;
        gVar.setShapeAppearanceModel(lVar);
        gVar.f392w = !gVar.l();
        g gVar2 = this.f28668d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(lVar);
        }
        g gVar3 = this.f28681q;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(lVar);
        }
    }

    public final boolean i() {
        a aVar = this.f28665a;
        return aVar.getPreventCornerOverlap() && this.f28667c.l() && aVar.getUseCompatPadding();
    }

    public final boolean j() {
        View view = this.f28665a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void k() {
        Drawable drawable = this.f28673i;
        Drawable drawableC = j() ? c() : this.f28668d;
        this.f28673i = drawableC;
        if (drawable != drawableC) {
            a aVar = this.f28665a;
            if (aVar.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) aVar.getForeground()).setDrawable(drawableC);
            } else {
                aVar.setForeground(d(drawableC));
            }
        }
    }

    public final void l() {
        a aVar = this.f28665a;
        float cardViewRadius = 0.0f;
        float fA = ((aVar.getPreventCornerOverlap() && !this.f28667c.l()) || i()) ? a() : 0.0f;
        if (aVar.getPreventCornerOverlap() && aVar.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f28663y) * ((double) aVar.getCardViewRadius()));
        }
        int i10 = (int) (fA - cardViewRadius);
        Rect rect = this.f28666b;
        aVar.f14011c.set(rect.left + i10, rect.top + i10, rect.right + i10, rect.bottom + i10);
        CardView.f14008g.c(aVar.f14013e);
    }

    public final void m() {
        boolean z10 = this.f28682r;
        a aVar = this.f28665a;
        if (!z10) {
            aVar.setBackgroundInternal(d(this.f28667c));
        }
        aVar.setForeground(d(this.f28673i));
    }
}
