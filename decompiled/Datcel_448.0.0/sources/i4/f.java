package i4;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import b4.C0443a;

/* loaded from: classes.dex */
public class f extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public k f12469a;

    /* renamed from: b, reason: collision with root package name */
    public C0443a f12470b;

    /* renamed from: c, reason: collision with root package name */
    public ColorStateList f12471c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f12472d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f12473e;

    /* renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f12474f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f12475g;

    /* renamed from: h, reason: collision with root package name */
    public final float f12476h;

    /* renamed from: i, reason: collision with root package name */
    public float f12477i;

    /* renamed from: j, reason: collision with root package name */
    public float f12478j;

    /* renamed from: k, reason: collision with root package name */
    public int f12479k;
    public float l;
    public float m;

    /* renamed from: n, reason: collision with root package name */
    public int f12480n;

    /* renamed from: o, reason: collision with root package name */
    public int f12481o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint.Style f12482p;

    public f(k kVar) {
        this.f12471c = null;
        this.f12472d = null;
        this.f12473e = null;
        this.f12474f = PorterDuff.Mode.SRC_IN;
        this.f12475g = null;
        this.f12476h = 1.0f;
        this.f12477i = 1.0f;
        this.f12479k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.f12480n = 0;
        this.f12481o = 0;
        this.f12482p = Paint.Style.FILL_AND_STROKE;
        this.f12469a = kVar;
        this.f12470b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f12497e = true;
        return gVar;
    }

    public f(f fVar) {
        this.f12471c = null;
        this.f12472d = null;
        this.f12473e = null;
        this.f12474f = PorterDuff.Mode.SRC_IN;
        this.f12475g = null;
        this.f12476h = 1.0f;
        this.f12477i = 1.0f;
        this.f12479k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.f12480n = 0;
        this.f12481o = 0;
        this.f12482p = Paint.Style.FILL_AND_STROKE;
        this.f12469a = fVar.f12469a;
        this.f12470b = fVar.f12470b;
        this.f12478j = fVar.f12478j;
        this.f12471c = fVar.f12471c;
        this.f12472d = fVar.f12472d;
        this.f12474f = fVar.f12474f;
        this.f12473e = fVar.f12473e;
        this.f12479k = fVar.f12479k;
        this.f12476h = fVar.f12476h;
        this.f12481o = fVar.f12481o;
        this.f12477i = fVar.f12477i;
        this.l = fVar.l;
        this.m = fVar.m;
        this.f12480n = fVar.f12480n;
        this.f12482p = fVar.f12482p;
        if (fVar.f12475g != null) {
            this.f12475g = new Rect(fVar.f12475g);
        }
    }
}
