package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.a0;
import androidx.lifecycle.e;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g extends Dialog implements LifecycleOwner, OnBackPressedDispatcherOwner, SavedStateRegistryOwner {

    /* renamed from: b, reason: collision with root package name */
    private androidx.lifecycle.h f530b;

    /* renamed from: e, reason: collision with root package name */
    private final e0.c f531e;

    /* renamed from: f, reason: collision with root package name */
    private final OnBackPressedDispatcher f532f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, int i6) {
        super(context, i6);
        s5.h.f(context, "context");
        this.f531e = e0.c.f11691d.a(this);
        this.f532f = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.f
            @Override // java.lang.Runnable
            public final void run() {
                g.d(g.this);
            }
        });
    }

    private final androidx.lifecycle.h b() {
        androidx.lifecycle.h hVar = this.f530b;
        if (hVar == null) {
            androidx.lifecycle.h hVar2 = new androidx.lifecycle.h(this);
            this.f530b = hVar2;
            return hVar2;
        }
        return hVar;
    }

    private final void c() {
        Window window = getWindow();
        s5.h.c(window);
        View decorView = window.getDecorView();
        s5.h.e(decorView, "window!!.decorView");
        a0.a(decorView, this);
        Window window2 = getWindow();
        s5.h.c(window2);
        View decorView2 = window2.getDecorView();
        s5.h.e(decorView2, "window!!.decorView");
        o.a(decorView2, this);
        Window window3 = getWindow();
        s5.h.c(window3);
        View decorView3 = window3.getDecorView();
        s5.h.e(decorView3, "window!!.decorView");
        e0.d.a(decorView3, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(g gVar) {
        s5.h.f(gVar, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s5.h.f(view, "view");
        c();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public androidx.lifecycle.e getLifecycle() {
        return b();
    }

    @Override // androidx.activity.OnBackPressedDispatcherOwner
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.f532f;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        return this.f531e.b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f532f.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f532f;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            s5.h.e(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            onBackPressedDispatcher.f(onBackInvokedDispatcher);
        }
        this.f531e.d(bundle);
        b().h(e.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        s5.h.e(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f531e.e(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        b().h(e.a.ON_RESUME);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onStop() {
        b().h(e.a.ON_DESTROY);
        this.f530b = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i6) {
        c();
        super.setContentView(i6);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        s5.h.f(view, "view");
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s5.h.f(view, "view");
        c();
        super.setContentView(view, layoutParams);
    }
}
