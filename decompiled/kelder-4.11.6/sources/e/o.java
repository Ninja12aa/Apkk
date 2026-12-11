package e;

import X2.AbstractC0317s;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.InterfaceC0695u;
import mx.kelder.R;

/* loaded from: classes.dex */
public final class o extends Dialog implements InterfaceC0695u, x, b1.g {

    /* renamed from: S, reason: collision with root package name */
    public C0697w f8485S;

    /* renamed from: T, reason: collision with root package name */
    public final b1.f f8486T;

    /* renamed from: U, reason: collision with root package name */
    public final F4.l f8487U;

    /* renamed from: V, reason: collision with root package name */
    public final F4.l f8488V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, int i5) {
        super(context, i5);
        kotlin.jvm.internal.l.f(context, "context");
        this.f8486T = new b1.f(this);
        final int i6 = 0;
        this.f8487U = AbstractC0317s.b(new R4.a(this) { // from class: e.n

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ o f8484T;

            {
                this.f8484T = this;
            }

            @Override // R4.a
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        S0.a aVar = new S0.a();
                        this.f8484T.getOnBackPressedDispatcher().b().f8504c.a(aVar);
                        return aVar;
                    default:
                        return new w(new com.facebook.appevents.b(6, this.f8484T));
                }
            }
        });
        final int i7 = 1;
        this.f8488V = AbstractC0317s.b(new R4.a(this) { // from class: e.n

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ o f8484T;

            {
                this.f8484T = this;
            }

            @Override // R4.a
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        S0.a aVar = new S0.a();
                        this.f8484T.getOnBackPressedDispatcher().b().f8504c.a(aVar);
                        return aVar;
                    default:
                        return new w(new com.facebook.appevents.b(6, this.f8484T));
                }
            }
        });
    }

    public static void a(o oVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.l.f(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        kotlin.jvm.internal.l.c(window);
        View decorView = window.getDecorView();
        kotlin.jvm.internal.l.e(decorView, "getDecorView(...)");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        kotlin.jvm.internal.l.c(window2);
        View decorView2 = window2.getDecorView();
        kotlin.jvm.internal.l.e(decorView2, "getDecorView(...)");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        kotlin.jvm.internal.l.c(window3);
        View decorView3 = window3.getDecorView();
        kotlin.jvm.internal.l.e(decorView3, "getDecorView(...)");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        kotlin.jvm.internal.l.c(window4);
        View decorView4 = window4.getDecorView();
        kotlin.jvm.internal.l.e(decorView4, "getDecorView(...)");
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // androidx.lifecycle.InterfaceC0695u
    public final AbstractC0691p getLifecycle() {
        C0697w c0697w = this.f8485S;
        if (c0697w != null) {
            return c0697w;
        }
        C0697w c0697w2 = new C0697w(this);
        this.f8485S = c0697w2;
        return c0697w2;
    }

    @Override // e.x
    public final w getOnBackPressedDispatcher() {
        return (w) this.f8488V.getValue();
    }

    @Override // b1.g
    public final b1.e getSavedStateRegistry() {
        return this.f8486T.f6338b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((S0.a) this.f8487U.getValue()).a();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            w onBackPressedDispatcher = getOnBackPressedDispatcher();
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            kotlin.jvm.internal.l.e(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            onBackPressedDispatcher.c(onBackInvokedDispatcher);
        }
        this.f8486T.b(bundle);
        C0697w c0697w = this.f8485S;
        if (c0697w == null) {
            c0697w = new C0697w(this);
            this.f8485S = c0697w;
        }
        c0697w.e(EnumC0689n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        kotlin.jvm.internal.l.e(onSaveInstanceState, "onSaveInstanceState(...)");
        this.f8486T.c(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C0697w c0697w = this.f8485S;
        if (c0697w == null) {
            c0697w = new C0697w(this);
            this.f8485S = c0697w;
        }
        c0697w.e(EnumC0689n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        C0697w c0697w = this.f8485S;
        if (c0697w == null) {
            c0697w = new C0697w(this);
            this.f8485S = c0697w;
        }
        c0697w.e(EnumC0689n.ON_DESTROY);
        this.f8485S = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i5) {
        b();
        super.setContentView(i5);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        kotlin.jvm.internal.l.f(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.l.f(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}
