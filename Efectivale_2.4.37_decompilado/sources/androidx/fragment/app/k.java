package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import j$.util.Objects;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class k extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: b, reason: collision with root package name */
    private Handler f3607b;

    /* renamed from: m, reason: collision with root package name */
    private boolean f3616m;

    /* renamed from: o, reason: collision with root package name */
    private Dialog f3618o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f3619p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3620q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f3621r;

    /* renamed from: e, reason: collision with root package name */
    private Runnable f3608e = new a();

    /* renamed from: f, reason: collision with root package name */
    private DialogInterface.OnCancelListener f3609f = new b();

    /* renamed from: g, reason: collision with root package name */
    private DialogInterface.OnDismissListener f3610g = new c();

    /* renamed from: h, reason: collision with root package name */
    private int f3611h = 0;

    /* renamed from: i, reason: collision with root package name */
    private int f3612i = 0;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3613j = true;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3614k = true;

    /* renamed from: l, reason: collision with root package name */
    private int f3615l = -1;

    /* renamed from: n, reason: collision with root package name */
    private Observer f3617n = new d();

    /* renamed from: s, reason: collision with root package name */
    private boolean f3622s = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.f3610g.onDismiss(k.this.f3618o);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (k.this.f3618o != null) {
                k kVar = k.this;
                kVar.onCancel(kVar.f3618o);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (k.this.f3618o != null) {
                k kVar = k.this;
                kVar.onDismiss(kVar.f3618o);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d implements Observer {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner != null && k.this.f3614k) {
                View requireView = k.this.requireView();
                if (requireView.getParent() == null) {
                    if (k.this.f3618o != null) {
                        if (FragmentManager.K0(3)) {
                            toString();
                            Objects.toString(k.this.f3618o);
                        }
                        k.this.f3618o.setContentView(requireView);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e extends s {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f3627b;

        e(s sVar) {
            this.f3627b = sVar;
        }

        @Override // androidx.fragment.app.s
        public View c(int i6) {
            if (this.f3627b.d()) {
                return this.f3627b.c(i6);
            }
            return k.this.v(i6);
        }

        @Override // androidx.fragment.app.s
        public boolean d() {
            if (!this.f3627b.d() && !k.this.w()) {
                return false;
            }
            return true;
        }
    }

    private void r(boolean z6, boolean z7, boolean z8) {
        if (this.f3620q) {
            return;
        }
        this.f3620q = true;
        this.f3621r = false;
        Dialog dialog = this.f3618o;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f3618o.dismiss();
            if (!z7) {
                if (Looper.myLooper() == this.f3607b.getLooper()) {
                    onDismiss(this.f3618o);
                } else {
                    this.f3607b.post(this.f3608e);
                }
            }
        }
        this.f3619p = true;
        if (this.f3615l >= 0) {
            if (z8) {
                getParentFragmentManager().c1(this.f3615l, 1);
            } else {
                getParentFragmentManager().a1(this.f3615l, 1, z6);
            }
            this.f3615l = -1;
            return;
        }
        h0 p6 = getParentFragmentManager().p();
        p6.q(true);
        p6.n(this);
        if (z8) {
            p6.j();
        } else if (z6) {
            p6.i();
        } else {
            p6.h();
        }
    }

    private void x(Bundle bundle) {
        if (this.f3614k && !this.f3622s) {
            try {
                this.f3616m = true;
                Dialog u6 = u(bundle);
                this.f3618o = u6;
                if (this.f3614k) {
                    B(u6, this.f3611h);
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.f3618o.setOwnerActivity((Activity) context);
                    }
                    this.f3618o.setCancelable(this.f3613j);
                    this.f3618o.setOnCancelListener(this.f3609f);
                    this.f3618o.setOnDismissListener(this.f3610g);
                    this.f3622s = true;
                } else {
                    this.f3618o = null;
                }
                this.f3616m = false;
            } catch (Throwable th) {
                this.f3616m = false;
                throw th;
            }
        }
    }

    public void A(boolean z6) {
        this.f3614k = z6;
    }

    public void B(Dialog dialog, int i6) {
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void C(FragmentManager fragmentManager, String str) {
        this.f3620q = false;
        this.f3621r = true;
        h0 p6 = fragmentManager.p();
        p6.q(true);
        p6.e(this, str);
        p6.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.Fragment
    public s createFragmentContainer() {
        return new e(super.createFragmentContainer());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().f(this.f3617n);
        if (!this.f3621r) {
            this.f3620q = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z6;
        super.onCreate(bundle);
        this.f3607b = new Handler();
        if (this.mContainerId == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f3614k = z6;
        if (bundle != null) {
            this.f3611h = bundle.getInt("android:style", 0);
            this.f3612i = bundle.getInt("android:theme", 0);
            this.f3613j = bundle.getBoolean("android:cancelable", true);
            this.f3614k = bundle.getBoolean("android:showsDialog", this.f3614k);
            this.f3615l = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f3618o;
        if (dialog != null) {
            this.f3619p = true;
            dialog.setOnDismissListener(null);
            this.f3618o.dismiss();
            if (!this.f3620q) {
                onDismiss(this.f3618o);
            }
            this.f3618o = null;
            this.f3622s = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.f3621r && !this.f3620q) {
            this.f3620q = true;
        }
        getViewLifecycleOwnerLiveData().j(this.f3617n);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.f3619p) {
            if (FragmentManager.K0(3)) {
                toString();
            }
            r(true, true, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        if (this.f3614k && !this.f3616m) {
            x(bundle);
            if (FragmentManager.K0(2)) {
                toString();
            }
            Dialog dialog = this.f3618o;
            if (dialog != null) {
                return onGetLayoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.K0(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("getting layout inflater for DialogFragment ");
            sb.append(this);
        }
        return onGetLayoutInflater;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.f3618o;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i6 = this.f3611h;
        if (i6 != 0) {
            bundle.putInt("android:style", i6);
        }
        int i7 = this.f3612i;
        if (i7 != 0) {
            bundle.putInt("android:theme", i7);
        }
        boolean z6 = this.f3613j;
        if (!z6) {
            bundle.putBoolean("android:cancelable", z6);
        }
        boolean z7 = this.f3614k;
        if (!z7) {
            bundle.putBoolean("android:showsDialog", z7);
        }
        int i8 = this.f3615l;
        if (i8 != -1) {
            bundle.putInt("android:backStackId", i8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = this.f3618o;
        if (dialog != null) {
            this.f3619p = false;
            dialog.show();
            View decorView = this.f3618o.getWindow().getDecorView();
            androidx.lifecycle.a0.a(decorView, this);
            androidx.lifecycle.b0.a(decorView, this);
            e0.d.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.f3618o;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f3618o != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f3618o.onRestoreInstanceState(bundle2);
        }
    }

    public void p() {
        r(false, false, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.Fragment
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView == null && this.f3618o != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f3618o.onRestoreInstanceState(bundle2);
        }
    }

    public void q() {
        r(true, false, false);
    }

    public Dialog s() {
        return this.f3618o;
    }

    public int t() {
        return this.f3612i;
    }

    public Dialog u(Bundle bundle) {
        if (FragmentManager.K0(3)) {
            toString();
        }
        return new androidx.activity.g(requireContext(), t());
    }

    View v(int i6) {
        Dialog dialog = this.f3618o;
        if (dialog != null) {
            return dialog.findViewById(i6);
        }
        return null;
    }

    boolean w() {
        return this.f3622s;
    }

    public final Dialog y() {
        Dialog s6 = s();
        if (s6 != null) {
            return s6;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void z(boolean z6) {
        this.f3613j = z6;
        Dialog dialog = this.f3618o;
        if (dialog != null) {
            dialog.setCancelable(z6);
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
