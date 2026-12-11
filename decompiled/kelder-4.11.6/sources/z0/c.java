package z0;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import n.Q;

/* loaded from: classes.dex */
public final class c implements View.OnTouchListener {

    /* renamed from: j0, reason: collision with root package name */
    public static final int f12683j0 = ViewConfiguration.getTapTimeout();

    /* renamed from: S, reason: collision with root package name */
    public final C1898a f12684S;

    /* renamed from: T, reason: collision with root package name */
    public final AccelerateInterpolator f12685T;

    /* renamed from: U, reason: collision with root package name */
    public final ListView f12686U;

    /* renamed from: V, reason: collision with root package name */
    public A3.a f12687V;

    /* renamed from: W, reason: collision with root package name */
    public final float[] f12688W;

    /* renamed from: X, reason: collision with root package name */
    public final float[] f12689X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f12690Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f12691Z;

    /* renamed from: a0, reason: collision with root package name */
    public final float[] f12692a0;

    /* renamed from: b0, reason: collision with root package name */
    public final float[] f12693b0;

    /* renamed from: c0, reason: collision with root package name */
    public final float[] f12694c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f12695d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f12696e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f12697f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f12698g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f12699h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Q f12700i0;

    public c(Q q2) {
        C1898a c1898a = new C1898a();
        c1898a.f12678e = Long.MIN_VALUE;
        c1898a.f12680g = -1L;
        c1898a.f12679f = 0L;
        this.f12684S = c1898a;
        this.f12685T = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f12688W = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f12689X = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f12692a0 = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f12693b0 = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f12694c0 = fArr5;
        this.f12686U = q2;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f7 = ((int) ((1575.0f * f6) + 0.5f)) / 1000.0f;
        fArr5[0] = f7;
        fArr5[1] = f7;
        float f8 = ((int) ((f6 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f8;
        fArr4[1] = f8;
        this.f12690Y = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f12691Z = f12683j0;
        c1898a.f12674a = 500;
        c1898a.f12675b = 500;
        this.f12700i0 = q2;
    }

    public static float b(float f6, float f7, float f8) {
        return f6 > f8 ? f8 : f6 < f7 ? f7 : f6;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f12688W
            r0 = r0[r4]
            float[] r1 = r3.f12689X
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f12685T
            if (r6 >= 0) goto L25
            float r5 = -r5
            float r5 = r0.getInterpolation(r5)
            float r5 = -r5
            goto L2d
        L25:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L36
            float r5 = r0.getInterpolation(r5)
        L2d:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L37
        L36:
            r5 = r2
        L37:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f12692a0
            r0 = r0[r4]
            float[] r1 = r3.f12693b0
            r1 = r1[r4]
            float[] r2 = r3.f12694c0
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L51
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            return r4
        L51:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.c.a(int, float, float, float):float");
    }

    public final float c(float f6, float f7) {
        if (f7 != 0.0f) {
            int i5 = this.f12690Y;
            if (i5 == 0 || i5 == 1) {
                if (f6 < f7) {
                    if (f6 >= 0.0f) {
                        return 1.0f - (f6 / f7);
                    }
                    if (this.f12698g0 && i5 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i5 == 2 && f6 < 0.0f) {
                return f6 / (-f7);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i5 = 0;
        if (this.f12696e0) {
            this.f12698g0 = false;
            return;
        }
        C1898a c1898a = this.f12684S;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i6 = (int) (currentAnimationTimeMillis - c1898a.f12678e);
        int i7 = c1898a.f12675b;
        if (i6 > i7) {
            i5 = i7;
        } else if (i6 >= 0) {
            i5 = i6;
        }
        c1898a.f12682i = i5;
        c1898a.f12681h = c1898a.a(currentAnimationTimeMillis);
        c1898a.f12680g = currentAnimationTimeMillis;
    }

    public final boolean e() {
        Q q2;
        int count;
        C1898a c1898a = this.f12684S;
        float f6 = c1898a.f12677d;
        int abs = (int) (f6 / Math.abs(f6));
        Math.abs(c1898a.f12676c);
        if (abs != 0 && (count = (q2 = this.f12700i0).getCount()) != 0) {
            int childCount = q2.getChildCount();
            int firstVisiblePosition = q2.getFirstVisiblePosition();
            int i5 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && q2.getChildAt(0).getTop() >= 0)) : !(i5 >= count && q2.getChildAt(childCount - 1).getBottom() <= q2.getHeight())) {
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f12699h0
            r1 = 0
            if (r0 != 0) goto L7
            goto L7e
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7e
        L17:
            r7.d()
            return r1
        L1b:
            r7.f12697f0 = r2
            r7.f12695d0 = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f12686U
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            z0.a r9 = r7.f12684S
            r9.f12676c = r0
            r9.f12677d = r8
            boolean r8 = r7.f12698g0
            if (r8 != 0) goto L7e
            boolean r8 = r7.e()
            if (r8 == 0) goto L7e
            A3.a r8 = r7.f12687V
            if (r8 != 0) goto L62
            A3.a r8 = new A3.a
            r9 = 28
            r8.<init>(r9, r7)
            r7.f12687V = r8
        L62:
            r7.f12698g0 = r2
            r7.f12696e0 = r2
            boolean r8 = r7.f12695d0
            if (r8 != 0) goto L77
            int r8 = r7.f12691Z
            if (r8 <= 0) goto L77
            A3.a r9 = r7.f12687V
            long r5 = (long) r8
            java.lang.reflect.Field r8 = w0.I.f12291a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7c
        L77:
            A3.a r8 = r7.f12687V
            r8.run()
        L7c:
            r7.f12695d0 = r2
        L7e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.c.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
