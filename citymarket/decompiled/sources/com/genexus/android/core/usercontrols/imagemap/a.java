package com.genexus.android.core.usercontrols.imagemap;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsoluteLayout;
import com.genexus.android.core.controls.grids.e;
import com.genexus.android.core.controls.j1;
import com.genexus.android.core.controls.y0;
import com.genexus.android.core.usercontrols.image.j;
import com.genexus.android.core.usercontrols.image.k;
import com.genexus.android.core.usercontrols.imagemap.c;
import d3.d;
import d4.o;
import g3.q;
import j5.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import k3.n;
import k3.w;
import r3.f;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class a extends AbsoluteLayout implements y0, d {

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f7485a;

    /* renamed from: b, reason: collision with root package name */
    private e f7486b;

    /* renamed from: c, reason: collision with root package name */
    private com.genexus.android.core.controls.grids.c f7487c;

    /* renamed from: d, reason: collision with root package name */
    private com.genexus.android.core.usercontrols.imagemap.b f7488d;

    /* renamed from: e, reason: collision with root package name */
    private HashMap f7489e;

    /* renamed from: f, reason: collision with root package name */
    private com.genexus.android.core.usercontrols.imagemap.c f7490f;

    /* renamed from: g, reason: collision with root package name */
    private f f7491g;

    /* renamed from: h, reason: collision with root package name */
    private C0119a f7492h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f7493i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f7494j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f7495k;

    /* renamed from: l, reason: collision with root package name */
    protected float f7496l;

    /* renamed from: m, reason: collision with root package name */
    boolean f7497m;

    /* renamed from: com.genexus.android.core.usercontrols.imagemap.a$a, reason: collision with other inner class name */
    private class C0119a implements c.a {

        /* renamed from: a, reason: collision with root package name */
        a f7498a;

        public C0119a(a aVar) {
            this.f7498a = aVar;
        }

        @Override // com.genexus.android.core.usercontrols.imagemap.c.a
        public void a() {
        }

        @Override // com.genexus.android.core.usercontrols.imagemap.c.a
        public void b(float f10) {
            int childCount = this.f7498a.getChildCount();
            if (childCount == 1) {
                return;
            }
            for (int i10 = 1; i10 < childCount; i10++) {
                View childAt = this.f7498a.getChildAt(i10);
                this.f7498a.s(childAt, f10);
                RectF rectF = (RectF) childAt.getTag(l.f29604p);
                RectF bitmapRect = a.this.f7490f.getBitmapRect();
                if (rectF != null && bitmapRect != null) {
                    float f11 = bitmapRect.left + (rectF.left * f10);
                    float f12 = bitmapRect.top + (rectF.top * f10);
                    childAt.setX(f11);
                    childAt.setY(f12);
                }
            }
        }

        @Override // com.genexus.android.core.usercontrols.imagemap.c.a
        public void c(double d10, double d11) {
            int childCount = this.f7498a.getChildCount();
            if (childCount == 1) {
                return;
            }
            for (int i10 = 1; i10 < childCount; i10++) {
                View childAt = this.f7498a.getChildAt(i10);
                childAt.setX(childAt.getX() + ((float) d10));
                childAt.setY(childAt.getY() + ((float) d11));
            }
        }
    }

    private class b implements k.d {

        /* renamed from: a, reason: collision with root package name */
        a f7500a;

        /* renamed from: b, reason: collision with root package name */
        Drawable f7501b = null;

        /* renamed from: com.genexus.android.core.usercontrols.imagemap.a$b$a, reason: collision with other inner class name */
        class RunnableC0120a implements Runnable {
            RunnableC0120a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f7500a.t();
            }
        }

        public b(a aVar) {
            this.f7500a = aVar;
        }

        private void b() {
            if (this.f7500a.f7494j) {
                a.this.post(new RunnableC0120a());
            }
        }

        @Override // com.genexus.android.core.usercontrols.image.k.d
        public void a(Drawable drawable) {
            if (drawable != null) {
                if (a.this.f7497m) {
                    this.f7500a.f7493i = true;
                    b();
                }
                a.this.f7497m = false;
            }
            Drawable drawable2 = this.f7501b;
            if (drawable2 != null) {
                if (drawable != null && !drawable2.equals(drawable)) {
                    g0.f34465j.b("imagen changed");
                    b();
                }
                if (drawable == null) {
                    return;
                }
            }
            this.f7501b = drawable;
        }
    }

    private static class c implements j.b {

        /* renamed from: a, reason: collision with root package name */
        a f7504a;

        public c(a aVar) {
            this.f7504a = aVar;
        }

        private void d(String str, int i10, int i11) {
            e3.a B = this.f7504a.f7485a.B(this.f7504a, str);
            if (B != null) {
                List R0 = B.R0();
                if (R0.size() == 2) {
                    String c10 = ((e3.b) R0.get(0)).c();
                    String c11 = ((e3.b) R0.get(1)).c();
                    this.f7504a.f7485a.z(c10, Integer.valueOf(i10));
                    this.f7504a.f7485a.z(c11, Integer.valueOf(i11));
                }
                this.f7504a.f7485a.y(this.f7504a, str);
            }
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void a(MotionEvent motionEvent) {
            View childAt = this.f7504a.getChildAt(0);
            if (childAt == null || childAt.getX() < 0.0f || childAt.getY() < 0.0f) {
                return;
            }
            childAt.getLocationOnScreen(new int[2]);
            int m10 = this.f7504a.m(Math.round(motionEvent.getRawX() - r2[0]), 'x');
            int m11 = this.f7504a.m(Math.round(motionEvent.getRawY() - r2[1]), 'y');
            if (m10 < 0 || m11 < 0) {
                return;
            }
            d("LongTap", m10, m11);
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void b(String str) {
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void c(MotionEvent motionEvent) {
            View view;
            int childCount = this.f7504a.getChildCount();
            if (childCount == 1) {
                return;
            }
            double d10 = Double.MAX_VALUE;
            int i10 = 1;
            while (true) {
                if (i10 >= childCount) {
                    view = null;
                    break;
                }
                view = this.f7504a.getChildAt(i10);
                if (view.getX() >= 0.0f && view.getY() >= 0.0f) {
                    view.getLocationOnScreen(new int[2]);
                    if (motionEvent.getRawX() > r6[0] && motionEvent.getRawX() < r6[0] + (view.getWidth() * view.getScaleX()) && motionEvent.getRawY() > r6[1] && motionEvent.getRawY() < r6[1] + (view.getHeight() * view.getScaleY())) {
                        float width = r6[0] + ((view.getWidth() * view.getScaleX()) / 2.0f);
                        float height = r6[1] + ((view.getHeight() * view.getScaleY()) / 2.0f);
                        double sqrt = Math.sqrt(((height - motionEvent.getRawY()) * (height - motionEvent.getRawY())) + ((width - motionEvent.getRawX()) * (width - motionEvent.getRawX())));
                        d10 = Math.min(d10, sqrt);
                        if (d10 == sqrt) {
                            break;
                        }
                    }
                }
                i10++;
            }
            if (view != null) {
                this.f7504a.getHelper().J((r3.b) view.getTag(l.f29603o));
            }
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void onDoubleTap() {
        }
    }

    public a(Context context, d5.c cVar, w wVar) {
        super(context);
        this.f7489e = new LinkedHashMap();
        this.f7493i = false;
        this.f7494j = false;
        this.f7495k = false;
        this.f7496l = 1.0f;
        this.f7497m = true;
        this.f7485a = cVar;
        setLayoutDefinition(wVar);
    }

    private float j(float f10) {
        return f10 * this.f7490f.getScaleRatio();
    }

    private float k(float f10) {
        return f10 / this.f7490f.getScaleRatio();
    }

    private void n(n nVar) {
        this.f7488d = new com.genexus.android.core.usercontrols.imagemap.b(getContext(), nVar);
        this.f7486b = new e(this, this.f7485a, nVar);
        com.genexus.android.core.usercontrols.imagemap.c cVar = new com.genexus.android.core.usercontrols.imagemap.c(getContext(), null);
        this.f7490f = cVar;
        cVar.setMaxZoom(5.0f);
        this.f7490f.setMinZoom(1.0f);
        C0119a c0119a = new C0119a(this);
        this.f7492h = c0119a;
        this.f7490f.h0(c0119a);
        this.f7490f.setTapListener(new c(this));
        this.f7490f.setOnBitmapChangedListener(new b(this));
        addView(this.f7490f, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
        g0.f34462g.n(getContext(), j1.a(this.f7490f), this.f7488d.m(), true);
    }

    private void q() {
        if (this.f7487c == null) {
            this.f7487c = new com.genexus.android.core.controls.grids.c(getContext(), this.f7486b, this.f7488d.e());
        }
    }

    private void setLayoutDefinition(w wVar) {
        n((n) wVar);
    }

    private void u(f fVar) {
        g0.f34465j.b("GxImageMap updateMap with data");
        RectF bitmapRect = this.f7490f.getBitmapRect();
        float currentScaleFactor = this.f7490f.getCurrentScaleFactor();
        int childCount = getChildCount();
        if (childCount > 1) {
            removeViews(1, childCount - 1);
        }
        float densityRatio = getDensityRatio();
        if (this.f7495k) {
            densityRatio = this.f7496l;
        }
        Iterator<E> it = fVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            float floatValue = Float.valueOf(bVar.k(this.f7488d.g())).floatValue() * densityRatio;
            float floatValue2 = Float.valueOf(bVar.k(this.f7488d.k())).floatValue() * densityRatio;
            String k10 = bVar.k(this.f7488d.j());
            String k11 = bVar.k(this.f7488d.l());
            String k12 = bVar.k(this.f7488d.h());
            String k13 = bVar.k(this.f7488d.i());
            if (!v.d(k11)) {
                k11 = k10;
            }
            if (!v.d(k12)) {
                k12 = k10;
            }
            float floatValue3 = Float.valueOf(k11).floatValue() * densityRatio;
            if (floatValue3 == 0.0f) {
                floatValue3 = Float.valueOf(k10).floatValue() * densityRatio;
            }
            float floatValue4 = Float.valueOf(k12).floatValue() * densityRatio;
            if (floatValue4 == 0.0f) {
                floatValue4 = Float.valueOf(k10).floatValue() * densityRatio;
            }
            float floatValue5 = v.d(k13) ? Float.valueOf(k13).floatValue() : 0.0f;
            float j10 = j(floatValue);
            float j11 = j(floatValue2);
            float j12 = j(floatValue3);
            float j13 = j(floatValue4);
            float f10 = (bitmapRect != null ? bitmapRect.left : 0.0f) + (j10 * currentScaleFactor);
            float f11 = (bitmapRect != null ? bitmapRect.top : 0.0f) + (j11 * currentScaleFactor);
            RectF rectF = bitmapRect;
            int i11 = (int) floatValue3;
            int i12 = (int) floatValue4;
            this.f7487c.s(i11, i12);
            float f12 = densityRatio;
            View view = this.f7487c.getView(i10, null, null);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setTag(l.f29604p, new RectF(j10, j11, j12, j13));
            view.setTag(l.f29603o, bVar);
            view.setLayoutParams(new AbsoluteLayout.LayoutParams(i11, i12, (int) f10, (int) f11));
            addView(view);
            s(view, currentScaleFactor);
            if (floatValue5 != 0.0f) {
                view.setPivotX(view.getWidth() / 2);
                view.setPivotY(view.getHeight() / 2);
                view.setRotation(-floatValue5);
            }
            i10++;
            bitmapRect = rectF;
            densityRatio = f12;
        }
        invalidate();
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        Drawable o10;
        if (!str.equalsIgnoreCase("Image") || (o10 = g0.f34462g.o(getContext(), bVar.l())) == null) {
            return;
        }
        this.f7490f.setImageDrawable(o10);
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(o oVar) {
        q();
        this.f7487c.t(oVar);
        this.f7491g = oVar.f();
        this.f7494j = true;
        if (this.f7493i) {
            t();
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        this.f7486b.V(aVar);
    }

    protected com.genexus.android.core.usercontrols.imagemap.c getControl() {
        return this.f7490f;
    }

    public float getDensityRatio() {
        int f10;
        if (!v.d(this.f7488d.m()) || this.f7495k || (f10 = g0.f34471p.f(this.f7488d.m(), "drawable")) == 0) {
            return 1.0f;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(getResources(), f10, options);
        return options.inTargetDensity / options.inDensity;
    }

    protected e getHelper() {
        return this.f7486b;
    }

    protected HashMap<List<String>, View> getItemsViews() {
        return this.f7489e;
    }

    public int m(float f10, char c10) {
        float densityRatio = getDensityRatio();
        if (this.f7495k) {
            densityRatio = this.f7496l;
        }
        RectF bitmapRect = this.f7490f.getBitmapRect();
        return (int) (k((f10 - (bitmapRect != null ? c10 == 'x' ? bitmapRect.left : bitmapRect.top : 0.0f)) / this.f7490f.getCurrentScaleFactor()) / densityRatio);
    }

    @Override // d3.d
    public /* synthetic */ q.b r(String str) {
        return d3.c.b(this, str);
    }

    protected void s(View view, float f10) {
        view.setScaleX(this.f7490f.getScaleRatio() * f10);
        view.setScaleY(f10 * this.f7490f.getScaleRatio());
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f7490f.setEnabled(z10);
    }

    public void t() {
        u(this.f7491g);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        float f10;
        if (!str.equalsIgnoreCase("SetBackgroundImage") || list.size() < 1) {
            return null;
        }
        String l10 = ((q.b) list.get(0)).l();
        if (l10.startsWith("./")) {
            l10 = b2.a.f5233a.t() + l10.substring(1);
        }
        if (l10.startsWith("gxblobdata://")) {
            l10 = b2.a.f5233a.t() + l10.substring(12);
        }
        g0.f34465j.b("change image to : " + l10);
        g0.f34462g.m(getContext(), j1.a(this.f7490f), l10, false, true);
        this.f7495k = true;
        int a10 = g0.f34471p.a(l10);
        if (a10 != 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(getResources(), a10, options);
            f10 = options.inTargetDensity / options.inDensity;
        } else {
            f10 = 1.0f;
        }
        this.f7496l = f10;
        return null;
    }
}
