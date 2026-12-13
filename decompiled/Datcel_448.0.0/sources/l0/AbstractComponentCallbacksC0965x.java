package l0;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0403n;
import androidx.lifecycle.InterfaceC0398i;
import androidx.lifecycle.InterfaceC0408t;
import com.linn.datcel.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import o0.C1021b;
import org.apache.tika.metadata.TikaCoreProperties;
import u7.AbstractC1330t;

/* renamed from: l0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractComponentCallbacksC0965x implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0408t, androidx.lifecycle.a0, InterfaceC0398i, O1.f {

    /* renamed from: j0, reason: collision with root package name */
    public static final Object f13964j0 = new Object();

    /* renamed from: A, reason: collision with root package name */
    public boolean f13965A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f13966B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f13967C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f13968D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f13969E;

    /* renamed from: F, reason: collision with root package name */
    public int f13970F;

    /* renamed from: G, reason: collision with root package name */
    public C0930M f13971G;

    /* renamed from: H, reason: collision with root package name */
    public C0967z f13972H;

    /* renamed from: J, reason: collision with root package name */
    public AbstractComponentCallbacksC0965x f13974J;

    /* renamed from: K, reason: collision with root package name */
    public int f13975K;

    /* renamed from: L, reason: collision with root package name */
    public int f13976L;

    /* renamed from: M, reason: collision with root package name */
    public String f13977M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f13978N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13979O;
    public boolean P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f13980Q;

    /* renamed from: S, reason: collision with root package name */
    public boolean f13982S;

    /* renamed from: T, reason: collision with root package name */
    public ViewGroup f13983T;

    /* renamed from: U, reason: collision with root package name */
    public View f13984U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f13985V;

    /* renamed from: X, reason: collision with root package name */
    public C0963v f13987X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f13988Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f13989Z;

    /* renamed from: a0, reason: collision with root package name */
    public String f13991a0;

    /* renamed from: b, reason: collision with root package name */
    public Bundle f13992b;

    /* renamed from: b0, reason: collision with root package name */
    public EnumC0403n f13993b0;

    /* renamed from: c, reason: collision with root package name */
    public SparseArray f13994c;

    /* renamed from: c0, reason: collision with root package name */
    public C0410v f13995c0;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f13996d;
    public C0940X d0;

    /* renamed from: e0, reason: collision with root package name */
    public final androidx.lifecycle.B f13998e0;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f13999f;

    /* renamed from: f0, reason: collision with root package name */
    public I0.f f14000f0;

    /* renamed from: g0, reason: collision with root package name */
    public final AtomicInteger f14001g0;

    /* renamed from: h0, reason: collision with root package name */
    public final ArrayList f14002h0;

    /* renamed from: i0, reason: collision with root package name */
    public final C0960s f14003i0;

    /* renamed from: t, reason: collision with root package name */
    public AbstractComponentCallbacksC0965x f14004t;

    /* renamed from: v, reason: collision with root package name */
    public int f14006v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f14008x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f14009y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f14010z;

    /* renamed from: a, reason: collision with root package name */
    public int f13990a = -1;

    /* renamed from: e, reason: collision with root package name */
    public String f13997e = UUID.randomUUID().toString();

    /* renamed from: u, reason: collision with root package name */
    public String f14005u = null;

    /* renamed from: w, reason: collision with root package name */
    public Boolean f14007w = null;

    /* renamed from: I, reason: collision with root package name */
    public C0930M f13973I = new C0930M();

    /* renamed from: R, reason: collision with root package name */
    public final boolean f13981R = true;

    /* renamed from: W, reason: collision with root package name */
    public boolean f13986W = true;

    public AbstractComponentCallbacksC0965x() {
        new C6.c(this, 20);
        this.f13993b0 = EnumC0403n.f9108e;
        this.f13998e0 = new androidx.lifecycle.B();
        this.f14001g0 = new AtomicInteger();
        this.f14002h0 = new ArrayList();
        this.f14003i0 = new C0960s(this);
        v();
    }

    public void A() {
        this.f13982S = true;
    }

    public void B(int i9, int i10, Intent intent) {
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i9 + " resultCode: " + i10 + " data: " + intent);
        }
    }

    public void C(AbstractActivityC0918A abstractActivityC0918A) {
        this.f13982S = true;
        C0967z c0967z = this.f13972H;
        if ((c0967z == null ? null : c0967z.f14013b) != null) {
            this.f13982S = true;
        }
    }

    public void D(Bundle bundle) {
        Bundle bundle2;
        this.f13982S = true;
        Bundle bundle3 = this.f13992b;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.f13973I.W(bundle2);
            C0930M c0930m = this.f13973I;
            c0930m.f13762H = false;
            c0930m.f13763I = false;
            c0930m.f13769O.f13809g = false;
            c0930m.u(1);
        }
        C0930M c0930m2 = this.f13973I;
        if (c0930m2.f13789v >= 1) {
            return;
        }
        c0930m2.f13762H = false;
        c0930m2.f13763I = false;
        c0930m2.f13769O.f13809g = false;
        c0930m2.u(1);
    }

    public View E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void F() {
        this.f13982S = true;
    }

    public void G() {
        this.f13982S = true;
    }

    public void H() {
        this.f13982S = true;
    }

    public LayoutInflater I(Bundle bundle) {
        C0967z c0967z = this.f13972H;
        if (c0967z == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        AbstractActivityC0918A abstractActivityC0918A = c0967z.f14017f;
        LayoutInflater cloneInContext = abstractActivityC0918A.getLayoutInflater().cloneInContext(abstractActivityC0918A);
        cloneInContext.setFactory2(this.f13973I.f13775f);
        return cloneInContext;
    }

    public void J() {
        this.f13982S = true;
    }

    public void L() {
        this.f13982S = true;
    }

    public void N() {
        this.f13982S = true;
    }

    public void O() {
        this.f13982S = true;
    }

    public void Q(Bundle bundle) {
        this.f13982S = true;
    }

    public void R(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f13973I.Q();
        this.f13969E = true;
        this.d0 = new C0940X(this, j(), new com.google.android.material.timepicker.e(this, 8));
        View E8 = E(layoutInflater, viewGroup, bundle);
        this.f13984U = E8;
        if (E8 == null) {
            if (this.d0.f13848d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.d0 = null;
            return;
        }
        this.d0.d();
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f13984U + " for Fragment " + this);
        }
        androidx.lifecycle.P.f(this.f13984U, this.d0);
        View view = this.f13984U;
        C0940X c0940x = this.d0;
        kotlin.jvm.internal.k.f(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, c0940x);
        s8.k.r(this.f13984U, this.d0);
        this.f13998e0.j(this.d0);
    }

    public final void S(AbstractC0964w abstractC0964w) {
        if (this.f13990a >= 0) {
            abstractC0964w.a();
        } else {
            this.f14002h0.add(abstractC0964w);
        }
    }

    public final AbstractActivityC0918A T() {
        AbstractActivityC0918A o8 = o();
        if (o8 != null) {
            return o8;
        }
        throw new IllegalStateException(h.e.k("Fragment ", this, " not attached to an activity."));
    }

    public final Context U() {
        Context q4 = q();
        if (q4 != null) {
            return q4;
        }
        throw new IllegalStateException(h.e.k("Fragment ", this, " not attached to a context."));
    }

    public final View V() {
        View view = this.f13984U;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(h.e.k("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public final void W(int i9, int i10, int i11, int i12) {
        if (this.f13987X == null && i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            return;
        }
        n().f13954b = i9;
        n().f13955c = i10;
        n().f13956d = i11;
        n().f13957e = i12;
    }

    public final void X(Bundle bundle) {
        C0930M c0930m = this.f13971G;
        if (c0930m != null) {
            if (c0930m == null ? false : c0930m.O()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f13999f = bundle;
    }

    public final void Y() {
        m0.c cVar = m0.d.f14238a;
        m0.d.b(new m0.e(this, "Attempting to set retain instance for fragment " + this));
        m0.d.a(this).getClass();
        this.P = true;
        C0930M c0930m = this.f13971G;
        if (c0930m != null) {
            c0930m.f13769O.c(this);
        } else {
            this.f13980Q = true;
        }
    }

    @Override // O1.f
    public final O1.e b() {
        return (O1.e) this.f14000f0.f3032d;
    }

    public Activity e() {
        return o();
    }

    @Override // androidx.lifecycle.InterfaceC0398i
    public final C1021b g() {
        Application application;
        Context applicationContext = U().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && C0930M.J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + U().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C1021b c1021b = new C1021b(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1021b.f10757a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.W.f9088d, application);
        }
        linkedHashMap.put(androidx.lifecycle.P.f9071a, this);
        linkedHashMap.put(androidx.lifecycle.P.f9072b, this);
        Bundle bundle = this.f13999f;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.P.f9073c, bundle);
        }
        return c1021b;
    }

    @Override // androidx.lifecycle.a0
    public final androidx.lifecycle.Z j() {
        if (this.f13971G == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (r() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap hashMap = this.f13971G.f13769O.f13806d;
        androidx.lifecycle.Z z8 = (androidx.lifecycle.Z) hashMap.get(this.f13997e);
        if (z8 != null) {
            return z8;
        }
        androidx.lifecycle.Z z9 = new androidx.lifecycle.Z();
        hashMap.put(this.f13997e, z9);
        return z9;
    }

    @Override // androidx.lifecycle.InterfaceC0408t
    public final C0410v k() {
        return this.f13995c0;
    }

    public D2.e l() {
        return new C0961t(this);
    }

    public void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f13975K));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f13976L));
        printWriter.print(" mTag=");
        printWriter.println(this.f13977M);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f13990a);
        printWriter.print(" mWho=");
        printWriter.print(this.f13997e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f13970F);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f14008x);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f14009y);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f13965A);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f13966B);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f13978N);
        printWriter.print(" mDetached=");
        printWriter.print(this.f13979O);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f13981R);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.P);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f13986W);
        if (this.f13971G != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f13971G);
        }
        if (this.f13972H != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f13972H);
        }
        if (this.f13974J != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f13974J);
        }
        if (this.f13999f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f13999f);
        }
        if (this.f13992b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f13992b);
        }
        if (this.f13994c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f13994c);
        }
        if (this.f13996d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f13996d);
        }
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f14004t;
        if (abstractComponentCallbacksC0965x == null) {
            C0930M c0930m = this.f13971G;
            abstractComponentCallbacksC0965x = (c0930m == null || (str2 = this.f14005u) == null) ? null : c0930m.f13772c.e(str2);
        }
        if (abstractComponentCallbacksC0965x != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(abstractComponentCallbacksC0965x);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f14006v);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        C0963v c0963v = this.f13987X;
        printWriter.println(c0963v == null ? false : c0963v.f13953a);
        C0963v c0963v2 = this.f13987X;
        if ((c0963v2 == null ? 0 : c0963v2.f13954b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            C0963v c0963v3 = this.f13987X;
            printWriter.println(c0963v3 == null ? 0 : c0963v3.f13954b);
        }
        C0963v c0963v4 = this.f13987X;
        if ((c0963v4 == null ? 0 : c0963v4.f13955c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            C0963v c0963v5 = this.f13987X;
            printWriter.println(c0963v5 == null ? 0 : c0963v5.f13955c);
        }
        C0963v c0963v6 = this.f13987X;
        if ((c0963v6 == null ? 0 : c0963v6.f13956d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            C0963v c0963v7 = this.f13987X;
            printWriter.println(c0963v7 == null ? 0 : c0963v7.f13956d);
        }
        C0963v c0963v8 = this.f13987X;
        if ((c0963v8 == null ? 0 : c0963v8.f13957e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            C0963v c0963v9 = this.f13987X;
            printWriter.println(c0963v9 != null ? c0963v9.f13957e : 0);
        }
        if (this.f13983T != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f13983T);
        }
        if (this.f13984U != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f13984U);
        }
        if (q() != null) {
            new l5.g(this, j()).d(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f13973I + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
        this.f13973I.v(AbstractC1330t.c(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final C0963v n() {
        if (this.f13987X == null) {
            C0963v c0963v = new C0963v();
            Object obj = f13964j0;
            c0963v.f13959g = obj;
            c0963v.f13960h = obj;
            c0963v.f13961i = obj;
            c0963v.f13962j = 1.0f;
            c0963v.f13963k = null;
            this.f13987X = c0963v;
        }
        return this.f13987X;
    }

    public final AbstractActivityC0918A o() {
        C0967z c0967z = this.f13972H;
        if (c0967z == null) {
            return null;
        }
        return c0967z.f14013b;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f13982S = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        T().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f13982S = true;
    }

    public final C0930M p() {
        if (this.f13972H != null) {
            return this.f13973I;
        }
        throw new IllegalStateException(h.e.k("Fragment ", this, " has not been attached yet."));
    }

    public final Context q() {
        C0967z c0967z = this.f13972H;
        if (c0967z == null) {
            return null;
        }
        return c0967z.f14014c;
    }

    public final int r() {
        EnumC0403n enumC0403n = this.f13993b0;
        return (enumC0403n == EnumC0403n.f9105b || this.f13974J == null) ? enumC0403n.ordinal() : Math.min(enumC0403n.ordinal(), this.f13974J.r());
    }

    public final C0930M s() {
        C0930M c0930m = this.f13971G;
        if (c0930m != null) {
            return c0930m;
        }
        throw new IllegalStateException(h.e.k("Fragment ", this, " not associated with a fragment manager."));
    }

    public final void startActivityForResult(Intent intent, int i9) {
        if (this.f13972H == null) {
            throw new IllegalStateException(h.e.k("Fragment ", this, " not attached to Activity"));
        }
        C0930M s5 = s();
        if (s5.f13757C != null) {
            s5.f13760F.addLast(new C0926I(this.f13997e, i9));
            s5.f13757C.a(intent);
        } else {
            C0967z c0967z = s5.f13790w;
            c0967z.getClass();
            kotlin.jvm.internal.k.f(intent, "intent");
            if (i9 != -1) {
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
            c0967z.f14014c.startActivity(intent, null);
        }
    }

    public final Resources t() {
        return U().getResources();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f13997e);
        if (this.f13975K != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f13975K));
        }
        if (this.f13977M != null) {
            sb.append(" tag=");
            sb.append(this.f13977M);
        }
        sb.append(")");
        return sb.toString();
    }

    public final String u(int i9) {
        return t().getString(i9);
    }

    public final void v() {
        this.f13995c0 = new C0410v(this);
        this.f14000f0 = new I0.f(this);
        ArrayList arrayList = this.f14002h0;
        C0960s c0960s = this.f14003i0;
        if (arrayList.contains(c0960s)) {
            return;
        }
        S(c0960s);
    }

    public final void w() {
        v();
        this.f13991a0 = this.f13997e;
        this.f13997e = UUID.randomUUID().toString();
        this.f14008x = false;
        this.f14009y = false;
        this.f13965A = false;
        this.f13966B = false;
        this.f13968D = false;
        this.f13970F = 0;
        this.f13971G = null;
        this.f13973I = new C0930M();
        this.f13972H = null;
        this.f13975K = 0;
        this.f13976L = 0;
        this.f13977M = null;
        this.f13978N = false;
        this.f13979O = false;
    }

    public final boolean x() {
        return this.f13972H != null && this.f14008x;
    }

    public final boolean y() {
        if (this.f13978N) {
            return true;
        }
        C0930M c0930m = this.f13971G;
        if (c0930m != null) {
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13974J;
            c0930m.getClass();
            if (abstractComponentCallbacksC0965x == null ? false : abstractComponentCallbacksC0965x.y()) {
                return true;
            }
        }
        return false;
    }

    public final boolean z() {
        return this.f13970F > 0;
    }

    public void M(Bundle bundle) {
    }

    public void P(View view) {
    }

    public void K(int i9, String[] strArr, int[] iArr) {
    }
}
