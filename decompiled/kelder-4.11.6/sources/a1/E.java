package a1;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class E implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public int f5124S;

    /* renamed from: T, reason: collision with root package name */
    public int f5125T;

    /* renamed from: U, reason: collision with root package name */
    public OverScroller f5126U;

    /* renamed from: V, reason: collision with root package name */
    public Interpolator f5127V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f5128W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f5129X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f5130Y;

    public E(RecyclerView recyclerView) {
        this.f5130Y = recyclerView;
        n nVar = RecyclerView.f6239c1;
        this.f5127V = nVar;
        this.f5128W = false;
        this.f5129X = false;
        this.f5126U = new OverScroller(recyclerView.getContext(), nVar);
    }

    public final void a() {
        if (this.f5128W) {
            this.f5129X = true;
            return;
        }
        RecyclerView recyclerView = this.f5130Y;
        recyclerView.removeCallbacks(this);
        Field field = w0.I.f12291a;
        recyclerView.postOnAnimation(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5;
        int i6;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.f5130Y;
        if (recyclerView.f6271d0 == null) {
            recyclerView.removeCallbacks(this);
            this.f5126U.abortAnimation();
            return;
        }
        this.f5129X = false;
        this.f5128W = true;
        recyclerView.d();
        OverScroller overScroller = this.f5126U;
        recyclerView.f6271d0.getClass();
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i7 = currX - this.f5124S;
            int i8 = currY - this.f5125T;
            this.f5124S = currX;
            this.f5125T = currY;
            int[] iArr = recyclerView.V0;
            if (recyclerView.f(i7, i8, 1, iArr, null)) {
                i5 = i7 - iArr[0];
                i6 = i8 - iArr[1];
            } else {
                i5 = i7;
                i6 = i8;
            }
            if (!recyclerView.f6272e0.isEmpty()) {
                recyclerView.invalidate();
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.c(i5, i6);
            }
            recyclerView.g(null, 1);
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z2 = (i5 == 0 && i6 == 0) || (i5 != 0 && recyclerView.f6271d0.b() && i5 == 0) || (i6 != 0 && recyclerView.f6271d0.c() && i6 == 0);
            if (overScroller.isFinished() || !(z2 || recyclerView.k())) {
                recyclerView.setScrollState(0);
                P2.d dVar = recyclerView.f6253O0;
                dVar.getClass();
                dVar.f2857c = 0;
                recyclerView.s(1);
            } else {
                a();
                RunnableC0609h runnableC0609h = recyclerView.f6252N0;
                if (runnableC0609h != null) {
                    runnableC0609h.a(recyclerView, i5, i6);
                }
            }
        }
        this.f5128W = false;
        if (this.f5129X) {
            a();
        }
    }
}
