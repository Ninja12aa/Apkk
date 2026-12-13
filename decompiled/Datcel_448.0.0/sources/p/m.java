package p;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import k.DialogInterfaceC0895e;

/* loaded from: classes.dex */
public final class m implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, w {

    /* renamed from: a, reason: collision with root package name */
    public D f14838a;

    /* renamed from: b, reason: collision with root package name */
    public DialogInterfaceC0895e f14839b;

    /* renamed from: c, reason: collision with root package name */
    public h f14840c;

    @Override // p.w
    public final void a(l lVar, boolean z8) {
        DialogInterfaceC0895e dialogInterfaceC0895e;
        if ((z8 || lVar == this.f14838a) && (dialogInterfaceC0895e = this.f14839b) != null) {
            dialogInterfaceC0895e.dismiss();
        }
    }

    @Override // p.w
    public final boolean j(l lVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        h hVar = this.f14840c;
        if (hVar.f14806f == null) {
            hVar.f14806f = new g(hVar);
        }
        this.f14838a.q(hVar.f14806f.getItem(i9), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f14840c.a(this.f14838a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i9, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        D d4 = this.f14838a;
        if (i9 == 82 || i9 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f14839b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f14839b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                d4.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return d4.performShortcut(i9, keyEvent, 0);
    }
}
