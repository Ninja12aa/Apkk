package i4;

import C0.m0;
import a7.C0363a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import b4.C0443a;
import h4.C0782a;
import java.util.BitSet;
import java.util.Objects;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public class g extends Drawable implements u {

    /* renamed from: J, reason: collision with root package name */
    public static final Paint f12483J;

    /* renamed from: A, reason: collision with root package name */
    public final Paint f12484A;

    /* renamed from: B, reason: collision with root package name */
    public final Paint f12485B;

    /* renamed from: C, reason: collision with root package name */
    public final C0782a f12486C;

    /* renamed from: D, reason: collision with root package name */
    public final C0363a f12487D;

    /* renamed from: E, reason: collision with root package name */
    public final m0 f12488E;

    /* renamed from: F, reason: collision with root package name */
    public PorterDuffColorFilter f12489F;

    /* renamed from: G, reason: collision with root package name */
    public PorterDuffColorFilter f12490G;

    /* renamed from: H, reason: collision with root package name */
    public final RectF f12491H;

    /* renamed from: I, reason: collision with root package name */
    public final boolean f12492I;

    /* renamed from: a, reason: collision with root package name */
    public f f12493a;

    /* renamed from: b, reason: collision with root package name */
    public final s[] f12494b;

    /* renamed from: c, reason: collision with root package name */
    public final s[] f12495c;

    /* renamed from: d, reason: collision with root package name */
    public final BitSet f12496d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12497e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f12498f;

    /* renamed from: t, reason: collision with root package name */
    public final Path f12499t;

    /* renamed from: u, reason: collision with root package name */
    public final Path f12500u;

    /* renamed from: v, reason: collision with root package name */
    public final RectF f12501v;

    /* renamed from: w, reason: collision with root package name */
    public final RectF f12502w;

    /* renamed from: x, reason: collision with root package name */
    public final Region f12503x;

    /* renamed from: y, reason: collision with root package name */
    public final Region f12504y;

    /* renamed from: z, reason: collision with root package name */
    public k f12505z;

    static {
        Paint paint = new Paint(1);
        f12483J = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void a(RectF rectF, Path path) {
        f fVar = this.f12493a;
        this.f12488E.b(fVar.f12469a, fVar.f12477i, rectF, this.f12487D, path);
        if (this.f12493a.f12476h != 1.0f) {
            Matrix matrix = this.f12498f;
            matrix.reset();
            float f9 = this.f12493a.f12476h;
            matrix.setScale(f9, f9, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f12491H, true);
    }

    public final int b(int i9) {
        int i10;
        f fVar = this.f12493a;
        float f9 = fVar.m + 0.0f + fVar.l;
        C0443a c0443a = fVar.f12470b;
        if (c0443a == null || !c0443a.f9418a || L.a.d(i9, 255) != c0443a.f9421d) {
            return i9;
        }
        float min = (c0443a.f9422e <= 0.0f || f9 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f9 / r4)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int alpha = Color.alpha(i9);
        int l = AbstractC1192f.l(min, L.a.d(i9, 255), c0443a.f9419b);
        if (min > 0.0f && (i10 = c0443a.f9420c) != 0) {
            l = L.a.b(L.a.d(i10, C0443a.f9417f), l);
        }
        return L.a.d(l, alpha);
    }

    public final void c(Canvas canvas) {
        if (this.f12496d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i9 = this.f12493a.f12481o;
        Path path = this.f12499t;
        C0782a c0782a = this.f12486C;
        if (i9 != 0) {
            canvas.drawPath(path, c0782a.f12334a);
        }
        for (int i10 = 0; i10 < 4; i10++) {
            s sVar = this.f12494b[i10];
            int i11 = this.f12493a.f12480n;
            Matrix matrix = s.f12546b;
            sVar.a(matrix, c0782a, i11, canvas);
            this.f12495c[i10].a(matrix, c0782a, this.f12493a.f12480n, canvas);
        }
        if (this.f12492I) {
            double d4 = 0;
            int sin = (int) (Math.sin(Math.toRadians(d4)) * this.f12493a.f12481o);
            int cos = (int) (Math.cos(Math.toRadians(d4)) * this.f12493a.f12481o);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, f12483J);
            canvas.translate(sin, cos);
        }
    }

    public final void d(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float a2 = kVar.f12523f.a(rectF) * this.f12493a.f12477i;
            canvas.drawRoundRect(rectF, a2, a2, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f12484A;
        paint.setColorFilter(this.f12489F);
        int alpha = paint.getAlpha();
        int i9 = this.f12493a.f12479k;
        paint.setAlpha(((i9 + (i9 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f12485B;
        paint2.setColorFilter(this.f12490G);
        paint2.setStrokeWidth(this.f12493a.f12478j);
        int alpha2 = paint2.getAlpha();
        int i10 = this.f12493a.f12479k;
        paint2.setAlpha(((i10 + (i10 >>> 7)) * alpha2) >>> 8);
        boolean z8 = this.f12497e;
        Path path = this.f12499t;
        if (z8) {
            float f9 = -(g() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            k kVar = this.f12493a.f12469a;
            j e9 = kVar.e();
            InterfaceC0813c interfaceC0813c = kVar.f12522e;
            if (!(interfaceC0813c instanceof h)) {
                interfaceC0813c = new C0812b(f9, interfaceC0813c);
            }
            e9.f12511e = interfaceC0813c;
            InterfaceC0813c interfaceC0813c2 = kVar.f12523f;
            if (!(interfaceC0813c2 instanceof h)) {
                interfaceC0813c2 = new C0812b(f9, interfaceC0813c2);
            }
            e9.f12512f = interfaceC0813c2;
            InterfaceC0813c interfaceC0813c3 = kVar.f12525h;
            if (!(interfaceC0813c3 instanceof h)) {
                interfaceC0813c3 = new C0812b(f9, interfaceC0813c3);
            }
            e9.f12514h = interfaceC0813c3;
            InterfaceC0813c interfaceC0813c4 = kVar.f12524g;
            if (!(interfaceC0813c4 instanceof h)) {
                interfaceC0813c4 = new C0812b(f9, interfaceC0813c4);
            }
            e9.f12513g = interfaceC0813c4;
            k a2 = e9.a();
            this.f12505z = a2;
            float f10 = this.f12493a.f12477i;
            RectF rectF = this.f12502w;
            rectF.set(f());
            float strokeWidth = g() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f12488E.b(a2, f10, rectF, null, this.f12500u);
            a(f(), path);
            this.f12497e = false;
        }
        f fVar = this.f12493a;
        fVar.getClass();
        if (fVar.f12480n > 0) {
            int i11 = Build.VERSION.SDK_INT;
            if (!this.f12493a.f12469a.d(f()) && !path.isConvex() && i11 < 29) {
                canvas.save();
                double d4 = 0;
                canvas.translate((int) (Math.sin(Math.toRadians(d4)) * this.f12493a.f12481o), (int) (Math.cos(Math.toRadians(d4)) * this.f12493a.f12481o));
                if (this.f12492I) {
                    RectF rectF2 = this.f12491H;
                    int width = (int) (rectF2.width() - getBounds().width());
                    int height = (int) (rectF2.height() - getBounds().height());
                    if (width < 0 || height < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap createBitmap = Bitmap.createBitmap((this.f12493a.f12480n * 2) + ((int) rectF2.width()) + width, (this.f12493a.f12480n * 2) + ((int) rectF2.height()) + height, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(createBitmap);
                    float f11 = (getBounds().left - this.f12493a.f12480n) - width;
                    float f12 = (getBounds().top - this.f12493a.f12480n) - height;
                    canvas2.translate(-f11, -f12);
                    c(canvas2);
                    canvas.drawBitmap(createBitmap, f11, f12, (Paint) null);
                    createBitmap.recycle();
                    canvas.restore();
                } else {
                    c(canvas);
                    canvas.restore();
                }
            }
        }
        f fVar2 = this.f12493a;
        Paint.Style style = fVar2.f12482p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            d(canvas, paint, path, fVar2.f12469a, f());
        }
        if (g()) {
            e(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public void e(Canvas canvas) {
        Paint paint = this.f12485B;
        Path path = this.f12500u;
        k kVar = this.f12505z;
        RectF rectF = this.f12502w;
        rectF.set(f());
        float strokeWidth = g() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        d(canvas, paint, path, kVar, rectF);
    }

    public final RectF f() {
        RectF rectF = this.f12501v;
        rectF.set(getBounds());
        return rectF;
    }

    public final boolean g() {
        Paint.Style style = this.f12493a.f12482p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f12485B.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f12493a.f12479k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f12493a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f12493a.getClass();
        if (this.f12493a.f12469a.d(f())) {
            outline.setRoundRect(getBounds(), this.f12493a.f12469a.f12522e.a(f()) * this.f12493a.f12477i);
            return;
        }
        RectF f9 = f();
        Path path = this.f12499t;
        a(f9, path);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            outline.setPath(path);
            return;
        }
        if (i9 >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f12493a.f12475g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f12503x;
        region.set(bounds);
        RectF f9 = f();
        Path path = this.f12499t;
        a(f9, path);
        Region region2 = this.f12504y;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final void h(Context context) {
        this.f12493a.f12470b = new C0443a(context);
        m();
    }

    public final void i(float f9) {
        f fVar = this.f12493a;
        if (fVar.m != f9) {
            fVar.m = f9;
            m();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f12497e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f12493a.f12473e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f12493a.getClass();
        ColorStateList colorStateList2 = this.f12493a.f12472d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f12493a.f12471c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final void j(ColorStateList colorStateList) {
        f fVar = this.f12493a;
        if (fVar.f12471c != colorStateList) {
            fVar.f12471c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean k(int[] iArr) {
        boolean z8;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f12493a.f12471c == null || color2 == (colorForState2 = this.f12493a.f12471c.getColorForState(iArr, (color2 = (paint2 = this.f12484A).getColor())))) {
            z8 = false;
        } else {
            paint2.setColor(colorForState2);
            z8 = true;
        }
        if (this.f12493a.f12472d == null || color == (colorForState = this.f12493a.f12472d.getColorForState(iArr, (color = (paint = this.f12485B).getColor())))) {
            return z8;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean l() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f12489F;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f12490G;
        f fVar = this.f12493a;
        ColorStateList colorStateList = fVar.f12473e;
        PorterDuff.Mode mode = fVar.f12474f;
        Paint paint = this.f12484A;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int b9 = b(color);
            porterDuffColorFilter = b9 != color ? new PorterDuffColorFilter(b9, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(b(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.f12489F = porterDuffColorFilter;
        this.f12493a.getClass();
        this.f12490G = null;
        this.f12493a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f12489F) && Objects.equals(porterDuffColorFilter3, this.f12490G)) ? false : true;
    }

    public final void m() {
        f fVar = this.f12493a;
        float f9 = fVar.m + 0.0f;
        fVar.f12480n = (int) Math.ceil(0.75f * f9);
        this.f12493a.f12481o = (int) Math.ceil(f9 * 0.25f);
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f12493a = new f(this.f12493a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f12497e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z8 = k(iArr) || l();
        if (z8) {
            invalidateSelf();
        }
        return z8;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        f fVar = this.f12493a;
        if (fVar.f12479k != i9) {
            fVar.f12479k = i9;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12493a.getClass();
        super.invalidateSelf();
    }

    @Override // i4.u
    public final void setShapeAppearanceModel(k kVar) {
        this.f12493a.f12469a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        setTintList(ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f12493a.f12473e = colorStateList;
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f12493a;
        if (fVar.f12474f != mode) {
            fVar.f12474f = mode;
            l();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i9, int i10) {
        this(k.b(context, attributeSet, i9, i10).a());
    }

    public g(k kVar) {
        this(new f(kVar));
    }

    public g(f fVar) {
        m0 m0Var;
        this.f12494b = new s[4];
        this.f12495c = new s[4];
        this.f12496d = new BitSet(8);
        this.f12498f = new Matrix();
        this.f12499t = new Path();
        this.f12500u = new Path();
        this.f12501v = new RectF();
        this.f12502w = new RectF();
        this.f12503x = new Region();
        this.f12504y = new Region();
        Paint paint = new Paint(1);
        this.f12484A = paint;
        Paint paint2 = new Paint(1);
        this.f12485B = paint2;
        this.f12486C = new C0782a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            m0Var = l.f12529a;
        } else {
            m0Var = new m0();
        }
        this.f12488E = m0Var;
        this.f12491H = new RectF();
        this.f12492I = true;
        this.f12493a = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        l();
        k(getState());
        this.f12487D = new C0363a(this, 13);
    }
}
