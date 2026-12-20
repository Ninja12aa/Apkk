package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k1.a0;
import k1.d0;
import k1.f0;
import k1.u;
import k1.x;
import u1.v;

/* loaded from: classes.dex */
public class o extends Drawable implements Drawable.Callback, Animatable {
    private static final Executor O = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new w1.g());
    private RectF A;
    private Paint B;
    private Rect C;
    private Rect D;
    private RectF E;
    private RectF F;
    private Matrix G;
    private Matrix H;
    private k1.a I;
    private final ValueAnimator.AnimatorUpdateListener J;
    private final Semaphore K;
    private final Runnable L;
    private float M;
    private boolean N;

    /* renamed from: a, reason: collision with root package name */
    private k1.i f6094a;

    /* renamed from: b, reason: collision with root package name */
    private final w1.i f6095b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6096c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6097d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6098e;

    /* renamed from: f, reason: collision with root package name */
    private b f6099f;

    /* renamed from: g, reason: collision with root package name */
    private final ArrayList f6100g;

    /* renamed from: h, reason: collision with root package name */
    private o1.b f6101h;

    /* renamed from: i, reason: collision with root package name */
    private String f6102i;

    /* renamed from: j, reason: collision with root package name */
    private o1.a f6103j;

    /* renamed from: k, reason: collision with root package name */
    private Map f6104k;

    /* renamed from: l, reason: collision with root package name */
    String f6105l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6106m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f6107n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6108o;

    /* renamed from: p, reason: collision with root package name */
    private s1.c f6109p;

    /* renamed from: q, reason: collision with root package name */
    private int f6110q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6111r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f6112s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f6113t;

    /* renamed from: u, reason: collision with root package name */
    private d0 f6114u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f6115v;

    /* renamed from: w, reason: collision with root package name */
    private final Matrix f6116w;

    /* renamed from: x, reason: collision with root package name */
    private Bitmap f6117x;

    /* renamed from: y, reason: collision with root package name */
    private Canvas f6118y;

    /* renamed from: z, reason: collision with root package name */
    private Rect f6119z;

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        void a(k1.i iVar);
    }

    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    public o() {
        w1.i iVar = new w1.i();
        this.f6095b = iVar;
        this.f6096c = true;
        this.f6097d = false;
        this.f6098e = false;
        this.f6099f = b.NONE;
        this.f6100g = new ArrayList();
        this.f6107n = false;
        this.f6108o = true;
        this.f6110q = j3.f23711c;
        this.f6114u = d0.AUTOMATIC;
        this.f6115v = false;
        this.f6116w = new Matrix();
        this.I = k1.a.AUTOMATIC;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: k1.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.airbnb.lottie.o.this.e0(valueAnimator);
            }
        };
        this.J = animatorUpdateListener;
        this.K = new Semaphore(1);
        this.L = new Runnable() { // from class: k1.t
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.o.this.f0();
            }
        };
        this.M = -3.4028235E38f;
        this.N = false;
        iVar.addUpdateListener(animatorUpdateListener);
    }

    private void B(int i10, int i11) {
        Bitmap createBitmap;
        Bitmap bitmap = this.f6117x;
        if (bitmap == null || bitmap.getWidth() < i10 || this.f6117x.getHeight() < i11) {
            createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        } else if (this.f6117x.getWidth() <= i10 && this.f6117x.getHeight() <= i11) {
            return;
        } else {
            createBitmap = Bitmap.createBitmap(this.f6117x, 0, 0, i10, i11);
        }
        this.f6117x = createBitmap;
        this.f6118y.setBitmap(createBitmap);
        this.N = true;
    }

    private void C() {
        if (this.f6118y != null) {
            return;
        }
        this.f6118y = new Canvas();
        this.F = new RectF();
        this.G = new Matrix();
        this.H = new Matrix();
        this.f6119z = new Rect();
        this.A = new RectF();
        this.B = new l1.a();
        this.C = new Rect();
        this.D = new Rect();
        this.E = new RectF();
    }

    private Context I() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private o1.a J() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f6103j == null) {
            o1.a aVar = new o1.a(getCallback(), null);
            this.f6103j = aVar;
            String str = this.f6105l;
            if (str != null) {
                aVar.c(str);
            }
        }
        return this.f6103j;
    }

    private o1.b L() {
        o1.b bVar = this.f6101h;
        if (bVar != null && !bVar.b(I())) {
            this.f6101h = null;
        }
        if (this.f6101h == null) {
            this.f6101h = new o1.b(getCallback(), this.f6102i, null, this.f6094a.j());
        }
        return this.f6101h;
    }

    private boolean Z() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r0).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(p1.e eVar, Object obj, x1.c cVar, k1.i iVar) {
        q(eVar, obj, cVar);
    }

    private boolean d1() {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            return false;
        }
        float f10 = this.M;
        float j10 = this.f6095b.j();
        this.M = j10;
        return Math.abs(j10 - f10) * iVar.d() >= 50.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(ValueAnimator valueAnimator) {
        if (E()) {
            invalidateSelf();
            return;
        }
        s1.c cVar = this.f6109p;
        if (cVar != null) {
            cVar.L(this.f6095b.j());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0() {
        s1.c cVar = this.f6109p;
        if (cVar == null) {
            return;
        }
        try {
            this.K.acquire();
            cVar.L(this.f6095b.j());
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            this.K.release();
            throw th;
        }
        this.K.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(k1.i iVar) {
        t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(k1.i iVar) {
        w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(int i10, k1.i iVar) {
        F0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(int i10, k1.i iVar) {
        K0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(String str, k1.i iVar) {
        L0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(float f10, k1.i iVar) {
        M0(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(String str, k1.i iVar) {
        O0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(int i10, int i11, k1.i iVar) {
        N0(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(int i10, k1.i iVar) {
        P0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(String str, k1.i iVar) {
        Q0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(float f10, k1.i iVar) {
        R0(f10);
    }

    private boolean r() {
        return this.f6096c || this.f6097d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(float f10, k1.i iVar) {
        U0(f10);
    }

    private void s() {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            return;
        }
        s1.c cVar = new s1.c(this, v.a(iVar), iVar.k(), iVar);
        this.f6109p = cVar;
        if (this.f6112s) {
            cVar.J(true);
        }
        this.f6109p.P(this.f6108o);
    }

    private void u() {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            return;
        }
        this.f6115v = this.f6114u.b(Build.VERSION.SDK_INT, iVar.q(), iVar.m());
    }

    private void u0(Canvas canvas, s1.c cVar) {
        if (this.f6094a == null || cVar == null) {
            return;
        }
        C();
        canvas.getMatrix(this.G);
        canvas.getClipBounds(this.f6119z);
        v(this.f6119z, this.A);
        this.G.mapRect(this.A);
        w(this.A, this.f6119z);
        if (this.f6108o) {
            this.F.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.c(this.F, null, false);
        }
        this.G.mapRect(this.F);
        Rect bounds = getBounds();
        float width = bounds.width() / getIntrinsicWidth();
        float height = bounds.height() / getIntrinsicHeight();
        x0(this.F, width, height);
        if (!Z()) {
            RectF rectF = this.F;
            Rect rect = this.f6119z;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int ceil = (int) Math.ceil(this.F.width());
        int ceil2 = (int) Math.ceil(this.F.height());
        if (ceil == 0 || ceil2 == 0) {
            return;
        }
        B(ceil, ceil2);
        if (this.N) {
            this.f6116w.set(this.G);
            this.f6116w.preScale(width, height);
            Matrix matrix = this.f6116w;
            RectF rectF2 = this.F;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f6117x.eraseColor(0);
            cVar.f(this.f6118y, this.f6116w, this.f6110q);
            this.G.invert(this.H);
            this.H.mapRect(this.E, this.F);
            w(this.E, this.D);
        }
        this.C.set(0, 0, ceil, ceil2);
        canvas.drawBitmap(this.f6117x, this.C, this.D, this.B);
    }

    private void v(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void w(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void x(Canvas canvas) {
        s1.c cVar = this.f6109p;
        k1.i iVar = this.f6094a;
        if (cVar == null || iVar == null) {
            return;
        }
        this.f6116w.reset();
        if (!getBounds().isEmpty()) {
            this.f6116w.preScale(r2.width() / iVar.b().width(), r2.height() / iVar.b().height());
            this.f6116w.preTranslate(r2.left, r2.top);
        }
        cVar.f(canvas, this.f6116w, this.f6110q);
    }

    private void x0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    public void A() {
        this.f6100g.clear();
        this.f6095b.i();
        if (isVisible()) {
            return;
        }
        this.f6099f = b.NONE;
    }

    public void A0(boolean z10) {
        if (z10 != this.f6108o) {
            this.f6108o = z10;
            s1.c cVar = this.f6109p;
            if (cVar != null) {
                cVar.P(z10);
            }
            invalidateSelf();
        }
    }

    public boolean B0(k1.i iVar) {
        if (this.f6094a == iVar) {
            return false;
        }
        this.N = true;
        t();
        this.f6094a = iVar;
        s();
        this.f6095b.x(iVar);
        U0(this.f6095b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f6100g).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.a(iVar);
            }
            it.remove();
        }
        this.f6100g.clear();
        iVar.v(this.f6111r);
        u();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void C0(String str) {
        this.f6105l = str;
        o1.a J = J();
        if (J != null) {
            J.c(str);
        }
    }

    public k1.a D() {
        return this.I;
    }

    public void D0(k1.b bVar) {
        o1.a aVar = this.f6103j;
        if (aVar != null) {
            aVar.d(bVar);
        }
    }

    public boolean E() {
        return this.I == k1.a.ENABLED;
    }

    public void E0(Map map) {
        if (map == this.f6104k) {
            return;
        }
        this.f6104k = map;
        invalidateSelf();
    }

    public Bitmap F(String str) {
        o1.b L = L();
        if (L != null) {
            return L.a(str);
        }
        return null;
    }

    public void F0(final int i10) {
        if (this.f6094a == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.d
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.i0(i10, iVar);
                }
            });
        } else {
            this.f6095b.y(i10);
        }
    }

    public boolean G() {
        return this.f6108o;
    }

    public void G0(boolean z10) {
        this.f6097d = z10;
    }

    public k1.i H() {
        return this.f6094a;
    }

    public void H0(k1.c cVar) {
        o1.b bVar = this.f6101h;
        if (bVar != null) {
            bVar.d(cVar);
        }
    }

    public void I0(String str) {
        this.f6102i = str;
    }

    public void J0(boolean z10) {
        this.f6107n = z10;
    }

    public int K() {
        return (int) this.f6095b.k();
    }

    public void K0(final int i10) {
        if (this.f6094a == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.j
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.j0(i10, iVar);
                }
            });
        } else {
            this.f6095b.z(i10 + 0.99f);
        }
    }

    public void L0(final String str) {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar2) {
                    o.this.k0(str, iVar2);
                }
            });
            return;
        }
        p1.h l10 = iVar.l(str);
        if (l10 != null) {
            K0((int) (l10.f32555b + l10.f32556c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public String M() {
        return this.f6102i;
    }

    public void M0(final float f10) {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.b
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar2) {
                    o.this.l0(f10, iVar2);
                }
            });
        } else {
            this.f6095b.z(w1.k.i(iVar.p(), this.f6094a.f(), f10));
        }
    }

    public u N(String str) {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            return null;
        }
        return (u) iVar.j().get(str);
    }

    public void N0(final int i10, final int i11) {
        if (this.f6094a == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.f
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.n0(i10, i11, iVar);
                }
            });
        } else {
            this.f6095b.A(i10, i11 + 0.99f);
        }
    }

    public boolean O() {
        return this.f6107n;
    }

    public void O0(final String str) {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.e
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar2) {
                    o.this.m0(str, iVar2);
                }
            });
            return;
        }
        p1.h l10 = iVar.l(str);
        if (l10 != null) {
            int i10 = (int) l10.f32555b;
            N0(i10, ((int) l10.f32556c) + i10);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public float P() {
        return this.f6095b.m();
    }

    public void P0(final int i10) {
        if (this.f6094a == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.h
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.o0(i10, iVar);
                }
            });
        } else {
            this.f6095b.B(i10);
        }
    }

    public float Q() {
        return this.f6095b.n();
    }

    public void Q0(final String str) {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar2) {
                    o.this.p0(str, iVar2);
                }
            });
            return;
        }
        p1.h l10 = iVar.l(str);
        if (l10 != null) {
            P0((int) l10.f32555b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public a0 R() {
        k1.i iVar = this.f6094a;
        if (iVar != null) {
            return iVar.n();
        }
        return null;
    }

    public void R0(final float f10) {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.i
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar2) {
                    o.this.q0(f10, iVar2);
                }
            });
        } else {
            P0((int) w1.k.i(iVar.p(), this.f6094a.f(), f10));
        }
    }

    public float S() {
        return this.f6095b.j();
    }

    public void S0(boolean z10) {
        if (this.f6112s == z10) {
            return;
        }
        this.f6112s = z10;
        s1.c cVar = this.f6109p;
        if (cVar != null) {
            cVar.J(z10);
        }
    }

    public d0 T() {
        return this.f6115v ? d0.SOFTWARE : d0.HARDWARE;
    }

    public void T0(boolean z10) {
        this.f6111r = z10;
        k1.i iVar = this.f6094a;
        if (iVar != null) {
            iVar.v(z10);
        }
    }

    public int U() {
        return this.f6095b.getRepeatCount();
    }

    public void U0(final float f10) {
        if (this.f6094a == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.g
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.r0(f10, iVar);
                }
            });
            return;
        }
        k1.e.b("Drawable#setProgress");
        this.f6095b.y(this.f6094a.h(f10));
        k1.e.c("Drawable#setProgress");
    }

    public int V() {
        return this.f6095b.getRepeatMode();
    }

    public void V0(d0 d0Var) {
        this.f6114u = d0Var;
        u();
    }

    public float W() {
        return this.f6095b.o();
    }

    public void W0(int i10) {
        this.f6095b.setRepeatCount(i10);
    }

    public f0 X() {
        return null;
    }

    public void X0(int i10) {
        this.f6095b.setRepeatMode(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r0.containsKey(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Typeface Y(p1.c cVar) {
        Map map = this.f6104k;
        if (map != null) {
            String a10 = cVar.a();
            if (!map.containsKey(a10)) {
                a10 = cVar.b();
                if (!map.containsKey(a10)) {
                    a10 = cVar.a() + "-" + cVar.c();
                }
            }
            return (Typeface) map.get(a10);
        }
        o1.a J = J();
        if (J != null) {
            return J.b(cVar);
        }
        return null;
    }

    public void Y0(boolean z10) {
        this.f6098e = z10;
    }

    public void Z0(float f10) {
        this.f6095b.C(f10);
    }

    public boolean a0() {
        w1.i iVar = this.f6095b;
        if (iVar == null) {
            return false;
        }
        return iVar.isRunning();
    }

    public void a1(Boolean bool) {
        this.f6096c = bool.booleanValue();
    }

    boolean b0() {
        if (isVisible()) {
            return this.f6095b.isRunning();
        }
        b bVar = this.f6099f;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    public void b1(f0 f0Var) {
    }

    public boolean c0() {
        return this.f6113t;
    }

    public void c1(boolean z10) {
        this.f6095b.D(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        s1.c cVar = this.f6109p;
        if (cVar == null) {
            return;
        }
        boolean E = E();
        if (E) {
            try {
                this.K.acquire();
            } catch (InterruptedException unused) {
                k1.e.c("Drawable#draw");
                if (!E) {
                    return;
                }
                this.K.release();
                if (cVar.O() == this.f6095b.j()) {
                    return;
                }
            } catch (Throwable th) {
                k1.e.c("Drawable#draw");
                if (E) {
                    this.K.release();
                    if (cVar.O() != this.f6095b.j()) {
                        O.execute(this.L);
                    }
                }
                throw th;
            }
        }
        k1.e.b("Drawable#draw");
        if (E && d1()) {
            U0(this.f6095b.j());
        }
        if (this.f6098e) {
            try {
                if (this.f6115v) {
                    u0(canvas, cVar);
                } else {
                    x(canvas);
                }
            } catch (Throwable th2) {
                w1.f.b("Lottie crashed in draw!", th2);
            }
        } else if (this.f6115v) {
            u0(canvas, cVar);
        } else {
            x(canvas);
        }
        this.N = false;
        k1.e.c("Drawable#draw");
        if (E) {
            this.K.release();
            if (cVar.O() == this.f6095b.j()) {
                return;
            }
            O.execute(this.L);
        }
    }

    public boolean e1() {
        return this.f6104k == null && this.f6094a.c().k() > 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f6110q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            return -1;
        }
        return iVar.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        k1.i iVar = this.f6094a;
        if (iVar == null) {
            return -1;
        }
        return iVar.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.N) {
            return;
        }
        this.N = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return a0();
    }

    public void p(Animator.AnimatorListener animatorListener) {
        this.f6095b.addListener(animatorListener);
    }

    public void q(final p1.e eVar, final Object obj, final x1.c cVar) {
        s1.c cVar2 = this.f6109p;
        if (cVar2 == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.d0(eVar, obj, cVar, iVar);
                }
            });
            return;
        }
        if (eVar == p1.e.f32549c) {
            cVar2.g(obj, cVar);
        } else if (eVar.d() != null) {
            eVar.d().g(obj, cVar);
        } else {
            List v02 = v0(eVar);
            for (int i10 = 0; i10 < v02.size(); i10++) {
                ((p1.e) v02.get(i10)).d().g(obj, cVar);
            }
            if (!(!v02.isEmpty())) {
                return;
            }
        }
        invalidateSelf();
        if (obj == x.E) {
            U0(S());
        }
    }

    public void s0() {
        this.f6100g.clear();
        this.f6095b.q();
        if (isVisible()) {
            return;
        }
        this.f6099f = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f6110q = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        w1.f.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        b bVar;
        boolean z12 = !isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            b bVar2 = this.f6099f;
            if (bVar2 == b.PLAY) {
                t0();
            } else if (bVar2 == b.RESUME) {
                w0();
            }
        } else {
            if (this.f6095b.isRunning()) {
                s0();
                bVar = b.RESUME;
            } else if (!z12) {
                bVar = b.NONE;
            }
            this.f6099f = bVar;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        t0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        A();
    }

    public void t() {
        if (this.f6095b.isRunning()) {
            this.f6095b.cancel();
            if (!isVisible()) {
                this.f6099f = b.NONE;
            }
        }
        this.f6094a = null;
        this.f6109p = null;
        this.f6101h = null;
        this.M = -3.4028235E38f;
        this.f6095b.h();
        invalidateSelf();
    }

    public void t0() {
        b bVar;
        if (this.f6109p == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.c
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.g0(iVar);
                }
            });
            return;
        }
        u();
        if (r() || U() == 0) {
            if (isVisible()) {
                this.f6095b.r();
                bVar = b.NONE;
            } else {
                bVar = b.PLAY;
            }
            this.f6099f = bVar;
        }
        if (r()) {
            return;
        }
        F0((int) (W() < 0.0f ? Q() : P()));
        this.f6095b.i();
        if (isVisible()) {
            return;
        }
        this.f6099f = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public List v0(p1.e eVar) {
        if (this.f6109p == null) {
            w1.f.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f6109p.e(eVar, 0, arrayList, new p1.e(new String[0]));
        return arrayList;
    }

    public void w0() {
        b bVar;
        if (this.f6109p == null) {
            this.f6100g.add(new a() { // from class: com.airbnb.lottie.k
                @Override // com.airbnb.lottie.o.a
                public final void a(k1.i iVar) {
                    o.this.h0(iVar);
                }
            });
            return;
        }
        u();
        if (r() || U() == 0) {
            if (isVisible()) {
                this.f6095b.v();
                bVar = b.NONE;
            } else {
                bVar = b.RESUME;
            }
            this.f6099f = bVar;
        }
        if (r()) {
            return;
        }
        F0((int) (W() < 0.0f ? Q() : P()));
        this.f6095b.i();
        if (isVisible()) {
            return;
        }
        this.f6099f = b.NONE;
    }

    public void y(boolean z10) {
        if (this.f6106m == z10) {
            return;
        }
        this.f6106m = z10;
        if (this.f6094a != null) {
            s();
        }
    }

    public void y0(boolean z10) {
        this.f6113t = z10;
    }

    public boolean z() {
        return this.f6106m;
    }

    public void z0(k1.a aVar) {
        this.I = aVar;
    }
}
