package n;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: n.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1592b0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1596d0 f11109a;

    public C1592b0(AbstractC1596d0 abstractC1596d0) {
        this.f11109a = abstractC1596d0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i5) {
        if (i5 == 1) {
            AbstractC1596d0 abstractC1596d0 = this.f11109a;
            if (abstractC1596d0.f11132n0.getInputMethodMode() == 2 || abstractC1596d0.f11132n0.getContentView() == null) {
                return;
            }
            Handler handler = abstractC1596d0.f11129j0;
            Z z2 = abstractC1596d0.f11125f0;
            handler.removeCallbacks(z2);
            z2.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i5, int i6, int i7) {
    }
}
