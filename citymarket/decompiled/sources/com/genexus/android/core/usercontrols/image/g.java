package com.genexus.android.core.usercontrols.image;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.z;
import g3.q;
import java.util.ArrayList;
import java.util.List;
import k3.w;
import n5.p;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class g extends z implements d3.g, d3.d {
    private int A;

    /* renamed from: g, reason: collision with root package name */
    private final h f7412g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f7413h;

    /* renamed from: i, reason: collision with root package name */
    private p3.j f7414i;

    /* renamed from: j, reason: collision with root package name */
    private f3.f f7415j;

    /* renamed from: k, reason: collision with root package name */
    private String f7416k;

    /* renamed from: l, reason: collision with root package name */
    private String f7417l;

    /* renamed from: m, reason: collision with root package name */
    private float f7418m;

    /* renamed from: n, reason: collision with root package name */
    private float f7419n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7420o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f7421p;

    /* renamed from: q, reason: collision with root package name */
    private Bitmap f7422q;

    /* renamed from: r, reason: collision with root package name */
    private Bitmap f7423r;

    /* renamed from: s, reason: collision with root package name */
    private Canvas f7424s;

    /* renamed from: t, reason: collision with root package name */
    private Path f7425t;

    /* renamed from: u, reason: collision with root package name */
    private Paint f7426u;

    /* renamed from: v, reason: collision with root package name */
    private Paint f7427v;

    /* renamed from: w, reason: collision with root package name */
    private Paint f7428w;

    /* renamed from: x, reason: collision with root package name */
    private Matrix f7429x;

    /* renamed from: y, reason: collision with root package name */
    private List f7430y;

    /* renamed from: z, reason: collision with root package name */
    private List f7431z;

    class a extends p.a {
        a() {
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Bitmap d() {
            return g0.f34462g.l(g.this.f7413h, g.this.f7417l);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(Bitmap bitmap) {
            super.h(bitmap);
            g.this.S(bitmap);
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f7433a;

        /* renamed from: b, reason: collision with root package name */
        final int f7434b;

        /* renamed from: c, reason: collision with root package name */
        final Path f7435c;

        b(int i10, int i11, Path path) {
            this.f7433a = i10;
            this.f7434b = i11;
            this.f7435c = path;
        }
    }

    public g(Context context, d5.c cVar, w wVar) {
        super(context, null);
        this.f7420o = false;
        this.f7421p = false;
        this.A = 0;
        this.f7413h = context;
        this.f7412g = new h(wVar);
        this.f7415j = f3.f.FIT;
        setWillNotDraw(false);
        V();
    }

    private void P() {
        this.f7430y.add(new b(T(this.f7412g.e()), g0.f34458c.f(this.f7412g.f()), this.f7425t));
        this.A = this.f7430y.size() == 1 ? 0 : this.A + 1;
        Q();
    }

    private void Q() {
        this.f7431z.clear();
    }

    private Bitmap R(boolean z10) {
        Bitmap bitmap;
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        if (z10 && (bitmap = this.f7423r) != null) {
            canvas.drawBitmap(bitmap, this.f7429x, this.f7428w);
        }
        for (b bVar : this.f7430y) {
            this.f7426u.setColor(bVar.f7433a);
            this.f7426u.setStrokeWidth(bVar.f7434b);
            canvas.drawPath(bVar.f7435c, this.f7426u);
        }
        return createBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(Bitmap bitmap) {
        this.f7423r = bitmap;
        this.f7422q = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        this.f7424s = new Canvas(this.f7422q);
        float width = this.f7423r.getWidth();
        float height = this.f7423r.getHeight();
        g0.f34465j.b("image size: " + height + "x" + width);
        g0.f34465j.b("control size: " + getHeight() + "x" + getWidth());
        f3.f fVar = this.f7415j;
        if (fVar == null || fVar == f3.f.TILE) {
            this.f7415j = f3.f.FIT;
        }
        n5.c.a(width, height, getWidth(), getHeight(), this.f7415j, 17, this.f7429x);
        this.f7421p = true;
        invalidate();
    }

    private void U() {
        if (this.f7431z.size() > 0) {
            this.f7430y.add((b) this.f7431z.get(r0.size() - 1));
            this.f7431z.remove(r0.size() - 1);
            this.A++;
            invalidate();
        }
    }

    private void V() {
        Paint paint;
        int T;
        Paint paint2;
        float f10;
        this.f7429x = new Matrix();
        this.f7431z = new ArrayList();
        this.f7430y = new ArrayList();
        this.f7425t = new Path();
        Paint paint3 = new Paint();
        this.f7427v = paint3;
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint();
        this.f7428w = paint4;
        paint4.setFilterBitmap(true);
        Paint paint5 = new Paint(4);
        this.f7426u = paint5;
        paint5.setAntiAlias(true);
        this.f7426u.setDither(true);
        this.f7426u.setStyle(Paint.Style.STROKE);
        this.f7426u.setStrokeJoin(Paint.Join.ROUND);
        this.f7426u.setStrokeCap(Paint.Cap.ROUND);
        this.f7426u.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        if (this.f7412g.e().isEmpty()) {
            paint = this.f7426u;
            T = 0;
        } else {
            paint = this.f7426u;
            T = T(this.f7412g.e());
        }
        paint.setColor(T);
        if (this.f7412g.f() == 0) {
            paint2 = this.f7426u;
            f10 = 3.0f;
        } else {
            paint2 = this.f7426u;
            f10 = g0.f34458c.f(this.f7412g.f());
        }
        paint2.setStrokeWidth(f10);
    }

    private void W(float f10, float f11) {
        float abs = Math.abs(f10 - this.f7418m);
        float abs2 = Math.abs(f11 - this.f7419n);
        if (abs >= 4.0f || abs2 >= 4.0f) {
            Path path = this.f7425t;
            float f12 = this.f7418m;
            float f13 = this.f7419n;
            path.quadTo(f12, f13, (f10 + f12) / 2.0f, (f11 + f13) / 2.0f);
            this.f7418m = f10;
            this.f7419n = f11;
        }
    }

    private void X(float f10, float f11) {
        Path path = new Path();
        this.f7425t = path;
        path.reset();
        this.f7425t.moveTo(f10, f11);
        P();
        this.f7418m = f10;
        this.f7419n = f11;
    }

    private void Y() {
        this.f7425t.lineTo(this.f7418m, this.f7419n);
    }

    private void Z() {
        if (this.f7430y.size() > 0) {
            this.f7431z.add((b) this.f7430y.get(this.A));
            this.f7430y.remove(this.A);
            this.A--;
            this.f7420o = true;
            invalidate();
        }
    }

    private void setTraceColor(String str) {
        this.f7412g.g(str);
        this.f7426u.setColor(T(str));
    }

    private void setTraceThickness(int i10) {
        this.f7412g.h(i10);
        this.f7426u.setStrokeWidth(g0.f34458c.f(i10));
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        str.hashCode();
        if (str.equals("TraceColor")) {
            setTraceColor(bVar.l());
            return;
        }
        if (str.equals("TraceThickness")) {
            setTraceThickness(bVar.h());
            return;
        }
        g0.f34465j.t("SDImageAnnotations", "Unsupported property: " + str);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f7414i = jVar;
        f3.f u12 = jVar.u1();
        this.f7415j = u12;
        setImageScaleType(u12);
    }

    int T(String str) {
        return Color.parseColor(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return this.f7416k;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return this.f7417l;
    }

    @Override // com.genexus.android.core.controls.z, g4.k, com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f7414i;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        if (this.f7420o) {
            this.f7424s.drawPaint(this.f7427v);
            this.f7420o = false;
            if (this.f7423r != null) {
                this.f7421p = true;
            }
        }
        if (this.f7421p) {
            this.f7424s.drawBitmap(this.f7423r, this.f7429x, this.f7428w);
            this.f7421p = false;
        }
        for (b bVar : this.f7430y) {
            this.f7426u.setColor(bVar.f7433a);
            this.f7426u.setStrokeWidth(bVar.f7434b);
            this.f7424s.drawPath(bVar.f7435c, this.f7426u);
        }
        canvas.drawBitmap(this.f7422q, 0.0f, 0.0f, this.f7426u);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        this.f7422q = createBitmap;
        S(createBitmap);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            X(x10, y10);
        } else {
            if (action != 1) {
                if (action == 2) {
                    W(x10, y10);
                }
                return true;
            }
            Y();
        }
        invalidate();
        return true;
    }

    @Override // d3.d
    public q.b r(String str) {
        str.hashCode();
        if (str.equals("TraceColor")) {
            return q.b.G(this.f7412g.e());
        }
        if (str.equals("TraceThickness")) {
            return q.b.E(this.f7412g.f());
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        this.f7416k = str;
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.f7417l = str;
        if (v.d(str)) {
            p.f(new a());
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    @Override // d3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q.b z(String str, List list) {
        Bitmap bitmap;
        String str2;
        str.hashCode();
        switch (str) {
            case "getannotatedimage":
                if (this.f7430y.isEmpty()) {
                    str2 = this.f7417l;
                    return q.b.G(str2);
                }
                bitmap = R(true);
                if (bitmap == null) {
                    return null;
                }
                str2 = "file://" + n5.f.n(this.f7413h, bitmap, "transformations", null, "");
                return q.b.G(str2);
            case "Redo":
                U();
                bitmap = null;
                if (bitmap == null) {
                }
                break;
            case "Undo":
                Z();
                bitmap = null;
                if (bitmap == null) {
                }
                break;
            case "getannotations":
                if (this.f7430y.isEmpty()) {
                    return q.b.G("");
                }
                bitmap = R(false);
                if (bitmap == null) {
                }
                break;
            default:
                bitmap = null;
                if (bitmap == null) {
                }
                break;
        }
    }
}
