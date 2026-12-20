package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.b;
import androidx.core.view.p;

/* loaded from: classes.dex */
public class y extends androidx.activity.g implements e {
    private h mDelegate;
    private final p.a mKeyDispatcher;

    public y(Context context, int i10) {
        super(context, getThemeResId(context, i10));
        this.mKeyDispatcher = new p.a() { // from class: androidx.appcompat.app.x
            @Override // androidx.core.view.p.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return y.this.superDispatchKeyEvent(keyEvent);
            }
        };
        h delegate = getDelegate();
        delegate.V(getThemeResId(context, i10));
        delegate.E(null);
    }

    private static int getThemeResId(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(f.a.f27476y, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().d(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().F();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.p.e(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i10) {
        return (T) getDelegate().n(i10);
    }

    public h getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = h.m(this, this);
        }
        return this.mDelegate;
    }

    public a getSupportActionBar() {
        return getDelegate().x();
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().z();
    }

    @Override // androidx.activity.g, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        getDelegate().y();
        super.onCreate(bundle);
        getDelegate().E(bundle);
    }

    @Override // androidx.activity.g, android.app.Dialog
    protected void onStop() {
        super.onStop();
        getDelegate().K();
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeFinished(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeStarted(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(b.a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        getDelegate().P(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        getDelegate().W(getContext().getString(i10));
    }

    boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i10) {
        return getDelegate().N(i10);
    }

    protected y(Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.mKeyDispatcher = new p.a() { // from class: androidx.appcompat.app.x
            @Override // androidx.core.view.p.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return y.this.superDispatchKeyEvent(keyEvent);
            }
        };
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        getDelegate().Q(view);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().W(charSequence);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().R(view, layoutParams);
    }
}
