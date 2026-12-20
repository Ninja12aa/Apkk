package N;

import androidx.camera.core.r0;

/* JADX INFO: renamed from: N.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0910p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f4809b;

    public /* synthetic */ RunnableC0910p(r0 r0Var, int i10) {
        this.f4808a = i10;
        this.f4809b = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = this.f4809b;
        switch (this.f4808a) {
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
