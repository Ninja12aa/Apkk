package B0;

import B.AbstractC0025m0;
import B.C0006d;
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
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0717o;
import androidx.lifecycle.InterfaceC0711i;
import androidx.lifecycle.InterfaceC0722u;
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class C implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0722u, androidx.lifecycle.b0, InterfaceC0711i, M0.f {

    /* renamed from: O0, reason: collision with root package name */
    public static final Object f347O0 = new Object();

    /* renamed from: A0, reason: collision with root package name */
    public boolean f348A0;

    /* renamed from: C0, reason: collision with root package name */
    public C0062z f350C0;

    /* renamed from: D0, reason: collision with root package name */
    public boolean f351D0;

    /* renamed from: E0, reason: collision with root package name */
    public boolean f352E0;

    /* renamed from: F0, reason: collision with root package name */
    public String f353F0;

    /* renamed from: G0, reason: collision with root package name */
    public EnumC0717o f354G0;

    /* renamed from: H0, reason: collision with root package name */
    public C0724w f356H0;

    /* renamed from: I0, reason: collision with root package name */
    public h0 f357I0;

    /* renamed from: J0, reason: collision with root package name */
    public final androidx.lifecycle.D f358J0;

    /* renamed from: K0, reason: collision with root package name */
    public C0006d f359K0;

    /* renamed from: L, reason: collision with root package name */
    public Bundle f360L;

    /* renamed from: L0, reason: collision with root package name */
    public final AtomicInteger f361L0;

    /* renamed from: M, reason: collision with root package name */
    public SparseArray f362M;

    /* renamed from: M0, reason: collision with root package name */
    public final ArrayList f363M0;

    /* renamed from: N0, reason: collision with root package name */
    public final C0059w f364N0;

    /* renamed from: Q, reason: collision with root package name */
    public Bundle f365Q;

    /* renamed from: Y, reason: collision with root package name */
    public Bundle f367Y;

    /* renamed from: Z, reason: collision with root package name */
    public C f368Z;

    /* renamed from: b0, reason: collision with root package name */
    public int f370b0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f372d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f373e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f374f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f375g0;
    public boolean h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f376i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f377j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f378k0;

    /* renamed from: l0, reason: collision with root package name */
    public Y f379l0;

    /* renamed from: m0, reason: collision with root package name */
    public G f380m0;

    /* renamed from: o0, reason: collision with root package name */
    public C f382o0;

    /* renamed from: p0, reason: collision with root package name */
    public int f383p0;

    /* renamed from: q0, reason: collision with root package name */
    public int f384q0;

    /* renamed from: r0, reason: collision with root package name */
    public String f385r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f386s0;
    public boolean t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f387u0;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f388v0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f390x0;

    /* renamed from: y0, reason: collision with root package name */
    public ViewGroup f391y0;

    /* renamed from: z0, reason: collision with root package name */
    public View f392z0;

    /* renamed from: H, reason: collision with root package name */
    public int f355H = -1;

    /* renamed from: X, reason: collision with root package name */
    public String f366X = UUID.randomUUID().toString();

    /* renamed from: a0, reason: collision with root package name */
    public String f369a0 = null;

    /* renamed from: c0, reason: collision with root package name */
    public Boolean f371c0 = null;

    /* renamed from: n0, reason: collision with root package name */
    public Y f381n0 = new Y();

    /* renamed from: w0, reason: collision with root package name */
    public final boolean f389w0 = true;

    /* renamed from: B0, reason: collision with root package name */
    public boolean f349B0 = true;

    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.lifecycle.D, androidx.lifecycle.B] */
    public C() {
        new RunnableC0053p(1, this);
        this.f354G0 = EnumC0717o.RESUMED;
        this.f358J0 = new androidx.lifecycle.B();
        this.f361L0 = new AtomicInteger();
        this.f363M0 = new ArrayList();
        this.f364N0 = new C0059w(this);
        r();
    }

    public View A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void B() {
        this.f390x0 = true;
    }

    public void C() {
        this.f390x0 = true;
    }

    public void D() {
        this.f390x0 = true;
    }

    public LayoutInflater E(Bundle bundle) {
        G g6 = this.f380m0;
        if (g6 != null) {
            H h6 = g6.f403Z;
            LayoutInflater cloneInContext = h6.getLayoutInflater().cloneInContext(h6);
            cloneInContext.setFactory2(this.f381n0.f460f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void F() {
        this.f390x0 = true;
    }

    public void G() {
        this.f390x0 = true;
    }

    public abstract void H(Bundle bundle);

    public void I() {
        this.f390x0 = true;
    }

    public void J() {
        this.f390x0 = true;
    }

    public void K(Bundle bundle) {
        this.f390x0 = true;
    }

    public void L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f381n0.Q();
        this.f377j0 = true;
        this.f357I0 = new h0(this, g(), new A.d(4, this));
        View A6 = A(layoutInflater, viewGroup, bundle);
        this.f392z0 = A6;
        if (A6 != null) {
            this.f357I0.e();
            if (Y.K(3)) {
                Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f392z0 + " for Fragment " + this);
            }
            View view = this.f392z0;
            h0 h0Var = this.f357I0;
            G5.i.f("<this>", view);
            view.setTag(R.id.view_tree_lifecycle_owner, h0Var);
            View view2 = this.f392z0;
            h0 h0Var2 = this.f357I0;
            G5.i.f("<this>", view2);
            view2.setTag(R.id.view_tree_view_model_store_owner, h0Var2);
            View view3 = this.f392z0;
            h0 h0Var3 = this.f357I0;
            G5.i.f("<this>", view3);
            view3.setTag(R.id.view_tree_saved_state_registry_owner, h0Var3);
            this.f358J0.l(this.f357I0);
            return;
        }
        if (this.f357I0.f576Q == null) {
            this.f357I0 = null;
            return;
        }
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    public final H M() {
        H l4 = l();
        if (l4 != null) {
            return l4;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context N() {
        Context n6 = n();
        if (n6 != null) {
            return n6;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View O() {
        View view = this.f392z0;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void P(int i6, int i7, int i8, int i9) {
        if (this.f350C0 == null && i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            return;
        }
        k().f639b = i6;
        k().f640c = i7;
        k().f641d = i8;
        k().f642e = i9;
    }

    public final void Q() {
        C0.b bVar = C0.c.f674a;
        C0.c.b(new C0.h(this, "Attempting to set retain instance for fragment " + this));
        C0.c.a(this).getClass();
        this.f387u0 = true;
        Y y2 = this.f379l0;
        if (y2 != null) {
            y2.f453N.c(this);
        } else {
            this.f388v0 = true;
        }
    }

    @Override // androidx.lifecycle.InterfaceC0722u
    public final C0724w a() {
        return this.f356H0;
    }

    @Override // M0.f
    public final M0.e c() {
        return (M0.e) this.f359K0.f237M;
    }

    @Override // androidx.lifecycle.InterfaceC0711i
    public final D0.b f() {
        Application application;
        Context applicationContext = N().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        if (application == null && Y.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + N().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        D0.b bVar = new D0.b(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f602a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.W.f6032a, application);
        }
        linkedHashMap.put(androidx.lifecycle.P.f6005a, this);
        linkedHashMap.put(androidx.lifecycle.P.f6006b, this);
        Bundle bundle = this.f367Y;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.P.f6007c, bundle);
        }
        return bVar;
    }

    @Override // androidx.lifecycle.b0
    public final androidx.lifecycle.a0 g() {
        if (this.f379l0 != null) {
            if (o() != EnumC0717o.INITIALIZED.ordinal()) {
                HashMap hashMap = this.f379l0.f453N.f507f;
                androidx.lifecycle.a0 a0Var = (androidx.lifecycle.a0) hashMap.get(this.f366X);
                if (a0Var == null) {
                    androidx.lifecycle.a0 a0Var2 = new androidx.lifecycle.a0();
                    hashMap.put(this.f366X, a0Var2);
                    return a0Var2;
                }
                return a0Var;
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public Activity h() {
        return l();
    }

    public G2.h i() {
        return new C0060x(this);
    }

    public void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f383p0));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f384q0));
        printWriter.print(" mTag=");
        printWriter.println(this.f385r0);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f355H);
        printWriter.print(" mWho=");
        printWriter.print(this.f366X);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f378k0);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f372d0);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f373e0);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f375g0);
        printWriter.print(" mInLayout=");
        printWriter.println(this.h0);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f386s0);
        printWriter.print(" mDetached=");
        printWriter.print(this.t0);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f389w0);
        printWriter.print(" mHasMenu=");
        int i13 = 0;
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f387u0);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f349B0);
        if (this.f379l0 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f379l0);
        }
        if (this.f380m0 != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f380m0);
        }
        if (this.f382o0 != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f382o0);
        }
        if (this.f367Y != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f367Y);
        }
        if (this.f360L != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f360L);
        }
        if (this.f362M != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f362M);
        }
        if (this.f365Q != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f365Q);
        }
        C c6 = this.f368Z;
        if (c6 == null) {
            Y y2 = this.f379l0;
            if (y2 != null && (str2 = this.f369a0) != null) {
                c6 = y2.f457c.q(str2);
            } else {
                c6 = null;
            }
        }
        if (c6 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(c6);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f370b0);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        C0062z c0062z = this.f350C0;
        if (c0062z == null) {
            z3 = false;
        } else {
            z3 = c0062z.f638a;
        }
        printWriter.println(z3);
        C0062z c0062z2 = this.f350C0;
        if (c0062z2 == null) {
            i6 = 0;
        } else {
            i6 = c0062z2.f639b;
        }
        if (i6 != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            C0062z c0062z3 = this.f350C0;
            if (c0062z3 == null) {
                i12 = 0;
            } else {
                i12 = c0062z3.f639b;
            }
            printWriter.println(i12);
        }
        C0062z c0062z4 = this.f350C0;
        if (c0062z4 == null) {
            i7 = 0;
        } else {
            i7 = c0062z4.f640c;
        }
        if (i7 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            C0062z c0062z5 = this.f350C0;
            if (c0062z5 == null) {
                i11 = 0;
            } else {
                i11 = c0062z5.f640c;
            }
            printWriter.println(i11);
        }
        C0062z c0062z6 = this.f350C0;
        if (c0062z6 == null) {
            i8 = 0;
        } else {
            i8 = c0062z6.f641d;
        }
        if (i8 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            C0062z c0062z7 = this.f350C0;
            if (c0062z7 == null) {
                i10 = 0;
            } else {
                i10 = c0062z7.f641d;
            }
            printWriter.println(i10);
        }
        C0062z c0062z8 = this.f350C0;
        if (c0062z8 == null) {
            i9 = 0;
        } else {
            i9 = c0062z8.f642e;
        }
        if (i9 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            C0062z c0062z9 = this.f350C0;
            if (c0062z9 != null) {
                i13 = c0062z9.f642e;
            }
            printWriter.println(i13);
        }
        if (this.f391y0 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f391y0);
        }
        if (this.f392z0 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f392z0);
        }
        if (n() != null) {
            new io.sentry.internal.debugmeta.b(this, g()).x(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f381n0 + ":");
        this.f381n0.w(AbstractC0025m0.l(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B0.z, java.lang.Object] */
    public final C0062z k() {
        if (this.f350C0 == null) {
            ?? obj = new Object();
            Object obj2 = f347O0;
            obj.f644g = obj2;
            obj.f645h = obj2;
            obj.f646i = obj2;
            obj.j = 1.0f;
            obj.f647k = null;
            this.f350C0 = obj;
        }
        return this.f350C0;
    }

    public final H l() {
        G g6 = this.f380m0;
        if (g6 == null) {
            return null;
        }
        return g6.f399M;
    }

    public final Y m() {
        if (this.f380m0 != null) {
            return this.f381n0;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context n() {
        G g6 = this.f380m0;
        if (g6 == null) {
            return null;
        }
        return g6.f400Q;
    }

    public final int o() {
        EnumC0717o enumC0717o = this.f354G0;
        if (enumC0717o != EnumC0717o.INITIALIZED && this.f382o0 != null) {
            return Math.min(enumC0717o.ordinal(), this.f382o0.o());
        }
        return enumC0717o.ordinal();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f390x0 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        M().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f390x0 = true;
    }

    public final Y p() {
        Y y2 = this.f379l0;
        if (y2 != null) {
            return y2;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final Resources q() {
        return N().getResources();
    }

    public final void r() {
        this.f356H0 = new C0724w(this);
        this.f359K0 = new C0006d(this);
        ArrayList arrayList = this.f363M0;
        C0059w c0059w = this.f364N0;
        if (!arrayList.contains(c0059w)) {
            if (this.f355H >= 0) {
                c0059w.a();
            } else {
                arrayList.add(c0059w);
            }
        }
    }

    public final void s() {
        r();
        this.f353F0 = this.f366X;
        this.f366X = UUID.randomUUID().toString();
        this.f372d0 = false;
        this.f373e0 = false;
        this.f375g0 = false;
        this.h0 = false;
        this.f376i0 = false;
        this.f378k0 = 0;
        this.f379l0 = null;
        this.f381n0 = new Y();
        this.f380m0 = null;
        this.f383p0 = 0;
        this.f384q0 = 0;
        this.f385r0 = null;
        this.f386s0 = false;
        this.t0 = false;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, B0.U] */
    public final void startActivityForResult(Intent intent, int i6) {
        if (this.f380m0 != null) {
            Y p6 = p();
            if (p6.f441B != null) {
                String str = this.f366X;
                ?? obj = new Object();
                obj.f435H = str;
                obj.f436L = i6;
                p6.f444E.addLast(obj);
                p6.f441B.a(intent);
                return;
            }
            G g6 = p6.f475v;
            g6.getClass();
            G5.i.f("intent", intent);
            if (i6 == -1) {
                g6.f400Q.startActivity(intent, null);
                return;
            }
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final boolean t() {
        if (this.f380m0 != null && this.f372d0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(RecognitionOptions.ITF);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f366X);
        if (this.f383p0 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f383p0));
        }
        if (this.f385r0 != null) {
            sb.append(" tag=");
            sb.append(this.f385r0);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        boolean u6;
        if (!this.f386s0) {
            Y y2 = this.f379l0;
            if (y2 != null) {
                C c6 = this.f382o0;
                y2.getClass();
                if (c6 == null) {
                    u6 = false;
                } else {
                    u6 = c6.u();
                }
                if (u6) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean v() {
        if (this.f378k0 > 0) {
            return true;
        }
        return false;
    }

    public void w() {
        this.f390x0 = true;
    }

    public void x(int i6, int i7, Intent intent) {
        if (Y.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i6 + " resultCode: " + i7 + " data: " + intent);
        }
    }

    public void y(Context context) {
        H h6;
        this.f390x0 = true;
        G g6 = this.f380m0;
        if (g6 == null) {
            h6 = null;
        } else {
            h6 = g6.f399M;
        }
        if (h6 != null) {
            this.f390x0 = true;
        }
    }

    public void z(Bundle bundle) {
        Bundle bundle2;
        this.f390x0 = true;
        Bundle bundle3 = this.f360L;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.f381n0.V(bundle2);
            Y y2 = this.f381n0;
            y2.f446G = false;
            y2.f447H = false;
            y2.f453N.f510i = false;
            y2.u(1);
        }
        Y y6 = this.f381n0;
        if (y6.f474u >= 1) {
            return;
        }
        y6.f446G = false;
        y6.f447H = false;
        y6.f453N.f510i = false;
        y6.u(1);
    }
}
