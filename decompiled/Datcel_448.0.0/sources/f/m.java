package f;

import B2.x;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.InterfaceC0408t;
import androidx.lifecycle.P;

/* loaded from: classes.dex */
public class m extends Dialog implements InterfaceC0408t, w, O1.f {

    /* renamed from: a, reason: collision with root package name */
    public C0410v f11884a;

    /* renamed from: b, reason: collision with root package name */
    public final I0.f f11885b;

    /* renamed from: c, reason: collision with root package name */
    public final v f11886c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, int i9) {
        super(context, i9);
        kotlin.jvm.internal.k.f(context, "context");
        this.f11885b = new I0.f(this);
        this.f11886c = new v(new com.google.android.material.timepicker.e(this, 4));
    }

    public static void c(m mVar) {
        super.onBackPressed();
    }

    @Override // f.w
    public final v a() {
        return this.f11886c;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.k.f(view, "view");
        d();
        super.addContentView(view, layoutParams);
    }

    @Override // O1.f
    public final O1.e b() {
        return (O1.e) this.f11885b.f3032d;
    }

    public final void d() {
        Window window = getWindow();
        kotlin.jvm.internal.k.c(window);
        View decorView = window.getDecorView();
        kotlin.jvm.internal.k.e(decorView, "getDecorView(...)");
        P.f(decorView, this);
        Window window2 = getWindow();
        kotlin.jvm.internal.k.c(window2);
        View decorView2 = window2.getDecorView();
        kotlin.jvm.internal.k.e(decorView2, "getDecorView(...)");
        x.u(decorView2, this);
        Window window3 = getWindow();
        kotlin.jvm.internal.k.c(window3);
        View decorView3 = window3.getDecorView();
        kotlin.jvm.internal.k.e(decorView3, "getDecorView(...)");
        s8.k.r(decorView3, this);
    }

    @Override // androidx.lifecycle.InterfaceC0408t
    public final C0410v k() {
        C0410v c0410v = this.f11884a;
        if (c0410v != null) {
            return c0410v;
        }
        C0410v c0410v2 = new C0410v(this);
        this.f11884a = c0410v2;
        return c0410v2;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f11886c.c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            kotlin.jvm.internal.k.e(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            v vVar = this.f11886c;
            vVar.f11912e = onBackInvokedDispatcher;
            vVar.d(vVar.f11914g);
        }
        this.f11885b.c(bundle);
        C0410v c0410v = this.f11884a;
        if (c0410v == null) {
            c0410v = new C0410v(this);
            this.f11884a = c0410v;
        }
        c0410v.e(EnumC0402m.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        kotlin.jvm.internal.k.e(onSaveInstanceState, "onSaveInstanceState(...)");
        this.f11885b.d(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C0410v c0410v = this.f11884a;
        if (c0410v == null) {
            c0410v = new C0410v(this);
            this.f11884a = c0410v;
        }
        c0410v.e(EnumC0402m.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        C0410v c0410v = this.f11884a;
        if (c0410v == null) {
            c0410v = new C0410v(this);
            this.f11884a = c0410v;
        }
        c0410v.e(EnumC0402m.ON_DESTROY);
        this.f11884a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i9) {
        d();
        super.setContentView(i9);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        kotlin.jvm.internal.k.f(view, "view");
        d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.k.f(view, "view");
        d();
        super.setContentView(view, layoutParams);
    }
}
