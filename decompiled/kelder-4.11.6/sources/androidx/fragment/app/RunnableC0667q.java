package androidx.fragment.app;

/* renamed from: androidx.fragment.app.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0667q implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6052S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f6053T;

    public /* synthetic */ RunnableC0667q(int i5, Object obj) {
        this.f6052S = i5;
        this.f6053T = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6052S) {
            case 0:
                DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v = (DialogInterfaceOnCancelListenerC0671v) this.f6053T;
                dialogInterfaceOnCancelListenerC0671v.f6082T.onDismiss(dialogInterfaceOnCancelListenerC0671v.f6090b0);
                break;
            case 1:
                C0666p c0666p = (C0666p) this.f6053T;
                if (!c0666p.f6047b.isEmpty()) {
                    c0666p.e();
                    break;
                }
                break;
            default:
                ((j0) this.f6053T).z(true);
                break;
        }
    }
}
