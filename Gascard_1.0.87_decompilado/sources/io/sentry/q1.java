package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q1 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f10243H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ s1 f10244L;

    public /* synthetic */ q1(s1 s1Var, int i6) {
        this.f10243H = i6;
        this.f10244L = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.f10243H) {
            case 0:
                s1 s1Var = this.f10244L;
                y1 a6 = s1Var.a();
                if (a6 == null) {
                    a6 = y1.OK;
                }
                s1Var.t(a6, null);
                s1Var.f10325l.set(false);
                return;
            default:
                s1 s1Var2 = this.f10244L;
                y1 a7 = s1Var2.a();
                if (a7 == null) {
                    a7 = y1.DEADLINE_EXCEEDED;
                }
                if (s1Var2.f10331r.f8757g != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                s1Var2.k(a7, z3, null);
                s1Var2.f10326m.set(false);
                return;
        }
    }
}
