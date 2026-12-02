package L0;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public int f1751H;

    /* renamed from: L, reason: collision with root package name */
    public int f1752L;

    /* renamed from: M, reason: collision with root package name */
    public OverScroller f1753M;

    /* renamed from: Q, reason: collision with root package name */
    public Interpolator f1754Q;

    /* renamed from: X, reason: collision with root package name */
    public boolean f1755X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f1756Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1757Z;

    public E(RecyclerView recyclerView) {
        this.f1757Z = recyclerView;
        InterpolatorC0127n interpolatorC0127n = RecyclerView.f6100d1;
        this.f1754Q = interpolatorC0127n;
        this.f1755X = false;
        this.f1756Y = false;
        this.f1753M = new OverScroller(recyclerView.getContext(), interpolatorC0127n);
    }

    public final void a() {
        if (this.f1755X) {
            this.f1756Y = true;
            return;
        }
        RecyclerView recyclerView = this.f1757Z;
        recyclerView.removeCallbacks(this);
        Field field = n0.z.f12105a;
        recyclerView.postOnAnimation(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7;
        boolean awakenScrollBars;
        boolean z3;
        boolean z4;
        boolean z6;
        RecyclerView recyclerView = this.f1757Z;
        if (recyclerView.f6134e0 == null) {
            recyclerView.removeCallbacks(this);
            this.f1753M.abortAnimation();
            return;
        }
        this.f1756Y = false;
        this.f1755X = true;
        recyclerView.d();
        OverScroller overScroller = this.f1753M;
        recyclerView.f6134e0.getClass();
        if (overScroller.computeScrollOffset()) {
            int[] iArr = recyclerView.f6126W0;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i8 = currX - this.f1751H;
            int i9 = currY - this.f1752L;
            this.f1751H = currX;
            this.f1752L = currY;
            if (recyclerView.f(i8, i9, 1, iArr, null)) {
                i6 = i8 - iArr[0];
                i7 = i9 - iArr[1];
            } else {
                i6 = i8;
                i7 = i9;
            }
            if (!recyclerView.f6135f0.isEmpty()) {
                recyclerView.invalidate();
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.c(i6, i7);
            }
            recyclerView.g(null, 1);
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            if (i7 != 0 && recyclerView.f6134e0.c() && i7 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i6 != 0 && recyclerView.f6134e0.b() && i6 == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i6 != 0 || i7 != 0) && !z4 && !z3) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!overScroller.isFinished() && (z6 || recyclerView.k())) {
                a();
                RunnableC0122i runnableC0122i = recyclerView.f6118O0;
                if (runnableC0122i != null) {
                    runnableC0122i.a(recyclerView, i6, i7);
                }
            } else {
                recyclerView.setScrollState(0);
                G2.d dVar = recyclerView.f6119P0;
                dVar.getClass();
                dVar.f1092c = 0;
                recyclerView.s(1);
            }
        }
        this.f1755X = false;
        if (this.f1756Y) {
            a();
        }
    }
}
