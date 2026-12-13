package k;

import U.InterfaceC0284i;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.P;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public class z extends f.m implements InterfaceC0898h {

    /* renamed from: d, reason: collision with root package name */
    public x f13660d;

    /* renamed from: e, reason: collision with root package name */
    public final y f13661e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [k.y] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z(Context context, int i9) {
        super(context, r2);
        int i10;
        if (i9 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i10 = typedValue.resourceId;
        } else {
            i10 = i9;
        }
        this.f13661e = new InterfaceC0284i() { // from class: k.y
            @Override // U.InterfaceC0284i
            public final boolean e(KeyEvent keyEvent) {
                return z.this.g(keyEvent);
            }
        };
        m e9 = e();
        if (i9 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i9 = typedValue2.resourceId;
        }
        ((x) e9).f13641g0 = i9;
        e9.d();
    }

    @Override // f.m, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        x xVar = (x) e();
        xVar.v();
        ((ViewGroup) xVar.f13624N.findViewById(android.R.id.content)).addView(view, layoutParams);
        xVar.f13658z.a(xVar.f13657y.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        e().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return D3.c.C(this.f13661e, getWindow().getDecorView(), this, keyEvent);
    }

    public final m e() {
        if (this.f13660d == null) {
            ExecutorC0901k executorC0901k = m.f13571a;
            this.f13660d = new x(getContext(), getWindow(), this, this);
        }
        return this.f13660d;
    }

    public final void f() {
        P.f(getWindow().getDecorView(), this);
        s8.k.r(getWindow().getDecorView(), this);
        B2.x.u(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i9) {
        x xVar = (x) e();
        xVar.v();
        return xVar.f13657y.findViewById(i9);
    }

    public final boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        x xVar = (x) e();
        if (xVar.f13612B != null) {
            xVar.z();
            xVar.f13612B.getClass();
            xVar.A(0);
        }
    }

    @Override // f.m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        e().a();
        super.onCreate(bundle);
        e().d();
    }

    @Override // f.m, android.app.Dialog
    public final void onStop() {
        super.onStop();
        x xVar = (x) e();
        xVar.z();
        C0890J c0890j = xVar.f13612B;
        if (c0890j != null) {
            c0890j.f13512u = false;
            Q6.b bVar = c0890j.f13511t;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // f.m, android.app.Dialog
    public final void setContentView(int i9) {
        f();
        e().i(i9);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().l(charSequence);
    }

    @Override // f.m, android.app.Dialog
    public final void setContentView(View view) {
        f();
        e().j(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i9) {
        super.setTitle(i9);
        e().l(getContext().getString(i9));
    }

    @Override // f.m, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        e().k(view, layoutParams);
    }
}
