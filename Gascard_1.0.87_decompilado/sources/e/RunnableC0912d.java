package e;

import B0.H;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0912d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7192H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ H f7193L;

    public /* synthetic */ RunnableC0912d(H h6, int i6) {
        this.f7192H = i6;
        this.f7193L = h6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7192H) {
            case 0:
                this.f7193L.invalidateOptionsMenu();
                return;
            default:
                try {
                    l.h(this.f7193L);
                    return;
                } catch (IllegalStateException e5) {
                    if (G5.i.a(e5.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        return;
                    } else {
                        throw e5;
                    }
                } catch (NullPointerException e6) {
                    if (!G5.i.a(e6.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e6;
                    }
                    return;
                }
        }
    }
}
