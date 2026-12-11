package e;

import androidx.fragment.app.M;

/* renamed from: e.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1277b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8463S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ M f8464T;

    public /* synthetic */ RunnableC1277b(M m6, int i5) {
        this.f8463S = i5;
        this.f8464T = m6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8463S) {
            case 0:
                m.d(this.f8464T);
                break;
            default:
                this.f8464T.invalidateMenu();
                break;
        }
    }
}
