package y0;

import a1.j;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g extends y0.a {

    /* renamed from: i, reason: collision with root package name */
    private static boolean f15526i;

    /* renamed from: j, reason: collision with root package name */
    private static int f15527j = com.bumptech.glide.f.f5883a;

    /* renamed from: b, reason: collision with root package name */
    protected final View f15528b;

    /* renamed from: e, reason: collision with root package name */
    private final a f15529e;

    /* renamed from: f, reason: collision with root package name */
    private View.OnAttachStateChangeListener f15530f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f15531g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f15532h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: e, reason: collision with root package name */
        static Integer f15533e;

        /* renamed from: a, reason: collision with root package name */
        private final View f15534a;

        /* renamed from: b, reason: collision with root package name */
        private final List f15535b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        boolean f15536c;

        /* renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0176a f15537d;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: y0.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserverOnPreDrawListenerC0176a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: b, reason: collision with root package name */
            private final WeakReference f15538b;

            ViewTreeObserverOnPreDrawListenerC0176a(a aVar) {
                this.f15538b = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                a aVar = (a) this.f15538b.get();
                if (aVar != null) {
                    aVar.a();
                    return true;
                }
                return true;
            }
        }

        a(View view) {
            this.f15534a = view;
        }

        private static int c(Context context) {
            if (f15533e == null) {
                Display defaultDisplay = ((WindowManager) j.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f15533e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f15533e.intValue();
        }

        private int e(int i6, int i7, int i8) {
            int i9 = i7 - i8;
            if (i9 > 0) {
                return i9;
            }
            if (this.f15536c && this.f15534a.isLayoutRequested()) {
                return 0;
            }
            int i10 = i6 - i8;
            if (i10 > 0) {
                return i10;
            }
            if (this.f15534a.isLayoutRequested() || i7 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f15534a.getContext());
        }

        private int f() {
            int i6;
            int paddingTop = this.f15534a.getPaddingTop() + this.f15534a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f15534a.getLayoutParams();
            if (layoutParams != null) {
                i6 = layoutParams.height;
            } else {
                i6 = 0;
            }
            return e(this.f15534a.getHeight(), i6, paddingTop);
        }

        private int g() {
            int i6;
            int paddingLeft = this.f15534a.getPaddingLeft() + this.f15534a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f15534a.getLayoutParams();
            if (layoutParams != null) {
                i6 = layoutParams.width;
            } else {
                i6 = 0;
            }
            return e(this.f15534a.getWidth(), i6, paddingLeft);
        }

        private boolean h(int i6) {
            if (i6 <= 0 && i6 != Integer.MIN_VALUE) {
                return false;
            }
            return true;
        }

        private boolean i(int i6, int i7) {
            if (h(i6) && h(i7)) {
                return true;
            }
            return false;
        }

        private void j(int i6, int i7) {
            ArrayList arrayList = new ArrayList(this.f15535b);
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((SizeReadyCallback) obj).f(i6, i7);
            }
        }

        void a() {
            if (!this.f15535b.isEmpty()) {
                int g6 = g();
                int f6 = f();
                if (!i(g6, f6)) {
                    return;
                }
                j(g6, f6);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f15534a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f15537d);
            }
            this.f15537d = null;
            this.f15535b.clear();
        }

        void d(SizeReadyCallback sizeReadyCallback) {
            int g6 = g();
            int f6 = f();
            if (i(g6, f6)) {
                sizeReadyCallback.f(g6, f6);
                return;
            }
            if (!this.f15535b.contains(sizeReadyCallback)) {
                this.f15535b.add(sizeReadyCallback);
            }
            if (this.f15537d == null) {
                ViewTreeObserver viewTreeObserver = this.f15534a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0176a viewTreeObserverOnPreDrawListenerC0176a = new ViewTreeObserverOnPreDrawListenerC0176a(this);
                this.f15537d = viewTreeObserverOnPreDrawListenerC0176a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0176a);
            }
        }

        void k(SizeReadyCallback sizeReadyCallback) {
            this.f15535b.remove(sizeReadyCallback);
        }
    }

    public g(View view) {
        this.f15528b = (View) j.e(view);
        this.f15529e = new a(view);
    }

    private Object k() {
        return this.f15528b.getTag(f15527j);
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15530f;
        if (onAttachStateChangeListener != null && !this.f15532h) {
            this.f15528b.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f15532h = true;
        }
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15530f;
        if (onAttachStateChangeListener != null && this.f15532h) {
            this.f15528b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f15532h = false;
        }
    }

    private void n(Object obj) {
        f15526i = true;
        this.f15528b.setTag(f15527j, obj);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void a(SizeReadyCallback sizeReadyCallback) {
        this.f15529e.k(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void d(Request request) {
        n(request);
    }

    @Override // y0.a, com.bumptech.glide.request.target.Target
    public void g(Drawable drawable) {
        super.g(drawable);
        l();
    }

    @Override // com.bumptech.glide.request.target.Target
    public Request h() {
        Object k6 = k();
        if (k6 != null) {
            if (k6 instanceof Request) {
                return (Request) k6;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // y0.a, com.bumptech.glide.request.target.Target
    public void i(Drawable drawable) {
        super.i(drawable);
        this.f15529e.b();
        if (!this.f15531g) {
            m();
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public void j(SizeReadyCallback sizeReadyCallback) {
        this.f15529e.d(sizeReadyCallback);
    }

    public String toString() {
        return "Target for: " + this.f15528b;
    }
}
