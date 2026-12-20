package K0;

import E0.L;
import E0.V;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: AutoScrollHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f4104q = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0050a f4105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f4106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f4107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f4108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f4109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f4110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f4113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f4114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f4115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4120p;

    /* JADX INFO: renamed from: K0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoScrollHelper.java */
    public static class C0050a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4123c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f4124d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f4128h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4129i;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4125e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f4127g = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f4126f = 0;

        public final float a(long j10) {
            long j11 = this.f4125e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f4127g;
            if (j12 < 0 || j10 < j12) {
                return a.c((j10 - j11) / this.f4121a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f4128h;
            return (a.c((j10 - j12) / this.f4129i, 0.0f, 1.0f) * f10) + (1.0f - f10);
        }
    }

    /* JADX INFO: compiled from: AutoScrollHelper.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f4119o) {
                boolean z10 = aVar.f4117m;
                C0050a c0050a = aVar.f4105a;
                if (z10) {
                    aVar.f4117m = false;
                    c0050a.getClass();
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0050a.f4125e = jCurrentAnimationTimeMillis;
                    c0050a.f4127g = -1L;
                    c0050a.f4126f = jCurrentAnimationTimeMillis;
                    c0050a.f4128h = 0.5f;
                }
                if ((c0050a.f4127g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0050a.f4127g + ((long) c0050a.f4129i)) || !aVar.g()) {
                    aVar.f4119o = false;
                    return;
                }
                boolean z11 = aVar.f4118n;
                View view = aVar.f4107c;
                if (z11) {
                    aVar.f4118n = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0050a.f4126f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0050a.a(jCurrentAnimationTimeMillis2);
                long j10 = jCurrentAnimationTimeMillis2 - c0050a.f4126f;
                c0050a.f4126f = jCurrentAnimationTimeMillis2;
                aVar.f((int) (j10 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * c0050a.f4124d));
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                view.postOnAnimation(this);
            }
        }
    }

    public a(@NonNull View view) {
        C0050a c0050a = new C0050a();
        this.f4105a = c0050a;
        this.f4106b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f4109e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f4110f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f4113i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f4114j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f4115k = fArr5;
        this.f4107c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f4111g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f4112h = f4104q;
        c0050a.f4121a = 500;
        c0050a.f4122b = 500;
    }

    public static float c(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    public abstract boolean a(int i10);

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float b(float f10, float f11, float f12, int i10) {
        float fC;
        float interpolation;
        float fC2 = c(this.f4109e[i10] * f11, 0.0f, this.f4110f[i10]);
        float fD = d(f11 - f10, fC2) - d(f10, fC2);
        AccelerateInterpolator accelerateInterpolator = this.f4106b;
        if (fD >= 0.0f) {
            if (fD > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fD);
            } else {
                fC = 0.0f;
            }
            if (fC == 0.0f) {
                return 0.0f;
            }
            float f13 = this.f4113i[i10];
            float f14 = this.f4114j[i10];
            float f15 = this.f4115k[i10];
            float f16 = f13 * f12;
            return fC > 0.0f ? c(fC * f16, f14, f15) : -c((-fC) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fD);
        fC = c(interpolation, -1.0f, 1.0f);
        if (fC == 0.0f) {
            return 0.0f;
        }
        float f17 = this.f4113i[i10];
        float f18 = this.f4114j[i10];
        float f19 = this.f4115k[i10];
        float f110 = f17 * f12;
        if (fC > 0.0f) {
        }
    }

    public final float d(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f4111g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f4119o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    public final void e() {
        int i10 = 0;
        if (this.f4117m) {
            this.f4119o = false;
            return;
        }
        C0050a c0050a = this.f4105a;
        c0050a.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i11 = (int) (jCurrentAnimationTimeMillis - c0050a.f4125e);
        int i12 = c0050a.f4122b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        c0050a.f4129i = i10;
        c0050a.f4128h = c0050a.a(jCurrentAnimationTimeMillis);
        c0050a.f4127g = jCurrentAnimationTimeMillis;
    }

    public abstract void f(int i10);

    public final boolean g() {
        C0050a c0050a = this.f4105a;
        float f10 = c0050a.f4124d;
        int iAbs = (int) (f10 / Math.abs(f10));
        Math.abs(c0050a.f4123c);
        return iAbs != 0 && a(iAbs);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i10;
        if (!this.f4120p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                e();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    e();
                }
            }
            return false;
        }
        this.f4118n = true;
        this.f4116l = false;
        float x10 = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.f4107c;
        float fB = b(x10, width, view2.getWidth(), 0);
        float fB2 = b(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        C0050a c0050a = this.f4105a;
        c0050a.f4123c = fB;
        c0050a.f4124d = fB2;
        if (!this.f4119o && g()) {
            if (this.f4108d == null) {
                this.f4108d = new b();
            }
            this.f4119o = true;
            this.f4117m = true;
            if (this.f4116l || (i10 = this.f4112h) <= 0) {
                this.f4108d.run();
            } else {
                b bVar = this.f4108d;
                long j10 = i10;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                view2.postOnAnimationDelayed(bVar, j10);
            }
            this.f4116l = true;
        }
        return false;
    }
}
