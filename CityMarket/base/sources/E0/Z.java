package E0;

import A.C0519d;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1493a;

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p318u0.b f1494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p318u0.b f1495b;

        private a(@NonNull WindowInsetsAnimation.Bounds bounds) {
            this.f1494a = p318u0.b.c(bounds.getLowerBound());
            this.f1495b = p318u0.b.c(bounds.getUpperBound());
        }

        public a(@NonNull p318u0.b bVar, @NonNull p318u0.b bVar2) {
            this.f1494a = bVar;
            this.f1495b = bVar2;
        }

        @NonNull
        public static a a(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public final String toString() {
            return "Bounds{lower=" + this.f1494a + " upper=" + this.f1495b + "}";
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WindowInsets f1496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1497b;

        public b(int i10) {
            this.f1497b = i10;
        }

        public void a() {
        }

        public void b() {
        }

        @NonNull
        public abstract a0 c(@NonNull a0 a0Var, @NonNull List<Z> list);

        @NonNull
        public a d(@NonNull a aVar) {
            return aVar;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static class c extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final PathInterpolator f1498e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final p001a1.a f1499f = new p001a1.a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final DecelerateInterpolator f1500g = new DecelerateInterpolator();

        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        public static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f1501a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public a0 f1502b;

            /* JADX INFO: renamed from: E0.Z$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            public class C0019a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Z f1503a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a0 f1504b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a0 f1505c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f1506d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ View f1507e;

                public C0019a(a aVar, Z z10, a0 a0Var, a0 a0Var2, int i10, View view) {
                    this.f1503a = z10;
                    this.f1504b = a0Var;
                    this.f1505c = a0Var2;
                    this.f1506d = i10;
                    this.f1507e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    Z z10 = this.f1503a;
                    z10.f1493a.d(animatedFraction);
                    float fB = z10.f1493a.b();
                    PathInterpolator pathInterpolator = c.f1498e;
                    a0 a0Var = this.f1504b;
                    a0.b bVar = new a0.b(a0Var);
                    int i10 = 1;
                    while (true) {
                        a0.f fVar = bVar.f1533a;
                        if (i10 > 256) {
                            c.g(this.f1507e, fVar.b(), Collections.singletonList(z10));
                            return;
                        }
                        if ((this.f1506d & i10) == 0) {
                            fVar.c(i10, a0Var.f1528a.g(i10));
                        } else {
                            p318u0.b bVarG = a0Var.f1528a.g(i10);
                            p318u0.b bVarG2 = this.f1505c.f1528a.g(i10);
                            float f10 = 1.0f - fB;
                            fVar.c(i10, a0.e(bVarG, (int) (((double) ((bVarG.f36476a - bVarG2.f36476a) * f10)) + 0.5d), (int) (((double) ((bVarG.f36477b - bVarG2.f36477b) * f10)) + 0.5d), (int) (((double) ((bVarG.f36478c - bVarG2.f36478c) * f10)) + 0.5d), (int) (((double) ((bVarG.f36479d - bVarG2.f36479d) * f10)) + 0.5d)));
                        }
                        i10 <<= 1;
                        fB = fB;
                        bVar = bVar;
                        a0Var = a0Var;
                    }
                }
            }

            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            public class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Z f1508a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ View f1509b;

                public b(a aVar, Z z10, View view) {
                    this.f1508a = z10;
                    this.f1509b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Z z10 = this.f1508a;
                    z10.f1493a.d(1.0f);
                    c.e(this.f1509b, z10);
                }
            }

            /* JADX INFO: renamed from: E0.Z$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            public class RunnableC0020c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ View f1510a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Z f1511b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f1512c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ ValueAnimator f1513d;

                public RunnableC0020c(a aVar, View view, Z z10, a aVar2, ValueAnimator valueAnimator) {
                    this.f1510a = view;
                    this.f1511b = z10;
                    this.f1512c = aVar2;
                    this.f1513d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.h(this.f1510a, this.f1511b, this.f1512c);
                    this.f1513d.start();
                }
            }

            public a(@NonNull View view, @NonNull b bVar) {
                this.f1501a = bVar;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                a0 a0VarA = L.e.a(view);
                this.f1502b = a0VarA != null ? new a0.b(a0VarA).f1533a.b() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                a0.l lVar;
                Interpolator interpolator;
                if (!view.isLaidOut()) {
                    this.f1502b = a0.g(view, windowInsets);
                    return c.i(view, windowInsets);
                }
                a0 a0VarG = a0.g(view, windowInsets);
                if (this.f1502b == null) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    this.f1502b = L.e.a(view);
                }
                if (this.f1502b == null) {
                    this.f1502b = a0VarG;
                    return c.i(view, windowInsets);
                }
                b bVarJ = c.j(view);
                if (bVarJ != null && Objects.equals(bVarJ.f1496a, windowInsets)) {
                    return c.i(view, windowInsets);
                }
                a0 a0Var = this.f1502b;
                int i10 = 1;
                int i11 = 0;
                while (true) {
                    lVar = a0VarG.f1528a;
                    if (i10 > 256) {
                        break;
                    }
                    if (!lVar.g(i10).equals(a0Var.f1528a.g(i10))) {
                        i11 |= i10;
                    }
                    i10 <<= 1;
                }
                if (i11 == 0) {
                    return c.i(view, windowInsets);
                }
                a0 a0Var2 = this.f1502b;
                if ((i11 & 8) != 0) {
                    interpolator = lVar.g(8).f36479d > a0Var2.f1528a.g(8).f36479d ? c.f1498e : c.f1499f;
                } else {
                    interpolator = c.f1500g;
                }
                Z z10 = new Z(i11, interpolator, 160L);
                e eVar = z10.f1493a;
                eVar.d(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(eVar.a());
                p318u0.b bVarG = lVar.g(i11);
                p318u0.b bVarG2 = a0Var2.f1528a.g(i11);
                int iMin = Math.min(bVarG.f36476a, bVarG2.f36476a);
                int i12 = bVarG.f36477b;
                int i13 = bVarG2.f36477b;
                int iMin2 = Math.min(i12, i13);
                int i14 = bVarG.f36478c;
                int i15 = bVarG2.f36478c;
                int iMin3 = Math.min(i14, i15);
                int i16 = bVarG.f36479d;
                int i17 = i11;
                int i18 = bVarG2.f36479d;
                a aVar = new a(p318u0.b.b(iMin, iMin2, iMin3, Math.min(i16, i18)), p318u0.b.b(Math.max(bVarG.f36476a, bVarG2.f36476a), Math.max(i12, i13), Math.max(i14, i15), Math.max(i16, i18)));
                c.f(view, z10, windowInsets, false);
                duration.addUpdateListener(new C0019a(this, z10, a0VarG, a0Var2, i17, view));
                duration.addListener(new b(this, z10, view));
                ViewTreeObserverOnPreDrawListenerC0603y.a(view, new RunnableC0020c(this, view, z10, aVar, duration));
                this.f1502b = a0VarG;
                return c.i(view, windowInsets);
            }
        }

        public c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        public static void e(@NonNull View view, @NonNull Z z10) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                bVarJ.a();
                if (bVarJ.f1497b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    e(viewGroup.getChildAt(i10), z10);
                }
            }
        }

        public static void f(View view, Z z10, WindowInsets windowInsets, boolean z11) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                bVarJ.f1496a = windowInsets;
                if (!z11) {
                    bVarJ.b();
                    z11 = bVarJ.f1497b == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    f(viewGroup.getChildAt(i10), z10, windowInsets, z11);
                }
            }
        }

        public static void g(@NonNull View view, @NonNull a0 a0Var, @NonNull List<Z> list) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                a0Var = bVarJ.c(a0Var, list);
                if (bVarJ.f1497b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    g(viewGroup.getChildAt(i10), a0Var, list);
                }
            }
        }

        public static void h(View view, Z z10, a aVar) {
            b bVarJ = j(view);
            if (bVarJ != null) {
                bVarJ.d(aVar);
                if (bVarJ.f1497b == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    h(viewGroup.getChildAt(i10), z10, aVar);
                }
            }
        }

        @NonNull
        public static WindowInsets i(@NonNull View view, @NonNull WindowInsets windowInsets) {
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        public static b j(View view) {
            Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).f1501a;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static class d extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public final WindowInsetsAnimation f1514e;

        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        public static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f1515a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public List<Z> f1516b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public ArrayList<Z> f1517c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final HashMap<WindowInsetsAnimation, Z> f1518d;

            public a(@NonNull b bVar) {
                super(bVar.f1497b);
                this.f1518d = new HashMap<>();
                this.f1515a = bVar;
            }

            @NonNull
            public final Z a(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                Z z10 = this.f1518d.get(windowInsetsAnimation);
                if (z10 != null) {
                    return z10;
                }
                Z zA = Z.a(windowInsetsAnimation);
                this.f1518d.put(windowInsetsAnimation, zA);
                return zA;
            }

            public final void onEnd(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                b bVar = this.f1515a;
                a(windowInsetsAnimation);
                bVar.a();
                this.f1518d.remove(windowInsetsAnimation);
            }

            public final void onPrepare(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                b bVar = this.f1515a;
                a(windowInsetsAnimation);
                bVar.b();
            }

            @NonNull
            public final WindowInsets onProgress(@NonNull WindowInsets windowInsets, @NonNull List<WindowInsetsAnimation> list) {
                ArrayList<Z> arrayList = this.f1517c;
                if (arrayList == null) {
                    ArrayList<Z> arrayList2 = new ArrayList<>(list.size());
                    this.f1517c = arrayList2;
                    this.f1516b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationL = C0519d.l(list.get(size));
                    Z zA = a(windowInsetsAnimationL);
                    zA.f1493a.d(windowInsetsAnimationL.getFraction());
                    this.f1517c.add(zA);
                }
                return this.f1515a.c(a0.g(null, windowInsets), this.f1516b).f();
            }

            @NonNull
            public final WindowInsetsAnimation.Bounds onStart(@NonNull WindowInsetsAnimation windowInsetsAnimation, @NonNull WindowInsetsAnimation.Bounds bounds) {
                b bVar = this.f1515a;
                a(windowInsetsAnimation);
                a aVarD = bVar.d(a.a(bounds));
                aVarD.getClass();
                C.o();
                return B.k(aVarD.f1494a.d(), aVarD.f1495b.d());
            }
        }

        public d(int i10, Interpolator interpolator, long j10) {
            this(C0519d.k(i10, interpolator, j10));
        }

        public d(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f1514e = windowInsetsAnimation;
        }

        @Override // E0.Z.e
        public final long a() {
            return this.f1514e.getDurationMillis();
        }

        @Override // E0.Z.e
        public final float b() {
            return this.f1514e.getInterpolatedFraction();
        }

        @Override // E0.Z.e
        public final int c() {
            return this.f1514e.getTypeMask();
        }

        @Override // E0.Z.e
        public final void d(float f10) {
            this.f1514e.setFraction(f10);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Interpolator f1521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f1522d;

        public e(int i10, Interpolator interpolator, long j10) {
            this.f1519a = i10;
            this.f1521c = interpolator;
            this.f1522d = j10;
        }

        public long a() {
            return this.f1522d;
        }

        public float b() {
            Interpolator interpolator = this.f1521c;
            return interpolator != null ? interpolator.getInterpolation(this.f1520b) : this.f1520b;
        }

        public int c() {
            return this.f1519a;
        }

        public void d(float f10) {
            this.f1520b = f10;
        }
    }

    public Z(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f1493a = new d(i10, interpolator, j10);
        } else {
            this.f1493a = new c(i10, interpolator, j10);
        }
    }

    private Z(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f1493a = new d(windowInsetsAnimation);
        }
    }

    public static Z a(WindowInsetsAnimation windowInsetsAnimation) {
        return new Z(windowInsetsAnimation);
    }
}
