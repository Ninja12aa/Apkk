package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.k0;
import androidx.dynamicanimation.animation.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class b implements a.b {

    /* renamed from: m, reason: collision with root package name */
    public static final p f3307m = new f("translationX");

    /* renamed from: n, reason: collision with root package name */
    public static final p f3308n = new g("translationY");

    /* renamed from: o, reason: collision with root package name */
    public static final p f3309o = new h("translationZ");

    /* renamed from: p, reason: collision with root package name */
    public static final p f3310p = new i("scaleX");

    /* renamed from: q, reason: collision with root package name */
    public static final p f3311q = new j("scaleY");

    /* renamed from: r, reason: collision with root package name */
    public static final p f3312r = new k("rotation");

    /* renamed from: s, reason: collision with root package name */
    public static final p f3313s = new l("rotationX");

    /* renamed from: t, reason: collision with root package name */
    public static final p f3314t = new m("rotationY");

    /* renamed from: u, reason: collision with root package name */
    public static final p f3315u = new n("x");

    /* renamed from: v, reason: collision with root package name */
    public static final p f3316v = new a("y");

    /* renamed from: w, reason: collision with root package name */
    public static final p f3317w = new C0049b("z");

    /* renamed from: x, reason: collision with root package name */
    public static final p f3318x = new c("alpha");

    /* renamed from: y, reason: collision with root package name */
    public static final p f3319y = new d("scrollX");

    /* renamed from: z, reason: collision with root package name */
    public static final p f3320z = new e("scrollY");

    /* renamed from: d, reason: collision with root package name */
    final Object f3324d;

    /* renamed from: e, reason: collision with root package name */
    final androidx.dynamicanimation.animation.f f3325e;

    /* renamed from: j, reason: collision with root package name */
    private float f3330j;

    /* renamed from: a, reason: collision with root package name */
    float f3321a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    float f3322b = Float.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    boolean f3323c = false;

    /* renamed from: f, reason: collision with root package name */
    boolean f3326f = false;

    /* renamed from: g, reason: collision with root package name */
    float f3327g = Float.MAX_VALUE;

    /* renamed from: h, reason: collision with root package name */
    float f3328h = -Float.MAX_VALUE;

    /* renamed from: i, reason: collision with root package name */
    private long f3329i = 0;

    /* renamed from: k, reason: collision with root package name */
    private final ArrayList f3331k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    private final ArrayList f3332l = new ArrayList();

    static class a extends p {
        a(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getY();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setY(f10);
        }
    }

    /* renamed from: androidx.dynamicanimation.animation.b$b, reason: collision with other inner class name */
    static class C0049b extends p {
        C0049b(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return k0.Q(view);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            k0.P0(view, f10);
        }
    }

    static class c extends p {
        c(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getAlpha();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    static class d extends p {
        d(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScrollX();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    static class e extends p {
        e(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScrollY();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    static class f extends p {
        f(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getTranslationX();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    static class g extends p {
        g(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getTranslationY();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    static class h extends p {
        h(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return k0.O(view);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            k0.N0(view, f10);
        }
    }

    static class i extends p {
        i(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScaleX();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    static class j extends p {
        j(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getScaleY();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    static class k extends p {
        k(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getRotation();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setRotation(f10);
        }
    }

    static class l extends p {
        l(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getRotationX();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    static class m extends p {
        m(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getRotationY();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    static class n extends p {
        n(String str) {
            super(str, null);
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(View view) {
            return view.getX();
        }

        @Override // androidx.dynamicanimation.animation.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(View view, float f10) {
            view.setX(f10);
        }
    }

    static class o {

        /* renamed from: a, reason: collision with root package name */
        float f3333a;

        /* renamed from: b, reason: collision with root package name */
        float f3334b;

        o() {
        }
    }

    public static abstract class p extends androidx.dynamicanimation.animation.f {
        private p(String str) {
            super(str);
        }

        /* synthetic */ p(String str, f fVar) {
            this(str);
        }
    }

    b(Object obj, androidx.dynamicanimation.animation.f fVar) {
        float f10;
        this.f3324d = obj;
        this.f3325e = fVar;
        if (fVar == f3312r || fVar == f3313s || fVar == f3314t) {
            f10 = 0.1f;
        } else {
            if (fVar == f3318x || fVar == f3310p || fVar == f3311q) {
                this.f3330j = 0.00390625f;
                return;
            }
            f10 = 1.0f;
        }
        this.f3330j = f10;
    }

    private void c(boolean z10) {
        this.f3326f = false;
        androidx.dynamicanimation.animation.a.d().g(this);
        this.f3329i = 0L;
        this.f3323c = false;
        for (int i10 = 0; i10 < this.f3331k.size(); i10++) {
            if (this.f3331k.get(i10) != null) {
                android.support.v4.media.session.b.a(this.f3331k.get(i10));
                throw null;
            }
        }
        g(this.f3331k);
    }

    private float d() {
        return this.f3325e.getValue(this.f3324d);
    }

    private static void g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void k() {
        if (this.f3326f) {
            return;
        }
        this.f3326f = true;
        if (!this.f3323c) {
            this.f3322b = d();
        }
        float f10 = this.f3322b;
        if (f10 > this.f3327g || f10 < this.f3328h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        androidx.dynamicanimation.animation.a.d().a(this, 0L);
    }

    @Override // androidx.dynamicanimation.animation.a.b
    public boolean a(long j10) {
        long j11 = this.f3329i;
        if (j11 == 0) {
            this.f3329i = j10;
            h(this.f3322b);
            return false;
        }
        this.f3329i = j10;
        boolean l10 = l(j10 - j11);
        float min = Math.min(this.f3322b, this.f3327g);
        this.f3322b = min;
        float max = Math.max(min, this.f3328h);
        this.f3322b = max;
        h(max);
        if (l10) {
            c(false);
        }
        return l10;
    }

    public void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f3326f) {
            c(true);
        }
    }

    float e() {
        return this.f3330j * 0.75f;
    }

    public boolean f() {
        return this.f3326f;
    }

    void h(float f10) {
        this.f3325e.setValue(this.f3324d, f10);
        for (int i10 = 0; i10 < this.f3332l.size(); i10++) {
            if (this.f3332l.get(i10) != null) {
                android.support.v4.media.session.b.a(this.f3332l.get(i10));
                throw null;
            }
        }
        g(this.f3332l);
    }

    public b i(float f10) {
        this.f3322b = f10;
        this.f3323c = true;
        return this;
    }

    public void j() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f3326f) {
            return;
        }
        k();
    }

    abstract boolean l(long j10);
}
