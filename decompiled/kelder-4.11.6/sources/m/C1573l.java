package m;

import android.widget.PopupWindow;

/* renamed from: m.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1573l implements PopupWindow.OnDismissListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C1574m f10831S;

    public C1573l(C1574m c1574m) {
        this.f10831S = c1574m;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f10831S.c();
    }
}
