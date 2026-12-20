package p253q;

import android.view.View;

/* JADX INFO: compiled from: ListPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f34644a;

    public N(P p10) {
        this.f34644a = p10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P p10 = this.f34644a;
        View view = p10.f34662o;
        if (view == null || view.getWindowToken() == null) {
            return;
        }
        p10.show();
    }
}
