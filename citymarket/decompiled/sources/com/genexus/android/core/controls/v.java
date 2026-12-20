package com.genexus.android.core.controls;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import d5.f;

/* loaded from: classes.dex */
public class v {

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f7032e = {"Tap", "LongTap"};

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f7033f = {"DoubleTap", "Swipe", "SwipeLeft", "SwipeRight", "SwipeUp", "SwipeDown", "Drag"};

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f7034a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7035b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7036c;

    /* renamed from: d, reason: collision with root package name */
    private final double f7037d;

    private class b implements View.OnClickListener, View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final View f7038a;

        private b(View view) {
            this.f7038a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v.this.f7034a.y(this.f7038a, "Tap");
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            v.this.f7034a.y(this.f7038a, "LongTap");
            return true;
        }
    }

    private class c extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        private final View f7040a;

        /* renamed from: b, reason: collision with root package name */
        private final GestureDetector f7041b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f7042c;

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Point f7044a;

            a(Point point) {
                this.f7044a = point;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.f(v.this.f7034a, c.this.f7040a, this.f7044a);
            }
        }

        class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f7046a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d5.c f7047b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Point f7048c;

            class a implements Runnable {
                a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    p3.j themeClass;
                    p3.j X1;
                    g1 g1Var = (g1) n5.d.a(g1.class, b.this.f7046a);
                    if (g1Var != null && (themeClass = g1Var.getThemeClass()) != null && (X1 = themeClass.X1()) != null) {
                        g1Var.A(X1);
                    }
                    b bVar = b.this;
                    C0116c d10 = c.this.d(bVar.f7047b, bVar.f7046a);
                    if (d10.f7052b) {
                        View view = b.this.f7046a;
                        ClipData clipData = d10.f7051a;
                        b bVar2 = b.this;
                        view.startDrag(clipData, new r0(bVar2.f7046a, bVar2.f7048c), new f.a(b.this.f7046a), 0);
                    }
                }
            }

            b(View view, d5.c cVar, Point point) {
                this.f7046a = view;
                this.f7047b = cVar;
                this.f7048c = point;
            }

            @Override // java.lang.Runnable
            public void run() {
                u3.g0.f34458c.h(new a());
            }
        }

        /* renamed from: com.genexus.android.core.controls.v$c$c, reason: collision with other inner class name */
        private class C0116c {

            /* renamed from: a, reason: collision with root package name */
            private ClipData f7051a;

            /* renamed from: b, reason: collision with root package name */
            private boolean f7052b;

            private C0116c() {
                this.f7052b = true;
            }
        }

        private c(View view) {
            this.f7040a = view;
            if (!v.this.f7034a.w(view, u0.a())) {
                throw new IllegalArgumentException("This view does not have events!");
            }
            this.f7041b = new GestureDetector(view.getContext(), this);
            this.f7042c = v.this.f7034a.w(view, new String[]{"Tap", "LongTap", "DoubleTap"});
        }

        private boolean c(String str) {
            if (v.this.f7034a.w(this.f7040a, new String[]{str})) {
                this.f7040a.playSoundEffect(0);
            }
            return v.this.f7034a.y(this.f7040a, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public C0116c d(d5.c cVar, View view) {
            String str;
            C0116c c0116c = new C0116c();
            e3.a B = cVar.B(view, "Drag");
            if (B.R0().size() > 0) {
                if (B.R0().size() <= 1 || (str = (String) cVar.b(e3.i.c(((e3.b) B.R0().get(1)).c()))) == null || str.equalsIgnoreCase("true")) {
                    Object b10 = cVar.b(e3.i.c(((e3.b) B.R0().get(0)).c()));
                    c0116c.f7051a = ClipData.newPlainText(d5.f.a(B), b10 != null ? b10.toString() : "");
                } else {
                    c0116c.f7052b = false;
                }
            }
            return c0116c;
        }

        private void e(View view, MotionEvent motionEvent) {
            if (this.f7042c) {
                d5.k.f(view).h(motionEvent);
            }
        }

        private boolean g(String str) {
            if (str == null || !v.this.f7034a.y(this.f7040a, str)) {
                return v.this.f7034a.y(this.f7040a, "Swipe");
            }
            return true;
        }

        public final void f(d5.c cVar, View view, Point point) {
            cVar.s(view, "Drag", null, new b(view, cVar, point));
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return c("DoubleTap");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
        
            if (java.lang.Math.abs(r0 / r10) > r9.f7043d.f7037d) goto L26;
         */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            double x10 = motionEvent2.getX() - motionEvent.getX();
            double y10 = motionEvent2.getY() - motionEvent.getY();
            boolean z10 = false;
            boolean z11 = Math.abs(x10) > ((double) v.this.f7036c) && Math.abs(f10) > ((float) v.this.f7035b);
            boolean z12 = Math.abs(y10) > ((double) v.this.f7036c) && Math.abs(f11) > ((float) v.this.f7035b);
            if (!z11 && !z12) {
                return false;
            }
            if (z11 && z12) {
                if (Math.abs(y10 / x10) > v.this.f7037d) {
                    z11 = false;
                }
            }
            z10 = z12;
            return g(z11 ? x10 > 0.0d ? "SwipeRight" : "SwipeLeft" : z10 ? y10 > 0.0d ? "SwipeDown" : "SwipeUp" : null);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (!v.this.f7034a.w(this.f7040a, new String[]{"Drag"})) {
                c("LongTap");
                return;
            }
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            this.f7040a.playSoundEffect(0);
            if (v.this.f7034a.B(this.f7040a, "LongTap") != null) {
                v.this.f7034a.s(this.f7040a, "LongTap", new a(point), null);
            } else {
                f(v.this.f7034a, this.f7040a, point);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return c("Tap");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            e(view, motionEvent);
            return this.f7041b.onTouchEvent(motionEvent);
        }
    }

    public v(Context context, d5.c cVar) {
        this.f7034a = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f7036c = viewConfiguration.getScaledTouchSlop();
        this.f7035b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7037d = 0.2d;
    }

    private void e(View view) {
        if (this.f7034a.w(view, f7033f)) {
            view.setOnTouchListener(new c(view));
            return;
        }
        if (this.f7034a.w(view, f7032e)) {
            b bVar = new b(view);
            if (this.f7034a.w(view, new String[]{"Tap"})) {
                view.setOnClickListener(bVar);
            }
            if (this.f7034a.w(view, new String[]{"LongTap"})) {
                view.setOnLongClickListener(bVar);
            }
        }
    }

    public void f(View view) {
        if (!this.f7034a.w(view, u0.a()) || y0.class.isInstance(view) || d5.j.class.isInstance(view)) {
            return;
        }
        e(view);
    }
}
