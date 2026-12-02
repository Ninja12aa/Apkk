package e;

import B.C0006d;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.G;
import androidx.lifecycle.InterfaceC0722u;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends Dialog implements InterfaceC0722u, x, M0.f {

    /* renamed from: H, reason: collision with root package name */
    public C0724w f7230H;

    /* renamed from: L, reason: collision with root package name */
    public final C0006d f7231L;

    /* renamed from: M, reason: collision with root package name */
    public final w f7232M;

    public m(Context context, int i6) {
        super(context, i6);
        this.f7231L = new C0006d(this);
        this.f7232M = new w(new G(3, this));
    }

    public static void d(m mVar) {
        super.onBackPressed();
    }

    @Override // androidx.lifecycle.InterfaceC0722u
    public final C0724w a() {
        C0724w c0724w = this.f7230H;
        if (c0724w == null) {
            C0724w c0724w2 = new C0724w(this);
            this.f7230H = c0724w2;
            return c0724w2;
        }
        return c0724w;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        G5.i.f("view", view);
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // e.x
    public final w b() {
        return this.f7232M;
    }

    @Override // M0.f
    public final M0.e c() {
        return (M0.e) this.f7231L.f237M;
    }

    public final void e() {
        Window window = getWindow();
        G5.i.c(window);
        View decorView = window.getDecorView();
        G5.i.e("window!!.decorView", decorView);
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        G5.i.c(window2);
        View decorView2 = window2.getDecorView();
        G5.i.e("window!!.decorView", decorView2);
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        G5.i.c(window3);
        View decorView3 = window3.getDecorView();
        G5.i.e("window!!.decorView", decorView3);
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f7232M.b();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            G5.i.e("onBackInvokedDispatcher", onBackInvokedDispatcher);
            w wVar = this.f7232M;
            wVar.getClass();
            wVar.f7258e = onBackInvokedDispatcher;
            wVar.c(wVar.f7260g);
        }
        this.f7231L.i(bundle);
        C0724w c0724w = this.f7230H;
        if (c0724w == null) {
            c0724w = new C0724w(this);
            this.f7230H = c0724w;
        }
        c0724w.e(EnumC0716n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        G5.i.e("super.onSaveInstanceState()", onSaveInstanceState);
        this.f7231L.j(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C0724w c0724w = this.f7230H;
        if (c0724w == null) {
            c0724w = new C0724w(this);
            this.f7230H = c0724w;
        }
        c0724w.e(EnumC0716n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        C0724w c0724w = this.f7230H;
        if (c0724w == null) {
            c0724w = new C0724w(this);
            this.f7230H = c0724w;
        }
        c0724w.e(EnumC0716n.ON_DESTROY);
        this.f7230H = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i6) {
        e();
        super.setContentView(i6);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        G5.i.f("view", view);
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        G5.i.f("view", view);
        e();
        super.setContentView(view, layoutParams);
    }
}
