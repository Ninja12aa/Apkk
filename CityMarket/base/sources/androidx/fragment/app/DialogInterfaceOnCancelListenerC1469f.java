package androidx.fragment.app;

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
import androidx.annotation.NonNull;
import androidx.fragment.app.t.o;
import androidx.lifecycle.InterfaceC1494q;
import com.citymarket.nuevaapp.R;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC1469f extends ComponentCallbacksC1470g implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f15044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f15046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f15047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f15054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Dialog f15055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f15057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f15058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f15059p;

    /* JADX INFO: renamed from: androidx.fragment.app.f$a */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DialogInterfaceOnCancelListenerC1469f dialogInterfaceOnCancelListenerC1469f = DialogInterfaceOnCancelListenerC1469f.this;
            dialogInterfaceOnCancelListenerC1469f.f15047d.onDismiss(dialogInterfaceOnCancelListenerC1469f.f15055l);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$b */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            DialogInterfaceOnCancelListenerC1469f dialogInterfaceOnCancelListenerC1469f = DialogInterfaceOnCancelListenerC1469f.this;
            Dialog dialog = dialogInterfaceOnCancelListenerC1469f.f15055l;
            if (dialog != null) {
                dialogInterfaceOnCancelListenerC1469f.onCancel(dialog);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$c */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            DialogInterfaceOnCancelListenerC1469f dialogInterfaceOnCancelListenerC1469f = DialogInterfaceOnCancelListenerC1469f.this;
            Dialog dialog = dialogInterfaceOnCancelListenerC1469f.f15055l;
            if (dialog != null) {
                dialogInterfaceOnCancelListenerC1469f.onDismiss(dialog);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$d */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class d implements androidx.lifecycle.A<InterfaceC1494q> {
        public d() {
        }

        @Override // androidx.lifecycle.A
        public final void a(InterfaceC1494q interfaceC1494q) {
            if (interfaceC1494q != null) {
                DialogInterfaceOnCancelListenerC1469f dialogInterfaceOnCancelListenerC1469f = DialogInterfaceOnCancelListenerC1469f.this;
                if (dialogInterfaceOnCancelListenerC1469f.f15051h) {
                    View viewRequireView = dialogInterfaceOnCancelListenerC1469f.requireView();
                    if (viewRequireView.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (dialogInterfaceOnCancelListenerC1469f.f15055l != null) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC1469f.f15055l);
                        }
                        dialogInterfaceOnCancelListenerC1469f.f15055l.setContentView(viewRequireView);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$e */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class e extends AbstractC1475l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC1475l f15064a;

        public e(AbstractC1475l abstractC1475l) {
            this.f15064a = abstractC1475l;
        }

        @Override // androidx.fragment.app.AbstractC1475l
        public final View b(int i10) {
            AbstractC1475l abstractC1475l = this.f15064a;
            if (abstractC1475l.c()) {
                return abstractC1475l.b(i10);
            }
            Dialog dialog = DialogInterfaceOnCancelListenerC1469f.this.f15055l;
            if (dialog != null) {
                return dialog.findViewById(i10);
            }
            return null;
        }

        @Override // androidx.fragment.app.AbstractC1475l
        public final boolean c() {
            return this.f15064a.c() || DialogInterfaceOnCancelListenerC1469f.this.f15059p;
        }
    }

    public DialogInterfaceOnCancelListenerC1469f() {
        this.f15045b = new a();
        this.f15046c = new b();
        this.f15047d = new c();
        this.f15048e = 0;
        this.f15049f = 0;
        this.f15050g = true;
        this.f15051h = true;
        this.f15052i = -1;
        this.f15054k = new d();
        this.f15059p = false;
    }

    public DialogInterfaceOnCancelListenerC1469f(int i10) {
        super(i10);
        this.f15045b = new a();
        this.f15046c = new b();
        this.f15047d = new c();
        this.f15048e = 0;
        this.f15049f = 0;
        this.f15050g = true;
        this.f15051h = true;
        this.f15052i = -1;
        this.f15054k = new d();
        this.f15059p = false;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    @NonNull
    public final AbstractC1475l createFragmentContainer() {
        return new e(super.createFragmentContainer());
    }

    public void e() {
        f(false, false);
    }

    public final void f(boolean z10, boolean z11) {
        if (this.f15057n) {
            return;
        }
        this.f15057n = true;
        this.f15058o = false;
        Dialog dialog = this.f15055l;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f15055l.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f15044a.getLooper()) {
                    onDismiss(this.f15055l);
                } else {
                    this.f15044a.post(this.f15045b);
                }
            }
        }
        this.f15056m = true;
        if (this.f15052i >= 0) {
            t parentFragmentManager = getParentFragmentManager();
            int i10 = this.f15052i;
            parentFragmentManager.getClass();
            if (i10 < 0) {
                throw new IllegalArgumentException(Dc.a.k(i10, "Bad id: "));
            }
            parentFragmentManager.y(parentFragmentManager.new o(null, i10, 1), z10);
            this.f15052i = -1;
            return;
        }
        t parentFragmentManager2 = getParentFragmentManager();
        parentFragmentManager2.getClass();
        C1464a c1464a = new C1464a(parentFragmentManager2);
        c1464a.f14914o = true;
        c1464a.h(this);
        if (z10) {
            c1464a.f(true, true);
        } else {
            c1464a.f(false, true);
        }
    }

    @NonNull
    public Dialog g() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new p079f.m(requireContext(), this.f15049f);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().f(this.f15054k);
        if (this.f15058o) {
            return;
        }
        this.f15057n = false;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface dialogInterface) {
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f15044a = new Handler();
        this.f15051h = this.mContainerId == 0;
        if (bundle != null) {
            this.f15048e = bundle.getInt("android:style", 0);
            this.f15049f = bundle.getInt("android:theme", 0);
            this.f15050g = bundle.getBoolean("android:cancelable", true);
            this.f15051h = bundle.getBoolean("android:showsDialog", this.f15051h);
            this.f15052i = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.f15055l;
        if (dialog != null) {
            this.f15056m = true;
            dialog.setOnDismissListener(null);
            this.f15055l.dismiss();
            if (!this.f15057n) {
                onDismiss(this.f15055l);
            }
            this.f15055l = null;
            this.f15059p = false;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onDetach() {
        super.onDetach();
        if (!this.f15058o && !this.f15057n) {
            this.f15057n = true;
        }
        getViewLifecycleOwnerLiveData().i(this.f15054k);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (this.f15056m) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        f(true, true);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    @NonNull
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        boolean z10 = this.f15051h;
        if (!z10 || this.f15053j) {
            if (Log.isLoggable("FragmentManager", 2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (this.f15051h) {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                } else {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                }
            }
            return layoutInflaterOnGetLayoutInflater;
        }
        if (z10 && !this.f15059p) {
            try {
                this.f15053j = true;
                Dialog dialogG = g();
                this.f15055l = dialogG;
                if (this.f15051h) {
                    int i10 = this.f15048e;
                    if (i10 == 1 || i10 == 2) {
                        dialogG.requestWindowFeature(1);
                    } else if (i10 == 3) {
                        Window window = dialogG.getWindow();
                        if (window != null) {
                            window.addFlags(24);
                        }
                        dialogG.requestWindowFeature(1);
                    }
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.f15055l.setOwnerActivity((Activity) context);
                    }
                    this.f15055l.setCancelable(this.f15050g);
                    this.f15055l.setOnCancelListener(this.f15046c);
                    this.f15055l.setOnDismissListener(this.f15047d);
                    this.f15059p = true;
                } else {
                    this.f15055l = null;
                }
                this.f15053j = false;
            } catch (Throwable th) {
                this.f15053j = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f15055l;
        return dialog != null ? layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext()) : layoutInflaterOnGetLayoutInflater;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.f15055l;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i10 = this.f15048e;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f15049f;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f15050g;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f15051h;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.f15052i;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public void onStart() {
        super.onStart();
        Dialog dialog = this.f15055l;
        if (dialog != null) {
            this.f15056m = false;
            dialog.show();
            View decorView = this.f15055l.getWindow().getDecorView();
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public void onStop() {
        super.onStop();
        Dialog dialog = this.f15055l;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.f15055l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f15055l.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void performCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.f15055l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f15055l.onRestoreInstanceState(bundle2);
    }
}
