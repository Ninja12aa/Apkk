package q;

import android.os.Handler;
import android.widget.AbsListView;

/* loaded from: classes.dex */
public final class D0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F0 f15116a;

    public D0(F0 f02) {
        this.f15116a = f02;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i9) {
        if (i9 == 1) {
            F0 f02 = this.f15116a;
            if (f02.f15139M.getInputMethodMode() == 2 || f02.f15139M.getContentView() == null) {
                return;
            }
            Handler handler = f02.f15135I;
            B0 b02 = f02.f15131E;
            handler.removeCallbacks(b02);
            b02.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i9, int i10, int i11) {
    }
}
