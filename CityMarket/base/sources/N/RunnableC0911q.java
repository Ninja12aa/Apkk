package N;

import androidx.camera.core.r0;

/* JADX INFO: renamed from: N.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0911q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f4811b;

    public /* synthetic */ RunnableC0911q(r0 r0Var, int i10) {
        this.f4810a = i10;
        this.f4811b = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = this.f4811b;
        switch (this.f4810a) {
            case 0:
                if (r0Var != null) {
                    r0Var.a();
                }
                break;
            default:
                int i10 = p364x.G.f37147j;
                r0Var.a();
                break;
        }
    }
}
