package B0;

import B.AbstractC0025m0;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0057u extends C implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: P0, reason: collision with root package name */
    public final DialogInterfaceOnCancelListenerC0054q f618P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final r f619Q0;

    /* renamed from: R0, reason: collision with root package name */
    public int f620R0;

    /* renamed from: S0, reason: collision with root package name */
    public int f621S0;

    /* renamed from: T0, reason: collision with root package name */
    public boolean f622T0;
    public boolean U0;

    /* renamed from: V0, reason: collision with root package name */
    public int f623V0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f624W0;

    /* renamed from: X0, reason: collision with root package name */
    public final C0055s f625X0;

    /* renamed from: Y0, reason: collision with root package name */
    public Dialog f626Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public boolean f627Z0;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f628a1;
    public boolean b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f629c1;

    public DialogInterfaceOnCancelListenerC0057u() {
        new RunnableC0053p(0, this);
        this.f618P0 = new DialogInterfaceOnCancelListenerC0054q(this);
        this.f619Q0 = new r(this);
        this.f620R0 = 0;
        this.f621S0 = 0;
        this.f622T0 = true;
        this.U0 = true;
        this.f623V0 = -1;
        this.f625X0 = new C0055s(this);
        this.f629c1 = false;
    }

    @Override // B0.C
    public void C() {
        this.f390x0 = true;
        Dialog dialog = this.f626Y0;
        if (dialog != null) {
            this.f627Z0 = true;
            dialog.setOnDismissListener(null);
            this.f626Y0.dismiss();
            if (!this.f628a1) {
                onDismiss(this.f626Y0);
            }
            this.f626Y0 = null;
            this.f629c1 = false;
        }
    }

    @Override // B0.C
    public final void D() {
        this.f390x0 = true;
        if (!this.b1 && !this.f628a1) {
            this.f628a1 = true;
        }
        this.f358J0.j(this.f625X0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:10:0x001a, B:12:0x0026, B:18:0x003e, B:20:0x0044, B:21:0x004e, B:23:0x0030, B:25:0x0036, B:26:0x003b, B:27:0x0066), top: B:9:0x001a }] */
    @Override // B0.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LayoutInflater E(Bundle bundle) {
        Context n6;
        LayoutInflater E6 = super.E(bundle);
        boolean z3 = this.U0;
        if (z3 && !this.f624W0) {
            if (z3 && !this.f629c1) {
                try {
                    this.f624W0 = true;
                    Dialog R3 = R(bundle);
                    this.f626Y0 = R3;
                    if (this.U0) {
                        int i6 = this.f620R0;
                        if (i6 != 1 && i6 != 2) {
                            if (i6 == 3) {
                                Window window = R3.getWindow();
                                if (window != null) {
                                    window.addFlags(24);
                                }
                            } else {
                                n6 = n();
                                if (n6 != null) {
                                    this.f626Y0.setOwnerActivity((Activity) n6);
                                }
                                this.f626Y0.setCancelable(this.f622T0);
                                this.f626Y0.setOnCancelListener(this.f618P0);
                                this.f626Y0.setOnDismissListener(this.f619Q0);
                                this.f629c1 = true;
                            }
                        }
                        R3.requestWindowFeature(1);
                        n6 = n();
                        if (n6 != null) {
                        }
                        this.f626Y0.setCancelable(this.f622T0);
                        this.f626Y0.setOnCancelListener(this.f618P0);
                        this.f626Y0.setOnDismissListener(this.f619Q0);
                        this.f629c1 = true;
                    } else {
                        this.f626Y0 = null;
                    }
                    this.f624W0 = false;
                } catch (Throwable th) {
                    this.f624W0 = false;
                    throw th;
                }
            }
            if (Y.K(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f626Y0;
            if (dialog != null) {
                return E6.cloneInContext(dialog.getContext());
            }
        } else if (Y.K(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.U0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return E6;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return E6;
    }

    @Override // B0.C
    public void H(Bundle bundle) {
        Dialog dialog = this.f626Y0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i6 = this.f620R0;
        if (i6 != 0) {
            bundle.putInt("android:style", i6);
        }
        int i7 = this.f621S0;
        if (i7 != 0) {
            bundle.putInt("android:theme", i7);
        }
        boolean z3 = this.f622T0;
        if (!z3) {
            bundle.putBoolean("android:cancelable", z3);
        }
        boolean z4 = this.U0;
        if (!z4) {
            bundle.putBoolean("android:showsDialog", z4);
        }
        int i8 = this.f623V0;
        if (i8 != -1) {
            bundle.putInt("android:backStackId", i8);
        }
    }

    @Override // B0.C
    public final void I() {
        this.f390x0 = true;
        Dialog dialog = this.f626Y0;
        if (dialog != null) {
            this.f627Z0 = false;
            dialog.show();
            View decorView = this.f626Y0.getWindow().getDecorView();
            G5.i.f("<this>", decorView);
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // B0.C
    public final void J() {
        this.f390x0 = true;
        Dialog dialog = this.f626Y0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // B0.C
    public final void K(Bundle bundle) {
        Bundle bundle2;
        this.f390x0 = true;
        if (this.f626Y0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f626Y0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // B0.C
    public final void L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.L(layoutInflater, viewGroup, bundle);
        if (this.f392z0 == null && this.f626Y0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f626Y0.onRestoreInstanceState(bundle2);
        }
    }

    public Dialog R(Bundle bundle) {
        if (Y.K(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new e.m(N(), this.f621S0);
    }

    public void S(Y y2, String str) {
        this.f628a1 = false;
        this.b1 = true;
        y2.getClass();
        C0038a c0038a = new C0038a(y2);
        c0038a.f501o = true;
        c0038a.e(0, this, str);
        c0038a.d(false);
    }

    @Override // B0.C
    public final G2.h i() {
        return new C0056t(this, new C0060x(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.f627Z0) {
            if (Y.K(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            if (!this.f628a1) {
                this.f628a1 = true;
                this.b1 = false;
                Dialog dialog = this.f626Y0;
                if (dialog != null) {
                    dialog.setOnDismissListener(null);
                    this.f626Y0.dismiss();
                }
                this.f627Z0 = true;
                if (this.f623V0 >= 0) {
                    Y p6 = p();
                    int i6 = this.f623V0;
                    if (i6 >= 0) {
                        p6.y(new W(p6, i6), true);
                        this.f623V0 = -1;
                        return;
                    }
                    throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Bad id: "));
                }
                C0038a c0038a = new C0038a(p());
                c0038a.f501o = true;
                Y y2 = this.f379l0;
                if (y2 != null && y2 != c0038a.f502p) {
                    throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
                }
                c0038a.b(new g0(3, this));
                c0038a.d(true);
            }
        }
    }

    @Override // B0.C
    public final void w() {
        this.f390x0 = true;
    }

    @Override // B0.C
    public final void y(Context context) {
        super.y(context);
        this.f358J0.f(this.f625X0);
        if (!this.b1) {
            this.f628a1 = false;
        }
    }

    @Override // B0.C
    public void z(Bundle bundle) {
        boolean z3;
        super.z(bundle);
        new Handler();
        if (this.f384q0 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.U0 = z3;
        if (bundle != null) {
            this.f620R0 = bundle.getInt("android:style", 0);
            this.f621S0 = bundle.getInt("android:theme", 0);
            this.f622T0 = bundle.getBoolean("android:cancelable", true);
            this.U0 = bundle.getBoolean("android:showsDialog", this.U0);
            this.f623V0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
