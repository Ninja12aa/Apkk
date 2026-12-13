package X;

import U.L;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.util.WeakHashMap;
import q.C1136s0;

/* loaded from: classes.dex */
public final class d implements View.OnTouchListener {

    /* renamed from: E, reason: collision with root package name */
    public static final int f7305E = ViewConfiguration.getTapTimeout();

    /* renamed from: A, reason: collision with root package name */
    public boolean f7306A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f7307B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f7308C;

    /* renamed from: D, reason: collision with root package name */
    public final C1136s0 f7309D;

    /* renamed from: a, reason: collision with root package name */
    public final a f7310a;

    /* renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f7311b;

    /* renamed from: c, reason: collision with root package name */
    public final ListView f7312c;

    /* renamed from: d, reason: collision with root package name */
    public C6.c f7313d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f7314e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f7315f;

    /* renamed from: t, reason: collision with root package name */
    public final int f7316t;

    /* renamed from: u, reason: collision with root package name */
    public final int f7317u;

    /* renamed from: v, reason: collision with root package name */
    public final float[] f7318v;

    /* renamed from: w, reason: collision with root package name */
    public final float[] f7319w;

    /* renamed from: x, reason: collision with root package name */
    public final float[] f7320x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f7321y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f7322z;

    public d(C1136s0 c1136s0) {
        a aVar = new a();
        aVar.f7300e = Long.MIN_VALUE;
        aVar.f7302g = -1L;
        aVar.f7301f = 0L;
        this.f7310a = aVar;
        this.f7311b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f7314e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f7315f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f7318v = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f7319w = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f7320x = fArr5;
        this.f7312c = c1136s0;
        float f9 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = ((int) ((1575.0f * f9) + 0.5f)) / 1000.0f;
        fArr5[0] = f10;
        fArr5[1] = f10;
        float f11 = ((int) ((f9 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f11;
        fArr4[1] = f11;
        this.f7316t = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f7317u = f7305E;
        aVar.f7296a = 500;
        aVar.f7297b = 500;
        this.f7309D = c1136s0;
    }

    public static float b(float f9, float f10, float f11) {
        return f9 > f11 ? f11 : f9 < f10 ? f10 : f9;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(int i9, float f9, float f10, float f11) {
        float f12;
        float interpolation;
        float b9 = b(this.f7314e[i9] * f10, 0.0f, this.f7315f[i9]);
        float c3 = c(f10 - f9, b9) - c(f9, b9);
        AccelerateInterpolator accelerateInterpolator = this.f7311b;
        if (c3 < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-c3);
        } else {
            if (c3 <= 0.0f) {
                f12 = 0.0f;
                if (f12 != 0.0f) {
                    return 0.0f;
                }
                float f13 = this.f7318v[i9];
                float f14 = this.f7319w[i9];
                float f15 = this.f7320x[i9];
                float f16 = f13 * f11;
                return f12 > 0.0f ? b(f12 * f16, f14, f15) : -b((-f12) * f16, f14, f15);
            }
            interpolation = accelerateInterpolator.getInterpolation(c3);
        }
        f12 = b(interpolation, -1.0f, 1.0f);
        if (f12 != 0.0f) {
        }
    }

    public final float c(float f9, float f10) {
        if (f10 != 0.0f) {
            int i9 = this.f7316t;
            if (i9 == 0 || i9 == 1) {
                if (f9 < f10) {
                    if (f9 >= 0.0f) {
                        return 1.0f - (f9 / f10);
                    }
                    if (this.f7307B && i9 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i9 == 2 && f9 < 0.0f) {
                return f9 / (-f10);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i9 = 0;
        if (this.f7322z) {
            this.f7307B = false;
            return;
        }
        a aVar = this.f7310a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i10 = (int) (currentAnimationTimeMillis - aVar.f7300e);
        int i11 = aVar.f7297b;
        if (i10 > i11) {
            i9 = i11;
        } else if (i10 >= 0) {
            i9 = i10;
        }
        aVar.f7304i = i9;
        aVar.f7303h = aVar.a(currentAnimationTimeMillis);
        aVar.f7302g = currentAnimationTimeMillis;
    }

    public final boolean e() {
        C1136s0 c1136s0;
        int count;
        a aVar = this.f7310a;
        float f9 = aVar.f7299d;
        int abs = (int) (f9 / Math.abs(f9));
        Math.abs(aVar.f7298c);
        if (abs != 0 && (count = (c1136s0 = this.f7309D).getCount()) != 0) {
            int childCount = c1136s0.getChildCount();
            int firstVisiblePosition = c1136s0.getFirstVisiblePosition();
            int i9 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && c1136s0.getChildAt(0).getTop() >= 0)) : !(i9 >= count && c1136s0.getChildAt(childCount - 1).getBottom() <= c1136s0.getHeight())) {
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
        int i9;
        if (this.f7308C) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                d();
                return false;
            }
            this.f7306A = true;
            this.f7321y = false;
            float x8 = motionEvent.getX();
            float width = view.getWidth();
            ListView listView = this.f7312c;
            float a2 = a(0, x8, width, listView.getWidth());
            float a4 = a(1, motionEvent.getY(), view.getHeight(), listView.getHeight());
            a aVar = this.f7310a;
            aVar.f7298c = a2;
            aVar.f7299d = a4;
            if (!this.f7307B && e()) {
                if (this.f7313d == null) {
                    this.f7313d = new C6.c(this, 7);
                }
                this.f7307B = true;
                this.f7322z = true;
                if (this.f7321y || (i9 = this.f7317u) <= 0) {
                    this.f7313d.run();
                } else {
                    C6.c cVar = this.f7313d;
                    long j9 = i9;
                    WeakHashMap weakHashMap = L.f6624a;
                    listView.postOnAnimationDelayed(cVar, j9);
                }
                this.f7321y = true;
            }
        }
        return false;
    }
}
