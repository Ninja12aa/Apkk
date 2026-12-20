package p253q;

import android.view.View;
import androidx.appcompat.widget.c;

/* JADX INFO: compiled from: ScrollingTabContainerView.java */
/* JADX INFO: loaded from: classes.dex */
public class W implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f34702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f34703b;

    public W(c cVar, View view) {
        this.f34703b = cVar;
        this.f34702a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f34702a;
        int left = view.getLeft();
        c cVar = this.f34703b;
        cVar.smoothScrollTo(left - ((cVar.getWidth() - view.getWidth()) / 2), 0);
        cVar.f11503a = null;
    }
}
