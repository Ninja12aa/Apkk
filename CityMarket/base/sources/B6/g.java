package B6;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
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
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Paint f369x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.f[] f371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o.f[] f372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f383n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f384o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A6.a f385p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final a f386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m f387r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RectF f391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f392w;

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    public class a implements m.b {
        public a() {
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    public static class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public l f394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p260q6.a f395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f397d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f398e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PorterDuff.Mode f399f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Rect f400g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f401h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f402i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f403j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f404k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f405l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f406m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f407n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f408o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f409p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f410q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Paint.Style f411r;

        public b(@NonNull b bVar) {
            this.f396c = null;
            this.f397d = null;
            this.f398e = null;
            this.f399f = PorterDuff.Mode.SRC_IN;
            this.f400g = null;
            this.f401h = 1.0f;
            this.f402i = 1.0f;
            this.f404k = C2606t1.f25309c;
            this.f405l = 0.0f;
            this.f406m = 0.0f;
            this.f407n = 0;
            this.f408o = 0;
            this.f409p = 0;
            this.f410q = 0;
            this.f411r = Paint.Style.FILL_AND_STROKE;
            this.f394a = bVar.f394a;
            this.f395b = bVar.f395b;
            this.f403j = bVar.f403j;
            this.f396c = bVar.f396c;
            this.f397d = bVar.f397d;
            this.f399f = bVar.f399f;
            this.f398e = bVar.f398e;
            this.f404k = bVar.f404k;
            this.f401h = bVar.f401h;
            this.f409p = bVar.f409p;
            this.f407n = bVar.f407n;
            this.f402i = bVar.f402i;
            this.f405l = bVar.f405l;
            this.f406m = bVar.f406m;
            this.f408o = bVar.f408o;
            this.f410q = bVar.f410q;
            this.f411r = bVar.f411r;
            if (bVar.f400g != null) {
                this.f400g = new Rect(bVar.f400g);
            }
        }

        public b(@NonNull l lVar, p260q6.a aVar) {
            this.f396c = null;
            this.f397d = null;
            this.f398e = null;
            this.f399f = PorterDuff.Mode.SRC_IN;
            this.f400g = null;
            this.f401h = 1.0f;
            this.f402i = 1.0f;
            this.f404k = C2606t1.f25309c;
            this.f405l = 0.0f;
            this.f406m = 0.0f;
            this.f407n = 0;
            this.f408o = 0;
            this.f409p = 0;
            this.f410q = 0;
            this.f411r = Paint.Style.FILL_AND_STROKE;
            this.f394a = lVar;
            this.f395b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f374e = true;
            return gVar;
        }
    }

    static {
        Paint paint = new Paint(1);
        f369x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new l());
    }

    public g(@NonNull b bVar) {
        this.f371b = new o.f[4];
        this.f372c = new o.f[4];
        this.f373d = new BitSet(8);
        this.f375f = new Matrix();
        this.f376g = new Path();
        this.f377h = new Path();
        this.f378i = new RectF();
        this.f379j = new RectF();
        this.f380k = new Region();
        this.f381l = new Region();
        Paint paint = new Paint(1);
        this.f383n = paint;
        Paint paint2 = new Paint(1);
        this.f384o = paint2;
        this.f385p = new A6.a();
        this.f387r = Looper.getMainLooper().getThread() == Thread.currentThread() ? m.a.f452a : new m();
        this.f391v = new RectF();
        this.f392w = true;
        this.f370a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        v();
        u(getState());
        this.f386q = new a();
    }

    public g(@NonNull l lVar) {
        this(new b(lVar, null));
    }

    @Deprecated
    public g(@NonNull p pVar) {
        this((l) pVar);
    }

    public g(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this(l.b(context, attributeSet, i10, i11).a());
    }

    public final void b(@NonNull RectF rectF, @NonNull Path path) {
        b bVar = this.f370a;
        this.f387r.a(bVar.f394a, bVar.f402i, rectF, this.f386q, path);
        if (this.f370a.f401h != 1.0f) {
            Matrix matrix = this.f375f;
            matrix.reset();
            float f10 = this.f370a.f401h;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f391v, true);
    }

    public final int c(int i10) {
        b bVar = this.f370a;
        float f10 = bVar.f406m + 0.0f + bVar.f405l;
        p260q6.a aVar = bVar.f395b;
        return (aVar != null && aVar.f35200a && p318u0.a.d(i10, C2606t1.f25309c) == aVar.f35203d) ? aVar.a(i10, f10) : i10;
    }

    public final void d(@NonNull Canvas canvas) {
        if (this.f373d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i10 = this.f370a.f409p;
        Path path = this.f376g;
        A6.a aVar = this.f385p;
        if (i10 != 0) {
            canvas.drawPath(path, aVar.f139a);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            o.f fVar = this.f371b[i11];
            int i12 = this.f370a.f408o;
            Matrix matrix = o.f.f482b;
            fVar.a(matrix, aVar, i12, canvas);
            this.f372c[i11].a(matrix, aVar, this.f370a.f408o, canvas);
        }
        if (this.f392w) {
            b bVar = this.f370a;
            int iSin = (int) (Math.sin(Math.toRadians(bVar.f410q)) * ((double) bVar.f409p));
            int iH = h();
            canvas.translate(-iSin, -iH);
            canvas.drawPath(path, f369x);
            canvas.translate(iSin, iH);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00da  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:27:0x0104  */
    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int iWidth;
        Paint paint = this.f383n;
        paint.setColorFilter(this.f388s);
        int alpha = paint.getAlpha();
        int i10 = this.f370a.f404k;
        paint.setAlpha(((i10 + (i10 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f384o;
        paint2.setColorFilter(this.f389t);
        paint2.setStrokeWidth(this.f370a.f403j);
        int alpha2 = paint2.getAlpha();
        int i11 = this.f370a.f404k;
        paint2.setAlpha(((i11 + (i11 >>> 7)) * alpha2) >>> 8);
        boolean z10 = this.f374e;
        Path path = this.f376g;
        if (z10) {
            float strokeWidth = j() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            l lVar = this.f370a.f394a;
            h hVar = new h(this, -strokeWidth);
            lVar.getClass();
            l.b bVar = new l.b(lVar);
            bVar.f432e = hVar.a(lVar.f420e);
            bVar.f433f = hVar.a(lVar.f421f);
            bVar.f435h = hVar.a(lVar.f423h);
            bVar.f434g = hVar.a(lVar.f422g);
            l lVarA = bVar.a();
            this.f382m = lVarA;
            float f10 = this.f370a.f402i;
            RectF rectF = this.f379j;
            rectF.set(g());
            float strokeWidth2 = j() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth2, strokeWidth2);
            this.f387r.a(lVarA, f10, rectF, null, this.f377h);
            b(g(), path);
            this.f374e = false;
        }
        b bVar2 = this.f370a;
        int i12 = bVar2.f407n;
        if (i12 != 1 && bVar2.f408o > 0) {
            if (i12 != 2) {
                int i13 = Build.VERSION.SDK_INT;
                if (!l() && !path.isConvex() && i13 < 29) {
                    canvas.save();
                    b bVar3 = this.f370a;
                    canvas.translate((int) (Math.sin(Math.toRadians(bVar3.f410q)) * ((double) bVar3.f409p)), h());
                    if (!this.f392w) {
                        RectF rectF2 = this.f391v;
                        iWidth = (int) (rectF2.width() - getBounds().width());
                        int iHeight = (int) (rectF2.height() - getBounds().height());
                        if (iWidth >= 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f370a.f408o * 2) + ((int) rectF2.width()) + iWidth, (this.f370a.f408o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f11 = (getBounds().left - this.f370a.f408o) - iWidth;
                        float f12 = (getBounds().top - this.f370a.f408o) - iHeight;
                        canvas2.translate(-f11, -f12);
                        d(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f11, f12, (Paint) null);
                        bitmapCreateBitmap.recycle();
                        canvas.restore();
                    } else {
                        d(canvas);
                        canvas.restore();
                    }
                }
            } else {
                canvas.save();
                b bVar4 = this.f370a;
                canvas.translate((int) (Math.sin(Math.toRadians(bVar4.f410q)) * ((double) bVar4.f409p)), h());
                if (!this.f392w) {
                    RectF rectF3 = this.f391v;
                    iWidth = (int) (rectF3.width() - getBounds().width());
                    int iHeight2 = (int) (rectF3.height() - getBounds().height());
                    if (iWidth >= 0) {
                    }
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                d(canvas);
                canvas.restore();
            }
        }
        b bVar5 = this.f370a;
        Paint.Style style = bVar5.f411r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, bVar5.f394a, g());
        }
        if (j()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull l lVar, @NonNull RectF rectF) {
        if (!lVar.e(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = lVar.f421f.a(rectF) * this.f370a.f402i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(@NonNull Canvas canvas) {
        Paint paint = this.f384o;
        Path path = this.f377h;
        l lVar = this.f382m;
        RectF rectF = this.f379j;
        rectF.set(g());
        float strokeWidth = j() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, path, lVar, rectF);
    }

    @NonNull
    public final RectF g() {
        RectF rectF = this.f378i;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f370a.f404k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f370a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f370a.f407n == 2) {
            return;
        }
        if (l()) {
            outline.setRoundRect(getBounds(), i() * this.f370a.f402i);
        } else {
            RectF rectFG = g();
            Path path = this.f376g;
            b(rectFG, path);
            p244p6.b.b(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.f370a.f400g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f380k;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f376g;
        b(rectFG, path);
        Region region2 = this.f381l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final int h() {
        b bVar = this.f370a;
        return (int) (Math.cos(Math.toRadians(bVar.f410q)) * ((double) bVar.f409p));
    }

    public final float i() {
        return this.f370a.f394a.f420e.a(g());
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f374e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        if (!super.isStateful() && ((colorStateList = this.f370a.f398e) == null || !colorStateList.isStateful())) {
            this.f370a.getClass();
            ColorStateList colorStateList3 = this.f370a.f397d;
            if ((colorStateList3 == null || !colorStateList3.isStateful()) && ((colorStateList2 = this.f370a.f396c) == null || !colorStateList2.isStateful())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j() {
        Paint.Style style = this.f370a.f411r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f384o.getStrokeWidth() > 0.0f;
    }

    public final void k(Context context) {
        this.f370a.f395b = new p260q6.a(context);
        w();
    }

    public final boolean l() {
        return this.f370a.f394a.e(g());
    }

    public final void m(float f10) {
        b bVar = this.f370a;
        if (bVar.f406m != f10) {
            bVar.f406m = f10;
            w();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f370a = new b(this.f370a);
        return this;
    }

    public final void n(ColorStateList colorStateList) {
        b bVar = this.f370a;
        if (bVar.f396c != colorStateList) {
            bVar.f396c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void o(float f10) {
        b bVar = this.f370a;
        if (bVar.f402i != f10) {
            bVar.f402i = f10;
            this.f374e = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f374e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10 = u(iArr) || v();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public final void p(Paint.Style style) {
        this.f370a.f411r = style;
        super.invalidateSelf();
    }

    public final void q() {
        this.f385p.a(-12303292);
        this.f370a.getClass();
        super.invalidateSelf();
    }

    public final void r(int i10) {
        b bVar = this.f370a;
        if (bVar.f410q != i10) {
            bVar.f410q = i10;
            super.invalidateSelf();
        }
    }

    public final void s(int i10) {
        b bVar = this.f370a;
        if (bVar.f407n != i10) {
            bVar.f407n = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        b bVar = this.f370a;
        if (bVar.f404k != i10) {
            bVar.f404k = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f370a.getClass();
        super.invalidateSelf();
    }

    @Override // B6.q
    public final void setShapeAppearanceModel(@NonNull l lVar) {
        this.f370a.f394a = lVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f370a.f398e = colorStateList;
        v();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f370a;
        if (bVar.f399f != mode) {
            bVar.f399f = mode;
            v();
            super.invalidateSelf();
        }
    }

    public final void t(ColorStateList colorStateList) {
        b bVar = this.f370a;
        if (bVar.f397d != colorStateList) {
            bVar.f397d = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean u(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f370a.f396c == null || color2 == (colorForState2 = this.f370a.f396c.getColorForState(iArr, (color2 = (paint2 = this.f383n).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.f370a.f397d == null || color == (colorForState = this.f370a.f397d.getColorForState(iArr, (color = (paint = this.f384o).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean v() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f388s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f389t;
        b bVar = this.f370a;
        ColorStateList colorStateList = bVar.f398e;
        PorterDuff.Mode mode = bVar.f399f;
        Paint paint = this.f383n;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iC = c(color);
            this.f390u = iC;
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iC2 = c(colorStateList.getColorForState(getState(), 0));
            this.f390u = iC2;
            porterDuffColorFilter = new PorterDuffColorFilter(iC2, mode);
        }
        this.f388s = porterDuffColorFilter;
        this.f370a.getClass();
        this.f389t = null;
        this.f370a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f388s) && Objects.equals(porterDuffColorFilter3, this.f389t)) ? false : true;
    }

    public final void w() {
        b bVar = this.f370a;
        float f10 = bVar.f406m + 0.0f;
        bVar.f408o = (int) Math.ceil(0.75f * f10);
        this.f370a.f409p = (int) Math.ceil(f10 * 0.25f);
        v();
        super.invalidateSelf();
    }
}
