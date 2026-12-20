package p158k;

import E0.C0589j;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p079f.m;
import p221o.b;

/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends m implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f30927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0589j.a f30928e;

    public n(@NonNull Context context) {
        this(context, 0);
    }

    public n(@NonNull Context context, int i10) {
        int i11;
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i11 = typedValue.resourceId;
        } else {
            i11 = i10;
        }
        super(context, i11);
        this.f30928e = new C0589j.a() { // from class: k.m
            @Override // E0.C0589j.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f30926a.e(keyEvent);
            }
        };
        f fVarD = d();
        if (i10 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i10 = typedValue2.resourceId;
        }
        ((g) fVarD).f30854U = i10;
        fVarD.o();
    }

    public n(@NonNull Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.f30928e = new C0589j.a() { // from class: k.m
            @Override // E0.C0589j.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f30926a.e(keyEvent);
            }
        };
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }

    @Override // p079f.m, android.app.Dialog
    public final void addContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        c();
        d().c(view, layoutParams);
    }

    @NonNull
    public final f d() {
        if (this.f30927d == null) {
            f.c cVar = f.f30818a;
            this.f30927d = new g(this, this);
        }
        return this.f30927d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().p();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C0589j.b(this.f30928e, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final <T extends View> T findViewById(int i10) {
        return (T) d().e(i10);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        d().l();
    }

    @Override // p079f.m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        d().k();
        super.onCreate(bundle);
        d().o();
    }

    @Override // p079f.m, android.app.Dialog
    public final void onStop() {
        super.onStop();
        d().t();
    }

    @Override // p158k.e
    public final void onSupportActionModeFinished(b bVar) {
    }

    @Override // p158k.e
    public final void onSupportActionModeStarted(b bVar) {
    }

    @Override // p158k.e
    public final b onWindowStartingSupportActionMode(b.a aVar) {
        return null;
    }

    @Override // p079f.m, android.app.Dialog
    public final void setContentView(int i10) {
        c();
        d().w(i10);
    }

    @Override // p079f.m, android.app.Dialog
    public final void setContentView(@NonNull View view) {
        c();
        d().x(view);
    }

    @Override // p079f.m, android.app.Dialog
    public final void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        c();
        d().y(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i10) {
        super.setTitle(i10);
        d().C(getContext().getString(i10));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().C(charSequence);
    }
}
