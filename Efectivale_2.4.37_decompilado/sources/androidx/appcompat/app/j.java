package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.KeyEventDispatcher;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j extends androidx.activity.g implements AppCompatCallback {

    /* renamed from: g, reason: collision with root package name */
    private AppCompatDelegate f757g;

    /* renamed from: h, reason: collision with root package name */
    private final KeyEventDispatcher.Component f758h;

    public j(Context context, int i6) {
        super(context, f(context, i6));
        this.f758h = new KeyEventDispatcher.Component() { // from class: androidx.appcompat.app.i
            @Override // androidx.core.view.KeyEventDispatcher.Component
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return j.this.g(keyEvent);
            }
        };
        AppCompatDelegate e6 = e();
        e6.M(f(context, i6));
        e6.x(null);
    }

    private static int f(Context context, int i6) {
        if (i6 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(c.a.f5447x, typedValue, true);
            return typedValue.resourceId;
        }
        return i6;
    }

    @Override // androidx.activity.g, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        e().y();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.e(this.f758h, getWindow().getDecorView(), this, keyEvent);
    }

    public AppCompatDelegate e() {
        if (this.f757g == null) {
            this.f757g = AppCompatDelegate.i(this, this);
        }
        return this.f757g;
    }

    @Override // android.app.Dialog
    public View findViewById(int i6) {
        return e().j(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i6) {
        return e().G(i6);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        e().u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.g, android.app.Dialog
    public void onCreate(Bundle bundle) {
        e().t();
        super.onCreate(bundle);
        e().x(bundle);
    }

    @Override // androidx.activity.g, android.app.Dialog
    protected void onStop() {
        super.onStop();
        e().D();
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public ActionMode onWindowStartingSupportActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // androidx.activity.g, android.app.Dialog
    public void setContentView(int i6) {
        e().H(i6);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().N(charSequence);
    }

    @Override // androidx.activity.g, android.app.Dialog
    public void setContentView(View view) {
        e().I(view);
    }

    @Override // androidx.activity.g, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e().J(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i6) {
        super.setTitle(i6);
        e().N(getContext().getString(i6));
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode actionMode) {
    }
}
