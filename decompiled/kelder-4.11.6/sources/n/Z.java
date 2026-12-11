package n;

/* loaded from: classes.dex */
public final class Z implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11103S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ AbstractC1596d0 f11104T;

    public /* synthetic */ Z(AbstractC1596d0 abstractC1596d0, int i5) {
        this.f11103S = i5;
        this.f11104T = abstractC1596d0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11103S) {
            case 0:
                C1604h0 c1604h0 = this.f11104T.f11114U;
                if (c1604h0 != null) {
                    c1604h0.setListSelectionHidden(true);
                    c1604h0.requestLayout();
                    break;
                }
                break;
            default:
                AbstractC1596d0 abstractC1596d0 = this.f11104T;
                C1604h0 c1604h02 = abstractC1596d0.f11114U;
                if (c1604h02 != null && c1604h02.isAttachedToWindow() && abstractC1596d0.f11114U.getCount() > abstractC1596d0.f11114U.getChildCount() && abstractC1596d0.f11114U.getChildCount() <= Integer.MAX_VALUE) {
                    abstractC1596d0.f11132n0.setInputMethodMode(2);
                    abstractC1596d0.show();
                    break;
                }
                break;
        }
    }
}
