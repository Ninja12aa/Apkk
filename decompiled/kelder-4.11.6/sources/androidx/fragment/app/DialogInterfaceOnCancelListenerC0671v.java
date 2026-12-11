package androidx.fragment.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import mx.kelder.R;

/* renamed from: androidx.fragment.app.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0671v extends H implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: S, reason: collision with root package name */
    public final r f6081S;

    /* renamed from: T, reason: collision with root package name */
    public final DialogInterfaceOnDismissListenerC0668s f6082T;

    /* renamed from: U, reason: collision with root package name */
    public int f6083U;

    /* renamed from: V, reason: collision with root package name */
    public int f6084V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f6085W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f6086X;

    /* renamed from: Y, reason: collision with root package name */
    public int f6087Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f6088Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C0669t f6089a0;

    /* renamed from: b0, reason: collision with root package name */
    public Dialog f6090b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f6091c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f6092d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f6093e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f6094f0;

    public DialogInterfaceOnCancelListenerC0671v() {
        new RunnableC0667q(0, this);
        this.f6081S = new r(this);
        this.f6082T = new DialogInterfaceOnDismissListenerC0668s(this);
        this.f6083U = 0;
        this.f6084V = 0;
        this.f6085W = true;
        this.f6086X = true;
        this.f6087Y = -1;
        this.f6089a0 = new C0669t(this);
        this.f6094f0 = false;
    }

    @Override // androidx.fragment.app.H
    public final P createFragmentContainer() {
        return new C0670u(this, super.createFragmentContainer());
    }

    public Dialog i(Bundle bundle) {
        if (j0.J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new e.o(requireContext(), this.f6084V);
    }

    public void j(j0 j0Var, String str) {
        this.f6092d0 = false;
        this.f6093e0 = true;
        j0Var.getClass();
        C0643a c0643a = new C0643a(j0Var);
        c0643a.f5908o = true;
        c0643a.e(0, this, str);
        c0643a.d(false);
    }

    @Override // androidx.fragment.app.H
    public final void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().observeForever(this.f6089a0);
        if (this.f6093e0) {
            return;
        }
        this.f6092d0 = false;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // androidx.fragment.app.H
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        new Handler();
        this.f6086X = this.mContainerId == 0;
        if (bundle != null) {
            this.f6083U = bundle.getInt("android:style", 0);
            this.f6084V = bundle.getInt("android:theme", 0);
            this.f6085W = bundle.getBoolean("android:cancelable", true);
            this.f6086X = bundle.getBoolean("android:showsDialog", this.f6086X);
            this.f6087Y = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.H
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f6090b0;
        if (dialog != null) {
            this.f6091c0 = true;
            dialog.setOnDismissListener(null);
            this.f6090b0.dismiss();
            if (!this.f6092d0) {
                onDismiss(this.f6090b0);
            }
            this.f6090b0 = null;
            this.f6094f0 = false;
        }
    }

    @Override // androidx.fragment.app.H
    public final void onDetach() {
        super.onDetach();
        if (!this.f6093e0 && !this.f6092d0) {
            this.f6092d0 = true;
        }
        getViewLifecycleOwnerLiveData().removeObserver(this.f6089a0);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f6091c0) {
            return;
        }
        if (j0.J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f6092d0) {
            return;
        }
        this.f6092d0 = true;
        this.f6093e0 = false;
        Dialog dialog = this.f6090b0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f6090b0.dismiss();
        }
        this.f6091c0 = true;
        if (this.f6087Y >= 0) {
            j0 parentFragmentManager = getParentFragmentManager();
            int i5 = this.f6087Y;
            parentFragmentManager.getClass();
            if (i5 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Bad id: "));
            }
            parentFragmentManager.x(new C0658h0(parentFragmentManager, i5), true);
            this.f6087Y = -1;
            return;
        }
        j0 parentFragmentManager2 = getParentFragmentManager();
        parentFragmentManager2.getClass();
        C0643a c0643a = new C0643a(parentFragmentManager2);
        c0643a.f5908o = true;
        j0 j0Var = this.mFragmentManager;
        if (j0Var == null || j0Var == c0643a.f5909p) {
            c0643a.b(new s0(this, 3));
            c0643a.d(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:10:0x001a, B:12:0x0026, B:18:0x003e, B:20:0x0046, B:21:0x0050, B:23:0x0030, B:25:0x0036, B:26:0x003b, B:27:0x0068), top: B:9:0x001a }] */
    @Override // androidx.fragment.app.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.LayoutInflater onGetLayoutInflater(android.os.Bundle r8) {
        /*
            r7 = this;
            android.view.LayoutInflater r0 = super.onGetLayoutInflater(r8)
            boolean r1 = r7.f6086X
            java.lang.String r2 = "FragmentManager"
            r3 = 2
            if (r1 == 0) goto L9a
            boolean r4 = r7.f6088Z
            if (r4 == 0) goto L11
            goto L9a
        L11:
            if (r1 != 0) goto L14
            goto L71
        L14:
            boolean r1 = r7.f6094f0
            if (r1 != 0) goto L71
            r1 = 0
            r4 = 1
            r7.f6088Z = r4     // Catch: java.lang.Throwable -> L4e
            android.app.Dialog r8 = r7.i(r8)     // Catch: java.lang.Throwable -> L4e
            r7.f6090b0 = r8     // Catch: java.lang.Throwable -> L4e
            boolean r5 = r7.f6086X     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L68
            int r5 = r7.f6083U     // Catch: java.lang.Throwable -> L4e
            if (r5 == r4) goto L3b
            if (r5 == r3) goto L3b
            r6 = 3
            if (r5 == r6) goto L30
            goto L3e
        L30:
            android.view.Window r5 = r8.getWindow()     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L3b
            r6 = 24
            r5.addFlags(r6)     // Catch: java.lang.Throwable -> L4e
        L3b:
            r8.requestWindowFeature(r4)     // Catch: java.lang.Throwable -> L4e
        L3e:
            android.content.Context r8 = r7.getContext()     // Catch: java.lang.Throwable -> L4e
            boolean r5 = r8 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L50
            android.app.Dialog r5 = r7.f6090b0     // Catch: java.lang.Throwable -> L4e
            android.app.Activity r8 = (android.app.Activity) r8     // Catch: java.lang.Throwable -> L4e
            r5.setOwnerActivity(r8)     // Catch: java.lang.Throwable -> L4e
            goto L50
        L4e:
            r8 = move-exception
            goto L6e
        L50:
            android.app.Dialog r8 = r7.f6090b0     // Catch: java.lang.Throwable -> L4e
            boolean r5 = r7.f6085W     // Catch: java.lang.Throwable -> L4e
            r8.setCancelable(r5)     // Catch: java.lang.Throwable -> L4e
            android.app.Dialog r8 = r7.f6090b0     // Catch: java.lang.Throwable -> L4e
            androidx.fragment.app.r r5 = r7.f6081S     // Catch: java.lang.Throwable -> L4e
            r8.setOnCancelListener(r5)     // Catch: java.lang.Throwable -> L4e
            android.app.Dialog r8 = r7.f6090b0     // Catch: java.lang.Throwable -> L4e
            androidx.fragment.app.s r5 = r7.f6082T     // Catch: java.lang.Throwable -> L4e
            r8.setOnDismissListener(r5)     // Catch: java.lang.Throwable -> L4e
            r7.f6094f0 = r4     // Catch: java.lang.Throwable -> L4e
            goto L6b
        L68:
            r8 = 0
            r7.f6090b0 = r8     // Catch: java.lang.Throwable -> L4e
        L6b:
            r7.f6088Z = r1
            goto L71
        L6e:
            r7.f6088Z = r1
            throw r8
        L71:
            boolean r8 = androidx.fragment.app.j0.J(r3)
            if (r8 == 0) goto L8d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "get layout inflater for DialogFragment "
            r8.<init>(r1)
            r8.append(r7)
            java.lang.String r1 = " from dialog context"
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r2, r8)
        L8d:
            android.app.Dialog r8 = r7.f6090b0
            if (r8 == 0) goto Ld5
            android.content.Context r8 = r8.getContext()
            android.view.LayoutInflater r8 = r0.cloneInContext(r8)
            return r8
        L9a:
            boolean r8 = androidx.fragment.app.j0.J(r3)
            if (r8 == 0) goto Ld5
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "getting layout inflater for DialogFragment "
            r8.<init>(r1)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            boolean r1 = r7.f6086X
            if (r1 != 0) goto Lc4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "mShowsDialog = false: "
            r1.<init>(r3)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            android.util.Log.d(r2, r8)
            return r0
        Lc4:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "mCreatingDialog = true: "
            r1.<init>(r3)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            android.util.Log.d(r2, r8)
        Ld5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v.onGetLayoutInflater(android.os.Bundle):android.view.LayoutInflater");
    }

    @Override // androidx.fragment.app.H
    public void onSaveInstanceState(Bundle bundle) {
        Dialog dialog = this.f6090b0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i5 = this.f6083U;
        if (i5 != 0) {
            bundle.putInt("android:style", i5);
        }
        int i6 = this.f6084V;
        if (i6 != 0) {
            bundle.putInt("android:theme", i6);
        }
        boolean z2 = this.f6085W;
        if (!z2) {
            bundle.putBoolean("android:cancelable", z2);
        }
        boolean z6 = this.f6086X;
        if (!z6) {
            bundle.putBoolean("android:showsDialog", z6);
        }
        int i7 = this.f6087Y;
        if (i7 != -1) {
            bundle.putInt("android:backStackId", i7);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onStart() {
        super.onStart();
        Dialog dialog = this.f6090b0;
        if (dialog != null) {
            this.f6091c0 = false;
            dialog.show();
            View decorView = this.f6090b0.getWindow().getDecorView();
            kotlin.jvm.internal.l.f(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        super.onStop();
        Dialog dialog = this.f6090b0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f6090b0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f6090b0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.H
    public final void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.f6090b0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f6090b0.onRestoreInstanceState(bundle2);
    }
}
