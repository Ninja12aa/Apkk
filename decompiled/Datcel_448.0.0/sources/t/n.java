package t;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16092a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f16093b;

    public n(o oVar) {
        this.f16092a = 0;
        this.f16093b = new WeakReference(oVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16092a) {
            case 0:
                WeakReference weakReference = this.f16093b;
                if (weakReference.get() != null) {
                    ((o) weakReference.get()).j0();
                    break;
                }
                break;
            case 1:
                WeakReference weakReference2 = this.f16093b;
                if (weakReference2.get() != null) {
                    ((v) weakReference2.get()).f16111n = false;
                    break;
                }
                break;
            default:
                WeakReference weakReference3 = this.f16093b;
                if (weakReference3.get() != null) {
                    ((v) weakReference3.get()).f16112o = false;
                    break;
                }
                break;
        }
    }

    public n(v vVar, int i9) {
        this.f16092a = i9;
        switch (i9) {
            case 2:
                this.f16093b = new WeakReference(vVar);
                break;
            default:
                this.f16093b = new WeakReference(vVar);
                break;
        }
    }
}
