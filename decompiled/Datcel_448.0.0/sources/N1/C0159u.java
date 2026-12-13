package N1;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import org.apache.tika.pipes.PipesConfigBase;

/* renamed from: N1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0159u {

    /* renamed from: a, reason: collision with root package name */
    public int f4674a = -1;

    /* renamed from: b, reason: collision with root package name */
    public RecyclerView f4675b;

    /* renamed from: c, reason: collision with root package name */
    public I f4676c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4677d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4678e;

    /* renamed from: f, reason: collision with root package name */
    public View f4679f;

    /* renamed from: g, reason: collision with root package name */
    public final S f4680g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f4681h;

    /* renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f4682i;

    /* renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f4683j;

    /* renamed from: k, reason: collision with root package name */
    public PointF f4684k;
    public final DisplayMetrics l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public float f4685n;

    /* renamed from: o, reason: collision with root package name */
    public int f4686o;

    /* renamed from: p, reason: collision with root package name */
    public int f4687p;

    public C0159u(Context context) {
        S s5 = new S();
        s5.f4468d = -1;
        s5.f4470f = false;
        s5.f4471g = 0;
        s5.f4465a = 0;
        s5.f4466b = 0;
        s5.f4467c = Integer.MIN_VALUE;
        s5.f4469e = null;
        this.f4680g = s5;
        this.f4682i = new LinearInterpolator();
        this.f4683j = new DecelerateInterpolator();
        this.m = false;
        this.f4686o = 0;
        this.f4687p = 0;
        this.l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i9, int i10, int i11, int i12, int i13) {
        if (i13 == -1) {
            return i11 - i9;
        }
        if (i13 != 0) {
            if (i13 == 1) {
                return i12 - i10;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i14 = i11 - i9;
        if (i14 > 0) {
            return i14;
        }
        int i15 = i12 - i10;
        if (i15 < 0) {
            return i15;
        }
        return 0;
    }

    public int b(View view, int i9) {
        I i10 = this.f4676c;
        if (i10 == null || !i10.d()) {
            return 0;
        }
        J j9 = (J) view.getLayoutParams();
        return a((view.getLeft() - ((J) view.getLayoutParams()).f4447b.left) - ((ViewGroup.MarginLayoutParams) j9).leftMargin, view.getRight() + ((J) view.getLayoutParams()).f4447b.right + ((ViewGroup.MarginLayoutParams) j9).rightMargin, i10.C(), i10.f4444n - i10.D(), i9);
    }

    public int c(View view, int i9) {
        I i10 = this.f4676c;
        if (i10 == null || !i10.e()) {
            return 0;
        }
        J j9 = (J) view.getLayoutParams();
        return a((view.getTop() - ((J) view.getLayoutParams()).f4447b.top) - ((ViewGroup.MarginLayoutParams) j9).topMargin, view.getBottom() + ((J) view.getLayoutParams()).f4447b.bottom + ((ViewGroup.MarginLayoutParams) j9).bottomMargin, i10.E(), i10.f4445o - i10.B(), i9);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i9) {
        float abs = Math.abs(i9);
        if (!this.m) {
            this.f4685n = d(this.l);
            this.m = true;
        }
        return (int) Math.ceil(abs * this.f4685n);
    }

    public PointF f(int i9) {
        Object obj = this.f4676c;
        if (obj instanceof T) {
            return ((T) obj).a(i9);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + T.class.getCanonicalName());
        return null;
    }

    public final void g(int i9, int i10) {
        PointF f9;
        RecyclerView recyclerView = this.f4675b;
        if (this.f4674a == -1 || recyclerView == null) {
            i();
        }
        if (this.f4677d && this.f4679f == null && this.f4676c != null && (f9 = f(this.f4674a)) != null) {
            float f10 = f9.x;
            if (f10 != 0.0f || f9.y != 0.0f) {
                recyclerView.X((int) Math.signum(f10), (int) Math.signum(f9.y), null);
            }
        }
        this.f4677d = false;
        View view = this.f4679f;
        S s5 = this.f4680g;
        if (view != null) {
            this.f4675b.getClass();
            X I8 = RecyclerView.I(view);
            if ((I8 != null ? I8.b() : -1) == this.f4674a) {
                View view2 = this.f4679f;
                U u6 = recyclerView.f9250p0;
                h(view2, s5);
                s5.a(recyclerView);
                i();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f4679f = null;
            }
        }
        if (this.f4678e) {
            U u9 = recyclerView.f9250p0;
            if (this.f4675b.f9264y.v() == 0) {
                i();
            } else {
                int i11 = this.f4686o;
                int i12 = i11 - i9;
                if (i11 * i12 <= 0) {
                    i12 = 0;
                }
                this.f4686o = i12;
                int i13 = this.f4687p;
                int i14 = i13 - i10;
                if (i13 * i14 <= 0) {
                    i14 = 0;
                }
                this.f4687p = i14;
                if (i12 == 0 && i14 == 0) {
                    PointF f11 = f(this.f4674a);
                    if (f11 != null) {
                        if (f11.x != 0.0f || f11.y != 0.0f) {
                            float f12 = f11.y;
                            float sqrt = (float) Math.sqrt((f12 * f12) + (r10 * r10));
                            float f13 = f11.x / sqrt;
                            f11.x = f13;
                            float f14 = f11.y / sqrt;
                            f11.y = f14;
                            this.f4684k = f11;
                            this.f4686o = (int) (f13 * 10000.0f);
                            this.f4687p = (int) (f14 * 10000.0f);
                            int e9 = e(PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS);
                            LinearInterpolator linearInterpolator = this.f4682i;
                            s5.f4465a = (int) (this.f4686o * 1.2f);
                            s5.f4466b = (int) (this.f4687p * 1.2f);
                            s5.f4467c = (int) (e9 * 1.2f);
                            s5.f4469e = linearInterpolator;
                            s5.f4470f = true;
                        }
                    }
                    s5.f4468d = this.f4674a;
                    i();
                }
            }
            boolean z8 = s5.f4468d >= 0;
            s5.a(recyclerView);
            if (z8 && this.f4678e) {
                this.f4677d = true;
                recyclerView.f9247m0.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(View view, S s5) {
        int i9;
        PointF pointF;
        int ceil;
        PointF pointF2 = this.f4684k;
        int i10 = 0;
        if (pointF2 != null) {
            float f9 = pointF2.x;
            if (f9 != 0.0f) {
                i9 = f9 > 0.0f ? 1 : -1;
                int b9 = b(view, i9);
                pointF = this.f4684k;
                if (pointF != null) {
                    float f10 = pointF.y;
                    if (f10 != 0.0f) {
                        i10 = f10 > 0.0f ? 1 : -1;
                    }
                }
                int c3 = c(view, i10);
                ceil = (int) Math.ceil(e((int) Math.sqrt((c3 * c3) + (b9 * b9))) / 0.3356d);
                if (ceil <= 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f4683j;
                    s5.f4465a = -b9;
                    s5.f4466b = -c3;
                    s5.f4467c = ceil;
                    s5.f4469e = decelerateInterpolator;
                    s5.f4470f = true;
                    return;
                }
                return;
            }
        }
        i9 = 0;
        int b92 = b(view, i9);
        pointF = this.f4684k;
        if (pointF != null) {
        }
        int c32 = c(view, i10);
        ceil = (int) Math.ceil(e((int) Math.sqrt((c32 * c32) + (b92 * b92))) / 0.3356d);
        if (ceil <= 0) {
        }
    }

    public final void i() {
        if (this.f4678e) {
            this.f4678e = false;
            this.f4687p = 0;
            this.f4686o = 0;
            this.f4684k = null;
            this.f4675b.f9250p0.f4472a = -1;
            this.f4679f = null;
            this.f4674a = -1;
            this.f4677d = false;
            I i9 = this.f4676c;
            if (i9.f4437e == this) {
                i9.f4437e = null;
            }
            this.f4676c = null;
            this.f4675b = null;
        }
    }
}
