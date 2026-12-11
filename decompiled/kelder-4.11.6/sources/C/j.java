package C;

import B.u0;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f425S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ u0 f426T;

    public /* synthetic */ j(u0 u0Var, int i5) {
        this.f425S = i5;
        this.f426T = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f425S) {
            case 0:
                this.f426T.a();
                break;
            case 1:
                u0 u0Var = this.f426T;
                if (u0Var != null) {
                    u0Var.a();
                    break;
                }
                break;
            default:
                this.f426T.a();
                break;
        }
    }
}
