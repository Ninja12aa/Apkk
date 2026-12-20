package com.onesignal;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.customview.widget.c;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;

/* loaded from: classes3.dex */
class q extends RelativeLayout {

    /* renamed from: e, reason: collision with root package name */
    private static final int f25449e = s3.b(28);

    /* renamed from: f, reason: collision with root package name */
    private static final int f25450f = s3.b(64);

    /* renamed from: a, reason: collision with root package name */
    private b f25451a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.customview.widget.c f25452b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25453c;

    /* renamed from: d, reason: collision with root package name */
    private c f25454d;

    class a extends c.AbstractC0046c {

        /* renamed from: a, reason: collision with root package name */
        private int f25455a;

        a() {
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public int clampViewPositionHorizontal(View view, int i10, int i11) {
            return q.this.f25454d.f25460d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (r2 < r0.f25456b.f25454d.f25458b) goto L4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x006c, code lost:
        
            return r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        
            if (r2 > r0.f25456b.f25454d.f25458b) goto L4;
         */
        @Override // androidx.customview.widget.c.AbstractC0046c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int clampViewPositionVertical(View view, int i10, int i11) {
            if (!q.this.f25454d.f25464h) {
                this.f25455a = i10;
                if (q.this.f25454d.f25463g == 1) {
                    if (i10 >= q.this.f25454d.f25459c && q.this.f25451a != null) {
                        q.this.f25451a.a();
                    }
                } else if (i10 <= q.this.f25454d.f25459c && q.this.f25451a != null) {
                    q.this.f25451a.a();
                }
            }
            return q.this.f25454d.f25458b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x004d, code lost:
        
            if (r2.f25456b.f25451a != null) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
        
            r2.f25456b.f25451a.onDismiss();
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x008b, code lost:
        
            if (r2.f25456b.f25451a != null) goto L12;
         */
        @Override // androidx.customview.widget.c.AbstractC0046c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onViewReleased(View view, float f10, float f11) {
            int i10 = q.this.f25454d.f25458b;
            if (!q.this.f25453c) {
                if (q.this.f25454d.f25463g == 1) {
                    if (this.f25455a > q.this.f25454d.f25467k || f11 > q.this.f25454d.f25465i) {
                        i10 = q.this.f25454d.f25466j;
                        q.this.f25453c = true;
                    }
                } else if (this.f25455a < q.this.f25454d.f25467k || f11 < q.this.f25454d.f25465i) {
                    i10 = q.this.f25454d.f25466j;
                    q.this.f25453c = true;
                }
            }
            if (q.this.f25452b.M(q.this.f25454d.f25460d, i10)) {
                androidx.core.view.k0.j0(q.this);
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public boolean tryCaptureView(View view, int i10) {
            return true;
        }
    }

    interface b {
        void a();

        void b();

        void onDismiss();
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        int f25457a;

        /* renamed from: b, reason: collision with root package name */
        int f25458b;

        /* renamed from: c, reason: collision with root package name */
        int f25459c;

        /* renamed from: d, reason: collision with root package name */
        int f25460d;

        /* renamed from: e, reason: collision with root package name */
        int f25461e;

        /* renamed from: f, reason: collision with root package name */
        int f25462f;

        /* renamed from: g, reason: collision with root package name */
        int f25463g;

        /* renamed from: h, reason: collision with root package name */
        boolean f25464h;

        /* renamed from: i, reason: collision with root package name */
        private int f25465i;

        /* renamed from: j, reason: collision with root package name */
        private int f25466j;

        /* renamed from: k, reason: collision with root package name */
        private int f25467k;

        c() {
        }
    }

    public q(Context context) {
        super(context);
        setClipChildren(false);
        f();
    }

    private void f() {
        this.f25452b = androidx.customview.widget.c.n(this, 1.0f, new a());
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f25452b.m(true)) {
            androidx.core.view.k0.j0(this);
        }
    }

    public void g() {
        this.f25453c = true;
        this.f25452b.O(this, getLeft(), this.f25454d.f25466j);
        androidx.core.view.k0.j0(this);
    }

    void h(b bVar) {
        this.f25451a = bVar;
    }

    void i(c cVar) {
        int i10;
        this.f25454d = cVar;
        cVar.f25466j = cVar.f25462f + cVar.f25457a + ((Resources.getSystem().getDisplayMetrics().heightPixels - cVar.f25462f) - cVar.f25457a) + f25450f;
        cVar.f25465i = s3.b(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
        if (cVar.f25463g == 0) {
            cVar.f25466j = (-cVar.f25462f) - f25449e;
            cVar.f25465i = -cVar.f25465i;
            i10 = cVar.f25466j / 3;
        } else {
            i10 = (cVar.f25462f / 3) + (cVar.f25458b * 2);
        }
        cVar.f25467k = i10;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (this.f25453c) {
            return true;
        }
        int action = motionEvent.getAction();
        if ((action == 0 || action == 5) && (bVar = this.f25451a) != null) {
            bVar.b();
        }
        this.f25452b.E(motionEvent);
        return false;
    }
}
