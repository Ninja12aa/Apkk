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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class g extends y0.a {

    /* renamed from: i, reason: collision with root package name */
    private static boolean f15512i;

    /* renamed from: j, reason: collision with root package name */
    private static int f15513j = com.bumptech.glide.f.f5883a;

    /* renamed from: b, reason: collision with root package name */
    protected final View f15514b;

    /* renamed from: e, reason: collision with root package name */
    private final a f15515e;

    /* renamed from: f, reason: collision with root package name */
    private View.OnAttachStateChangeListener f15516f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f15517g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f15518h;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: e, reason: collision with root package name */
        static Integer f15519e;

        /* renamed from: a, reason: collision with root package name */
        private final View f15520a;

        /* renamed from: b, reason: collision with root package name */
        private final List f15521b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        boolean f15522c;

        /* renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0176a f15523d;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
        /* renamed from: y0.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserverOnPreDrawListenerC0176a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: b, reason: collision with root package name */
            private final WeakReference f15524b;

            ViewTreeObserverOnPreDrawListenerC0176a(a aVar) {
                this.f15524b = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                a aVar = (a) this.f15524b.get();
                if (aVar != null) {
                    aVar.a();
                    return true;
                }
                return true;
            }
        }

        a(View view) {
            this.f15520a = view;
        }

        private static int c(Context context) {
            if (f15519e == null) {
                Display defaultDisplay = ((WindowManager) j.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f15519e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f15519e.intValue();
        }

        private int e(int i6, int i7, int i8) {
            int i9 = i7 - i8;
            if (i9 > 0) {
                return i9;
            }
            if (this.f15522c && this.f15520a.isLayoutRequested()) {
                return 0;
            }
            int i10 = i6 - i8;
            if (i10 > 0) {
                return i10;
            }
            if (this.f15520a.isLayoutRequested() || i7 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f15520a.getContext());
        }

        private int f() {
            int i6;
            int paddingTop = this.f15520a.getPaddingTop() + this.f15520a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f15520a.getLayoutParams();
            if (layoutParams != null) {
                i6 = layoutParams.height;
            } else {
                i6 = 0;
            }
            return e(this.f15520a.getHeight(), i6, paddingTop);
        }

        private int g() {
            int i6;
            int paddingLeft = this.f15520a.getPaddingLeft() + this.f15520a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f15520a.getLayoutParams();
            if (layoutParams != null) {
                i6 = layoutParams.width;
            } else {
                i6 = 0;
            }
            return e(this.f15520a.getWidth(), i6, paddingLeft);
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
            ArrayList arrayList = new ArrayList(this.f15521b);
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((SizeReadyCallback) obj).f(i6, i7);
            }
        }

        void a() {
            if (!this.f15521b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f15520a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f15523d);
            }
            this.f15523d = null;
            this.f15521b.clear();
        }

        void d(SizeReadyCallback sizeReadyCallback) {
            int g6 = g();
            int f6 = f();
            if (i(g6, f6)) {
                sizeReadyCallback.f(g6, f6);
                return;
            }
            if (!this.f15521b.contains(sizeReadyCallback)) {
                this.f15521b.add(sizeReadyCallback);
            }
            if (this.f15523d == null) {
                ViewTreeObserver viewTreeObserver = this.f15520a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0176a viewTreeObserverOnPreDrawListenerC0176a = new ViewTreeObserverOnPreDrawListenerC0176a(this);
                this.f15523d = viewTreeObserverOnPreDrawListenerC0176a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0176a);
            }
        }

        void k(SizeReadyCallback sizeReadyCallback) {
            this.f15521b.remove(sizeReadyCallback);
        }
    }

    public g(View view) {
        this.f15514b = (View) j.e(view);
        this.f15515e = new a(view);
    }

    private Object k() {
        return this.f15514b.getTag(f15513j);
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15516f;
        if (onAttachStateChangeListener != null && !this.f15518h) {
            this.f15514b.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f15518h = true;
        }
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f15516f;
        if (onAttachStateChangeListener != null && this.f15518h) {
            this.f15514b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f15518h = false;
        }
    }

    private void n(Object obj) {
        f15512i = true;
        this.f15514b.setTag(f15513j, obj);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void a(SizeReadyCallback sizeReadyCallback) {
        this.f15515e.k(sizeReadyCallback);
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
        this.f15515e.b();
        if (!this.f15517g) {
            m();
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public void j(SizeReadyCallback sizeReadyCallback) {
        this.f15515e.d(sizeReadyCallback);
    }

    public String toString() {
        return "Target for: " + this.f15514b;
    }
}
