package n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11900H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ AbstractC1416d0 f11901L;

    public /* synthetic */ Z(AbstractC1416d0 abstractC1416d0, int i6) {
        this.f11900H = i6;
        this.f11901L = abstractC1416d0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11900H) {
            case 0:
                C1424h0 c1424h0 = this.f11901L.f11913M;
                if (c1424h0 != null) {
                    c1424h0.setListSelectionHidden(true);
                    c1424h0.requestLayout();
                    return;
                }
                return;
            default:
                AbstractC1416d0 abstractC1416d0 = this.f11901L;
                C1424h0 c1424h02 = abstractC1416d0.f11913M;
                if (c1424h02 != null && c1424h02.isAttachedToWindow() && abstractC1416d0.f11913M.getCount() > abstractC1416d0.f11913M.getChildCount() && abstractC1416d0.f11913M.getChildCount() <= Integer.MAX_VALUE) {
                    abstractC1416d0.f11931o0.setInputMethodMode(2);
                    abstractC1416d0.a();
                    return;
                }
                return;
        }
    }
}
