package q0;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import java.lang.reflect.Field;
import n.Q;
import n.w0;
import n0.z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements View.OnTouchListener {

    /* renamed from: k0, reason: collision with root package name */
    public static final int f12385k0 = ViewConfiguration.getTapTimeout();

    /* renamed from: H, reason: collision with root package name */
    public final C1556a f12386H;

    /* renamed from: L, reason: collision with root package name */
    public final AccelerateInterpolator f12387L;

    /* renamed from: M, reason: collision with root package name */
    public final Q f12388M;

    /* renamed from: Q, reason: collision with root package name */
    public w0 f12389Q;

    /* renamed from: X, reason: collision with root package name */
    public final float[] f12390X;

    /* renamed from: Y, reason: collision with root package name */
    public final float[] f12391Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f12392Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f12393a0;

    /* renamed from: b0, reason: collision with root package name */
    public final float[] f12394b0;

    /* renamed from: c0, reason: collision with root package name */
    public final float[] f12395c0;

    /* renamed from: d0, reason: collision with root package name */
    public final float[] f12396d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f12397e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f12398f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f12399g0;
    public boolean h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f12400i0;

    /* renamed from: j0, reason: collision with root package name */
    public final Q f12401j0;

    /* JADX WARN: Type inference failed for: r0v0, types: [q0.a, java.lang.Object] */
    public d(Q q6) {
        ?? obj = new Object();
        obj.f12380e = Long.MIN_VALUE;
        obj.f12382g = -1L;
        obj.f12381f = 0L;
        this.f12386H = obj;
        this.f12387L = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f12390X = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f12391Y = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f12394b0 = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f12395c0 = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f12396d0 = fArr5;
        this.f12388M = q6;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f6 = ((int) ((1575.0f * f2) + 0.5f)) / 1000.0f;
        fArr5[0] = f6;
        fArr5[1] = f6;
        float f7 = ((int) ((f2 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f7;
        fArr4[1] = f7;
        this.f12392Z = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f12393a0 = f12385k0;
        obj.f12376a = 500;
        obj.f12377b = 500;
        this.f12401j0 = q6;
    }

    public static float b(float f2, float f6, float f7) {
        if (f2 > f7) {
            return f7;
        }
        if (f2 < f6) {
            return f6;
        }
        return f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(int i6, float f2, float f6, float f7) {
        float f8;
        float interpolation;
        float b6 = b(this.f12390X[i6] * f6, 0.0f, this.f12391Y[i6]);
        float c6 = c(f6 - f2, b6) - c(f2, b6);
        AccelerateInterpolator accelerateInterpolator = this.f12387L;
        if (c6 < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-c6);
        } else if (c6 > 0.0f) {
            interpolation = accelerateInterpolator.getInterpolation(c6);
        } else {
            f8 = 0.0f;
            if (f8 != 0.0f) {
                return 0.0f;
            }
            float f9 = this.f12394b0[i6];
            float f10 = this.f12395c0[i6];
            float f11 = this.f12396d0[i6];
            float f12 = f9 * f7;
            if (f8 > 0.0f) {
                return b(f8 * f12, f10, f11);
            }
            return -b((-f8) * f12, f10, f11);
        }
        f8 = b(interpolation, -1.0f, 1.0f);
        if (f8 != 0.0f) {
        }
    }

    public final float c(float f2, float f6) {
        if (f6 != 0.0f) {
            int i6 = this.f12392Z;
            if (i6 != 0 && i6 != 1) {
                if (i6 == 2 && f2 < 0.0f) {
                    return f2 / (-f6);
                }
            } else if (f2 < f6) {
                if (f2 >= 0.0f) {
                    return 1.0f - (f2 / f6);
                }
                if (this.h0 && i6 == 1) {
                    return 1.0f;
                }
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i6 = 0;
        if (this.f12398f0) {
            this.h0 = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C1556a c1556a = this.f12386H;
        int i7 = (int) (currentAnimationTimeMillis - c1556a.f12380e);
        int i8 = c1556a.f12377b;
        if (i7 > i8) {
            i6 = i8;
        } else if (i7 >= 0) {
            i6 = i7;
        }
        c1556a.f12384i = i6;
        c1556a.f12383h = c1556a.a(currentAnimationTimeMillis);
        c1556a.f12382g = currentAnimationTimeMillis;
    }

    public final boolean e() {
        Q q6;
        int count;
        C1556a c1556a = this.f12386H;
        float f2 = c1556a.f12379d;
        int abs = (int) (f2 / Math.abs(f2));
        Math.abs(c1556a.f12378c);
        if (abs != 0 && (count = (q6 = this.f12401j0).getCount()) != 0) {
            int childCount = q6.getChildCount();
            int firstVisiblePosition = q6.getFirstVisiblePosition();
            int i6 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && q6.getChildAt(0).getTop() >= 0)) : !(i6 >= count && q6.getChildAt(childCount - 1).getBottom() <= q6.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i6;
        if (this.f12400i0) {
            int actionMasked = motionEvent.getActionMasked();
            int i7 = 1;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                d();
                return false;
            }
            this.f12399g0 = true;
            this.f12397e0 = false;
            float x6 = motionEvent.getX();
            float width = view.getWidth();
            Q q6 = this.f12388M;
            float a6 = a(0, x6, width, q6.getWidth());
            float a7 = a(1, motionEvent.getY(), view.getHeight(), q6.getHeight());
            C1556a c1556a = this.f12386H;
            c1556a.f12378c = a6;
            c1556a.f12379d = a7;
            if (!this.h0 && e()) {
                if (this.f12389Q == null) {
                    this.f12389Q = new w0(i7, this);
                }
                this.h0 = true;
                this.f12398f0 = true;
                if (!this.f12397e0 && (i6 = this.f12393a0) > 0) {
                    w0 w0Var = this.f12389Q;
                    long j = i6;
                    Field field = z.f12105a;
                    q6.postOnAnimationDelayed(w0Var, j);
                } else {
                    this.f12389Q.run();
                }
                this.f12397e0 = true;
            }
        }
        return false;
    }
}
