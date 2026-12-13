package q;

/* loaded from: classes.dex */
public final class B0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15112a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F0 f15113b;

    public /* synthetic */ B0(F0 f02, int i9) {
        this.f15112a = i9;
        this.f15113b = f02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15112a) {
            case 0:
                C1136s0 c1136s0 = this.f15113b.f15142c;
                if (c1136s0 != null) {
                    c1136s0.setListSelectionHidden(true);
                    c1136s0.requestLayout();
                    break;
                }
                break;
            default:
                F0 f02 = this.f15113b;
                C1136s0 c1136s02 = f02.f15142c;
                if (c1136s02 != null && c1136s02.isAttachedToWindow() && f02.f15142c.getCount() > f02.f15142c.getChildCount() && f02.f15142c.getChildCount() <= f02.f15152z) {
                    f02.f15139M.setInputMethodMode(2);
                    f02.c();
                    break;
                }
                break;
        }
    }
}
