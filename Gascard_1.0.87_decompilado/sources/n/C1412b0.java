package n;

import android.widget.AbsListView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1412b0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1416d0 f11905a;

    public C1412b0(AbstractC1416d0 abstractC1416d0) {
        this.f11905a = abstractC1416d0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i6) {
        AbstractC1416d0 abstractC1416d0 = this.f11905a;
        Z z3 = abstractC1416d0.f11924g0;
        r rVar = abstractC1416d0.f11931o0;
        if (i6 == 1 && rVar.getInputMethodMode() != 2 && rVar.getContentView() != null) {
            abstractC1416d0.f11927k0.removeCallbacks(z3);
            z3.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i6, int i7, int i8) {
    }
}
