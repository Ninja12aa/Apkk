package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.MenuPresenter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, MenuPresenter.Callback {

    /* renamed from: b, reason: collision with root package name */
    private MenuBuilder f1053b;

    /* renamed from: e, reason: collision with root package name */
    private androidx.appcompat.app.a f1054e;

    /* renamed from: f, reason: collision with root package name */
    d f1055f;

    /* renamed from: g, reason: collision with root package name */
    private MenuPresenter.Callback f1056g;

    public f(MenuBuilder menuBuilder) {
        this.f1053b = menuBuilder;
    }

    public void a() {
        androidx.appcompat.app.a aVar = this.f1054e;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public void b(MenuBuilder menuBuilder, boolean z6) {
        if (z6 || menuBuilder == this.f1053b) {
            a();
        }
        MenuPresenter.Callback callback = this.f1056g;
        if (callback != null) {
            callback.b(menuBuilder, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public boolean c(MenuBuilder menuBuilder) {
        MenuPresenter.Callback callback = this.f1056g;
        if (callback != null) {
            return callback.c(menuBuilder);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        MenuBuilder menuBuilder = this.f1053b;
        a.C0009a c0009a = new a.C0009a(menuBuilder.w());
        d dVar = new d(c0009a.b(), c.g.f5533j);
        this.f1055f = dVar;
        dVar.g(this);
        this.f1053b.b(this.f1055f);
        c0009a.c(this.f1055f.a(), this);
        View A = menuBuilder.A();
        if (A != null) {
            c0009a.e(A);
        } else {
            c0009a.f(menuBuilder.y()).l(menuBuilder.z());
        }
        c0009a.i(this);
        androidx.appcompat.app.a a7 = c0009a.a();
        this.f1054e = a7;
        a7.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f1054e.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f1054e.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i6) {
        this.f1053b.N((g) this.f1055f.a().getItem(i6), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f1055f.b(this.f1053b, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i6 == 82 || i6 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f1054e.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f1054e.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f1053b.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f1053b.performShortcut(i6, keyEvent, 0);
    }
}
