package l0;

import a7.C0363a;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.linn.datcel.R;

/* renamed from: l0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0958q extends AbstractComponentCallbacksC0965x implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: k0, reason: collision with root package name */
    public Handler f13929k0;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f13938t0;

    /* renamed from: v0, reason: collision with root package name */
    public Dialog f13940v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f13941w0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f13942x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f13943y0;

    /* renamed from: l0, reason: collision with root package name */
    public final C6.c f13930l0 = new C6.c(this, 19);

    /* renamed from: m0, reason: collision with root package name */
    public final DialogInterfaceOnCancelListenerC0955n f13931m0 = new DialogInterfaceOnCancelListenerC0955n(this);

    /* renamed from: n0, reason: collision with root package name */
    public final DialogInterfaceOnDismissListenerC0956o f13932n0 = new DialogInterfaceOnDismissListenerC0956o(this);

    /* renamed from: o0, reason: collision with root package name */
    public int f13933o0 = 0;

    /* renamed from: p0, reason: collision with root package name */
    public int f13934p0 = 0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f13935q0 = true;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f13936r0 = true;

    /* renamed from: s0, reason: collision with root package name */
    public int f13937s0 = -1;

    /* renamed from: u0, reason: collision with root package name */
    public final C0363a f13939u0 = new C0363a(this, 15);

    /* renamed from: z0, reason: collision with root package name */
    public boolean f13944z0 = false;

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void A() {
        this.f13982S = true;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public void C(AbstractActivityC0918A abstractActivityC0918A) {
        super.C(abstractActivityC0918A);
        this.f13998e0.e(this.f13939u0);
        if (this.f13943y0) {
            return;
        }
        this.f13942x0 = false;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public void D(Bundle bundle) {
        super.D(bundle);
        this.f13929k0 = new Handler();
        this.f13936r0 = this.f13976L == 0;
        if (bundle != null) {
            this.f13933o0 = bundle.getInt("android:style", 0);
            this.f13934p0 = bundle.getInt("android:theme", 0);
            this.f13935q0 = bundle.getBoolean("android:cancelable", true);
            this.f13936r0 = bundle.getBoolean("android:showsDialog", this.f13936r0);
            this.f13937s0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public void G() {
        this.f13982S = true;
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            this.f13941w0 = true;
            dialog.setOnDismissListener(null);
            this.f13940v0.dismiss();
            if (!this.f13942x0) {
                onDismiss(this.f13940v0);
            }
            this.f13940v0 = null;
            this.f13944z0 = false;
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public void H() {
        this.f13982S = true;
        if (!this.f13943y0 && !this.f13942x0) {
            this.f13942x0 = true;
        }
        this.f13998e0.i(this.f13939u0);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final LayoutInflater I(Bundle bundle) {
        LayoutInflater I8 = super.I(bundle);
        boolean z8 = this.f13936r0;
        if (z8 && !this.f13938t0) {
            if (z8 && !this.f13944z0) {
                try {
                    this.f13938t0 = true;
                    Dialog a02 = a0(bundle);
                    this.f13940v0 = a02;
                    if (this.f13936r0) {
                        b0(a02, this.f13933o0);
                        Context q4 = q();
                        if (q4 != null) {
                            this.f13940v0.setOwnerActivity((Activity) q4);
                        }
                        this.f13940v0.setCancelable(this.f13935q0);
                        this.f13940v0.setOnCancelListener(this.f13931m0);
                        this.f13940v0.setOnDismissListener(this.f13932n0);
                        this.f13944z0 = true;
                    } else {
                        this.f13940v0 = null;
                    }
                    this.f13938t0 = false;
                } catch (Throwable th) {
                    this.f13938t0 = false;
                    throw th;
                }
            }
            if (C0930M.J(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f13940v0;
            if (dialog != null) {
                return I8.cloneInContext(dialog.getContext());
            }
        } else if (C0930M.J(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f13936r0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return I8;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return I8;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public void M(Bundle bundle) {
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i9 = this.f13933o0;
        if (i9 != 0) {
            bundle.putInt("android:style", i9);
        }
        int i10 = this.f13934p0;
        if (i10 != 0) {
            bundle.putInt("android:theme", i10);
        }
        boolean z8 = this.f13935q0;
        if (!z8) {
            bundle.putBoolean("android:cancelable", z8);
        }
        boolean z9 = this.f13936r0;
        if (!z9) {
            bundle.putBoolean("android:showsDialog", z9);
        }
        int i11 = this.f13937s0;
        if (i11 != -1) {
            bundle.putInt("android:backStackId", i11);
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public void N() {
        this.f13982S = true;
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            this.f13941w0 = false;
            dialog.show();
            View decorView = this.f13940v0.getWindow().getDecorView();
            androidx.lifecycle.P.f(decorView, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            s8.k.r(decorView, this);
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public void O() {
        this.f13982S = true;
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void Q(Bundle bundle) {
        Bundle bundle2;
        this.f13982S = true;
        if (this.f13940v0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f13940v0.onRestoreInstanceState(bundle2);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void R(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.R(layoutInflater, viewGroup, bundle);
        if (this.f13984U != null || this.f13940v0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f13940v0.onRestoreInstanceState(bundle2);
    }

    public final void Z(boolean z8, boolean z9) {
        if (this.f13942x0) {
            return;
        }
        this.f13942x0 = true;
        this.f13943y0 = false;
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f13940v0.dismiss();
            if (!z9) {
                if (Looper.myLooper() == this.f13929k0.getLooper()) {
                    onDismiss(this.f13940v0);
                } else {
                    this.f13929k0.post(this.f13930l0);
                }
            }
        }
        this.f13941w0 = true;
        if (this.f13937s0 >= 0) {
            C0930M s5 = s();
            int i9 = this.f13937s0;
            if (i9 < 0) {
                throw new IllegalArgumentException(h.e.i(i9, "Bad id: "));
            }
            s5.x(new C0928K(s5, i9), z8);
            this.f13937s0 = -1;
            return;
        }
        C0942a c0942a = new C0942a(s());
        c0942a.f13866o = true;
        c0942a.h(this);
        if (z8) {
            c0942a.e(true, true);
        } else {
            c0942a.e(false, true);
        }
    }

    public Dialog a0(Bundle bundle) {
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new f.m(U(), this.f13934p0);
    }

    public void b0(Dialog dialog, int i9) {
        if (i9 != 1 && i9 != 2) {
            if (i9 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void c0(C0930M c0930m, String str) {
        this.f13942x0 = false;
        this.f13943y0 = true;
        c0930m.getClass();
        C0942a c0942a = new C0942a(c0930m);
        c0942a.f13866o = true;
        c0942a.f(0, this, str, 1);
        c0942a.e(false, true);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final D2.e l() {
        return new C0957p(this, new C0961t(this));
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f13941w0) {
            return;
        }
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        Z(true, true);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
