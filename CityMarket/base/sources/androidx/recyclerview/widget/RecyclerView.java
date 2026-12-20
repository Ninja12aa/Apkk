package androidx.recyclerview.widget;

import E0.C0580a;
import E0.InterfaceC0596q;
import E0.L;
import E0.N;
import E0.V;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC0596q {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int[] f15509x0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final Class<?>[] f15510y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final c f15511z0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f15512A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f15513B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f15514C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f15515D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NonNull
    public i f15516E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public EdgeEffect f15517F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public EdgeEffect f15518G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public EdgeEffect f15519H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public EdgeEffect f15520I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public j f15521J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f15522K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f15523L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public VelocityTracker f15524M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f15525N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f15526O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f15527P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f15528Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f15529R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public o f15530S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f15531T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f15532U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final float f15533V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final float f15534W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f15535a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f15536a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f15537b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final z f15538b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f15539c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public androidx.recyclerview.widget.j f15540c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f15541d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final androidx.recyclerview.widget.j.b f15542d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.recyclerview.widget.b f15543e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final x f15544e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.recyclerview.widget.z f15545f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public q f15546f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15547g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ArrayList f15548g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f15549h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f15550h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f15551i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f15552i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f15553j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final k f15554j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Adapter f15555k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f15556k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m f15557l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public androidx.recyclerview.widget.t f15558l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t f15559m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int[] f15560m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f15561n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public E0.r f15562n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<l> f15563o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int[] f15564o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<p> f15565p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int[] f15566p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p f15567q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int[] f15568q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f15569r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final ArrayList f15570r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f15571s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final b f15572s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f15573t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f15574t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f15575u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f15576u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f15577v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f15578v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f15579w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final d f15580w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f15581x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f15582y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final AccessibilityManager f15583z;

    public static abstract class A {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final List<Object> f15584t = Collections.emptyList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final View f15585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f15586b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f15594j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public RecyclerView f15602r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Adapter<? extends A> f15603s;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15587c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15588d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f15589e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15590f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f15591g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public A f15592h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public A f15593i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ArrayList f15595k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List<Object> f15596l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f15597m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public s f15598n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f15599o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f15600p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f15601q = -1;

        public A(@NonNull View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f15585a = view;
        }

        public final void a(int i10) {
            this.f15594j = i10 | this.f15594j;
        }

        public final int b() {
            int i10 = this.f15591g;
            return i10 == -1 ? this.f15587c : i10;
        }

        public final List<Object> c() {
            ArrayList arrayList;
            return ((this.f15594j & 1024) != 0 || (arrayList = this.f15595k) == null || arrayList.size() == 0) ? f15584t : this.f15596l;
        }

        public final boolean d(int i10) {
            return (i10 & this.f15594j) != 0;
        }

        public final boolean e() {
            View view = this.f15585a;
            return (view.getParent() == null || view.getParent() == this.f15602r) ? false : true;
        }

        public final boolean f() {
            return (this.f15594j & 1) != 0;
        }

        public final boolean g() {
            return (this.f15594j & 4) != 0;
        }

        public final boolean h() {
            if ((this.f15594j & 16) == 0) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                if (!this.f15585a.hasTransientState()) {
                    return true;
                }
            }
            return false;
        }

        public final boolean i() {
            return (this.f15594j & 8) != 0;
        }

        public final boolean j() {
            return this.f15598n != null;
        }

        public final boolean k() {
            return (this.f15594j & 256) != 0;
        }

        public final boolean l() {
            return (this.f15594j & 2) != 0;
        }

        public final void m(int i10, boolean z10) {
            if (this.f15588d == -1) {
                this.f15588d = this.f15587c;
            }
            if (this.f15591g == -1) {
                this.f15591g = this.f15587c;
            }
            if (z10) {
                this.f15591g += i10;
            }
            this.f15587c += i10;
            View view = this.f15585a;
            if (view.getLayoutParams() != null) {
                ((n) view.getLayoutParams()).f15643c = true;
            }
        }

        public final void n() {
            this.f15594j = 0;
            this.f15587c = -1;
            this.f15588d = -1;
            this.f15589e = -1L;
            this.f15591g = -1;
            this.f15597m = 0;
            this.f15592h = null;
            this.f15593i = null;
            ArrayList arrayList = this.f15595k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f15594j &= -1025;
            this.f15600p = 0;
            this.f15601q = -1;
            RecyclerView.j(this);
        }

        public final void o(boolean z10) {
            int i10 = this.f15597m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f15597m = i11;
            if (i11 < 0) {
                this.f15597m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i11 == 1) {
                this.f15594j |= 16;
            } else if (z10 && i11 == 0) {
                this.f15594j &= -17;
            }
        }

        public final boolean p() {
            return (this.f15594j & 128) != 0;
        }

        public final boolean q() {
            return (this.f15594j & 32) != 0;
        }

        public final String toString() {
            StringBuilder sbL = B.l.l(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbL.append(Integer.toHexString(hashCode()));
            sbL.append(" position=");
            sbL.append(this.f15587c);
            sbL.append(" id=");
            sbL.append(this.f15589e);
            sbL.append(", oldPos=");
            sbL.append(this.f15588d);
            sbL.append(", pLpos:");
            sbL.append(this.f15591g);
            StringBuilder sb2 = new StringBuilder(sbL.toString());
            if (j()) {
                sb2.append(" scrap ");
                sb2.append(this.f15599o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (g()) {
                sb2.append(" invalid");
            }
            if (!f()) {
                sb2.append(" unbound");
            }
            if ((this.f15594j & 2) != 0) {
                sb2.append(" update");
            }
            if (i()) {
                sb2.append(" removed");
            }
            if (p()) {
                sb2.append(" ignored");
            }
            if (k()) {
                sb2.append(" tmpDetached");
            }
            if (!h()) {
                sb2.append(" not recyclable(" + this.f15597m + ")");
            }
            if ((this.f15594j & 512) != 0 || g()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f15585a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public static abstract class Adapter<VH extends A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f15604a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15605b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final StateRestorationPolicy f15606c = StateRestorationPolicy.ALLOW;

        public enum StateRestorationPolicy {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public abstract int a();

        public long b(int i10) {
            return -1L;
        }

        public abstract void c(@NonNull VH vh, int i10);

        @NonNull
        public abstract A d(@NonNull ViewGroup viewGroup);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    public class RunnableC1500a implements Runnable {
        public RunnableC1500a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f15573t || recyclerView.isLayoutRequested()) {
                return;
            }
            if (!recyclerView.f15569r) {
                recyclerView.requestLayout();
            } else if (recyclerView.f15579w) {
                recyclerView.f15577v = true;
            } else {
                recyclerView.m();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            j jVar = recyclerView.f15521J;
            if (jVar != null) {
                jVar.l();
            }
            recyclerView.f15556k0 = false;
        }
    }

    public class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public class d {
        public d() {
        }
    }

    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15610a;

        static {
            int[] iArr = new int[Adapter.StateRestorationPolicy.values().length];
            f15610a = iArr;
            try {
                iArr[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15610a[Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class f extends Observable<g> {
        public final boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((g) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public static abstract class g {
        public void a() {
        }
    }

    public interface h {
    }

    public static class i {
    }

    public static abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f15611a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<a> f15612b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f15613c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f15614d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f15615e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f15616f = 250;

        public interface a {
            void a();
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15617a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f15618b;
        }

        public static int e(A a10) {
            int i10 = a10.f15594j;
            int i11 = i10 & 14;
            if (a10.g()) {
                return 4;
            }
            if ((i10 & 4) != 0) {
                return i11;
            }
            int i12 = a10.f15588d;
            RecyclerView recyclerView = a10.f15602r;
            int iF = recyclerView == null ? -1 : recyclerView.F(a10);
            return (i12 == -1 || iF == -1 || i12 == iF) ? i11 : i11 | 2048;
        }

        public abstract boolean a(@NonNull A a10, b bVar, @NonNull b bVar2);

        public abstract boolean b(@NonNull A a10, @NonNull A a11, @NonNull b bVar, @NonNull b bVar2);

        public abstract boolean c(@NonNull A a10, @NonNull b bVar, b bVar2);

        public abstract boolean d(@NonNull A a10, @NonNull b bVar, @NonNull b bVar2);

        public boolean f(@NonNull A a10) {
            return true;
        }

        public boolean g(@NonNull A a10, @NonNull List<Object> list) {
            return f(a10);
        }

        public final void h(@NonNull A a10) {
            k kVar = this.f15611a;
            if (kVar != null) {
                boolean z10 = true;
                a10.o(true);
                if (a10.f15592h != null && a10.f15593i == null) {
                    a10.f15592h = null;
                }
                a10.f15593i = null;
                if ((a10.f15594j & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.b0();
                androidx.recyclerview.widget.b bVar = recyclerView.f15543e;
                androidx.recyclerview.widget.r rVar = (androidx.recyclerview.widget.r) bVar.f15761a;
                RecyclerView recyclerView2 = rVar.f15891a;
                View view = a10.f15585a;
                int iIndexOfChild = recyclerView2.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    bVar.j(view);
                } else {
                    androidx.recyclerview.widget.b.a aVar = bVar.f15762b;
                    if (aVar.d(iIndexOfChild)) {
                        aVar.f(iIndexOfChild);
                        bVar.j(view);
                        rVar.a(iIndexOfChild);
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    A aI = RecyclerView.I(view);
                    s sVar = recyclerView.f15537b;
                    sVar.j(aI);
                    sVar.g(aI);
                }
                recyclerView.c0(!z10);
                if (z10 || !a10.k()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }

        public abstract void i(@NonNull A a10);

        public abstract void j();

        public abstract boolean k();

        public abstract void l();
    }

    public class k {
        public k() {
        }
    }

    public static abstract class l {
        public void c(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        public void d(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.b f15620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f15621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.recyclerview.widget.y f15622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.recyclerview.widget.y f15623d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public w f15624e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f15625f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f15626g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f15627h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f15628i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f15629j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f15630k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f15631l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f15632m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f15633n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f15634o;

        public class a implements androidx.recyclerview.widget.y.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int a(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return (view.getLeft() - ((n) view.getLayoutParams()).f15642b.left) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin;
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int b() {
                return m.this.C();
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int c() {
                m mVar = m.this;
                return mVar.f15633n - mVar.D();
            }

            @Override // androidx.recyclerview.widget.y.b
            public final View d(int i10) {
                return m.this.u(i10);
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int e(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return view.getRight() + ((n) view.getLayoutParams()).f15642b.right + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
            }
        }

        public class b implements androidx.recyclerview.widget.y.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int a(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return (view.getTop() - ((n) view.getLayoutParams()).f15642b.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin;
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int b() {
                return m.this.E();
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int c() {
                m mVar = m.this;
                return mVar.f15634o - mVar.B();
            }

            @Override // androidx.recyclerview.widget.y.b
            public final View d(int i10) {
                return m.this.u(i10);
            }

            @Override // androidx.recyclerview.widget.y.b
            public final int e(View view) {
                n nVar = (n) view.getLayoutParams();
                m.this.getClass();
                return view.getBottom() + ((n) view.getLayoutParams()).f15642b.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
            }
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15637a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f15638b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f15639c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f15640d;
        }

        public m() {
            a aVar = new a();
            b bVar = new b();
            this.f15622c = new androidx.recyclerview.widget.y(aVar);
            this.f15623d = new androidx.recyclerview.widget.y(bVar);
            this.f15625f = false;
            this.f15626g = false;
            this.f15627h = true;
            this.f15628i = true;
        }

        public static int F(@NonNull View view) {
            return ((n) view.getLayoutParams()).f15641a.b();
        }

        public static c G(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
            c cVar = new c();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p177l1.a.f33027a, i10, i11);
            cVar.f15637a = typedArrayObtainStyledAttributes.getInt(0, 1);
            cVar.f15638b = typedArrayObtainStyledAttributes.getInt(10, 1);
            cVar.f15639c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            cVar.f15640d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return cVar;
        }

        public static boolean K(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        public static void L(@NonNull View view, int i10, int i11, int i12, int i13) {
            n nVar = (n) view.getLayoutParams();
            Rect rect = nVar.f15642b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) nVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) nVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) nVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
        }

        public static int g(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int w(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        public final int A() {
            RecyclerView recyclerView = this.f15621b;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            return recyclerView.getLayoutDirection();
        }

        public final int B() {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int C() {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int D() {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int E() {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int H(@NonNull s sVar, @NonNull x xVar) {
            return -1;
        }

        public final void I(@NonNull View view, @NonNull Rect rect) {
            Matrix matrix;
            Rect rect2 = ((n) view.getLayoutParams()).f15642b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.f15621b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f15621b.f15553j;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean J() {
            return false;
        }

        public void M(int i10) {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                int iE = recyclerView.f15543e.e();
                for (int i11 = 0; i11 < iE; i11++) {
                    recyclerView.f15543e.d(i11).offsetLeftAndRight(i10);
                }
            }
        }

        public void N(int i10) {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                int iE = recyclerView.f15543e.e();
                for (int i11 = 0; i11 < iE; i11++) {
                    recyclerView.f15543e.d(i11).offsetTopAndBottom(i10);
                }
            }
        }

        public void O() {
        }

        public void P(RecyclerView recyclerView) {
        }

        public void Q(RecyclerView recyclerView) {
        }

        public View R(@NonNull View view, int i10, @NonNull s sVar, @NonNull x xVar) {
            return null;
        }

        public void S(@NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f15621b;
            s sVar = recyclerView.f15537b;
            x xVar = recyclerView.f15544e0;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f15621b.canScrollVertically(-1) && !this.f15621b.canScrollHorizontally(-1) && !this.f15621b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            Adapter adapter = this.f15621b.f15555k;
            if (adapter != null) {
                accessibilityEvent.setItemCount(adapter.a());
            }
        }

        public final void T(View view, F0.h hVar) {
            A aI = RecyclerView.I(view);
            if (aI == null || aI.i() || this.f15620a.f15763c.contains(aI.f15585a)) {
                return;
            }
            RecyclerView recyclerView = this.f15621b;
            U(recyclerView.f15537b, recyclerView.f15544e0, view, hVar);
        }

        public void U(@NonNull s sVar, @NonNull x xVar, @NonNull View view, @NonNull F0.h hVar) {
        }

        public void V(int i10, int i11) {
        }

        public void W() {
        }

        public void X(int i10, int i11) {
        }

        public void Y(int i10, int i11) {
        }

        public void Z(int i10, int i11) {
        }

        public void a0(s sVar, x xVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005c  */
        public final void b(View view, int i10, boolean z10) {
            int iB;
            A aI = RecyclerView.I(view);
            if (z10 || aI.i()) {
                p080f0.h<A, androidx.recyclerview.widget.z.a> hVar = this.f15621b.f15545f.f15910a;
                androidx.recyclerview.widget.z.a aVarA = hVar.get(aI);
                if (aVarA == null) {
                    aVarA = androidx.recyclerview.widget.z.a.a();
                    hVar.put(aI, aVarA);
                }
                aVarA.f15913a |= 1;
            } else {
                this.f15621b.f15545f.c(aI);
            }
            n nVar = (n) view.getLayoutParams();
            if (aI.q() || aI.j()) {
                if (aI.j()) {
                    aI.f15598n.j(aI);
                } else {
                    aI.f15594j &= -33;
                }
                this.f15620a.b(view, i10, view.getLayoutParams(), false);
            } else {
                if (view.getParent() == this.f15621b) {
                    androidx.recyclerview.widget.b bVar = this.f15620a;
                    int iIndexOfChild = ((androidx.recyclerview.widget.r) bVar.f15761a).f15891a.indexOfChild(view);
                    if (iIndexOfChild == -1) {
                        iB = -1;
                    } else {
                        androidx.recyclerview.widget.b.a aVar = bVar.f15762b;
                        if (aVar.d(iIndexOfChild)) {
                            iB = -1;
                        } else {
                            iB = iIndexOfChild - aVar.b(iIndexOfChild);
                        }
                    }
                    if (i10 == -1) {
                        i10 = this.f15620a.e();
                    }
                    if (iB == -1) {
                        StringBuilder sb2 = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        sb2.append(this.f15621b.indexOfChild(view));
                        throw new IllegalStateException(C1443e.n(this.f15621b, sb2));
                    }
                    if (iB != i10) {
                        m mVar = this.f15621b.f15557l;
                        View viewU = mVar.u(iB);
                        if (viewU == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + mVar.f15621b.toString());
                        }
                        mVar.u(iB);
                        mVar.f15620a.c(iB);
                        n nVar2 = (n) viewU.getLayoutParams();
                        A aI2 = RecyclerView.I(viewU);
                        if (aI2.i()) {
                            p080f0.h<A, androidx.recyclerview.widget.z.a> hVar2 = mVar.f15621b.f15545f.f15910a;
                            androidx.recyclerview.widget.z.a aVarA2 = hVar2.get(aI2);
                            if (aVarA2 == null) {
                                aVarA2 = androidx.recyclerview.widget.z.a.a();
                                hVar2.put(aI2, aVarA2);
                            }
                            aVarA2.f15913a = 1 | aVarA2.f15913a;
                        } else {
                            mVar.f15621b.f15545f.c(aI2);
                        }
                        mVar.f15620a.b(viewU, i10, nVar2, aI2.i());
                    }
                } else {
                    this.f15620a.a(view, i10, false);
                    nVar.f15643c = true;
                    w wVar = this.f15624e;
                    if (wVar != null && wVar.f15666e) {
                        wVar.f15663b.getClass();
                        A aI3 = RecyclerView.I(view);
                        if ((aI3 != null ? aI3.b() : -1) == wVar.f15662a) {
                            wVar.f15667f = view;
                        }
                    }
                }
            }
            if (nVar.f15644d) {
                aI.f15585a.invalidate();
                nVar.f15644d = false;
            }
        }

        public void b0(x xVar) {
        }

        public void c(String str) {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public void c0(Parcelable parcelable) {
        }

        public boolean d() {
            return false;
        }

        public Parcelable d0() {
            return null;
        }

        public boolean e() {
            return false;
        }

        public void e0(int i10) {
        }

        public boolean f(n nVar) {
            return nVar != null;
        }

        public final void f0(@NonNull s sVar) {
            for (int iV = v() - 1; iV >= 0; iV--) {
                if (!RecyclerView.I(u(iV)).p()) {
                    View viewU = u(iV);
                    i0(iV);
                    sVar.f(viewU);
                }
            }
        }

        public final void g0(s sVar) {
            ArrayList<A> arrayList;
            int size = sVar.f15651a.size();
            int i10 = size - 1;
            while (true) {
                arrayList = sVar.f15651a;
                if (i10 < 0) {
                    break;
                }
                View view = arrayList.get(i10).f15585a;
                A aI = RecyclerView.I(view);
                if (!aI.p()) {
                    aI.o(false);
                    if (aI.k()) {
                        this.f15621b.removeDetachedView(view, false);
                    }
                    j jVar = this.f15621b.f15521J;
                    if (jVar != null) {
                        jVar.i(aI);
                    }
                    aI.o(true);
                    A aI2 = RecyclerView.I(view);
                    aI2.f15598n = null;
                    aI2.f15599o = false;
                    aI2.f15594j &= -33;
                    sVar.g(aI2);
                }
                i10--;
            }
            arrayList.clear();
            ArrayList<A> arrayList2 = sVar.f15652b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.f15621b.invalidate();
            }
        }

        public void h(int i10, int i11, x xVar, androidx.recyclerview.widget.j.b bVar) {
        }

        public final void h0(@NonNull View view, @NonNull s sVar) {
            androidx.recyclerview.widget.b bVar = this.f15620a;
            androidx.recyclerview.widget.r rVar = (androidx.recyclerview.widget.r) bVar.f15761a;
            int iIndexOfChild = rVar.f15891a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (bVar.f15762b.f(iIndexOfChild)) {
                    bVar.j(view);
                }
                rVar.a(iIndexOfChild);
            }
            sVar.f(view);
        }

        public void i(int i10, androidx.recyclerview.widget.j.b bVar) {
        }

        public final void i0(int i10) {
            if (u(i10) != null) {
                androidx.recyclerview.widget.b bVar = this.f15620a;
                int iF = bVar.f(i10);
                androidx.recyclerview.widget.r rVar = (androidx.recyclerview.widget.r) bVar.f15761a;
                View childAt = rVar.f15891a.getChildAt(iF);
                if (childAt == null) {
                    return;
                }
                if (bVar.f15762b.f(iF)) {
                    bVar.j(childAt);
                }
                rVar.a(iF);
            }
        }

        public int j(@NonNull x xVar) {
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
        public boolean j0(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            int iC = C();
            int iE = E();
            int iD = this.f15633n - D();
            int iB = this.f15634o - B();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iC;
            int iMin = Math.min(0, i10);
            int i11 = top - iE;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iD;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iB);
            if (A() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            int[] iArr = {iMax, iMin2};
            int i13 = iArr[0];
            int i14 = iArr[1];
            if (z11) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int iC2 = C();
                    int iE2 = E();
                    int iD2 = this.f15633n - D();
                    int iB2 = this.f15634o - B();
                    Rect rect2 = this.f15621b.f15549h;
                    y(focusedChild, rect2);
                    if (rect2.left - i13 < iD2 && rect2.right - i13 > iC2 && rect2.top - i14 < iB2 && rect2.bottom - i14 > iE2) {
                        if (i13 == 0) {
                        }
                        if (z10) {
                            recyclerView.scrollBy(i13, i14);
                        } else {
                            recyclerView.a0(i13, i14, false);
                        }
                        return true;
                    }
                }
            } else if (i13 == 0 || i14 != 0) {
                if (z10) {
                    recyclerView.scrollBy(i13, i14);
                } else {
                    recyclerView.a0(i13, i14, false);
                }
                return true;
            }
            return false;
        }

        public int k(@NonNull x xVar) {
            return 0;
        }

        public final void k0() {
            RecyclerView recyclerView = this.f15621b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int l(@NonNull x xVar) {
            return 0;
        }

        public int l0(int i10, s sVar, x xVar) {
            return 0;
        }

        public int m(@NonNull x xVar) {
            return 0;
        }

        public void m0(int i10) {
        }

        public int n(@NonNull x xVar) {
            return 0;
        }

        public int n0(int i10, s sVar, x xVar) {
            return 0;
        }

        public int o(@NonNull x xVar) {
            return 0;
        }

        public final void o0(RecyclerView recyclerView) {
            p0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public final void p(@NonNull s sVar) {
            for (int iV = v() - 1; iV >= 0; iV--) {
                View viewU = u(iV);
                A aI = RecyclerView.I(viewU);
                if (!aI.p()) {
                    if (!aI.g() || aI.i() || this.f15621b.f15555k.f15605b) {
                        u(iV);
                        this.f15620a.c(iV);
                        sVar.h(viewU);
                        this.f15621b.f15545f.c(aI);
                    } else {
                        i0(iV);
                        sVar.g(aI);
                    }
                }
            }
        }

        public final void p0(int i10, int i11) {
            this.f15633n = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f15631l = mode;
            if (mode == 0) {
                int[] iArr = RecyclerView.f15509x0;
            }
            this.f15634o = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f15632m = mode2;
            if (mode2 == 0) {
                int[] iArr2 = RecyclerView.f15509x0;
            }
        }

        public View q(int i10) {
            int iV = v();
            for (int i11 = 0; i11 < iV; i11++) {
                View viewU = u(i11);
                A aI = RecyclerView.I(viewU);
                if (aI != null && aI.b() == i10 && !aI.p() && (this.f15621b.f15544e0.f15683g || !aI.i())) {
                    return viewU;
                }
            }
            return null;
        }

        public void q0(Rect rect, int i10, int i11) {
            int iD = D() + C() + rect.width();
            int iB = B() + E() + rect.height();
            RecyclerView recyclerView = this.f15621b;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            this.f15621b.setMeasuredDimension(g(i10, iD, recyclerView.getMinimumWidth()), g(i11, iB, this.f15621b.getMinimumHeight()));
        }

        public abstract n r();

        public final void r0(int i10, int i11) {
            int iV = v();
            if (iV == 0) {
                this.f15621b.n(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iV; i16++) {
                View viewU = u(i16);
                Rect rect = this.f15621b.f15549h;
                y(viewU, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f15621b.f15549h.set(i15, i13, i12, i14);
            q0(this.f15621b.f15549h, i10, i11);
        }

        public n s(Context context, AttributeSet attributeSet) {
            return new n(context, attributeSet);
        }

        public final void s0(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f15621b = null;
                this.f15620a = null;
                this.f15633n = 0;
                this.f15634o = 0;
            } else {
                this.f15621b = recyclerView;
                this.f15620a = recyclerView.f15543e;
                this.f15633n = recyclerView.getWidth();
                this.f15634o = recyclerView.getHeight();
            }
            this.f15631l = 1073741824;
            this.f15632m = 1073741824;
        }

        public n t(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof n) {
                return new n((n) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new n((ViewGroup.MarginLayoutParams) layoutParams) : new n(layoutParams);
        }

        public final boolean t0(View view, int i10, int i11, n nVar) {
            return (!view.isLayoutRequested() && this.f15627h && K(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) nVar).width) && K(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public final View u(int i10) {
            androidx.recyclerview.widget.b bVar = this.f15620a;
            if (bVar != null) {
                return bVar.d(i10);
            }
            return null;
        }

        public boolean u0() {
            return false;
        }

        public final int v() {
            androidx.recyclerview.widget.b bVar = this.f15620a;
            if (bVar != null) {
                return bVar.e();
            }
            return 0;
        }

        public final boolean v0(View view, int i10, int i11, n nVar) {
            return (this.f15627h && K(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) nVar).width) && K(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) nVar).height)) ? false : true;
        }

        public void w0(RecyclerView recyclerView, int i10) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int x(@NonNull s sVar, @NonNull x xVar) {
            return -1;
        }

        public final void x0(w wVar) {
            w wVar2 = this.f15624e;
            if (wVar2 != null && wVar != wVar2 && wVar2.f15666e) {
                wVar2.f();
            }
            this.f15624e = wVar;
            RecyclerView recyclerView = this.f15621b;
            z zVar = recyclerView.f15538b0;
            RecyclerView.this.removeCallbacks(zVar);
            zVar.f15693c.abortAnimation();
            if (wVar.f15669h) {
                Log.w("RecyclerView", "An instance of " + wVar.getClass().getSimpleName() + " was started more than once. Each instance of" + wVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            wVar.f15663b = recyclerView;
            wVar.f15664c = this;
            int i10 = wVar.f15662a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f15544e0.f15677a = i10;
            wVar.f15666e = true;
            wVar.f15665d = true;
            wVar.f15667f = recyclerView.f15557l.q(i10);
            wVar.f15663b.f15538b0.a();
            wVar.f15669h = true;
        }

        public void y(@NonNull View view, @NonNull Rect rect) {
            int[] iArr = RecyclerView.f15509x0;
            n nVar = (n) view.getLayoutParams();
            Rect rect2 = nVar.f15642b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) nVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin);
        }

        public boolean y0() {
            return false;
        }

        public final int z() {
            RecyclerView recyclerView = this.f15621b;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.a();
            }
            return 0;
        }
    }

    public static class n extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public A f15641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f15642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15644d;

        public n(int i10, int i11) {
            super(i10, i11);
            this.f15642b = new Rect();
            this.f15643c = true;
            this.f15644d = false;
        }

        public n(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f15642b = new Rect();
            this.f15643c = true;
            this.f15644d = false;
        }

        public n(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f15642b = new Rect();
            this.f15643c = true;
            this.f15644d = false;
        }

        public n(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f15642b = new Rect();
            this.f15643c = true;
            this.f15644d = false;
        }

        public n(n nVar) {
            super((ViewGroup.LayoutParams) nVar);
            this.f15642b = new Rect();
            this.f15643c = true;
            this.f15644d = false;
        }
    }

    public static abstract class o {
        public abstract boolean a(int i10, int i11);
    }

    public interface p {
        void a(@NonNull MotionEvent motionEvent);

        boolean b(@NonNull MotionEvent motionEvent);
    }

    public static abstract class q {
        public void a(@NonNull RecyclerView recyclerView, int i10) {
        }

        public void b(@NonNull RecyclerView recyclerView, int i10, int i11) {
        }
    }

    public static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f15645a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15646b = 0;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<A> f15647a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f15648b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f15649c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f15650d = 0;
        }

        public final a a(int i10) {
            SparseArray<a> sparseArray = this.f15645a;
            a aVar = sparseArray.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            sparseArray.put(i10, aVar2);
            return aVar2;
        }
    }

    public final class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<A> f15651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<A> f15652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<A> f15653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<A> f15654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15656f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public r f15657g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public y f15658h;

        public s() {
            ArrayList<A> arrayList = new ArrayList<>();
            this.f15651a = arrayList;
            this.f15652b = null;
            this.f15653c = new ArrayList<>();
            this.f15654d = Collections.unmodifiableList(arrayList);
            this.f15655e = 2;
            this.f15656f = 2;
        }

        public final void a(@NonNull A a10, boolean z10) {
            RecyclerView.j(a10);
            RecyclerView recyclerView = RecyclerView.this;
            androidx.recyclerview.widget.t tVar = recyclerView.f15558l0;
            if (tVar != null) {
                androidx.recyclerview.widget.t.a aVar = tVar.f15894e;
                View view = a10.f15585a;
                L.n(view, aVar != null ? (C0580a) aVar.f15896e.remove(view) : null);
            }
            if (z10) {
                t tVar2 = recyclerView.f15559m;
                if (tVar2 != null) {
                    tVar2.a();
                }
                ArrayList arrayList = recyclerView.f15561n;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((t) arrayList.get(i10)).a();
                }
                if (recyclerView.f15544e0 != null) {
                    recyclerView.f15545f.d(a10);
                }
            }
            a10.f15603s = null;
            a10.f15602r = null;
            r rVarC = c();
            rVarC.getClass();
            int i11 = a10.f15590f;
            ArrayList<A> arrayList2 = rVarC.a(i11).f15647a;
            if (rVarC.f15645a.get(i11).f15648b <= arrayList2.size()) {
                return;
            }
            a10.n();
            arrayList2.add(a10);
        }

        public final int b(int i10) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i10 >= 0 && i10 < recyclerView.f15544e0.b()) {
                return !recyclerView.f15544e0.f15683g ? i10 : recyclerView.f15541d.e(i10, 0);
            }
            StringBuilder sbK = E.z.k(i10, "invalid position ", ". State item count is ");
            sbK.append(recyclerView.f15544e0.b());
            sbK.append(recyclerView.y());
            throw new IndexOutOfBoundsException(sbK.toString());
        }

        public final r c() {
            if (this.f15657g == null) {
                this.f15657g = new r();
            }
            return this.f15657g;
        }

        public final void d() {
            ArrayList<A> arrayList = this.f15653c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                e(size);
            }
            arrayList.clear();
            int[] iArr = RecyclerView.f15509x0;
            androidx.recyclerview.widget.j.b bVar = RecyclerView.this.f15542d0;
            int[] iArr2 = bVar.f15860c;
            if (iArr2 != null) {
                Arrays.fill(iArr2, -1);
            }
            bVar.f15861d = 0;
        }

        public final void e(int i10) {
            ArrayList<A> arrayList = this.f15653c;
            a(arrayList.get(i10), true);
            arrayList.remove(i10);
        }

        public final void f(@NonNull View view) {
            A aI = RecyclerView.I(view);
            boolean zK = aI.k();
            RecyclerView recyclerView = RecyclerView.this;
            if (zK) {
                recyclerView.removeDetachedView(view, false);
            }
            if (aI.j()) {
                aI.f15598n.j(aI);
            } else if (aI.q()) {
                aI.f15594j &= -33;
            }
            g(aI);
            if (recyclerView.f15521J == null || aI.h()) {
                return;
            }
            recyclerView.f15521J.i(aI);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0030  */
        /* JADX WARN: Code duplicated, block: B:39:0x0076  */
        /* JADX WARN: Code duplicated, block: B:41:0x0084  */
        /* JADX WARN: Code duplicated, block: B:43:0x008b  */
        /* JADX WARN: Code duplicated, block: B:46:0x0094 A[LOOP:2: B:42:0x0089->B:46:0x0094, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:73:0x0097 A[EDGE_INSN: B:73:0x0097->B:47:0x0097 BREAK  A[LOOP:1: B:38:0x0074->B:45:0x0091], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:74:0x0097 A[EDGE_INSN: B:74:0x0097->B:47:0x0097 BREAK  A[LOOP:1: B:38:0x0074->B:45:0x0091, LOOP_LABEL: LOOP:1: B:38:0x0074->B:45:0x0091], SYNTHETIC] */
        public final void g(A a10) {
            boolean z10;
            boolean z11;
            int i10;
            int i11;
            androidx.recyclerview.widget.j.b bVar;
            int i12;
            int i13;
            boolean zJ = a10.j();
            boolean z12 = false;
            boolean z13 = true;
            RecyclerView recyclerView = RecyclerView.this;
            View view = a10.f15585a;
            if (zJ || view.getParent() != null) {
                StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(a10.j());
                sb2.append(" isAttached:");
                sb2.append(view.getParent() != null);
                sb2.append(recyclerView.y());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (a10.k()) {
                StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb3.append(a10);
                throw new IllegalArgumentException(C1443e.n(recyclerView, sb3));
            }
            if (a10.p()) {
                throw new IllegalArgumentException(C1443e.n(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            }
            if ((a10.f15594j & 16) == 0) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                if (view.hasTransientState()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            Adapter adapter = recyclerView.f15555k;
            if (a10.h()) {
                if (this.f15656f <= 0 || a10.d(526)) {
                    z11 = false;
                } else {
                    ArrayList<A> arrayList = this.f15653c;
                    int size = arrayList.size();
                    if (size >= this.f15656f && size > 0) {
                        e(0);
                        size--;
                    }
                    int[] iArr = RecyclerView.f15509x0;
                    if (size > 0) {
                        androidx.recyclerview.widget.j.b bVar2 = recyclerView.f15542d0;
                        int i14 = a10.f15587c;
                        if (bVar2.f15860c != null) {
                            int i15 = bVar2.f15861d * 2;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= i15) {
                                    i10 = size - 1;
                                    loop1: while (i10 >= 0) {
                                        i11 = arrayList.get(i10).f15587c;
                                        bVar = recyclerView.f15542d0;
                                        if (bVar.f15860c != null) {
                                            break;
                                        }
                                        i12 = bVar.f15861d * 2;
                                        i13 = 0;
                                        while (true) {
                                            if (i13 < i12) {
                                                break loop1;
                                            } else if (bVar.f15860c[i13] == i11) {
                                                break;
                                            } else {
                                                i13 += 2;
                                            }
                                        }
                                        i10--;
                                    }
                                    size = i10 + 1;
                                } else if (bVar2.f15860c[i16] != i14) {
                                    i16 += 2;
                                }
                            }
                        } else {
                            i10 = size - 1;
                            loop1: while (i10 >= 0) {
                                i11 = arrayList.get(i10).f15587c;
                                bVar = recyclerView.f15542d0;
                                if (bVar.f15860c != null) {
                                    break;
                                    break;
                                }
                                i12 = bVar.f15861d * 2;
                                i13 = 0;
                                while (true) {
                                    if (i13 < i12) {
                                        break loop1;
                                        break loop1;
                                    } else if (bVar.f15860c[i13] == i11) {
                                        break;
                                    } else {
                                        i13 += 2;
                                    }
                                }
                                i10--;
                            }
                            size = i10 + 1;
                        }
                    }
                    arrayList.add(size, a10);
                    z11 = true;
                }
                if (z11) {
                    z13 = false;
                } else {
                    a(a10, true);
                }
                z12 = z11;
            } else {
                z13 = false;
            }
            recyclerView.f15545f.d(a10);
            if (z12 || z13 || !z10) {
                return;
            }
            a10.f15603s = null;
            a10.f15602r = null;
        }

        public final void h(View view) {
            j jVar;
            A aI = RecyclerView.I(view);
            boolean zD = aI.d(12);
            RecyclerView recyclerView = RecyclerView.this;
            if (!zD && aI.l() && (jVar = recyclerView.f15521J) != null && !jVar.g(aI, aI.c())) {
                if (this.f15652b == null) {
                    this.f15652b = new ArrayList<>();
                }
                aI.f15598n = this;
                aI.f15599o = true;
                this.f15652b.add(aI);
                return;
            }
            if (aI.g() && !aI.i() && !recyclerView.f15555k.f15605b) {
                throw new IllegalArgumentException(C1443e.n(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
            }
            aI.f15598n = this;
            aI.f15599o = false;
            this.f15651a.add(aI);
        }

        /* JADX WARN: Code duplicated, block: B:110:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:111:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:193:0x0345 A[EDGE_INSN: B:193:0x0345->B:194:0x0346 BREAK  A[LOOP:6: B:188:0x032d->B:192:0x0342]] */
        /* JADX WARN: Code duplicated, block: B:257:0x0452  */
        /* JADX WARN: Code duplicated, block: B:259:0x0467  */
        /* JADX WARN: Code duplicated, block: B:265:0x0481  */
        /* JADX WARN: Code duplicated, block: B:266:0x0483  */
        /* JADX WARN: Code duplicated, block: B:268:0x0486  */
        /* JADX WARN: Code duplicated, block: B:270:0x048c  */
        /* JADX WARN: Code duplicated, block: B:274:0x04ab  */
        /* JADX WARN: Code duplicated, block: B:276:0x04af  */
        /* JADX WARN: Code duplicated, block: B:279:0x04c0  */
        /* JADX WARN: Code duplicated, block: B:284:0x04de  */
        /* JADX WARN: Code duplicated, block: B:290:0x04f2  */
        /* JADX WARN: Code duplicated, block: B:292:0x04f5  */
        /* JADX WARN: Code duplicated, block: B:294:0x04fd  */
        /* JADX WARN: Code duplicated, block: B:295:0x0502  */
        /* JADX WARN: Code duplicated, block: B:299:0x0508  */
        /* JADX WARN: Code duplicated, block: B:301:0x050c  */
        /* JADX WARN: Code duplicated, block: B:303:0x0512  */
        /* JADX WARN: Code duplicated, block: B:304:0x0514  */
        /* JADX WARN: Code duplicated, block: B:306:0x0518  */
        /* JADX WARN: Code duplicated, block: B:307:0x051d  */
        /* JADX WARN: Code duplicated, block: B:312:0x0530  */
        /* JADX WARN: Code duplicated, block: B:315:0x0535  */
        /* JADX WARN: Code duplicated, block: B:319:0x053e  */
        /* JADX WARN: Code duplicated, block: B:320:0x0548  */
        /* JADX WARN: Code duplicated, block: B:322:0x054e  */
        /* JADX WARN: Code duplicated, block: B:323:0x0558  */
        /* JADX WARN: Code duplicated, block: B:328:0x0561  */
        /* JADX WARN: Code duplicated, block: B:35:0x007d A[EDGE_INSN: B:35:0x007d->B:36:0x007e BREAK  A[LOOP:0: B:14:0x0027->B:20:0x0041]] */
        /* JADX WARN: Code duplicated, block: B:74:0x0123  */
        public final A i(int i10, long j10) {
            boolean z10;
            A aD;
            int iE;
            int i11;
            Adapter<? extends A> adapter;
            boolean z11;
            long nanoTime;
            long j11;
            AccessibilityManager accessibilityManager;
            boolean z12;
            boolean z13;
            androidx.recyclerview.widget.t tVar;
            androidx.recyclerview.widget.t.a aVar;
            View.AccessibilityDelegate accessibilityDelegateC;
            C0580a c0580a;
            ArrayList arrayList;
            ViewGroup.LayoutParams layoutParams;
            long j12;
            ViewGroup.LayoutParams layoutParams2;
            n nVar;
            A aRemove;
            y yVar;
            View viewA;
            A a10;
            View view;
            int iB;
            Adapter adapter2;
            boolean z14;
            int size;
            int iE2;
            RecyclerView recyclerView = RecyclerView.this;
            if (i10 < 0 || i10 >= recyclerView.f15544e0.b()) {
                StringBuilder sbL = E.z.l("Invalid item position ", i10, "(", "). Item count:", i10);
                sbL.append(recyclerView.f15544e0.b());
                sbL.append(recyclerView.y());
                throw new IndexOutOfBoundsException(sbL.toString());
            }
            x xVar = recyclerView.f15544e0;
            boolean z15 = false;
            if (xVar.f15683g) {
                ArrayList<A> arrayList2 = this.f15652b;
                if (arrayList2 != null && (size = arrayList2.size()) != 0) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            if (recyclerView.f15555k.f15605b && (iE2 = recyclerView.f15541d.e(i10, 0)) > 0 && iE2 < recyclerView.f15555k.a()) {
                                long jB = recyclerView.f15555k.b(iE2);
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= size) {
                                        aD = null;
                                        break;
                                    }
                                    A a11 = this.f15652b.get(i13);
                                    if (!a11.q() && a11.f15589e == jB) {
                                        a11.a(32);
                                        aD = a11;
                                        break;
                                    }
                                    i13++;
                                }
                            } else {
                                aD = null;
                                break;
                            }
                        } else {
                            aD = this.f15652b.get(i12);
                            if (!aD.q() && aD.b() == i10) {
                                aD.a(32);
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    aD = null;
                    break;
                }
                z10 = aD != null;
            } else {
                z10 = false;
                aD = null;
            }
            ArrayList<A> arrayList3 = this.f15653c;
            ArrayList<A> arrayList4 = this.f15651a;
            if (aD == null) {
                int size2 = arrayList4.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        androidx.recyclerview.widget.b bVar = recyclerView.f15543e;
                        ArrayList arrayList5 = bVar.f15763c;
                        int size3 = arrayList5.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size3) {
                                view = null;
                                break;
                            }
                            View view2 = (View) arrayList5.get(i15);
                            ((androidx.recyclerview.widget.r) bVar.f15761a).getClass();
                            A aI = RecyclerView.I(view2);
                            if (aI.b() == i10 && !aI.g() && !aI.i()) {
                                view = view2;
                                break;
                            }
                            i15++;
                        }
                        if (view == null) {
                            int size4 = arrayList3.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size4) {
                                    aD = null;
                                    break;
                                }
                                aD = arrayList3.get(i16);
                                if (!aD.g() && aD.b() == i10 && !aD.e()) {
                                    arrayList3.remove(i16);
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            A aI2 = RecyclerView.I(view);
                            androidx.recyclerview.widget.b bVar2 = recyclerView.f15543e;
                            int iIndexOfChild = ((androidx.recyclerview.widget.r) bVar2.f15761a).f15891a.indexOfChild(view);
                            if (iIndexOfChild < 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                            }
                            androidx.recyclerview.widget.b.a aVar2 = bVar2.f15762b;
                            if (!aVar2.d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                            }
                            aVar2.a(iIndexOfChild);
                            bVar2.j(view);
                            androidx.recyclerview.widget.b bVar3 = recyclerView.f15543e;
                            int iIndexOfChild2 = ((androidx.recyclerview.widget.r) bVar3.f15761a).f15891a.indexOfChild(view);
                            if (iIndexOfChild2 == -1) {
                                iB = -1;
                            } else {
                                androidx.recyclerview.widget.b.a aVar3 = bVar3.f15762b;
                                if (aVar3.d(iIndexOfChild2)) {
                                    iB = -1;
                                } else {
                                    iB = iIndexOfChild2 - aVar3.b(iIndexOfChild2);
                                }
                            }
                            if (iB == -1) {
                                StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb2.append(aI2);
                                throw new IllegalStateException(C1443e.n(recyclerView, sb2));
                            }
                            recyclerView.f15543e.c(iB);
                            h(view);
                            aI2.a(8224);
                            aD = aI2;
                            break;
                        }
                    } else {
                        A a12 = arrayList4.get(i14);
                        if (!a12.q() && a12.b() == i10 && !a12.g() && (xVar.f15683g || !a12.i())) {
                            a12.a(32);
                            aD = a12;
                            break;
                        }
                        i14++;
                    }
                }
                if (aD != null) {
                    if (aD.i()) {
                        z14 = xVar.f15683g;
                    } else {
                        int i17 = aD.f15587c;
                        if (i17 < 0 || i17 >= recyclerView.f15555k.a()) {
                            StringBuilder sb3 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb3.append(aD);
                            throw new IndexOutOfBoundsException(C1443e.n(recyclerView, sb3));
                        }
                        if (xVar.f15683g) {
                            adapter2 = recyclerView.f15555k;
                            if (adapter2.f15605b) {
                            }
                            z14 = true;
                        } else {
                            recyclerView.f15555k.getClass();
                            if (aD.f15590f != 0) {
                                z14 = false;
                            } else {
                                adapter2 = recyclerView.f15555k;
                                if (adapter2.f15605b || aD.f15589e == adapter2.b(aD.f15587c)) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                            }
                        }
                    }
                    if (z14) {
                        z10 = true;
                    } else {
                        aD.a(4);
                        if (aD.j()) {
                            recyclerView.removeDetachedView(aD.f15585a, false);
                            aD.f15598n.j(aD);
                        } else if (aD.q()) {
                            aD.f15594j &= -33;
                        }
                        g(aD);
                        aD = null;
                    }
                }
            }
            if (aD == null) {
                int iE3 = recyclerView.f15541d.e(i10, 0);
                if (iE3 < 0 || iE3 >= recyclerView.f15555k.a()) {
                    StringBuilder sbL2 = E.z.l("Inconsistency detected. Invalid item position ", i10, "(offset:", ").state:", iE3);
                    sbL2.append(xVar.b());
                    sbL2.append(recyclerView.y());
                    throw new IndexOutOfBoundsException(sbL2.toString());
                }
                recyclerView.f15555k.getClass();
                Adapter adapter3 = recyclerView.f15555k;
                if (adapter3.f15605b) {
                    long jB2 = adapter3.b(iE3);
                    int size5 = arrayList4.size() - 1;
                    while (true) {
                        if (size5 < 0) {
                            int size6 = arrayList3.size() - 1;
                            while (true) {
                                if (size6 >= 0) {
                                    a10 = arrayList3.get(size6);
                                    if (a10.f15589e != jB2 || a10.e()) {
                                        size6--;
                                    } else {
                                        if (a10.f15590f == 0) {
                                            arrayList3.remove(size6);
                                            break;
                                        }
                                        e(size6);
                                    }
                                }
                                a10 = null;
                                break;
                            }
                        }
                        A a13 = arrayList4.get(size5);
                        if (a13.f15589e == jB2 && !a13.q()) {
                            if (a13.f15590f == 0) {
                                a13.a(32);
                                if (a13.i() && !xVar.f15683g) {
                                    a13.f15594j = (a13.f15594j & (-15)) | 2;
                                }
                                a10 = a13;
                                break;
                            }
                            arrayList4.remove(size5);
                            View view3 = a13.f15585a;
                            recyclerView.removeDetachedView(view3, false);
                            A aI3 = RecyclerView.I(view3);
                            aI3.f15598n = null;
                            aI3.f15599o = false;
                            aI3.f15594j &= -33;
                            g(aI3);
                        }
                        size5--;
                    }
                    if (a10 != null) {
                        a10.f15587c = iE3;
                        aD = a10;
                        z10 = true;
                    } else {
                        aD = a10;
                    }
                }
                if (aD == null && (yVar = this.f15658h) != null && (viewA = yVar.a()) != null) {
                    aD = recyclerView.H(viewA);
                    if (aD == null) {
                        throw new IllegalArgumentException(C1443e.n(recyclerView, new StringBuilder("getViewForPositionAndType returned a view which does not have a ViewHolder")));
                    }
                    if (aD.p()) {
                        throw new IllegalArgumentException(C1443e.n(recyclerView, new StringBuilder("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view.")));
                    }
                }
                if (aD == null) {
                    r.a aVar4 = c().f15645a.get(0);
                    if (aVar4 == null) {
                        aRemove = null;
                        break;
                    }
                    ArrayList<A> arrayList6 = aVar4.f15647a;
                    if (!arrayList6.isEmpty()) {
                        int size7 = arrayList6.size() - 1;
                        while (true) {
                            if (size7 < 0) {
                                aRemove = null;
                                break;
                            }
                            if (!arrayList6.get(size7).e()) {
                                aRemove = arrayList6.remove(size7);
                                break;
                            }
                            size7--;
                        }
                    } else {
                        aRemove = null;
                        break;
                    }
                    if (aRemove != null) {
                        aRemove.n();
                        int[] iArr = RecyclerView.f15509x0;
                    }
                    aD = aRemove;
                }
                if (aD == null) {
                    long nanoTime2 = recyclerView.getNanoTime();
                    if (j10 != Long.MAX_VALUE) {
                        long j13 = this.f15657g.a(0).f15649c;
                        if (!(j13 == 0 || j13 + nanoTime2 < j10)) {
                            return null;
                        }
                    }
                    Adapter adapter4 = recyclerView.f15555k;
                    adapter4.getClass();
                    try {
                        int i18 = A0.l.f77a;
                        Trace.beginSection("RV CreateView");
                        aD = adapter4.d(recyclerView);
                        View view4 = aD.f15585a;
                        if (view4.getParent() != null) {
                            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                        }
                        aD.f15590f = 0;
                        Trace.endSection();
                        int[] iArr2 = RecyclerView.f15509x0;
                        RecyclerView recyclerViewD = RecyclerView.D(view4);
                        if (recyclerViewD != null) {
                            aD.f15586b = new WeakReference<>(recyclerViewD);
                        }
                        long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                        r.a aVarA = this.f15657g.a(0);
                        long j14 = aVarA.f15649c;
                        if (j14 != 0) {
                            nanoTime3 = (nanoTime3 / 4) + ((j14 / 4) * 3);
                        }
                        aVarA.f15649c = nanoTime3;
                    } catch (Throwable th) {
                        int i19 = A0.l.f77a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            View view5 = aD.f15585a;
            if (z10 && !xVar.f15683g && aD.d(Segment.SIZE)) {
                aD.f15594j &= -8193;
                if (xVar.f15686j) {
                    j.e(aD);
                    j jVar = recyclerView.f15521J;
                    aD.c();
                    jVar.getClass();
                    j.b bVar4 = new j.b();
                    bVar4.f15617a = view5.getLeft();
                    bVar4.f15618b = view5.getTop();
                    view5.getRight();
                    view5.getBottom();
                    recyclerView.U(aD, bVar4);
                }
            }
            if (!xVar.f15683g || !aD.f()) {
                if (aD.f()) {
                    if (((aD.f15594j & 2) != 0) || aD.g()) {
                        iE = recyclerView.f15541d.e(i10, 0);
                        aD.f15603s = null;
                        aD.f15602r = recyclerView;
                        i11 = aD.f15590f;
                        long nanoTime4 = recyclerView.getNanoTime();
                        if (j10 != Long.MAX_VALUE) {
                            j12 = this.f15657g.a(i11).f15650d;
                            if (j12 != 0) {
                            }
                        }
                        adapter = recyclerView.f15555k;
                        adapter.getClass();
                        if (aD.f15603s == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            aD.f15587c = iE;
                            if (adapter.f15605b) {
                                aD.f15589e = adapter.b(iE);
                            }
                            aD.f15594j = (aD.f15594j & (-520)) | 1;
                            int i20 = A0.l.f77a;
                            Trace.beginSection("RV OnBindView");
                        }
                        aD.f15603s = adapter;
                        aD.c();
                        adapter.c(aD, iE);
                        if (z11) {
                            arrayList = aD.f15595k;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            aD.f15594j &= -1025;
                            layoutParams = view5.getLayoutParams();
                            if (layoutParams instanceof n) {
                                ((n) layoutParams).f15643c = true;
                            }
                            int i21 = A0.l.f77a;
                            Trace.endSection();
                        }
                        nanoTime = recyclerView.getNanoTime() - nanoTime4;
                        r.a aVarA2 = this.f15657g.a(aD.f15590f);
                        j11 = aVarA2.f15650d;
                        if (j11 != 0) {
                            nanoTime = (nanoTime / 4) + ((j11 / 4) * 3);
                        }
                        aVarA2.f15650d = nanoTime;
                        accessibilityManager = recyclerView.f15583z;
                        if (accessibilityManager == null) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            WeakHashMap<View, V> weakHashMap = L.f1469a;
                            if (view5.getImportantForAccessibility() == 0) {
                                z13 = true;
                                view5.setImportantForAccessibility(1);
                            } else {
                                z13 = true;
                            }
                            tVar = recyclerView.f15558l0;
                            if (tVar != null) {
                                aVar = tVar.f15894e;
                                if (aVar != null) {
                                    accessibilityDelegateC = L.c(view5);
                                    if (accessibilityDelegateC == null) {
                                        c0580a = null;
                                    } else if (accessibilityDelegateC instanceof C0580a.C0021a) {
                                        c0580a = ((C0580a.C0021a) accessibilityDelegateC).f1526a;
                                    } else {
                                        c0580a = new C0580a(accessibilityDelegateC);
                                    }
                                    if (c0580a != null) {
                                        aVar.f15896e.put(view5, c0580a);
                                    }
                                }
                                L.n(view5, aVar);
                            }
                        } else {
                            z13 = true;
                        }
                        if (xVar.f15683g) {
                            aD.f15591g = i10;
                        }
                        z15 = z13;
                    }
                } else {
                    iE = recyclerView.f15541d.e(i10, 0);
                    aD.f15603s = null;
                    aD.f15602r = recyclerView;
                    i11 = aD.f15590f;
                    long nanoTime5 = recyclerView.getNanoTime();
                    if (j10 != Long.MAX_VALUE) {
                        j12 = this.f15657g.a(i11).f15650d;
                        if (j12 != 0 || j12 + nanoTime5 < j10) {
                        }
                    }
                    adapter = recyclerView.f15555k;
                    adapter.getClass();
                    if (aD.f15603s == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        aD.f15587c = iE;
                        if (adapter.f15605b) {
                            aD.f15589e = adapter.b(iE);
                        }
                        aD.f15594j = (aD.f15594j & (-520)) | 1;
                        int i22 = A0.l.f77a;
                        Trace.beginSection("RV OnBindView");
                    }
                    aD.f15603s = adapter;
                    aD.c();
                    adapter.c(aD, iE);
                    if (z11) {
                        arrayList = aD.f15595k;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        aD.f15594j &= -1025;
                        layoutParams = view5.getLayoutParams();
                        if (layoutParams instanceof n) {
                            ((n) layoutParams).f15643c = true;
                        }
                        int i23 = A0.l.f77a;
                        Trace.endSection();
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime5;
                    r.a aVarA3 = this.f15657g.a(aD.f15590f);
                    j11 = aVarA3.f15650d;
                    if (j11 != 0) {
                        nanoTime = (nanoTime / 4) + ((j11 / 4) * 3);
                    }
                    aVarA3.f15650d = nanoTime;
                    accessibilityManager = recyclerView.f15583z;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                        if (view5.getImportantForAccessibility() == 0) {
                            z13 = true;
                            view5.setImportantForAccessibility(1);
                        } else {
                            z13 = true;
                        }
                        tVar = recyclerView.f15558l0;
                        if (tVar != null) {
                            aVar = tVar.f15894e;
                            if (aVar != null) {
                                accessibilityDelegateC = L.c(view5);
                                if (accessibilityDelegateC == null) {
                                    c0580a = null;
                                } else if (accessibilityDelegateC instanceof C0580a.C0021a) {
                                    c0580a = ((C0580a.C0021a) accessibilityDelegateC).f1526a;
                                } else {
                                    c0580a = new C0580a(accessibilityDelegateC);
                                }
                                if (c0580a != null && c0580a != aVar) {
                                    aVar.f15896e.put(view5, c0580a);
                                }
                            }
                            L.n(view5, aVar);
                        }
                    } else {
                        z13 = true;
                    }
                    if (xVar.f15683g) {
                        aD.f15591g = i10;
                    }
                    z15 = z13;
                }
                layoutParams2 = view5.getLayoutParams();
                if (layoutParams2 == null) {
                    nVar = (n) recyclerView.generateDefaultLayoutParams();
                    view5.setLayoutParams(nVar);
                } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                    nVar = (n) layoutParams2;
                } else {
                    nVar = (n) recyclerView.generateLayoutParams(layoutParams2);
                    view5.setLayoutParams(nVar);
                }
                nVar.f15641a = aD;
                if (z10 || !z15) {
                    z13 = false;
                }
                nVar.f15644d = z13;
                return aD;
            }
            aD.f15591g = i10;
            z13 = true;
            layoutParams2 = view5.getLayoutParams();
            if (layoutParams2 == null) {
                nVar = (n) recyclerView.generateDefaultLayoutParams();
                view5.setLayoutParams(nVar);
            } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                nVar = (n) recyclerView.generateLayoutParams(layoutParams2);
                view5.setLayoutParams(nVar);
            } else {
                nVar = (n) layoutParams2;
            }
            nVar.f15641a = aD;
            if (z10) {
                z13 = false;
            } else {
                z13 = false;
            }
            nVar.f15644d = z13;
            return aD;
        }

        public final void j(A a10) {
            if (a10.f15599o) {
                this.f15652b.remove(a10);
            } else {
                this.f15651a.remove(a10);
            }
            a10.f15598n = null;
            a10.f15599o = false;
            a10.f15594j &= -33;
        }

        public final void k() {
            m mVar = RecyclerView.this.f15557l;
            this.f15656f = this.f15655e + (mVar != null ? mVar.f15629j : 0);
            ArrayList<A> arrayList = this.f15653c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f15656f; size--) {
                e(size);
            }
        }
    }

    public interface t {
        void a();
    }

    public class u extends g {
        public u() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public final void a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            recyclerView.f15544e0.f15682f = true;
            recyclerView.T(true);
            if (recyclerView.f15541d.f()) {
                return;
            }
            recyclerView.requestLayout();
        }
    }

    public static class v extends M0.a {
        public static final Parcelable.Creator<v> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f15661c;

        public class a implements Parcelable.ClassLoaderCreator<v> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new v(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final v createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new v(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new v[i10];
            }
        }

        public v(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f15661c = parcel.readParcelable(classLoader == null ? m.class.getClassLoader() : classLoader);
        }

        public v(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f15661c, 0);
        }
    }

    public static abstract class w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f15663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m f15664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15665d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15666e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f15667f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f15669h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15662a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final a f15668g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f15671b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f15672c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f15673d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Interpolator f15674e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f15675f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f15676g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            public a(int i10, int i11, int i12) {
                this(i10, i11, i12, null);
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f15673d = -1;
                this.f15675f = false;
                this.f15676g = 0;
                this.f15670a = i10;
                this.f15671b = i11;
                this.f15672c = i12;
                this.f15674e = interpolator;
            }

            public final void a(RecyclerView recyclerView) {
                int i10 = this.f15673d;
                if (i10 >= 0) {
                    this.f15673d = -1;
                    recyclerView.M(i10);
                    this.f15675f = false;
                    return;
                }
                if (!this.f15675f) {
                    this.f15676g = 0;
                    return;
                }
                Interpolator interpolator = this.f15674e;
                if (interpolator != null && this.f15672c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i11 = this.f15672c;
                if (i11 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.f15538b0.b(this.f15670a, this.f15671b, i11, interpolator);
                int i12 = this.f15676g + 1;
                this.f15676g = i12;
                if (i12 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f15675f = false;
            }
        }

        public interface b {
            PointF a(int i10);
        }

        public PointF a(int i10) {
            Object obj = this.f15664c;
            if (obj instanceof b) {
                return ((b) obj).a(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public final void b(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f15663b;
            if (this.f15662a == -1 || recyclerView == null) {
                f();
            }
            if (this.f15665d && this.f15667f == null && this.f15664c != null && (pointFA = a(this.f15662a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.Y((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f15665d = false;
            View view = this.f15667f;
            a aVar = this.f15668g;
            if (view != null) {
                this.f15663b.getClass();
                A aI = RecyclerView.I(view);
                if ((aI != null ? aI.b() : -1) == this.f15662a) {
                    View view2 = this.f15667f;
                    x xVar = recyclerView.f15544e0;
                    e(view2, aVar);
                    aVar.a(recyclerView);
                    f();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f15667f = null;
                }
            }
            if (this.f15666e) {
                x xVar2 = recyclerView.f15544e0;
                c(i10, i11, aVar);
                boolean z10 = aVar.f15673d >= 0;
                aVar.a(recyclerView);
                if (z10 && this.f15666e) {
                    this.f15665d = true;
                    recyclerView.f15538b0.a();
                }
            }
        }

        public abstract void c(int i10, int i11, @NonNull a aVar);

        public abstract void d();

        public abstract void e(@NonNull View view, @NonNull a aVar);

        public final void f() {
            if (this.f15666e) {
                this.f15666e = false;
                d();
                this.f15663b.f15544e0.f15677a = -1;
                this.f15667f = null;
                this.f15662a = -1;
                this.f15665d = false;
                m mVar = this.f15664c;
                if (mVar.f15624e == this) {
                    mVar.f15624e = null;
                }
                this.f15664c = null;
                this.f15663b = null;
            }
        }
    }

    public static class x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15677a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15678b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15679c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15680d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15681e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f15682f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f15683g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f15684h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f15685i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f15686j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f15687k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f15688l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f15689m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f15690n;

        public final void a(int i10) {
            if ((this.f15680d & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f15680d));
        }

        public final int b() {
            return this.f15683g ? this.f15678b - this.f15679c : this.f15681e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
            sb2.append(this.f15677a);
            sb2.append(", mData=null, mItemCount=");
            sb2.append(this.f15681e);
            sb2.append(", mIsMeasuring=");
            sb2.append(this.f15685i);
            sb2.append(", mPreviousLayoutItemCount=");
            sb2.append(this.f15678b);
            sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sb2.append(this.f15679c);
            sb2.append(", mStructureChanged=");
            sb2.append(this.f15682f);
            sb2.append(", mInPreLayout=");
            sb2.append(this.f15683g);
            sb2.append(", mRunSimpleAnimations=");
            sb2.append(this.f15686j);
            sb2.append(", mRunPredictiveAnimations=");
            return p183l7.i.j(sb2, this.f15687k, '}');
        }
    }

    public static abstract class y {
        public abstract View a();
    }

    public class z implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public OverScroller f15693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Interpolator f15694d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15695e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f15696f;

        public z() {
            c cVar = RecyclerView.f15511z0;
            this.f15694d = cVar;
            this.f15695e = false;
            this.f15696f = false;
            this.f15693c = new OverScroller(RecyclerView.this.getContext(), cVar);
        }

        public final void a() {
            if (this.f15695e) {
                this.f15696f = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            recyclerView.postOnAnimation(this);
        }

        public final void b(int i10, int i11, int i12, Interpolator interpolator) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i12 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i10);
                int iAbs2 = Math.abs(i11);
                boolean z10 = iAbs > iAbs2;
                int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
                if (!z10) {
                    iAbs = iAbs2;
                }
                i12 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.f15511z0;
            }
            if (this.f15694d != interpolator) {
                this.f15694d = interpolator;
                this.f15693c = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.f15692b = 0;
            this.f15691a = 0;
            recyclerView.setScrollState(2);
            this.f15693c.startScroll(0, 0, i10, i11, i13);
            a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f15557l == null) {
                recyclerView.removeCallbacks(this);
                this.f15693c.abortAnimation();
                return;
            }
            this.f15696f = false;
            this.f15695e = true;
            recyclerView.m();
            OverScroller overScroller = this.f15693c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i15 = currX - this.f15691a;
                int i16 = currY - this.f15692b;
                this.f15691a = currX;
                this.f15692b = currY;
                int[] iArr = recyclerView.f15568q0;
                iArr[0] = 0;
                iArr[1] = 0;
                boolean zR = recyclerView.r(i15, i16, 1, iArr, null);
                int[] iArr2 = recyclerView.f15568q0;
                if (zR) {
                    i15 -= iArr2[0];
                    i16 -= iArr2[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.l(i15, i16);
                }
                if (recyclerView.f15555k != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    recyclerView.Y(i15, i16, iArr2);
                    int i17 = iArr2[0];
                    int i18 = iArr2[1];
                    int i19 = i15 - i17;
                    int i20 = i16 - i18;
                    w wVar = recyclerView.f15557l.f15624e;
                    if (wVar != null && !wVar.f15665d && wVar.f15666e) {
                        int iB = recyclerView.f15544e0.b();
                        if (iB == 0) {
                            wVar.f();
                        } else if (wVar.f15662a >= iB) {
                            wVar.f15662a = iB - 1;
                            wVar.b(i17, i18);
                        } else {
                            wVar.b(i17, i18);
                        }
                    }
                    i13 = i17;
                    i10 = i19;
                    i11 = i20;
                    i12 = i18;
                } else {
                    i10 = i15;
                    i11 = i16;
                    i12 = 0;
                    i13 = 0;
                }
                if (!recyclerView.f15563o.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.f15568q0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                int i21 = i12;
                recyclerView.s(i13, i12, i10, i11, null, 1, iArr3);
                int i22 = i10 - iArr2[0];
                int i23 = i11 - iArr2[1];
                if (i13 != 0 || i21 != 0) {
                    recyclerView.t(i13, i21);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i22 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i23 != 0));
                w wVar2 = recyclerView.f15557l.f15624e;
                if ((wVar2 == null || !wVar2.f15665d) && z10) {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i22 < 0) {
                            i14 = -currVelocity;
                        } else {
                            i14 = i22 > 0 ? currVelocity : 0;
                        }
                        if (i23 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i23 <= 0) {
                            currVelocity = 0;
                        }
                        if (i14 < 0) {
                            recyclerView.v();
                            if (recyclerView.f15517F.isFinished()) {
                                recyclerView.f15517F.onAbsorb(-i14);
                            }
                        } else if (i14 > 0) {
                            recyclerView.w();
                            if (recyclerView.f15519H.isFinished()) {
                                recyclerView.f15519H.onAbsorb(i14);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.x();
                            if (recyclerView.f15518G.isFinished()) {
                                recyclerView.f15518G.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.u();
                            if (recyclerView.f15520I.isFinished()) {
                                recyclerView.f15520I.onAbsorb(currVelocity);
                            }
                        }
                        if (i14 != 0 || currVelocity != 0) {
                            WeakHashMap<View, V> weakHashMap = L.f1469a;
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                    androidx.recyclerview.widget.j.b bVar = recyclerView.f15542d0;
                    int[] iArr4 = bVar.f15860c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    bVar.f15861d = 0;
                } else {
                    a();
                    androidx.recyclerview.widget.j jVar = recyclerView.f15540c0;
                    if (jVar != null) {
                        jVar.a(recyclerView, i13, i21);
                    }
                }
            }
            w wVar3 = recyclerView.f15557l.f15624e;
            if (wVar3 != null && wVar3.f15665d) {
                wVar3.b(0, 0);
            }
            this.f15695e = false;
            if (!this.f15696f) {
                recyclerView.setScrollState(0);
                recyclerView.d0(1);
            } else {
                recyclerView.removeCallbacks(this);
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        f15510y0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f15511z0 = new c();
    }

    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.recyclerViewStyle);
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet, int i10) throws NoSuchMethodException {
        int i11;
        char c10;
        Object[] objArr;
        Constructor constructor;
        super(context, attributeSet, i10);
        this.f15535a = new u();
        this.f15537b = new s();
        this.f15545f = new androidx.recyclerview.widget.z();
        new RunnableC1500a();
        this.f15549h = new Rect();
        this.f15551i = new Rect();
        this.f15553j = new RectF();
        this.f15561n = new ArrayList();
        this.f15563o = new ArrayList<>();
        this.f15565p = new ArrayList<>();
        this.f15575u = 0;
        this.f15512A = false;
        this.f15513B = false;
        this.f15514C = 0;
        this.f15515D = 0;
        this.f15516E = new i();
        this.f15521J = new androidx.recyclerview.widget.c();
        this.f15522K = 0;
        this.f15523L = -1;
        this.f15533V = Float.MIN_VALUE;
        this.f15534W = Float.MIN_VALUE;
        this.f15536a0 = true;
        this.f15538b0 = new z();
        this.f15542d0 = new androidx.recyclerview.widget.j.b();
        this.f15544e0 = new x();
        this.f15550h0 = false;
        this.f15552i0 = false;
        k kVar = new k();
        this.f15554j0 = kVar;
        this.f15556k0 = false;
        this.f15560m0 = new int[2];
        this.f15564o0 = new int[2];
        this.f15566p0 = new int[2];
        this.f15568q0 = new int[2];
        this.f15570r0 = new ArrayList();
        this.f15572s0 = new b();
        this.f15576u0 = 0;
        this.f15578v0 = 0;
        this.f15580w0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f15529R = viewConfiguration.getScaledTouchSlop();
        this.f15533V = N.a(viewConfiguration);
        this.f15534W = N.b(viewConfiguration);
        this.f15531T = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15532U = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f15521J.f15611a = kVar;
        this.f15541d = new a(new androidx.recyclerview.widget.s(this));
        this.f15543e = new androidx.recyclerview.widget.b(new androidx.recyclerview.widget.r(this));
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (L.f.c(this) == 0) {
            L.f.m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f15583z = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.t(this));
        int[] iArr = p177l1.a.f33027a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        L.m(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f15547g = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(C1443e.n(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            i11 = 4;
            c10 = 2;
            new androidx.recyclerview.widget.i(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.fastscroll_margin));
        } else {
            i11 = 4;
            c10 = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(m.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f15510y0);
                        objArr = new Object[i11];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c10] = Integer.valueOf(i10);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e10) {
                        try {
                            objArr = null;
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e11) {
                            e11.initCause(e10);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e11);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((m) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e16);
                }
            }
        }
        int[] iArr2 = f15509x0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        L.m(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i10);
        boolean z10 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z10);
    }

    public static RecyclerView D(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewD = D(viewGroup.getChildAt(i10));
            if (recyclerViewD != null) {
                return recyclerViewD;
            }
        }
        return null;
    }

    public static A I(View view) {
        if (view == null) {
            return null;
        }
        return ((n) view.getLayoutParams()).f15641a;
    }

    private E0.r getScrollingChildHelper() {
        if (this.f15562n0 == null) {
            this.f15562n0 = new E0.r(this);
        }
        return this.f15562n0;
    }

    public static void j(@NonNull A a10) {
        WeakReference<RecyclerView> weakReference = a10.f15586b;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == a10.f15585a) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            a10.f15586b = null;
        }
    }

    public final View A(@NonNull View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean B(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList<p> arrayList = this.f15565p;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = arrayList.get(i10);
            if (pVar.b(motionEvent) && action != 3) {
                this.f15567q = pVar;
                return true;
            }
        }
        return false;
    }

    public final void C(int[] iArr) {
        int iE = this.f15543e.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iE; i12++) {
            A aI = I(this.f15543e.d(i12));
            if (!aI.p()) {
                int iB = aI.b();
                if (iB < i10) {
                    i10 = iB;
                }
                if (iB > i11) {
                    i11 = iB;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public final A E(int i10) {
        A a10 = null;
        if (this.f15512A) {
            return null;
        }
        int iH = this.f15543e.h();
        for (int i11 = 0; i11 < iH; i11++) {
            A aI = I(this.f15543e.g(i11));
            if (aI != null && !aI.i() && F(aI) == i10) {
                if (!this.f15543e.f15763c.contains(aI.f15585a)) {
                    return aI;
                }
                a10 = aI;
            }
        }
        return a10;
    }

    public final int F(A a10) {
        if (a10.d(524) || !a10.f()) {
            return -1;
        }
        a aVar = this.f15541d;
        int i10 = a10.f15587c;
        ArrayList<a.b> arrayList = aVar.f15752b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            a.b bVar = arrayList.get(i11);
            int i12 = bVar.f15757a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f15758b;
                    if (i13 <= i10) {
                        int i14 = bVar.f15760d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f15758b;
                    if (i15 == i10) {
                        i10 = bVar.f15760d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f15760d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f15758b <= i10) {
                i10 += bVar.f15760d;
            }
        }
        return i10;
    }

    public final long G(A a10) {
        return this.f15555k.f15605b ? a10.f15589e : a10.f15587c;
    }

    public final A H(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect J(View view) {
        n nVar = (n) view.getLayoutParams();
        boolean z10 = nVar.f15643c;
        Rect rect = nVar.f15642b;
        if (!z10) {
            return rect;
        }
        if (this.f15544e0.f15683g && (nVar.f15641a.l() || nVar.f15641a.g())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList<l> arrayList = this.f15563o;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Rect rect2 = this.f15549h;
            rect2.set(0, 0, 0, 0);
            arrayList.get(i10).getClass();
            ((n) view.getLayoutParams()).f15641a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        nVar.f15643c = false;
        return rect;
    }

    public final boolean K() {
        return !this.f15573t || this.f15512A || this.f15541d.f();
    }

    public final boolean L() {
        return this.f15514C > 0;
    }

    public final void M(int i10) {
        if (this.f15557l == null) {
            return;
        }
        setScrollState(2);
        this.f15557l.m0(i10);
        awakenScrollBars();
    }

    public final void N() {
        int iH = this.f15543e.h();
        for (int i10 = 0; i10 < iH; i10++) {
            ((n) this.f15543e.g(i10).getLayoutParams()).f15643c = true;
        }
        ArrayList<A> arrayList = this.f15537b.f15653c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            n nVar = (n) arrayList.get(i11).f15585a.getLayoutParams();
            if (nVar != null) {
                nVar.f15643c = true;
            }
        }
    }

    public final void O(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iH = this.f15543e.h();
        for (int i13 = 0; i13 < iH; i13++) {
            A aI = I(this.f15543e.g(i13));
            if (aI != null && !aI.p()) {
                int i14 = aI.f15587c;
                x xVar = this.f15544e0;
                if (i14 >= i12) {
                    aI.m(-i11, z10);
                    xVar.f15682f = true;
                } else if (i14 >= i10) {
                    aI.a(8);
                    aI.m(-i11, z10);
                    aI.f15587c = i10 - 1;
                    xVar.f15682f = true;
                }
            }
        }
        s sVar = this.f15537b;
        ArrayList<A> arrayList = sVar.f15653c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            A a10 = arrayList.get(size);
            if (a10 != null) {
                int i15 = a10.f15587c;
                if (i15 >= i12) {
                    a10.m(-i11, z10);
                } else if (i15 >= i10) {
                    a10.a(8);
                    sVar.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void P() {
        this.f15514C++;
    }

    public final void Q(boolean z10) {
        int i10;
        AccessibilityManager accessibilityManager;
        int i11 = this.f15514C - 1;
        this.f15514C = i11;
        if (i11 < 1) {
            this.f15514C = 0;
            if (z10) {
                int i12 = this.f15582y;
                this.f15582y = 0;
                if (i12 != 0 && (accessibilityManager = this.f15583z) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i12);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.f15570r0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    A a10 = (A) arrayList.get(size);
                    if (a10.f15585a.getParent() == this && !a10.p() && (i10 = a10.f15601q) != -1) {
                        WeakHashMap<View, V> weakHashMap = L.f1469a;
                        a10.f15585a.setImportantForAccessibility(i10);
                        a10.f15601q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f15523L) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f15523L = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f15527P = x10;
            this.f15525N = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f15528Q = y10;
            this.f15526O = y10;
        }
    }

    public final void S() {
        if (this.f15556k0 || !this.f15569r) {
            return;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        postOnAnimation(this.f15572s0);
        this.f15556k0 = true;
    }

    public final void T(boolean z10) {
        this.f15513B = z10 | this.f15513B;
        this.f15512A = true;
        int iH = this.f15543e.h();
        for (int i10 = 0; i10 < iH; i10++) {
            A aI = I(this.f15543e.g(i10));
            if (aI != null && !aI.p()) {
                aI.a(6);
            }
        }
        N();
        s sVar = this.f15537b;
        ArrayList<A> arrayList = sVar.f15653c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            A a10 = arrayList.get(i11);
            if (a10 != null) {
                a10.a(6);
                a10.a(1024);
            }
        }
        Adapter adapter = RecyclerView.this.f15555k;
        if (adapter == null || !adapter.f15605b) {
            sVar.d();
        }
    }

    public final void U(A a10, j.b bVar) {
        a10.f15594j &= -8193;
        boolean z10 = this.f15544e0.f15684h;
        androidx.recyclerview.widget.z zVar = this.f15545f;
        if (z10 && a10.l() && !a10.i() && !a10.p()) {
            zVar.f15911b.f(G(a10), a10);
        }
        p080f0.h<A, androidx.recyclerview.widget.z.a> hVar = zVar.f15910a;
        androidx.recyclerview.widget.z.a aVarA = hVar.get(a10);
        if (aVarA == null) {
            aVarA = androidx.recyclerview.widget.z.a.a();
            hVar.put(a10, aVarA);
        }
        aVarA.f15914b = bVar;
        aVarA.f15913a |= 4;
    }

    public final void V(@NonNull View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f15549h;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof n) {
            n nVar = (n) layoutParams;
            if (!nVar.f15643c) {
                int i10 = rect.left;
                Rect rect2 = nVar.f15642b;
                rect.left = i10 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f15557l.j0(this, view, this.f15549h, !this.f15573t, view2 == null);
    }

    public final void W() {
        VelocityTracker velocityTracker = this.f15524M;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        d0(0);
        EdgeEffect edgeEffect = this.f15517F;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f15517F.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f15518G;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f15518G.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f15519H;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f15519H.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f15520I;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f15520I.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:36:0x0107 A[DONT_INVERT, PHI: r4
      0x0107: PHI (r4v10 boolean) = (r4v8 boolean), (r4v11 boolean) binds: [B:34:0x00ee, B:32:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x0111  */
    public final boolean X(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        m();
        Adapter adapter = this.f15555k;
        int[] iArr = this.f15568q0;
        if (adapter != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            Y(i10, i11, iArr);
            int i17 = iArr[0];
            int i18 = iArr[1];
            i13 = i17;
            i14 = i18;
            i15 = i10 - i17;
            i16 = i11 - i18;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f15563o.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        s(i13, i14, i15, i16, this.f15564o0, i12, iArr);
        int i19 = iArr[0];
        int i20 = i15 - i19;
        int i21 = iArr[1];
        int i22 = i16 - i21;
        boolean z11 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.f15527P;
        int[] iArr2 = this.f15564o0;
        int i24 = iArr2[0];
        this.f15527P = i23 - i24;
        int i25 = this.f15528Q;
        int i26 = iArr2[1];
        this.f15528Q = i25 - i26;
        int[] iArr3 = this.f15566p0;
        iArr3[0] = iArr3[0] + i24;
        iArr3[1] = iArr3[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x10 = motionEvent.getX();
                float f10 = i20;
                float y10 = motionEvent.getY();
                float f11 = i22;
                if (f10 < 0.0f) {
                    v();
                    K0.d.a.a(this.f15517F, (-f10) / getWidth(), 1.0f - (y10 / getHeight()));
                } else {
                    if (f10 > 0.0f) {
                        w();
                        K0.d.a.a(this.f15519H, f10 / getWidth(), y10 / getHeight());
                    } else {
                        z10 = false;
                    }
                    if (f11 < 0.0f) {
                        x();
                        K0.d.a.a(this.f15518G, (-f11) / getHeight(), x10 / getWidth());
                    } else if (f11 > 0.0f) {
                        u();
                        K0.d.a.a(this.f15520I, f11 / getHeight(), 1.0f - (x10 / getWidth()));
                    } else if (z10 || f10 != 0.0f || f11 != 0.0f) {
                        WeakHashMap<View, V> weakHashMap = L.f1469a;
                        postInvalidateOnAnimation();
                    }
                    z10 = true;
                    if (z10) {
                        WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap<View, V> weakHashMap3 = L.f1469a;
                        postInvalidateOnAnimation();
                    }
                }
                z10 = true;
                if (f11 < 0.0f) {
                    x();
                    K0.d.a.a(this.f15518G, (-f11) / getHeight(), x10 / getWidth());
                } else if (f11 > 0.0f) {
                    u();
                    K0.d.a.a(this.f15520I, f11 / getHeight(), 1.0f - (x10 / getWidth()));
                } else if (z10) {
                    WeakHashMap<View, V> weakHashMap4 = L.f1469a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap<View, V> weakHashMap5 = L.f1469a;
                    postInvalidateOnAnimation();
                }
                z10 = true;
                if (z10) {
                    WeakHashMap<View, V> weakHashMap6 = L.f1469a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap<View, V> weakHashMap7 = L.f1469a;
                    postInvalidateOnAnimation();
                }
            }
            l(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            t(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z11 && i13 == 0 && i14 == 0) ? false : true;
    }

    public final void Y(int i10, int i11, int[] iArr) {
        A a10;
        androidx.recyclerview.widget.b bVar = this.f15543e;
        b0();
        P();
        int i12 = A0.l.f77a;
        Trace.beginSection("RV Scroll");
        x xVar = this.f15544e0;
        z(xVar);
        s sVar = this.f15537b;
        int iL0 = i10 != 0 ? this.f15557l.l0(i10, sVar, xVar) : 0;
        int iN0 = i11 != 0 ? this.f15557l.n0(i11, sVar, xVar) : 0;
        Trace.endSection();
        int iE = bVar.e();
        for (int i13 = 0; i13 < iE; i13++) {
            View viewD = bVar.d(i13);
            A aH = H(viewD);
            if (aH != null && (a10 = aH.f15593i) != null) {
                int left = viewD.getLeft();
                int top = viewD.getTop();
                View view = a10.f15585a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        Q(true);
        c0(false);
        if (iArr != null) {
            iArr[0] = iL0;
            iArr[1] = iN0;
        }
    }

    public final void Z(int i10) {
        w wVar;
        if (this.f15579w) {
            return;
        }
        setScrollState(0);
        z zVar = this.f15538b0;
        RecyclerView.this.removeCallbacks(zVar);
        zVar.f15693c.abortAnimation();
        m mVar = this.f15557l;
        if (mVar != null && (wVar = mVar.f15624e) != null) {
            wVar.f();
        }
        m mVar2 = this.f15557l;
        if (mVar2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            mVar2.m0(i10);
            awakenScrollBars();
        }
    }

    public final void a0(int i10, int i11, boolean z10) {
        m mVar = this.f15557l;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15579w) {
            return;
        }
        if (!mVar.d()) {
            i10 = 0;
        }
        if (!this.f15557l.e()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (z10) {
            int i12 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i12 |= 2;
            }
            getScrollingChildHelper().g(i12, 1);
        }
        this.f15538b0.b(i10, i11, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        m mVar = this.f15557l;
        if (mVar != null) {
            mVar.getClass();
        }
        super.addFocusables(arrayList, i10, i11);
    }

    public final void b0() {
        int i10 = this.f15575u + 1;
        this.f15575u = i10;
        if (i10 != 1 || this.f15579w) {
            return;
        }
        this.f15577v = false;
    }

    public final void c0(boolean z10) {
        if (this.f15575u < 1) {
            this.f15575u = 1;
        }
        if (!z10 && !this.f15579w) {
            this.f15577v = false;
        }
        if (this.f15575u == 1) {
            if (z10 && this.f15577v && !this.f15579w && this.f15557l != null && this.f15555k != null) {
                o();
            }
            if (!this.f15579w) {
                this.f15577v = false;
            }
        }
        this.f15575u--;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof n) && this.f15557l.f((n) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        m mVar = this.f15557l;
        if (mVar != null && mVar.d()) {
            return this.f15557l.j(this.f15544e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        m mVar = this.f15557l;
        if (mVar != null && mVar.d()) {
            return this.f15557l.k(this.f15544e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        m mVar = this.f15557l;
        if (mVar != null && mVar.d()) {
            return this.f15557l.l(this.f15544e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        m mVar = this.f15557l;
        if (mVar != null && mVar.e()) {
            return this.f15557l.m(this.f15544e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        m mVar = this.f15557l;
        if (mVar != null && mVar.e()) {
            return this.f15557l.n(this.f15544e0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        m mVar = this.f15557l;
        if (mVar != null && mVar.e()) {
            return this.f15557l.o(this.f15544e0);
        }
        return 0;
    }

    public final void d0(int i10) {
        getScrollingChildHelper().h(i10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().d(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        ArrayList<l> arrayList = this.f15563o;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).d(canvas, this);
        }
        EdgeEffect edgeEffect = this.f15517F;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f15547g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f15517F;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f15518G;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f15547g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f15518G;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f15519H;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f15547g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f15519H;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f15520I;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f15547g) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f15520I;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f15521J == null || arrayList.size() <= 0 || !this.f15521J.k()) ? z10 : true) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public final void f(A a10) {
        View view = a10.f15585a;
        boolean z10 = view.getParent() == this;
        this.f15537b.j(H(view));
        if (a10.k()) {
            this.f15543e.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z10) {
            this.f15543e.a(view, -1, true);
            return;
        }
        androidx.recyclerview.widget.b bVar = this.f15543e;
        int iIndexOfChild = ((androidx.recyclerview.widget.r) bVar.f15761a).f15891a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            bVar.f15762b.h(iIndexOfChild);
            bVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0190  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i10) {
        View viewR;
        int i11;
        byte b10;
        boolean z10;
        this.f15557l.getClass();
        boolean z11 = true;
        boolean z12 = (this.f15555k == null || this.f15557l == null || L() || this.f15579w) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        x xVar = this.f15544e0;
        s sVar = this.f15537b;
        if (z12 && (i10 == 2 || i10 == 1)) {
            if (this.f15557l.e()) {
                if (focusFinder.findNextFocus(this, view, i10 == 2 ? 130 : 33) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f15557l.d()) {
                z10 = focusFinder.findNextFocus(this, view, (this.f15557l.A() == 1) ^ (i10 == 2) ? 66 : 17) == null;
            }
            if (z10) {
                m();
                if (A(view) == null) {
                    return null;
                }
                b0();
                this.f15557l.R(view, i10, sVar, xVar);
                c0(false);
            }
            viewR = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z12) {
                m();
                if (A(view) == null) {
                    return null;
                }
                b0();
                viewR = this.f15557l.R(view, i10, sVar, xVar);
                c0(false);
            } else {
                viewR = viewFindNextFocus;
            }
        }
        if (viewR != null && !viewR.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i10);
            }
            V(viewR, null);
            return view;
        }
        if (viewR == null || viewR == this || viewR == view) {
            z11 = false;
        } else if (A(viewR) == null) {
            z11 = false;
        } else if (view != null && A(view) != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f15549h;
            rect.set(0, 0, width, height);
            int width2 = viewR.getWidth();
            int height2 = viewR.getHeight();
            Rect rect2 = this.f15551i;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewR, rect2);
            int i12 = this.f15557l.A() == 1 ? -1 : 1;
            int i13 = rect.left;
            int i14 = rect2.left;
            if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
                i11 = 1;
            } else {
                int i15 = rect.right;
                int i16 = rect2.right;
                i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
            }
            int i17 = rect.top;
            int i18 = rect2.top;
            if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
                b10 = 1;
            } else {
                int i19 = rect.bottom;
                int i20 = rect2.bottom;
                b10 = ((i19 > i20 || i17 >= i20) && i17 > i18) ? (byte) -1 : (byte) 0;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 17) {
                        if (i10 != 33) {
                            if (i10 != 66) {
                                if (i10 != 130) {
                                    StringBuilder sb2 = new StringBuilder("Invalid direction: ");
                                    sb2.append(i10);
                                    throw new IllegalArgumentException(C1443e.n(this, sb2));
                                }
                                if (b10 <= 0) {
                                    z11 = false;
                                }
                            } else if (i11 <= 0) {
                                z11 = false;
                            }
                        } else if (b10 >= 0) {
                            z11 = false;
                        }
                    } else if (i11 >= 0) {
                        z11 = false;
                    }
                } else if (b10 <= 0 && (b10 != 0 || i11 * i12 <= 0)) {
                    z11 = false;
                }
            } else if (b10 >= 0 && (b10 != 0 || i11 * i12 >= 0)) {
                z11 = false;
            }
        }
        return z11 ? viewR : super.focusSearch(view, i10);
    }

    public final void g(@NonNull l lVar) {
        m mVar = this.f15557l;
        if (mVar != null) {
            mVar.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList<l> arrayList = this.f15563o;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(lVar);
        N();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        m mVar = this.f15557l;
        if (mVar != null) {
            return mVar.r();
        }
        throw new IllegalStateException(C1443e.n(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        m mVar = this.f15557l;
        if (mVar != null) {
            return mVar.s(getContext(), attributeSet);
        }
        throw new IllegalStateException(C1443e.n(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        m mVar = this.f15557l;
        if (mVar != null) {
            return mVar.t(layoutParams);
        }
        throw new IllegalStateException(C1443e.n(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public Adapter getAdapter() {
        return this.f15555k;
    }

    @Override // android.view.View
    public int getBaseline() {
        m mVar = this.f15557l;
        if (mVar == null) {
            return super.getBaseline();
        }
        mVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f15547g;
    }

    public androidx.recyclerview.widget.t getCompatAccessibilityDelegate() {
        return this.f15558l0;
    }

    @NonNull
    public i getEdgeEffectFactory() {
        return this.f15516E;
    }

    public j getItemAnimator() {
        return this.f15521J;
    }

    public int getItemDecorationCount() {
        return this.f15563o.size();
    }

    public m getLayoutManager() {
        return this.f15557l;
    }

    public int getMaxFlingVelocity() {
        return this.f15532U;
    }

    public int getMinFlingVelocity() {
        return this.f15531T;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public o getOnFlingListener() {
        return this.f15530S;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f15536a0;
    }

    @NonNull
    public r getRecycledViewPool() {
        return this.f15537b.c();
    }

    public int getScrollState() {
        return this.f15522K;
    }

    public final void h(@NonNull q qVar) {
        if (this.f15548g0 == null) {
            this.f15548g0 = new ArrayList();
        }
        this.f15548g0.add(qVar);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (L()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(C1443e.n(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.f15515D > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(C1443e.n(this, new StringBuilder(""))));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f15569r;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f15579w;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f1609d;
    }

    public final void k() {
        int iH = this.f15543e.h();
        for (int i10 = 0; i10 < iH; i10++) {
            A aI = I(this.f15543e.g(i10));
            if (!aI.p()) {
                aI.f15588d = -1;
                aI.f15591g = -1;
            }
        }
        s sVar = this.f15537b;
        ArrayList<A> arrayList = sVar.f15653c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            A a10 = arrayList.get(i11);
            a10.f15588d = -1;
            a10.f15591g = -1;
        }
        ArrayList<A> arrayList2 = sVar.f15651a;
        int size2 = arrayList2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            A a11 = arrayList2.get(i12);
            a11.f15588d = -1;
            a11.f15591g = -1;
        }
        ArrayList<A> arrayList3 = sVar.f15652b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i13 = 0; i13 < size3; i13++) {
                A a12 = sVar.f15652b.get(i13);
                a12.f15588d = -1;
                a12.f15591g = -1;
            }
        }
    }

    public final void l(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f15517F;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f15517F.onRelease();
            zIsFinished = this.f15517F.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f15519H;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f15519H.onRelease();
            zIsFinished |= this.f15519H.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f15518G;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f15518G.onRelease();
            zIsFinished |= this.f15518G.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f15520I;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f15520I.onRelease();
            zIsFinished |= this.f15520I.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        a aVar = this.f15541d;
        if (!this.f15573t || this.f15512A) {
            int i10 = A0.l.f77a;
            Trace.beginSection("RV FullInvalidate");
            o();
            Trace.endSection();
            return;
        }
        if (aVar.f()) {
            aVar.getClass();
            if (aVar.f()) {
                int i11 = A0.l.f77a;
                Trace.beginSection("RV FullInvalidate");
                o();
                Trace.endSection();
            }
        }
    }

    public final void n(int i10, int i11) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setMeasuredDimension(m.g(i10, paddingRight, getMinimumWidth()), m.g(i11, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0355  */
    /* JADX WARN: Code duplicated, block: B:178:0x0399  */
    /* JADX WARN: Code duplicated, block: B:180:0x039c  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:186:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:191:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:194:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:197:0x03d3 A[LOOP:4: B:190:0x03c0->B:197:0x03d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x03de  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:206:0x03ef A[LOOP:5: B:199:0x03dc->B:206:0x03ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x03f2 A[EDGE_INSN: B:207:0x03f2->B:208:0x03f3 BREAK  A[LOOP:5: B:199:0x03dc->B:206:0x03ef]] */
    /* JADX WARN: Code duplicated, block: B:209:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:252:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x03d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x03ed A[SYNTHETIC] */
    public final void o() {
        long j10;
        A a10;
        View view;
        int i10;
        int iB;
        int i11;
        int iMin;
        A aE;
        View view2;
        A aE2;
        View view3;
        int i12;
        View viewFindViewById;
        ArrayList arrayList;
        boolean z10;
        if (this.f15555k == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f15557l == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        x xVar = this.f15544e0;
        xVar.f15685i = false;
        int i13 = 1;
        boolean z11 = this.f15574t0 && !(this.f15576u0 == getWidth() && this.f15578v0 == getHeight());
        this.f15576u0 = 0;
        this.f15578v0 = 0;
        this.f15574t0 = false;
        if (xVar.f15680d == 1) {
            p();
            this.f15557l.o0(this);
            q();
        } else {
            a aVar = this.f15541d;
            if ((aVar.f15753c.isEmpty() || aVar.f15752b.isEmpty()) && !z11 && this.f15557l.f15633n == getWidth() && this.f15557l.f15634o == getHeight()) {
                this.f15557l.o0(this);
            } else {
                this.f15557l.o0(this);
                q();
            }
        }
        xVar.a(4);
        b0();
        P();
        xVar.f15680d = 1;
        boolean z12 = xVar.f15686j;
        s sVar = this.f15537b;
        androidx.recyclerview.widget.z zVar = this.f15545f;
        if (z12) {
            int iE = this.f15543e.e() - 1;
            while (iE >= 0) {
                A aI = I(this.f15543e.d(iE));
                if (!aI.p()) {
                    long jG = G(aI);
                    this.f15521J.getClass();
                    j.b bVar = new j.b();
                    View view4 = aI.f15585a;
                    bVar.f15617a = view4.getLeft();
                    bVar.f15618b = view4.getTop();
                    view4.getRight();
                    view4.getBottom();
                    A aC = zVar.f15911b.c(jG);
                    if (aC == null || aC.p()) {
                        zVar.a(aI, bVar);
                    } else {
                        p080f0.h<A, androidx.recyclerview.widget.z.a> hVar = zVar.f15910a;
                        androidx.recyclerview.widget.z.a aVar2 = hVar.get(aC);
                        int i14 = (aVar2 == null || (aVar2.f15913a & i13) == 0) ? 0 : i13;
                        androidx.recyclerview.widget.z.a aVar3 = hVar.get(aI);
                        int i15 = (aVar3 == null || (aVar3.f15913a & i13) == 0) ? 0 : i13;
                        if (i14 == 0 || aC != aI) {
                            j.b bVarB = zVar.b(aC, 4);
                            zVar.a(aI, bVar);
                            j.b bVarB2 = zVar.b(aI, 8);
                            if (bVarB == null) {
                                int iE2 = this.f15543e.e();
                                for (int i16 = 0; i16 < iE2; i16++) {
                                    A aI2 = I(this.f15543e.d(i16));
                                    if (aI2 != aI && G(aI2) == jG) {
                                        Adapter adapter = this.f15555k;
                                        if (adapter == null || !adapter.f15605b) {
                                            StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb2.append(aI2);
                                            sb2.append(" \n View Holder 2:");
                                            sb2.append(aI);
                                            throw new IllegalStateException(C1443e.n(this, sb2));
                                        }
                                        StringBuilder sb3 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb3.append(aI2);
                                        sb3.append(" \n View Holder 2:");
                                        sb3.append(aI);
                                        throw new IllegalStateException(C1443e.n(this, sb3));
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + aC + " cannot be found but it is necessary for " + aI + y());
                            } else {
                                aC.o(false);
                                if (i14 != 0) {
                                    f(aC);
                                }
                                if (aC != aI) {
                                    if (i15 != 0) {
                                        f(aI);
                                    }
                                    aC.f15592h = aI;
                                    f(aC);
                                    sVar.j(aC);
                                    aI.o(false);
                                    aI.f15593i = aC;
                                }
                                if (this.f15521J.b(aC, aI, bVarB, bVarB2)) {
                                    S();
                                }
                            }
                        } else {
                            zVar.a(aI, bVar);
                        }
                    }
                }
                iE--;
                i13 = 1;
            }
            d dVar = this.f15580w0;
            p080f0.h<A, androidx.recyclerview.widget.z.a> hVar2 = zVar.f15910a;
            for (int i17 = hVar2.f27214c - 1; i17 >= 0; i17--) {
                A aG = hVar2.g(i17);
                androidx.recyclerview.widget.z.a aVarH = hVar2.h(i17);
                int i18 = aVarH.f15913a;
                if ((i18 & 3) == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.f15557l.h0(aG.f15585a, recyclerView.f15537b);
                } else if ((i18 & 1) != 0) {
                    j.b bVar2 = aVarH.f15914b;
                    if (bVar2 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        recyclerView2.f15557l.h0(aG.f15585a, recyclerView2.f15537b);
                    } else {
                        j.b bVar3 = aVarH.f15915c;
                        RecyclerView recyclerView3 = RecyclerView.this;
                        recyclerView3.f15537b.j(aG);
                        recyclerView3.f(aG);
                        aG.o(false);
                        if (recyclerView3.f15521J.c(aG, bVar2, bVar3)) {
                            recyclerView3.S();
                        }
                    }
                } else if ((i18 & 14) == 14) {
                    j.b bVar4 = aVarH.f15914b;
                    j.b bVar5 = aVarH.f15915c;
                    RecyclerView recyclerView4 = RecyclerView.this;
                    recyclerView4.getClass();
                    aG.o(false);
                    if (recyclerView4.f15521J.a(aG, bVar4, bVar5)) {
                        recyclerView4.S();
                    }
                } else if ((i18 & 12) == 12) {
                    j.b bVar6 = aVarH.f15914b;
                    j.b bVar7 = aVarH.f15915c;
                    dVar.getClass();
                    aG.o(false);
                    RecyclerView recyclerView5 = RecyclerView.this;
                    if (recyclerView5.f15512A) {
                        if (recyclerView5.f15521J.b(aG, aG, bVar6, bVar7)) {
                            recyclerView5.S();
                        }
                    } else if (recyclerView5.f15521J.d(aG, bVar6, bVar7)) {
                        recyclerView5.S();
                    }
                } else if ((i18 & 4) != 0) {
                    j.b bVar8 = aVarH.f15914b;
                    RecyclerView recyclerView6 = RecyclerView.this;
                    recyclerView6.f15537b.j(aG);
                    recyclerView6.f(aG);
                    aG.o(false);
                    if (recyclerView6.f15521J.c(aG, bVar8, null)) {
                        recyclerView6.S();
                    }
                } else if ((i18 & 8) != 0) {
                    j.b bVar9 = aVarH.f15914b;
                    j.b bVar10 = aVarH.f15915c;
                    RecyclerView recyclerView7 = RecyclerView.this;
                    recyclerView7.getClass();
                    aG.o(false);
                    if (recyclerView7.f15521J.a(aG, bVar9, bVar10)) {
                        recyclerView7.S();
                    }
                }
                aVarH.f15913a = 0;
                aVarH.f15914b = null;
                aVarH.f15915c = null;
                androidx.recyclerview.widget.z.a.f15912d.b(aVarH);
            }
        }
        this.f15557l.g0(sVar);
        xVar.f15678b = xVar.f15681e;
        this.f15512A = false;
        this.f15513B = false;
        xVar.f15686j = false;
        xVar.f15687k = false;
        this.f15557l.f15625f = false;
        ArrayList<A> arrayList2 = sVar.f15652b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        m mVar = this.f15557l;
        if (mVar.f15630k) {
            mVar.f15629j = 0;
            mVar.f15630k = false;
            sVar.k();
        }
        this.f15557l.b0(xVar);
        Q(true);
        c0(false);
        zVar.f15910a.clear();
        zVar.f15911b.a();
        int[] iArr = this.f15560m0;
        int i19 = iArr[0];
        int i20 = iArr[1];
        C(iArr);
        if (iArr[0] != i19 || iArr[1] != i20) {
            t(0, 0);
        }
        if (this.f15536a0 && this.f15555k != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j10 = xVar.f15689m;
                if (j10 == -1) {
                    a10 = null;
                } else {
                    a10 = null;
                }
                if (a10 != null) {
                    arrayList = this.f15543e.f15763c;
                    view = a10.f15585a;
                    if (arrayList.contains(view)) {
                        if (this.f15543e.e() <= 0) {
                            view = null;
                            break;
                        }
                        int i21 = xVar.f15688l;
                        if (i21 != -1) {
                        }
                        iB = xVar.b();
                        i11 = i10;
                        while (true) {
                            if (i11 < iB) {
                                aE2 = E(i11);
                                if (aE2 != null) {
                                    view3 = aE2.f15585a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i10) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    aE = E(iMin);
                                    if (aE != null) {
                                        view2 = aE.f15585a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                            break;
                                        }
                                        iMin--;
                                    }
                                }
                                view = null;
                                break;
                            }
                        }
                    } else {
                        if (this.f15543e.e() <= 0) {
                            view = null;
                            break;
                        }
                        int i22 = xVar.f15688l;
                        if (i22 != -1) {
                        }
                        iB = xVar.b();
                        i11 = i10;
                        while (true) {
                            if (i11 < iB) {
                                aE2 = E(i11);
                                if (aE2 != null) {
                                    view3 = aE2.f15585a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i10) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    aE = E(iMin);
                                    if (aE != null) {
                                        view2 = aE.f15585a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                            break;
                                        }
                                        iMin--;
                                    }
                                }
                                view = null;
                                break;
                            }
                        }
                    }
                } else {
                    if (this.f15543e.e() <= 0) {
                        view = null;
                        break;
                    }
                    int i23 = xVar.f15688l;
                    if (i23 != -1) {
                    }
                    iB = xVar.b();
                    i11 = i10;
                    while (true) {
                        if (i11 < iB) {
                            aE2 = E(i11);
                            if (aE2 != null) {
                                view3 = aE2.f15585a;
                                if (view3.hasFocusable()) {
                                    view = view3;
                                } else {
                                    i11++;
                                }
                            }
                        }
                        iMin = Math.min(iB, i10) - 1;
                        while (true) {
                            if (iMin >= 0) {
                                aE = E(iMin);
                                if (aE != null) {
                                    view2 = aE.f15585a;
                                    if (view2.hasFocusable()) {
                                        view = view2;
                                        break;
                                    }
                                    iMin--;
                                }
                            }
                            view = null;
                            break;
                        }
                    }
                }
                if (view != null) {
                    i12 = xVar.f15690n;
                    if (i12 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else if (this.f15543e.f15763c.contains(getFocusedChild())) {
                j10 = xVar.f15689m;
                if (j10 == -1 && (z10 = this.f15555k.f15605b) && z10) {
                    int iH = this.f15543e.h();
                    a10 = null;
                    for (int i24 = 0; i24 < iH; i24++) {
                        A aI3 = I(this.f15543e.g(i24));
                        if (aI3 != null && !aI3.i() && aI3.f15589e == j10) {
                            if (!this.f15543e.f15763c.contains(aI3.f15585a)) {
                                a10 = aI3;
                                break;
                            }
                            a10 = aI3;
                        }
                    }
                } else {
                    a10 = null;
                }
                if (a10 != null) {
                    arrayList = this.f15543e.f15763c;
                    view = a10.f15585a;
                    if (arrayList.contains(view) || !view.hasFocusable()) {
                        if (this.f15543e.e() <= 0) {
                            view = null;
                            break;
                        }
                        int i25 = xVar.f15688l;
                        i10 = i25 != -1 ? i25 : 0;
                        iB = xVar.b();
                        i11 = i10;
                        while (true) {
                            if (i11 < iB) {
                                aE2 = E(i11);
                                if (aE2 != null) {
                                    view3 = aE2.f15585a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            iMin = Math.min(iB, i10) - 1;
                            while (true) {
                                if (iMin >= 0) {
                                    aE = E(iMin);
                                    if (aE != null) {
                                        view2 = aE.f15585a;
                                        if (view2.hasFocusable()) {
                                            view = view2;
                                            break;
                                        }
                                        iMin--;
                                    }
                                }
                                view = null;
                                break;
                            }
                        }
                    }
                } else {
                    if (this.f15543e.e() <= 0) {
                        view = null;
                        break;
                    }
                    int i26 = xVar.f15688l;
                    if (i26 != -1) {
                    }
                    iB = xVar.b();
                    i11 = i10;
                    while (true) {
                        if (i11 < iB) {
                            aE2 = E(i11);
                            if (aE2 != null) {
                                view3 = aE2.f15585a;
                                if (view3.hasFocusable()) {
                                    view = view3;
                                } else {
                                    i11++;
                                }
                            }
                        }
                        iMin = Math.min(iB, i10) - 1;
                        while (true) {
                            if (iMin >= 0) {
                                aE = E(iMin);
                                if (aE != null) {
                                    view2 = aE.f15585a;
                                    if (view2.hasFocusable()) {
                                        view = view2;
                                        break;
                                    }
                                    iMin--;
                                }
                            }
                            view = null;
                            break;
                        }
                    }
                }
                if (view != null) {
                    i12 = xVar.f15690n;
                    if (i12 != -1 && (viewFindViewById = view.findViewById(i12)) != null && viewFindViewById.isFocusable()) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            }
        }
        xVar.f15689m = -1L;
        xVar.f15688l = -1;
        xVar.f15690n = -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f15514C = 0;
        this.f15569r = true;
        this.f15573t = this.f15573t && !isLayoutRequested();
        m mVar = this.f15557l;
        if (mVar != null) {
            mVar.f15626g = true;
            mVar.P(this);
        }
        this.f15556k0 = false;
        ThreadLocal<androidx.recyclerview.widget.j> threadLocal = androidx.recyclerview.widget.j.f15852e;
        androidx.recyclerview.widget.j jVar = threadLocal.get();
        this.f15540c0 = jVar;
        if (jVar == null) {
            this.f15540c0 = new androidx.recyclerview.widget.j();
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            androidx.recyclerview.widget.j jVar2 = this.f15540c0;
            jVar2.f15856c = (long) (1.0E9f / refreshRate);
            threadLocal.set(jVar2);
        }
        this.f15540c0.f15854a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        w wVar;
        super.onDetachedFromWindow();
        j jVar = this.f15521J;
        if (jVar != null) {
            jVar.j();
        }
        setScrollState(0);
        z zVar = this.f15538b0;
        RecyclerView.this.removeCallbacks(zVar);
        zVar.f15693c.abortAnimation();
        m mVar = this.f15557l;
        if (mVar != null && (wVar = mVar.f15624e) != null) {
            wVar.f();
        }
        this.f15569r = false;
        m mVar2 = this.f15557l;
        if (mVar2 != null) {
            mVar2.f15626g = false;
            mVar2.Q(this);
        }
        this.f15570r0.clear();
        removeCallbacks(this.f15572s0);
        this.f15545f.getClass();
        while (androidx.recyclerview.widget.z.a.f15912d.a() != null) {
        }
        androidx.recyclerview.widget.j jVar2 = this.f15540c0;
        if (jVar2 != null) {
            jVar2.f15854a.remove(this);
            this.f15540c0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<l> arrayList = this.f15563o;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).c(canvas, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f15557l != null && !this.f15579w && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f15557l.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f15557l.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f15557l.e()) {
                    f10 = -axisValue2;
                } else if (this.f15557l.d()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                int i10 = (int) (axisValue * this.f15533V);
                int i11 = (int) (f10 * this.f15534W);
                m mVar = this.f15557l;
                if (mVar == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                } else if (!this.f15579w) {
                    int[] iArr = this.f15568q0;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zD = mVar.d();
                    boolean zE = this.f15557l.e();
                    getScrollingChildHelper().g(zE ? (zD ? 1 : 0) | 2 : zD ? 1 : 0, 1);
                    if (r(zD ? i10 : 0, zE ? i11 : 0, 1, this.f15568q0, this.f15564o0)) {
                        i10 -= iArr[0];
                        i11 -= iArr[1];
                    }
                    X(zD ? i10 : 0, zE ? i11 : 0, motionEvent, 1);
                    androidx.recyclerview.widget.j jVar = this.f15540c0;
                    if (jVar != null && (i10 != 0 || i11 != 0)) {
                        jVar.a(this, i10, i11);
                    }
                    d0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f15579w) {
            return false;
        }
        this.f15567q = null;
        if (B(motionEvent)) {
            W();
            setScrollState(0);
            return true;
        }
        m mVar = this.f15557l;
        if (mVar == null) {
            return false;
        }
        boolean zD = mVar.d();
        boolean zE = this.f15557l.e();
        if (this.f15524M == null) {
            this.f15524M = VelocityTracker.obtain();
        }
        this.f15524M.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f15581x) {
                this.f15581x = false;
            }
            this.f15523L = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.f15527P = x10;
            this.f15525N = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f15528Q = y10;
            this.f15526O = y10;
            if (this.f15522K == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                d0(1);
            }
            int[] iArr = this.f15566p0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zD;
            if (zE) {
                i10 = (zD ? 1 : 0) | 2;
            }
            getScrollingChildHelper().g(i10, 0);
        } else if (actionMasked == 1) {
            this.f15524M.clear();
            d0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f15523L);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f15523L + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f15522K != 1) {
                int i11 = x11 - this.f15525N;
                int i12 = y11 - this.f15526O;
                if (!zD || Math.abs(i11) <= this.f15529R) {
                    z10 = false;
                } else {
                    this.f15527P = x11;
                    z10 = true;
                }
                if (zE && Math.abs(i12) > this.f15529R) {
                    this.f15528Q = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            W();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.f15523L = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f15527P = x12;
            this.f15525N = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f15528Q = y12;
            this.f15526O = y12;
        } else if (actionMasked == 6) {
            R(motionEvent);
        }
        return this.f15522K == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = A0.l.f77a;
        Trace.beginSection("RV OnLayout");
        o();
        Trace.endSection();
        this.f15573t = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        m mVar = this.f15557l;
        if (mVar == null) {
            n(i10, i11);
            return;
        }
        boolean zJ = mVar.J();
        boolean z10 = false;
        x xVar = this.f15544e0;
        if (!zJ) {
            if (this.f15571s) {
                this.f15557l.f15621b.n(i10, i11);
                return;
            }
            if (xVar.f15687k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            Adapter adapter = this.f15555k;
            if (adapter != null) {
                xVar.f15681e = adapter.a();
            } else {
                xVar.f15681e = 0;
            }
            b0();
            this.f15557l.f15621b.n(i10, i11);
            c0(false);
            xVar.f15683g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        this.f15557l.f15621b.n(i10, i11);
        if (mode == 1073741824 && mode2 == 1073741824) {
            z10 = true;
        }
        this.f15574t0 = z10;
        if (z10 || this.f15555k == null) {
            return;
        }
        if (xVar.f15680d == 1) {
            p();
        }
        this.f15557l.p0(i10, i11);
        xVar.f15685i = true;
        q();
        this.f15557l.r0(i10, i11);
        if (this.f15557l.u0()) {
            this.f15557l.p0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            xVar.f15685i = true;
            q();
            this.f15557l.r0(i10, i11);
        }
        this.f15576u0 = getMeasuredWidth();
        this.f15578v0 = getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (L()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof v)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        v vVar = (v) parcelable;
        this.f15539c = vVar;
        super.onRestoreInstanceState(vVar.f4648a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        v vVar = new v(super.onSaveInstanceState());
        v vVar2 = this.f15539c;
        if (vVar2 != null) {
            vVar.f15661c = vVar2.f15661c;
        } else {
            m mVar = this.f15557l;
            if (mVar != null) {
                vVar.f15661c = mVar.d0();
            } else {
                vVar.f15661c = null;
            }
        }
        return vVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        this.f15520I = null;
        this.f15518G = null;
        this.f15519H = null;
        this.f15517F = null;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00fc A[PHI: r0
      0x00fc: PHI (r0v49 int) = (r0v36 int), (r0v53 int) binds: [B:50:0x00e5, B:54:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zB;
        int i10;
        boolean z10;
        if (this.f15579w || this.f15581x) {
            return false;
        }
        p pVar = this.f15567q;
        if (pVar == null) {
            zB = motionEvent.getAction() == 0 ? false : B(motionEvent);
        } else {
            pVar.a(motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.f15567q = null;
            }
            zB = true;
        }
        if (zB) {
            W();
            setScrollState(0);
            return true;
        }
        m mVar = this.f15557l;
        if (mVar == null) {
            return false;
        }
        boolean zD = mVar.d();
        boolean zE = this.f15557l.e();
        if (this.f15524M == null) {
            this.f15524M = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int[] iArr = this.f15566p0;
        if (actionMasked == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(iArr[0], iArr[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f15524M.addMovement(motionEventObtain);
                VelocityTracker velocityTracker = this.f15524M;
                int i11 = this.f15532U;
                velocityTracker.computeCurrentVelocity(1000, i11);
                float f10 = zD ? -this.f15524M.getXVelocity(this.f15523L) : 0.0f;
                float f11 = zE ? -this.f15524M.getYVelocity(this.f15523L) : 0.0f;
                if (f10 == 0.0f && f11 == 0.0f) {
                    setScrollState(0);
                } else {
                    int i12 = (int) f10;
                    int i13 = (int) f11;
                    m mVar2 = this.f15557l;
                    if (mVar2 == null) {
                        Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    } else if (!this.f15579w) {
                        int iD = mVar2.d();
                        boolean zE2 = this.f15557l.e();
                        int i14 = this.f15531T;
                        if (iD == 0 || Math.abs(i12) < i14) {
                            i12 = 0;
                        }
                        if (!zE2 || Math.abs(i13) < i14) {
                            i13 = 0;
                        }
                        if (i12 != 0 || i13 != 0) {
                            float f12 = i12;
                            float f13 = i13;
                            if (!dispatchNestedPreFling(f12, f13)) {
                                boolean z11 = iD != 0 || zE2;
                                dispatchNestedFling(f12, f13, z11);
                                o oVar = this.f15530S;
                                if (oVar == null || !oVar.a(i12, i13)) {
                                    if (z11) {
                                        if (zE2) {
                                            iD = (iD == true ? 1 : 0) | 2;
                                        }
                                        getScrollingChildHelper().g(iD, 1);
                                        int i15 = -i11;
                                        int iMax = Math.max(i15, Math.min(i12, i11));
                                        int iMax2 = Math.max(i15, Math.min(i13, i11));
                                        z zVar = this.f15538b0;
                                        RecyclerView recyclerView = RecyclerView.this;
                                        recyclerView.setScrollState(2);
                                        zVar.f15692b = 0;
                                        zVar.f15691a = 0;
                                        Interpolator interpolator = zVar.f15694d;
                                        c cVar = f15511z0;
                                        if (interpolator != cVar) {
                                            zVar.f15694d = cVar;
                                            zVar.f15693c = new OverScroller(recyclerView.getContext(), cVar);
                                        }
                                        zVar.f15693c.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                        zVar.a();
                                    }
                                }
                            }
                        }
                    }
                    setScrollState(0);
                }
                W();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f15523L);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f15523L + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax3 = this.f15527P - x10;
                int iMax4 = this.f15528Q - y10;
                if (this.f15522K != 1) {
                    if (zD) {
                        iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - this.f15529R) : Math.min(0, iMax3 + this.f15529R);
                        if (iMax3 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zE) {
                        iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - this.f15529R) : Math.min(0, iMax4 + this.f15529R);
                        if (iMax4 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                int i16 = iMax3;
                int i17 = iMax4;
                if (this.f15522K == 1) {
                    int[] iArr2 = this.f15568q0;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    boolean zR = r(zD ? i16 : 0, zE ? i17 : 0, 0, iArr2, this.f15564o0);
                    int[] iArr3 = this.f15564o0;
                    if (zR) {
                        i16 -= iArr2[0];
                        i17 -= iArr2[1];
                        iArr[0] = iArr[0] + iArr3[0];
                        iArr[1] = iArr[1] + iArr3[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int i18 = i16;
                    int i19 = i17;
                    this.f15527P = x10 - iArr3[0];
                    this.f15528Q = y10 - iArr3[1];
                    if (X(zD ? i18 : 0, zE ? i19 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.j jVar = this.f15540c0;
                    if (jVar != null && (i18 != 0 || i19 != 0)) {
                        jVar.a(this, i18, i19);
                    }
                }
            } else if (actionMasked == 3) {
                W();
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.f15523L = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f15527P = x11;
                this.f15525N = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f15528Q = y11;
                this.f15526O = y11;
            } else if (actionMasked == 6) {
                R(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f15523L = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.f15527P = x12;
        this.f15525N = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f15528Q = y12;
        this.f15526O = y12;
        if (zE) {
            i10 = zD;
            i10 = (zD ? 1 : 0) | 2;
        }
        i10 = zD;
        getScrollingChildHelper().g(i10, 0);
        this.f15524M.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01db  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:288:0x0438  */
    /* JADX WARN: Code duplicated, block: B:341:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0174  */
    /* JADX WARN: Code duplicated, block: B:87:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0183  */
    /* JADX WARN: Code duplicated, block: B:89:0x0185  */
    /* JADX WARN: Code duplicated, block: B:91:0x018b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0196  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a1  */
    public final void p() {
        p080f0.e<A> eVar;
        int iF;
        androidx.recyclerview.widget.z.a aVar;
        p080f0.e<A> eVar2;
        View viewA;
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z11;
        boolean z12;
        int i14;
        boolean z13;
        boolean z14;
        a.b bVarG;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        a.b bVarG2;
        int i23;
        int i24;
        int i25;
        a.b bVarG3;
        x xVar = this.f15544e0;
        xVar.a(1);
        z(xVar);
        xVar.f15685i = false;
        b0();
        androidx.recyclerview.widget.z zVar = this.f15545f;
        zVar.f15910a.clear();
        p080f0.e<A> eVar3 = zVar.f15911b;
        eVar3.a();
        P();
        if (this.f15512A) {
            a aVar2 = this.f15541d;
            aVar2.j(aVar2.f15752b);
            aVar2.j(aVar2.f15753c);
            if (this.f15513B) {
                this.f15557l.W();
            }
        }
        if (this.f15521J == null || !this.f15557l.y0()) {
            eVar = eVar3;
            this.f15541d.b();
        } else {
            a aVar3 = this.f15541d;
            ArrayList<a.b> arrayList = aVar3.f15752b;
            androidx.recyclerview.widget.m mVar = aVar3.f15756f;
            mVar.getClass();
            while (true) {
                int size = arrayList.size() - 1;
                boolean z15 = false;
                while (true) {
                    i10 = 8;
                    if (size < 0) {
                        size = -1;
                        break;
                    }
                    if (arrayList.get(size).f15757a == 8) {
                        if (z15) {
                            break;
                        }
                    } else {
                        z15 = true;
                    }
                    size--;
                }
                i11 = 4;
                i12 = 2;
                if (size == -1) {
                    break;
                }
                int i26 = size + 1;
                a.b bVar = arrayList.get(size);
                a.b bVar2 = arrayList.get(i26);
                int i27 = bVar2.f15757a;
                if (i27 != 1) {
                    androidx.recyclerview.widget.m.a aVar4 = mVar.f15884a;
                    if (i27 == 2) {
                        eVar3 = eVar3;
                        mVar = mVar;
                        int i28 = bVar.f15758b;
                        int i29 = bVar.f15760d;
                        if (i28 < i29) {
                            if (bVar2.f15758b == i28 && bVar2.f15760d == i29 - i28) {
                                z13 = false;
                                z14 = true;
                            } else {
                                z13 = false;
                                z14 = false;
                            }
                        } else if (bVar2.f15758b == i29 + 1 && bVar2.f15760d == i28 - i29) {
                            z13 = true;
                            z14 = true;
                        } else {
                            z13 = true;
                            z14 = false;
                        }
                        int i30 = bVar2.f15758b;
                        if (i29 < i30) {
                            bVar2.f15758b = i30 - 1;
                        } else {
                            int i31 = bVar2.f15760d;
                            if (i29 < i30 + i31) {
                                bVar2.f15760d = i31 - 1;
                                bVar.f15757a = 2;
                                bVar.f15760d = 1;
                                if (bVar2.f15760d == 0) {
                                    arrayList.remove(i26);
                                    ((a) aVar4).i(bVar2);
                                }
                            }
                        }
                        int i32 = bVar.f15758b;
                        int i33 = bVar2.f15758b;
                        if (i32 <= i33) {
                            bVar2.f15758b = i33 + 1;
                        } else {
                            int i34 = i33 + bVar2.f15760d;
                            if (i32 < i34) {
                                bVarG = ((a) aVar4).g(2, i32 + 1, i34 - i32, null);
                                bVar2.f15760d = bVar.f15758b - bVar2.f15758b;
                            }
                            if (z14) {
                                arrayList.set(size, bVar2);
                                arrayList.remove(i26);
                                ((a) aVar4).i(bVar);
                            } else {
                                if (z13) {
                                    if (bVarG != null) {
                                        i21 = bVar.f15758b;
                                        if (i21 > bVarG.f15758b) {
                                            bVar.f15758b = i21 - bVarG.f15760d;
                                        }
                                        i22 = bVar.f15760d;
                                        if (i22 > bVarG.f15758b) {
                                            bVar.f15760d = i22 - bVarG.f15760d;
                                        }
                                    }
                                    i19 = bVar.f15758b;
                                    if (i19 > bVar2.f15758b) {
                                        bVar.f15758b = i19 - bVar2.f15760d;
                                    }
                                    i20 = bVar.f15760d;
                                    if (i20 > bVar2.f15758b) {
                                        bVar.f15760d = i20 - bVar2.f15760d;
                                    }
                                } else {
                                    if (bVarG != null) {
                                        i17 = bVar.f15758b;
                                        if (i17 >= bVarG.f15758b) {
                                            bVar.f15758b = i17 - bVarG.f15760d;
                                        }
                                        i18 = bVar.f15760d;
                                        if (i18 >= bVarG.f15758b) {
                                            bVar.f15760d = i18 - bVarG.f15760d;
                                        }
                                    }
                                    i15 = bVar.f15758b;
                                    if (i15 >= bVar2.f15758b) {
                                        bVar.f15758b = i15 - bVar2.f15760d;
                                    }
                                    i16 = bVar.f15760d;
                                    if (i16 >= bVar2.f15758b) {
                                        bVar.f15760d = i16 - bVar2.f15760d;
                                    }
                                }
                                arrayList.set(size, bVar2);
                                if (bVar.f15758b != bVar.f15760d) {
                                    arrayList.set(i26, bVar);
                                } else {
                                    arrayList.remove(i26);
                                }
                                if (bVarG != null) {
                                    arrayList.add(size, bVarG);
                                }
                            }
                        }
                        bVarG = null;
                        if (z14) {
                            arrayList.set(size, bVar2);
                            arrayList.remove(i26);
                            ((a) aVar4).i(bVar);
                        } else {
                            if (z13) {
                                if (bVarG != null) {
                                    i21 = bVar.f15758b;
                                    if (i21 > bVarG.f15758b) {
                                        bVar.f15758b = i21 - bVarG.f15760d;
                                    }
                                    i22 = bVar.f15760d;
                                    if (i22 > bVarG.f15758b) {
                                        bVar.f15760d = i22 - bVarG.f15760d;
                                    }
                                }
                                i19 = bVar.f15758b;
                                if (i19 > bVar2.f15758b) {
                                    bVar.f15758b = i19 - bVar2.f15760d;
                                }
                                i20 = bVar.f15760d;
                                if (i20 > bVar2.f15758b) {
                                    bVar.f15760d = i20 - bVar2.f15760d;
                                }
                            } else {
                                if (bVarG != null) {
                                    i17 = bVar.f15758b;
                                    if (i17 >= bVarG.f15758b) {
                                        bVar.f15758b = i17 - bVarG.f15760d;
                                    }
                                    i18 = bVar.f15760d;
                                    if (i18 >= bVarG.f15758b) {
                                        bVar.f15760d = i18 - bVarG.f15760d;
                                    }
                                }
                                i15 = bVar.f15758b;
                                if (i15 >= bVar2.f15758b) {
                                    bVar.f15758b = i15 - bVar2.f15760d;
                                }
                                i16 = bVar.f15760d;
                                if (i16 >= bVar2.f15758b) {
                                    bVar.f15760d = i16 - bVar2.f15760d;
                                }
                            }
                            arrayList.set(size, bVar2);
                            if (bVar.f15758b != bVar.f15760d) {
                                arrayList.set(i26, bVar);
                            } else {
                                arrayList.remove(i26);
                            }
                            if (bVarG != null) {
                                arrayList.add(size, bVarG);
                            }
                        }
                    } else if (i27 != 4) {
                        eVar3 = eVar3;
                        mVar = mVar;
                    } else {
                        int i35 = bVar.f15760d;
                        int i36 = bVar2.f15758b;
                        if (i35 < i36) {
                            bVar2.f15758b = i36 - 1;
                        } else {
                            int i37 = bVar2.f15760d;
                            if (i35 < i36 + i37) {
                                bVar2.f15760d = i37 - 1;
                                bVarG2 = ((a) aVar4).g(4, bVar.f15758b, 1, bVar2.f15759c);
                            }
                            i23 = bVar.f15758b;
                            i24 = bVar2.f15758b;
                            if (i23 <= i24) {
                                bVar2.f15758b = i24 + 1;
                            } else {
                                i25 = i24 + bVar2.f15760d;
                                if (i23 < i25) {
                                    int i38 = i25 - i23;
                                    bVarG3 = ((a) aVar4).g(4, i23 + 1, i38, bVar2.f15759c);
                                    bVar2.f15760d -= i38;
                                }
                                arrayList.set(i26, bVar);
                                if (bVar2.f15760d > 0) {
                                    arrayList.set(size, bVar2);
                                } else {
                                    arrayList.remove(size);
                                    ((a) aVar4).i(bVar2);
                                }
                                if (bVarG2 != null) {
                                    arrayList.add(size, bVarG2);
                                }
                                if (bVarG3 != null) {
                                    arrayList.add(size, bVarG3);
                                }
                            }
                            bVarG3 = null;
                            arrayList.set(i26, bVar);
                            if (bVar2.f15760d > 0) {
                                arrayList.set(size, bVar2);
                            } else {
                                arrayList.remove(size);
                                ((a) aVar4).i(bVar2);
                            }
                            if (bVarG2 != null) {
                                arrayList.add(size, bVarG2);
                            }
                            if (bVarG3 != null) {
                                arrayList.add(size, bVarG3);
                            }
                        }
                        bVarG2 = null;
                        i23 = bVar.f15758b;
                        i24 = bVar2.f15758b;
                        if (i23 <= i24) {
                            bVar2.f15758b = i24 + 1;
                        } else {
                            i25 = i24 + bVar2.f15760d;
                            if (i23 < i25) {
                                int i39 = i25 - i23;
                                bVarG3 = ((a) aVar4).g(4, i23 + 1, i39, bVar2.f15759c);
                                bVar2.f15760d -= i39;
                            }
                            arrayList.set(i26, bVar);
                            if (bVar2.f15760d > 0) {
                                arrayList.set(size, bVar2);
                            } else {
                                arrayList.remove(size);
                                ((a) aVar4).i(bVar2);
                            }
                            if (bVarG2 != null) {
                                arrayList.add(size, bVarG2);
                            }
                            if (bVarG3 != null) {
                                arrayList.add(size, bVarG3);
                            }
                        }
                        bVarG3 = null;
                        arrayList.set(i26, bVar);
                        if (bVar2.f15760d > 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            ((a) aVar4).i(bVar2);
                        }
                        if (bVarG2 != null) {
                            arrayList.add(size, bVarG2);
                        }
                        if (bVarG3 != null) {
                            arrayList.add(size, bVarG3);
                        }
                    }
                } else {
                    eVar3 = eVar3;
                    mVar = mVar;
                    int i40 = bVar.f15760d;
                    int i41 = bVar2.f15758b;
                    int i42 = i40 < i41 ? -1 : 0;
                    int i43 = bVar.f15758b;
                    if (i43 < i41) {
                        i42++;
                    }
                    if (i41 <= i43) {
                        bVar.f15758b = i43 + bVar2.f15760d;
                    }
                    int i44 = bVar2.f15758b;
                    if (i44 <= i40) {
                        bVar.f15760d = i40 + bVar2.f15760d;
                    }
                    bVar2.f15758b = i44 + i42;
                    arrayList.set(size, bVar2);
                    arrayList.set(i26, bVar);
                }
                mVar = mVar;
                eVar3 = eVar3;
            }
            eVar = eVar3;
            int size2 = arrayList.size();
            int i45 = 0;
            while (i45 < size2) {
                a.b bVarG4 = arrayList.get(i45);
                int i46 = bVarG4.f15757a;
                if (i46 != 1) {
                    a.InterfaceC0197a interfaceC0197a = aVar3.f15754d;
                    if (i46 == i12) {
                        int i47 = bVarG4.f15758b;
                        int i48 = bVarG4.f15760d + i47;
                        int i49 = i47;
                        int i50 = 0;
                        byte b10 = -1;
                        while (i49 < i48) {
                            if (((androidx.recyclerview.widget.s) interfaceC0197a).b(i49) != null || aVar3.a(i49)) {
                                if (b10 == 0) {
                                    aVar3.c(aVar3.g(2, i47, i50, null));
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z11;
                                b10 = 1;
                            } else {
                                if (b10 == 1) {
                                    aVar3.h(aVar3.g(2, i47, i50, null));
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                b10 = 0;
                            }
                            if (z12) {
                                i49 -= i50;
                                i48 -= i50;
                                i50 = 1;
                            } else {
                                i50++;
                            }
                            i49++;
                        }
                        if (i50 != bVarG4.f15760d) {
                            aVar3.i(bVarG4);
                            i13 = 2;
                            bVarG4 = aVar3.g(2, i47, i50, null);
                        } else {
                            i13 = 2;
                        }
                        if (b10 == 0) {
                            aVar3.c(bVarG4);
                        } else {
                            aVar3.h(bVarG4);
                        }
                    } else if (i46 != i11) {
                        if (i46 == i10) {
                            aVar3.h(bVarG4);
                        }
                        i13 = i12;
                    } else {
                        int i51 = bVarG4.f15758b;
                        int i52 = bVarG4.f15760d + i51;
                        int i53 = i51;
                        int i54 = 0;
                        byte b11 = -1;
                        while (i51 < i52) {
                            if (((androidx.recyclerview.widget.s) interfaceC0197a).b(i51) != null || aVar3.a(i51)) {
                                if (b11 == 0) {
                                    aVar3.c(aVar3.g(i11, i53, i54, bVarG4.f15759c));
                                    i53 = i51;
                                    i54 = 0;
                                }
                                i14 = 1;
                                b11 = 1;
                            } else {
                                if (b11 == 1) {
                                    aVar3.h(aVar3.g(i11, i53, i54, bVarG4.f15759c));
                                    i53 = i51;
                                    i54 = 0;
                                }
                                i14 = 1;
                                b11 = 0;
                            }
                            i54 += i14;
                            i51++;
                        }
                        if (i54 != bVarG4.f15760d) {
                            Object obj = bVarG4.f15759c;
                            aVar3.i(bVarG4);
                            bVarG4 = aVar3.g(i11, i53, i54, obj);
                        }
                        if (b11 == 0) {
                            aVar3.c(bVarG4);
                        } else {
                            aVar3.h(bVarG4);
                        }
                        i13 = 2;
                    }
                } else {
                    i13 = i12;
                    aVar3.h(bVarG4);
                }
                i45++;
                i12 = i13;
                i10 = 8;
                i11 = 4;
            }
            arrayList.clear();
        }
        boolean z16 = this.f15550h0 || this.f15552i0;
        boolean z17 = this.f15573t && this.f15521J != null && ((z10 = this.f15512A) || z16 || this.f15557l.f15625f) && (!z10 || this.f15555k.f15605b);
        x xVar2 = this.f15544e0;
        xVar2.f15686j = z17;
        xVar2.f15687k = z17 && z16 && !this.f15512A && this.f15521J != null && this.f15557l.y0();
        A aH = null;
        View focusedChild = (this.f15536a0 && hasFocus() && this.f15555k != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewA = A(focusedChild)) != null) {
            aH = H(viewA);
        }
        if (aH == null) {
            xVar.f15689m = -1L;
            xVar.f15688l = -1;
            xVar.f15690n = -1;
        } else {
            xVar.f15689m = this.f15555k.f15605b ? aH.f15589e : -1L;
            if (this.f15512A) {
                iF = -1;
            } else if (aH.i()) {
                iF = aH.f15588d;
            } else {
                RecyclerView recyclerView = aH.f15602r;
                if (recyclerView == null) {
                    iF = -1;
                } else {
                    iF = recyclerView.F(aH);
                }
            }
            xVar.f15688l = iF;
            View focusedChild2 = aH.f15585a;
            int id2 = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id2 = focusedChild2.getId();
                }
            }
            xVar.f15690n = id2;
        }
        xVar.f15684h = xVar.f15686j && this.f15552i0;
        this.f15552i0 = false;
        this.f15550h0 = false;
        xVar.f15683g = xVar.f15687k;
        xVar.f15681e = this.f15555k.a();
        C(this.f15560m0);
        boolean z18 = xVar.f15686j;
        p080f0.h<A, androidx.recyclerview.widget.z.a> hVar = zVar.f15910a;
        if (z18) {
            int iE = this.f15543e.e();
            int i55 = 0;
            while (i55 < iE) {
                A aI = I(this.f15543e.d(i55));
                if (aI.p() || (aI.g() && !this.f15555k.f15605b)) {
                    eVar2 = eVar;
                } else {
                    j jVar = this.f15521J;
                    j.e(aI);
                    aI.c();
                    jVar.getClass();
                    j.b bVar3 = new j.b();
                    View view = aI.f15585a;
                    bVar3.f15617a = view.getLeft();
                    bVar3.f15618b = view.getTop();
                    view.getRight();
                    view.getBottom();
                    androidx.recyclerview.widget.z.a aVarA = hVar.get(aI);
                    if (aVarA == null) {
                        aVarA = androidx.recyclerview.widget.z.a.a();
                        hVar.put(aI, aVarA);
                    }
                    aVarA.f15914b = bVar3;
                    aVarA.f15913a |= 4;
                    if (!xVar.f15684h || !aI.l() || aI.i() || aI.p() || aI.g()) {
                        eVar2 = eVar;
                    } else {
                        eVar2 = eVar;
                        eVar2.f(G(aI), aI);
                    }
                }
                i55++;
                eVar = eVar2;
            }
        }
        if (xVar.f15687k) {
            int iH = this.f15543e.h();
            for (int i56 = 0; i56 < iH; i56++) {
                A aI2 = I(this.f15543e.g(i56));
                if (!aI2.p() && aI2.f15588d == -1) {
                    aI2.f15588d = aI2.f15587c;
                }
            }
            boolean z19 = xVar.f15682f;
            xVar.f15682f = false;
            this.f15557l.a0(this.f15537b, xVar);
            xVar.f15682f = z19;
            for (int i57 = 0; i57 < this.f15543e.e(); i57++) {
                A aI3 = I(this.f15543e.d(i57));
                if (!aI3.p() && ((aVar = hVar.get(aI3)) == null || (aVar.f15913a & 4) == 0)) {
                    j.e(aI3);
                    boolean zD = aI3.d(Segment.SIZE);
                    j jVar2 = this.f15521J;
                    aI3.c();
                    jVar2.getClass();
                    j.b bVar4 = new j.b();
                    View view2 = aI3.f15585a;
                    bVar4.f15617a = view2.getLeft();
                    bVar4.f15618b = view2.getTop();
                    view2.getRight();
                    view2.getBottom();
                    if (zD) {
                        U(aI3, bVar4);
                    } else {
                        androidx.recyclerview.widget.z.a aVarA2 = hVar.get(aI3);
                        if (aVarA2 == null) {
                            aVarA2 = androidx.recyclerview.widget.z.a.a();
                            hVar.put(aI3, aVarA2);
                        }
                        aVarA2.f15913a |= 2;
                        aVarA2.f15914b = bVar4;
                    }
                }
            }
            k();
        } else {
            k();
        }
        Q(true);
        c0(false);
        xVar.f15680d = 2;
    }

    public final void q() {
        b0();
        P();
        x xVar = this.f15544e0;
        xVar.a(6);
        this.f15541d.b();
        xVar.f15681e = this.f15555k.a();
        xVar.f15679c = 0;
        if (this.f15539c != null) {
            Adapter adapter = this.f15555k;
            adapter.getClass();
            int i10 = e.f15610a[adapter.f15606c.ordinal()];
            if (i10 != 1 && (i10 != 2 || adapter.a() > 0)) {
                Parcelable parcelable = this.f15539c.f15661c;
                if (parcelable != null) {
                    this.f15557l.c0(parcelable);
                }
                this.f15539c = null;
            }
        }
        xVar.f15683g = false;
        this.f15557l.a0(this.f15537b, xVar);
        xVar.f15682f = false;
        xVar.f15686j = xVar.f15686j && this.f15521J != null;
        xVar.f15680d = 4;
        Q(true);
        c0(false);
    }

    public final boolean r(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, i12, iArr, iArr2);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z10) {
        A aI = I(view);
        if (aI != null) {
            if (aI.k()) {
                aI.f15594j &= -257;
            } else if (!aI.p()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(aI);
                throw new IllegalArgumentException(C1443e.n(this, sb2));
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        w wVar = this.f15557l.f15624e;
        if ((wVar == null || !wVar.f15666e) && !L() && view2 != null) {
            V(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f15557l.j0(this, view, rect, z10, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        ArrayList<p> arrayList = this.f15565p;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f15575u != 0 || this.f15579w) {
            this.f15577v = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i10, int i11, int i12, int i13, int[] iArr, int i14, @NonNull int[] iArr2) {
        getScrollingChildHelper().d(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i10, int i11) {
        m mVar = this.f15557l;
        if (mVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15579w) {
            return;
        }
        boolean zD = mVar.d();
        boolean zE = this.f15557l.e();
        if (zD || zE) {
            if (!zD) {
                i10 = 0;
            }
            if (!zE) {
                i11 = 0;
            }
            X(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!L()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f15582y |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.t tVar) {
        this.f15558l0 = tVar;
        L.n(this, tVar);
    }

    public void setAdapter(Adapter adapter) {
        setLayoutFrozen(false);
        Adapter adapter2 = this.f15555k;
        u uVar = this.f15535a;
        if (adapter2 != null) {
            adapter2.f15604a.unregisterObserver(uVar);
            this.f15555k.getClass();
        }
        j jVar = this.f15521J;
        if (jVar != null) {
            jVar.j();
        }
        m mVar = this.f15557l;
        s sVar = this.f15537b;
        if (mVar != null) {
            mVar.f0(sVar);
            this.f15557l.g0(sVar);
        }
        sVar.f15651a.clear();
        sVar.d();
        a aVar = this.f15541d;
        aVar.j(aVar.f15752b);
        aVar.j(aVar.f15753c);
        Adapter adapter3 = this.f15555k;
        this.f15555k = adapter;
        if (adapter != null) {
            adapter.f15604a.registerObserver(uVar);
        }
        m mVar2 = this.f15557l;
        if (mVar2 != null) {
            mVar2.O();
        }
        Adapter adapter4 = this.f15555k;
        sVar.f15651a.clear();
        sVar.d();
        r rVarC = sVar.c();
        if (adapter3 != null) {
            rVarC.f15646b--;
        }
        if (rVarC.f15646b == 0) {
            int i10 = 0;
            while (true) {
                SparseArray<r.a> sparseArray = rVarC.f15645a;
                if (i10 >= sparseArray.size()) {
                    break;
                }
                sparseArray.valueAt(i10).f15647a.clear();
                i10++;
            }
        }
        if (adapter4 != null) {
            rVarC.f15646b++;
        }
        this.f15544e0.f15682f = true;
        T(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(h hVar) {
        if (hVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f15547g) {
            this.f15520I = null;
            this.f15518G = null;
            this.f15519H = null;
            this.f15517F = null;
        }
        this.f15547g = z10;
        super.setClipToPadding(z10);
        if (this.f15573t) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull i iVar) {
        iVar.getClass();
        this.f15516E = iVar;
        this.f15520I = null;
        this.f15518G = null;
        this.f15519H = null;
        this.f15517F = null;
    }

    public void setHasFixedSize(boolean z10) {
        this.f15571s = z10;
    }

    public void setItemAnimator(j jVar) {
        j jVar2 = this.f15521J;
        if (jVar2 != null) {
            jVar2.j();
            this.f15521J.f15611a = null;
        }
        this.f15521J = jVar;
        if (jVar != null) {
            jVar.f15611a = this.f15554j0;
        }
    }

    public void setItemViewCacheSize(int i10) {
        s sVar = this.f15537b;
        sVar.f15655e = i10;
        sVar.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(m mVar) {
        androidx.recyclerview.widget.b.InterfaceC0198b interfaceC0198b;
        w wVar;
        if (mVar == this.f15557l) {
            return;
        }
        setScrollState(0);
        z zVar = this.f15538b0;
        RecyclerView.this.removeCallbacks(zVar);
        zVar.f15693c.abortAnimation();
        m mVar2 = this.f15557l;
        if (mVar2 != null && (wVar = mVar2.f15624e) != null) {
            wVar.f();
        }
        m mVar3 = this.f15557l;
        s sVar = this.f15537b;
        if (mVar3 != null) {
            j jVar = this.f15521J;
            if (jVar != null) {
                jVar.j();
            }
            this.f15557l.f0(sVar);
            this.f15557l.g0(sVar);
            sVar.f15651a.clear();
            sVar.d();
            if (this.f15569r) {
                m mVar4 = this.f15557l;
                mVar4.f15626g = false;
                mVar4.Q(this);
            }
            this.f15557l.s0(null);
            this.f15557l = null;
        } else {
            sVar.f15651a.clear();
            sVar.d();
        }
        androidx.recyclerview.widget.b bVar = this.f15543e;
        bVar.f15762b.g();
        ArrayList arrayList = bVar.f15763c;
        int size = arrayList.size() - 1;
        while (true) {
            interfaceC0198b = bVar.f15761a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            androidx.recyclerview.widget.r rVar = (androidx.recyclerview.widget.r) interfaceC0198b;
            rVar.getClass();
            A aI = I(view);
            if (aI != null) {
                int i10 = aI.f15600p;
                RecyclerView recyclerView = rVar.f15891a;
                if (recyclerView.L()) {
                    aI.f15601q = i10;
                    recyclerView.f15570r0.add(aI);
                } else {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    aI.f15585a.setImportantForAccessibility(i10);
                }
                aI.f15600p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView2 = ((androidx.recyclerview.widget.r) interfaceC0198b).f15891a;
        int childCount = recyclerView2.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView2.getChildAt(i11);
            I(childAt);
            childAt.clearAnimation();
        }
        recyclerView2.removeAllViews();
        this.f15557l = mVar;
        if (mVar != null) {
            if (mVar.f15621b != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(mVar);
                sb2.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(C1443e.n(mVar.f15621b, sb2));
            }
            mVar.s0(this);
            if (this.f15569r) {
                m mVar5 = this.f15557l;
                mVar5.f15626g = true;
                mVar5.P(this);
            }
        }
        sVar.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        E0.r scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f1609d) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.d.z(scrollingChildHelper.f1608c);
        }
        scrollingChildHelper.f1609d = z10;
    }

    public void setOnFlingListener(o oVar) {
        this.f15530S = oVar;
    }

    @Deprecated
    public void setOnScrollListener(q qVar) {
        this.f15546f0 = qVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f15536a0 = z10;
    }

    public void setRecycledViewPool(r rVar) {
        s sVar = this.f15537b;
        r rVar2 = sVar.f15657g;
        if (rVar2 != null) {
            rVar2.f15646b--;
        }
        sVar.f15657g = rVar;
        if (rVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        sVar.f15657g.f15646b++;
    }

    @Deprecated
    public void setRecyclerListener(t tVar) {
        this.f15559m = tVar;
    }

    public void setScrollState(int i10) {
        w wVar;
        if (i10 == this.f15522K) {
            return;
        }
        this.f15522K = i10;
        if (i10 != 2) {
            z zVar = this.f15538b0;
            RecyclerView.this.removeCallbacks(zVar);
            zVar.f15693c.abortAnimation();
            m mVar = this.f15557l;
            if (mVar != null && (wVar = mVar.f15624e) != null) {
                wVar.f();
            }
        }
        m mVar2 = this.f15557l;
        if (mVar2 != null) {
            mVar2.e0(i10);
        }
        q qVar = this.f15546f0;
        if (qVar != null) {
            qVar.a(this, i10);
        }
        ArrayList arrayList = this.f15548g0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((q) this.f15548g0.get(size)).a(this, i10);
            }
        }
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f15529R = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f15529R = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(y yVar) {
        this.f15537b.f15658h = yVar;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().g(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        w wVar;
        if (z10 != this.f15579w) {
            i("Do not suppressLayout in layout or scroll");
            if (!z10) {
                this.f15579w = false;
                if (this.f15577v && this.f15557l != null && this.f15555k != null) {
                    requestLayout();
                }
                this.f15577v = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f15579w = true;
            this.f15581x = true;
            setScrollState(0);
            z zVar = this.f15538b0;
            RecyclerView.this.removeCallbacks(zVar);
            zVar.f15693c.abortAnimation();
            m mVar = this.f15557l;
            if (mVar == null || (wVar = mVar.f15624e) == null) {
                return;
            }
            wVar.f();
        }
    }

    public final void t(int i10, int i11) {
        this.f15515D++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        q qVar = this.f15546f0;
        if (qVar != null) {
            qVar.b(this, i10, i11);
        }
        ArrayList arrayList = this.f15548g0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((q) this.f15548g0.get(size)).b(this, i10, i11);
            }
        }
        this.f15515D--;
    }

    public final void u() {
        if (this.f15520I != null) {
            return;
        }
        this.f15516E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f15520I = edgeEffect;
        if (this.f15547g) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void v() {
        if (this.f15517F != null) {
            return;
        }
        this.f15516E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f15517F = edgeEffect;
        if (this.f15547g) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void w() {
        if (this.f15519H != null) {
            return;
        }
        this.f15516E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f15519H = edgeEffect;
        if (this.f15547g) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.f15518G != null) {
            return;
        }
        this.f15516E.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f15518G = edgeEffect;
        if (this.f15547g) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.f15555k + ", layout:" + this.f15557l + ", context:" + getContext();
    }

    public final void z(x xVar) {
        if (getScrollState() != 2) {
            xVar.getClass();
            return;
        }
        OverScroller overScroller = this.f15538b0.f15693c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        xVar.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }
}
