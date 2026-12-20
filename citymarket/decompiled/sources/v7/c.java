package v7;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.google.api.client.http.HttpStatusCodes;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class c implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private WindowManager f34787a;

    /* renamed from: b, reason: collision with root package name */
    private WindowManager.LayoutParams f34788b;

    /* renamed from: c, reason: collision with root package name */
    private ImageView f34789c;

    /* renamed from: d, reason: collision with root package name */
    private Bitmap f34790d;

    /* renamed from: e, reason: collision with root package name */
    private int f34791e;

    /* renamed from: f, reason: collision with root package name */
    private int f34792f;

    /* renamed from: h, reason: collision with root package name */
    private x7.b f34794h;

    /* renamed from: j, reason: collision with root package name */
    private View f34796j;

    /* renamed from: p, reason: collision with root package name */
    private WeakReference f34802p;

    /* renamed from: g, reason: collision with root package name */
    private boolean f34793g = true;

    /* renamed from: i, reason: collision with root package name */
    private int f34795i = 1000;

    /* renamed from: k, reason: collision with root package name */
    private Matrix f34797k = new Matrix();

    /* renamed from: l, reason: collision with root package name */
    private Matrix f34798l = new Matrix();

    /* renamed from: m, reason: collision with root package name */
    private Matrix f34799m = new Matrix();

    /* renamed from: n, reason: collision with root package name */
    private Interpolator f34800n = new w7.b(1.0f);

    /* renamed from: o, reason: collision with root package name */
    private boolean f34801o = false;

    /* renamed from: q, reason: collision with root package name */
    private final float[] f34803q = new float[9];

    class a implements x7.a {
        a() {
        }

        @Override // x7.a
        public void a(ScaleGestureDetector scaleGestureDetector, float f10, float f11) {
            c.this.y(f10, f11);
        }

        @Override // x7.a
        public void b(ScaleGestureDetector scaleGestureDetector, float f10, float f11, float f12) {
            View view;
            int argb;
            if (c.this.f34789c == null) {
                c.this.f34794h.c(scaleGestureDetector.getScaleFactor());
                return;
            }
            c.this.f34797k.reset();
            float width = c.this.f34792f + (c.this.u().getWidth() / 2.0f);
            float height = c.this.f34791e + (c.this.u().getHeight() / 2.0f);
            if (f10 >= 1.0d) {
                c.this.f34797k.postScale(f10, f10, width, height);
            } else {
                c.this.f34797k.postScale(1.0f, 1.0f, width, height);
                f10 = 1.0f;
            }
            c.this.f34797k.postTranslate(f11, f12);
            if (c.this.f34796j != null) {
                double d10 = f10;
                if (d10 < 1.0d) {
                    view = c.this.f34796j;
                    argb = Color.argb(0, 0, 0, 0);
                } else if (d10 > 3.0d) {
                    view = c.this.f34796j;
                    argb = Color.argb(HttpStatusCodes.STATUS_CODE_OK, 0, 0, 0);
                } else {
                    c.this.f34796j.setBackgroundColor(Color.argb((int) (((d10 - 1.0d) * 200.0d) / 2.0d), 0, 0, 0));
                }
                view.setBackgroundColor(argb);
            }
            c cVar = c.this;
            cVar.B(cVar.t());
        }

        @Override // x7.a
        public void onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            if (c.this.f34790d == null) {
                c.this.u().setDrawingCacheEnabled(true);
                c cVar = c.this;
                cVar.f34790d = Bitmap.createBitmap(cVar.u().getDrawingCache());
                c.this.u().destroyDrawingCache();
            }
            c cVar2 = c.this;
            cVar2.r(cVar2.f34790d, c.this.f34792f, c.this.f34791e);
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.u().setVisibility(4);
            }
        }

        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (c.this.f34802p.get() != null) {
                c.this.u().postDelayed(new a(), 300L);
            }
        }
    }

    /* renamed from: v7.c$c, reason: collision with other inner class name */
    private class RunnableC0298c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final float f34807a;

        /* renamed from: b, reason: collision with root package name */
        private final float f34808b;

        /* renamed from: c, reason: collision with root package name */
        private final long f34809c = System.currentTimeMillis();

        /* renamed from: d, reason: collision with root package name */
        private final float f34810d;

        /* renamed from: e, reason: collision with root package name */
        private final float f34811e;

        /* renamed from: f, reason: collision with root package name */
        private final float f34812f;

        /* renamed from: g, reason: collision with root package name */
        private final float f34813g;

        /* renamed from: v7.c$c$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.u().setVisibility(0);
                c.this.A();
            }
        }

        public RunnableC0298c(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f34807a = f12;
            this.f34808b = f13;
            this.f34810d = f10;
            this.f34811e = f11;
            this.f34812f = f14;
            this.f34813g = f15;
            c.this.f34796j.setBackgroundColor(Color.argb(0, 0, 0, 0));
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = c.this.f34789c;
            if (imageView == null) {
                return;
            }
            float currentTimeMillis = ((System.currentTimeMillis() - this.f34809c) * 1.0f) / c.this.f34795i;
            float interpolation = c.this.f34800n.getInterpolation(currentTimeMillis);
            float f10 = this.f34810d;
            float f11 = f10 + ((this.f34811e - f10) * interpolation);
            c.this.f34797k.reset();
            c.this.f34797k.postScale(f11, f11, this.f34807a, this.f34808b);
            float f12 = this.f34812f;
            float f13 = this.f34813g;
            c.this.f34797k.postTranslate(f12 + ((0.0f - f12) * interpolation), f13 + (interpolation * (0.0f - f13)));
            c cVar = c.this;
            cVar.B(cVar.t());
            if (currentTimeMillis < (c.this.f34800n instanceof w7.b ? 0.8f : 1.0f)) {
                w7.a.a(imageView, this);
            } else {
                c.this.u().post(new a());
            }
        }
    }

    public c(ImageView imageView) {
        p(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        View view;
        this.f34801o = false;
        ImageView imageView = this.f34789c;
        if (imageView != null) {
            imageView.setVisibility(4);
            WindowManager windowManager = this.f34787a;
            if (windowManager != null && (view = this.f34796j) != null) {
                y7.a.c(windowManager, view);
            }
            this.f34789c = null;
            z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(Matrix matrix) {
        ImageView imageView = this.f34789c;
        if (imageView != null) {
            imageView.setImageMatrix(matrix);
        }
    }

    private void q() {
        WeakReference weakReference = this.f34802p;
        if (weakReference != null) {
            if (weakReference.get() != null) {
                ((ImageView) this.f34802p.get()).setOnTouchListener(null);
            }
            this.f34802p = null;
        }
        this.f34788b = null;
        this.f34796j = null;
        this.f34787a = null;
        this.f34794h = null;
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0098 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:3:0x0001, B:8:0x0009, B:10:0x000e, B:13:0x0041, B:15:0x0098, B:16:0x00aa, B:20:0x0016), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void r(Bitmap bitmap, int i10, int i11) {
        try {
            if (u() == null) {
                return;
            }
            if (this.f34788b != null) {
                if (this.f34796j == null) {
                }
                this.f34796j.setClickable(true);
                ImageView imageView = (ImageView) this.f34796j.findViewById(v7.a.f34785a);
                this.f34789c = imageView;
                imageView.setVisibility(0);
                this.f34789c.setImageBitmap(bitmap);
                this.f34798l.reset();
                this.f34797k.reset();
                this.f34798l.postTranslate(i10, i11);
                this.f34799m.set(this.f34798l);
                this.f34789c.setScaleType(ImageView.ScaleType.MATRIX);
                B(this.f34799m);
                this.f34796j.getViewTreeObserver().addOnGlobalLayoutListener(new b());
                Log.e("ivd", "show drag image");
                if (this.f34787a == null) {
                    this.f34787a = (WindowManager) u().getContext().getSystemService("window");
                }
                y7.a.a(this.f34787a, this.f34796j, this.f34788b);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f34788b = layoutParams;
            layoutParams.format = 1;
            layoutParams.alpha = 1.0f;
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.type = 1000;
            this.f34796j = LayoutInflater.from(u().getContext()).inflate(v7.b.f34786a, (ViewGroup) null);
            this.f34796j.setClickable(true);
            ImageView imageView2 = (ImageView) this.f34796j.findViewById(v7.a.f34785a);
            this.f34789c = imageView2;
            imageView2.setVisibility(0);
            this.f34789c.setImageBitmap(bitmap);
            this.f34798l.reset();
            this.f34797k.reset();
            this.f34798l.postTranslate(i10, i11);
            this.f34799m.set(this.f34798l);
            this.f34789c.setScaleType(ImageView.ScaleType.MATRIX);
            B(this.f34799m);
            this.f34796j.getViewTreeObserver().addOnGlobalLayoutListener(new b());
            Log.e("ivd", "show drag image");
            if (this.f34787a == null) {
            }
            y7.a.a(this.f34787a, this.f34796j, this.f34788b);
        } catch (Throwable th) {
            throw th;
        }
    }

    private float w(Matrix matrix, int i10) {
        matrix.getValues(this.f34803q);
        return this.f34803q[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(float f10, float f11) {
        if (u() == null || this.f34789c == null) {
            return;
        }
        this.f34789c.post(new RunnableC0298c(v(), 1.0f, this.f34792f + (this.f34790d.getWidth() / 2.0f), this.f34791e + (this.f34790d.getHeight() / 2.0f), f10, f11));
    }

    private void z() {
        Bitmap bitmap = this.f34790d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f34790d.recycle();
        this.f34790d = null;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        x7.b bVar;
        boolean z10 = false;
        if (this.f34793g) {
            if (motionEvent.getPointerCount() < 2) {
                this.f34801o = false;
                view.getParent().requestDisallowInterceptTouchEvent(false);
            } else if (!this.f34801o) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                this.f34801o = true;
            }
        }
        if (motionEvent.getAction() == 0) {
            this.f34791e = (int) (motionEvent.getRawY() - motionEvent.getY());
            this.f34792f = (int) (motionEvent.getRawX() - motionEvent.getX());
        }
        if (this.f34793g && (bVar = this.f34794h) != null && bVar.b(motionEvent)) {
            z10 = true;
        }
        if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return z10;
    }

    public void p(ImageView imageView) {
        if (imageView == null) {
            throw new NullPointerException("imageview is null");
        }
        this.f34802p = new WeakReference(imageView);
        imageView.setOnTouchListener(this);
        x();
    }

    public void s() {
        q();
    }

    public Matrix t() {
        this.f34799m.set(this.f34798l);
        this.f34799m.postConcat(this.f34797k);
        return this.f34799m;
    }

    public ImageView u() {
        WeakReference weakReference = this.f34802p;
        if (weakReference != null) {
            return (ImageView) weakReference.get();
        }
        q();
        return null;
    }

    public float v() {
        return (float) Math.sqrt(((float) Math.pow(w(this.f34797k, 0), 2.0d)) + ((float) Math.pow(w(this.f34797k, 3), 2.0d)));
    }

    public synchronized void x() {
        this.f34794h = new x7.b(u().getContext(), new a());
    }
}
