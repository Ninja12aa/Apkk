package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.e;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f;
import androidx.fragment.app.w;
import androidx.fragment.app.x;
import androidx.lifecycle.i;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import com.google.maps.android.BuildConfig;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class n {
    private static boolean O = false;
    static boolean P = true;
    private androidx.activity.result.c A;
    private androidx.activity.result.c B;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private ArrayList I;
    private ArrayList J;
    private ArrayList K;
    private ArrayList L;
    private q M;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3625b;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f3627d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f3628e;

    /* renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f3630g;

    /* renamed from: l, reason: collision with root package name */
    private ArrayList f3635l;

    /* renamed from: r, reason: collision with root package name */
    private androidx.fragment.app.k f3641r;

    /* renamed from: s, reason: collision with root package name */
    private androidx.fragment.app.g f3642s;

    /* renamed from: t, reason: collision with root package name */
    private Fragment f3643t;

    /* renamed from: u, reason: collision with root package name */
    Fragment f3644u;

    /* renamed from: z, reason: collision with root package name */
    private androidx.activity.result.c f3649z;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f3624a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final v f3626c = new v();

    /* renamed from: f, reason: collision with root package name */
    private final androidx.fragment.app.l f3629f = new androidx.fragment.app.l(this);

    /* renamed from: h, reason: collision with root package name */
    private final androidx.activity.h f3631h = new c(false);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f3632i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    private final Map f3633j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k, reason: collision with root package name */
    private final Map f3634k = Collections.synchronizedMap(new HashMap());

    /* renamed from: m, reason: collision with root package name */
    private Map f3636m = Collections.synchronizedMap(new HashMap());

    /* renamed from: n, reason: collision with root package name */
    private final x.g f3637n = new d();

    /* renamed from: o, reason: collision with root package name */
    private final androidx.fragment.app.m f3638o = new androidx.fragment.app.m(this);

    /* renamed from: p, reason: collision with root package name */
    private final CopyOnWriteArrayList f3639p = new CopyOnWriteArrayList();

    /* renamed from: q, reason: collision with root package name */
    int f3640q = -1;

    /* renamed from: v, reason: collision with root package name */
    private androidx.fragment.app.j f3645v = null;

    /* renamed from: w, reason: collision with root package name */
    private androidx.fragment.app.j f3646w = new e();

    /* renamed from: x, reason: collision with root package name */
    private d0 f3647x = null;

    /* renamed from: y, reason: collision with root package name */
    private d0 f3648y = new f();
    ArrayDeque C = new ArrayDeque();
    private Runnable N = new g();

    class a implements androidx.activity.result.b {
        a() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.activity.result.a aVar) {
            m mVar = (m) n.this.C.pollFirst();
            if (mVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = mVar.f3664a;
            int i10 = mVar.f3665b;
            Fragment i11 = n.this.f3626c.i(str);
            if (i11 != null) {
                i11.onActivityResult(i10, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    class b implements androidx.activity.result.b {
        b() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            StringBuilder sb2;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            m mVar = (m) n.this.C.pollFirst();
            if (mVar == null) {
                sb2 = new StringBuilder();
                sb2.append("No permissions were requested for ");
                sb2.append(this);
            } else {
                String str = mVar.f3664a;
                int i11 = mVar.f3665b;
                Fragment i12 = n.this.f3626c.i(str);
                if (i12 != null) {
                    i12.onRequestPermissionsResult(i11, strArr, iArr);
                    return;
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("Permission request result delivered for unknown Fragment ");
                    sb2.append(str);
                }
            }
            Log.w("FragmentManager", sb2.toString());
        }
    }

    class c extends androidx.activity.h {
        c(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.h
        public void handleOnBackPressed() {
            n.this.B0();
        }
    }

    class d implements x.g {
        d() {
        }

        @Override // androidx.fragment.app.x.g
        public void a(Fragment fragment, androidx.core.os.e eVar) {
            if (eVar.c()) {
                return;
            }
            n.this.c1(fragment, eVar);
        }

        @Override // androidx.fragment.app.x.g
        public void b(Fragment fragment, androidx.core.os.e eVar) {
            n.this.f(fragment, eVar);
        }
    }

    class e extends androidx.fragment.app.j {
        e() {
        }

        @Override // androidx.fragment.app.j
        public Fragment instantiate(ClassLoader classLoader, String str) {
            return n.this.t0().b(n.this.t0().f(), str, null);
        }
    }

    class f implements d0 {
        f() {
        }

        @Override // androidx.fragment.app.d0
        public c0 a(ViewGroup viewGroup) {
            return new androidx.fragment.app.c(viewGroup);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.a0(true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3657a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3658b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f3659c;

        h(ViewGroup viewGroup, View view, Fragment fragment) {
            this.f3657a = viewGroup;
            this.f3658b = view;
            this.f3659c = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3657a.endViewTransition(this.f3658b);
            animator.removeListener(this);
            Fragment fragment = this.f3659c;
            View view = fragment.mView;
            if (view == null || !fragment.mHidden) {
                return;
            }
            view.setVisibility(8);
        }
    }

    class i implements r {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f3661a;

        i(Fragment fragment) {
            this.f3661a = fragment;
        }

        @Override // androidx.fragment.app.r
        public void a(n nVar, Fragment fragment) {
            this.f3661a.onAttachFragment(fragment);
        }
    }

    class j implements androidx.activity.result.b {
        j() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.activity.result.a aVar) {
            m mVar = (m) n.this.C.pollFirst();
            if (mVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = mVar.f3664a;
            int i10 = mVar.f3665b;
            Fragment i11 = n.this.f3626c.i(str);
            if (i11 != null) {
                i11.onActivityResult(i10, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    static class k extends e.a {
        k() {
        }

        @Override // e.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, androidx.activity.result.e eVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent a10 = eVar.a();
            if (a10 != null && (bundleExtra = a10.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                a10.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (a10.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    eVar = new e.b(eVar.d()).b(null).c(eVar.c(), eVar.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", eVar);
            if (n.F0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // e.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.a c(int i10, Intent intent) {
            return new androidx.activity.result.a(i10, intent);
        }
    }

    public static abstract class l {
        public void a(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void b(n nVar, Fragment fragment, Context context) {
        }

        public void c(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void d(n nVar, Fragment fragment) {
        }

        public void e(n nVar, Fragment fragment) {
        }

        public void f(n nVar, Fragment fragment) {
        }

        public void g(n nVar, Fragment fragment, Context context) {
        }

        public void h(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void i(n nVar, Fragment fragment) {
        }

        public void j(n nVar, Fragment fragment, Bundle bundle) {
        }

        public void k(n nVar, Fragment fragment) {
        }

        public void l(n nVar, Fragment fragment) {
        }

        public void m(n nVar, Fragment fragment, View view, Bundle bundle) {
        }

        public void n(n nVar, Fragment fragment) {
        }
    }

    static class m implements Parcelable {
        public static final Parcelable.Creator<m> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        String f3664a;

        /* renamed from: b, reason: collision with root package name */
        int f3665b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public m createFromParcel(Parcel parcel) {
                return new m(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public m[] newArray(int i10) {
                return new m[i10];
            }
        }

        m(Parcel parcel) {
            this.f3664a = parcel.readString();
            this.f3665b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f3664a);
            parcel.writeInt(this.f3665b);
        }

        m(String str, int i10) {
            this.f3664a = str;
            this.f3665b = i10;
        }
    }

    /* renamed from: androidx.fragment.app.n$n, reason: collision with other inner class name */
    interface InterfaceC0055n {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    private class o implements InterfaceC0055n {

        /* renamed from: a, reason: collision with root package name */
        final String f3666a;

        /* renamed from: b, reason: collision with root package name */
        final int f3667b;

        /* renamed from: c, reason: collision with root package name */
        final int f3668c;

        o(String str, int i10, int i11) {
            this.f3666a = str;
            this.f3667b = i10;
            this.f3668c = i11;
        }

        @Override // androidx.fragment.app.n.InterfaceC0055n
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = n.this.f3644u;
            if (fragment == null || this.f3667b >= 0 || this.f3666a != null || !fragment.getChildFragmentManager().X0()) {
                return n.this.Z0(arrayList, arrayList2, this.f3666a, this.f3667b, this.f3668c);
            }
            return false;
        }
    }

    static class p implements Fragment.l {

        /* renamed from: a, reason: collision with root package name */
        final boolean f3670a;

        /* renamed from: b, reason: collision with root package name */
        final androidx.fragment.app.a f3671b;

        /* renamed from: c, reason: collision with root package name */
        private int f3672c;

        p(androidx.fragment.app.a aVar, boolean z10) {
            this.f3670a = z10;
            this.f3671b = aVar;
        }

        @Override // androidx.fragment.app.Fragment.l
        public void a() {
            this.f3672c++;
        }

        @Override // androidx.fragment.app.Fragment.l
        public void b() {
            int i10 = this.f3672c - 1;
            this.f3672c = i10;
            if (i10 != 0) {
                return;
            }
            this.f3671b.f3485t.k1();
        }

        void c() {
            androidx.fragment.app.a aVar = this.f3671b;
            aVar.f3485t.t(aVar, this.f3670a, false, false);
        }

        void d() {
            boolean z10 = this.f3672c > 0;
            for (Fragment fragment : this.f3671b.f3485t.s0()) {
                fragment.setOnStartEnterTransitionListener(null);
                if (z10 && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            androidx.fragment.app.a aVar = this.f3671b;
            aVar.f3485t.t(aVar, this.f3670a, !z10, true);
        }

        public boolean e() {
            return this.f3672c == 0;
        }
    }

    static boolean F0(int i10) {
        return O || Log.isLoggable("FragmentManager", i10);
    }

    private boolean G0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.o();
    }

    private void L(Fragment fragment) {
        if (fragment == null || !fragment.equals(g0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private void O0(androidx.collection.b bVar) {
        int size = bVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            Fragment fragment = (Fragment) bVar.v(i10);
            if (!fragment.mAdded) {
                View requireView = fragment.requireView();
                fragment.mPostponedAlpha = requireView.getAlpha();
                requireView.setAlpha(0.0f);
            }
        }
    }

    private void S(int i10) {
        try {
            this.f3625b = true;
            this.f3626c.d(i10);
            Q0(i10, false);
            if (P) {
                Iterator it = r().iterator();
                while (it.hasNext()) {
                    ((c0) it.next()).j();
                }
            }
            this.f3625b = false;
            a0(true);
        } catch (Throwable th) {
            this.f3625b = false;
            throw th;
        }
    }

    private void V() {
        if (this.H) {
            this.H = false;
            r1();
        }
    }

    private void X() {
        if (P) {
            Iterator it = r().iterator();
            while (it.hasNext()) {
                ((c0) it.next()).j();
            }
        } else {
            if (this.f3636m.isEmpty()) {
                return;
            }
            for (Fragment fragment : this.f3636m.keySet()) {
                n(fragment);
                R0(fragment);
            }
        }
    }

    private boolean Y0(String str, int i10, int i11) {
        a0(false);
        Z(true);
        Fragment fragment = this.f3644u;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().X0()) {
            return true;
        }
        boolean Z0 = Z0(this.I, this.J, str, i10, i11);
        if (Z0) {
            this.f3625b = true;
            try {
                e1(this.I, this.J);
            } finally {
                q();
            }
        }
        t1();
        V();
        this.f3626c.b();
        return Z0;
    }

    private void Z(boolean z10) {
        if (this.f3625b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f3641r == null) {
            if (!this.G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f3641r.g().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            p();
        }
        if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
        this.f3625b = true;
        try {
            f0(null, null);
        } finally {
            this.f3625b = false;
        }
    }

    private int a1(ArrayList arrayList, ArrayList arrayList2, int i10, int i11, androidx.collection.b bVar) {
        int i12 = i11;
        for (int i13 = i11 - 1; i13 >= i10; i13--) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i13);
            boolean booleanValue = ((Boolean) arrayList2.get(i13)).booleanValue();
            if (aVar.G() && !aVar.E(arrayList, i13 + 1, i11)) {
                if (this.L == null) {
                    this.L = new ArrayList();
                }
                p pVar = new p(aVar, booleanValue);
                this.L.add(pVar);
                aVar.I(pVar);
                if (booleanValue) {
                    aVar.z();
                } else {
                    aVar.A(false);
                }
                i12--;
                if (i13 != i12) {
                    arrayList.remove(i13);
                    arrayList.add(i12, aVar);
                }
                d(bVar);
            }
        }
        return i12;
    }

    private static void c0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        while (i10 < i11) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                aVar.v(-1);
                aVar.A(i10 == i11 + (-1));
            } else {
                aVar.v(1);
                aVar.z();
            }
            i10++;
        }
    }

    private void d(androidx.collection.b bVar) {
        int i10 = this.f3640q;
        if (i10 < 1) {
            return;
        }
        int min = Math.min(i10, 5);
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment.mState < min) {
                S0(fragment, min);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    bVar.add(fragment);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0143  */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        ?? r12;
        boolean z10;
        int i12;
        int i13;
        ArrayList arrayList3;
        int i14;
        int i15;
        ArrayList arrayList4;
        int i16;
        boolean z11;
        int i17;
        boolean z12 = ((androidx.fragment.app.a) arrayList.get(i10)).f3735r;
        ArrayList arrayList5 = this.K;
        if (arrayList5 == null) {
            this.K = new ArrayList();
        } else {
            arrayList5.clear();
        }
        this.K.addAll(this.f3626c.n());
        Fragment x02 = x0();
        boolean z13 = false;
        for (int i18 = i10; i18 < i11; i18++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i18);
            x02 = !((Boolean) arrayList2.get(i18)).booleanValue() ? aVar.B(this.K, x02) : aVar.J(this.K, x02);
            z13 = z13 || aVar.f3726i;
        }
        this.K.clear();
        if (!z12 && this.f3640q >= 1) {
            if (!P) {
                r12 = 1;
                x.B(this.f3641r.f(), this.f3642s, arrayList, arrayList2, i10, i11, false, this.f3637n);
                c0(arrayList, arrayList2, i10, i11);
                if (P) {
                    if (z12) {
                        androidx.collection.b bVar = new androidx.collection.b();
                        d(bVar);
                        i14 = 1;
                        z10 = z12;
                        i12 = i11;
                        i13 = i10;
                        arrayList3 = arrayList2;
                        i15 = a1(arrayList, arrayList2, i10, i11, bVar);
                        O0(bVar);
                    } else {
                        z10 = z12;
                        i12 = i11;
                        i13 = i10;
                        arrayList3 = arrayList2;
                        i14 = 1;
                        i15 = i12;
                    }
                    if (i15 == i13 || !z10) {
                        arrayList4 = arrayList3;
                        i16 = i12;
                    } else {
                        if (this.f3640q >= i14) {
                            arrayList4 = arrayList3;
                            int i19 = i15;
                            i16 = i12;
                            z11 = true;
                            x.B(this.f3641r.f(), this.f3642s, arrayList, arrayList2, i10, i19, true, this.f3637n);
                        } else {
                            arrayList4 = arrayList3;
                            i16 = i12;
                            z11 = true;
                        }
                        Q0(this.f3640q, z11);
                    }
                } else {
                    boolean booleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
                    for (int i20 = i10; i20 < i11; i20++) {
                        androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i20);
                        if (booleanValue) {
                            for (int size = aVar2.f3720c.size() - r12; size >= 0; size--) {
                                Fragment fragment = ((w.a) aVar2.f3720c.get(size)).f3738b;
                                if (fragment != null) {
                                    v(fragment).m();
                                }
                            }
                        } else {
                            Iterator it = aVar2.f3720c.iterator();
                            while (it.hasNext()) {
                                Fragment fragment2 = ((w.a) it.next()).f3738b;
                                if (fragment2 != null) {
                                    v(fragment2).m();
                                }
                            }
                        }
                    }
                    Q0(this.f3640q, r12);
                    for (c0 c0Var : s(arrayList, i10, i11)) {
                        c0Var.r(booleanValue);
                        c0Var.p();
                        c0Var.g();
                    }
                    i16 = i11;
                    arrayList4 = arrayList2;
                }
                for (i17 = i10; i17 < i16; i17++) {
                    androidx.fragment.app.a aVar3 = (androidx.fragment.app.a) arrayList.get(i17);
                    if (((Boolean) arrayList4.get(i17)).booleanValue() && aVar3.f3487v >= 0) {
                        aVar3.f3487v = -1;
                    }
                    aVar3.H();
                }
                if (z13) {
                    return;
                }
                g1();
                return;
            }
            for (int i21 = i10; i21 < i11; i21++) {
                Iterator it2 = ((androidx.fragment.app.a) arrayList.get(i21)).f3720c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment3 = ((w.a) it2.next()).f3738b;
                    if (fragment3 != null && fragment3.mFragmentManager != null) {
                        this.f3626c.p(v(fragment3));
                    }
                }
            }
        }
        r12 = 1;
        c0(arrayList, arrayList2, i10, i11);
        if (P) {
        }
        while (i17 < i16) {
        }
        if (z13) {
        }
    }

    private void e1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        f0(arrayList, arrayList2);
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((androidx.fragment.app.a) arrayList.get(i10)).f3735r) {
                if (i11 != i10) {
                    d0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((androidx.fragment.app.a) arrayList.get(i11)).f3735r) {
                        i11++;
                    }
                }
                d0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            d0(arrayList, arrayList2, i11, size);
        }
    }

    private void f0(ArrayList arrayList, ArrayList arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList arrayList3 = this.L;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i10 = 0;
        while (i10 < size) {
            p pVar = (p) this.L.get(i10);
            if (arrayList == null || pVar.f3670a || (indexOf2 = arrayList.indexOf(pVar.f3671b)) == -1 || arrayList2 == null || !((Boolean) arrayList2.get(indexOf2)).booleanValue()) {
                if (pVar.e() || (arrayList != null && pVar.f3671b.E(arrayList, 0, arrayList.size()))) {
                    this.L.remove(i10);
                    i10--;
                    size--;
                    if (arrayList == null || pVar.f3670a || (indexOf = arrayList.indexOf(pVar.f3671b)) == -1 || arrayList2 == null || !((Boolean) arrayList2.get(indexOf)).booleanValue()) {
                        pVar.d();
                    }
                }
                i10++;
            } else {
                this.L.remove(i10);
                i10--;
                size--;
            }
            pVar.c();
            i10++;
        }
    }

    private void g1() {
        ArrayList arrayList = this.f3635l;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f3635l.get(0));
        throw null;
    }

    static int i1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 != 4099) {
            return i10 != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    private void k0() {
        if (P) {
            Iterator it = r().iterator();
            while (it.hasNext()) {
                ((c0) it.next()).k();
            }
        } else if (this.L != null) {
            while (!this.L.isEmpty()) {
                ((p) this.L.remove(0)).d();
            }
        }
    }

    private boolean l0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f3624a) {
            try {
                if (this.f3624a.isEmpty()) {
                    return false;
                }
                int size = this.f3624a.size();
                boolean z10 = false;
                for (int i10 = 0; i10 < size; i10++) {
                    z10 |= ((InterfaceC0055n) this.f3624a.get(i10)).a(arrayList, arrayList2);
                }
                this.f3624a.clear();
                this.f3641r.g().removeCallbacks(this.N);
                return z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(Fragment fragment) {
        HashSet hashSet = (HashSet) this.f3636m.get(fragment);
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((androidx.core.os.e) it.next()).a();
            }
            hashSet.clear();
            w(fragment);
            this.f3636m.remove(fragment);
        }
    }

    private q n0(Fragment fragment) {
        return this.M.e(fragment);
    }

    private void p() {
        if (K0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private ViewGroup p0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f3642s.d()) {
            View c10 = this.f3642s.c(fragment.mContainerId);
            if (c10 instanceof ViewGroup) {
                return (ViewGroup) c10;
            }
        }
        return null;
    }

    private void p1(Fragment fragment) {
        ViewGroup p02 = p0(fragment);
        if (p02 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (p02.getTag(f0.b.f27740c) == null) {
            p02.setTag(f0.b.f27740c, fragment);
        }
        ((Fragment) p02.getTag(f0.b.f27740c)).setPopDirection(fragment.getPopDirection());
    }

    private void q() {
        this.f3625b = false;
        this.J.clear();
        this.I.clear();
    }

    private Set r() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f3626c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((u) it.next()).k().mContainer;
            if (viewGroup != null) {
                hashSet.add(c0.o(viewGroup, y0()));
            }
        }
        return hashSet;
    }

    private void r1() {
        Iterator it = this.f3626c.k().iterator();
        while (it.hasNext()) {
            V0((u) it.next());
        }
    }

    private Set s(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator it = ((androidx.fragment.app.a) arrayList.get(i10)).f3720c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((w.a) it.next()).f3738b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(c0.n(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    private void t1() {
        synchronized (this.f3624a) {
            try {
                if (this.f3624a.isEmpty()) {
                    this.f3631h.setEnabled(m0() > 0 && I0(this.f3643t));
                } else {
                    this.f3631h.setEnabled(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void u(Fragment fragment) {
        Animator animator;
        if (fragment.mView != null) {
            f.d c10 = androidx.fragment.app.f.c(this.f3641r.f(), fragment, !fragment.mHidden, fragment.getPopDirection());
            if (c10 == null || (animator = c10.f3601b) == null) {
                if (c10 != null) {
                    fragment.mView.startAnimation(c10.f3600a);
                    c10.f3600a.start();
                }
                fragment.mView.setVisibility((!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8);
                if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                }
            } else {
                animator.setTarget(fragment.mView);
                if (!fragment.mHidden) {
                    fragment.mView.setVisibility(0);
                } else if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                } else {
                    ViewGroup viewGroup = fragment.mContainer;
                    View view = fragment.mView;
                    viewGroup.startViewTransition(view);
                    c10.f3601b.addListener(new h(viewGroup, view, fragment));
                }
                c10.f3601b.start();
            }
        }
        D0(fragment);
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    private void w(Fragment fragment) {
        fragment.performDestroyView();
        this.f3638o.n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.n(null);
        fragment.mInLayout = false;
    }

    static Fragment z0(View view) {
        Object tag = view.getTag(f0.b.f27738a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    void A(Configuration configuration) {
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    m0 A0(Fragment fragment) {
        return this.M.h(fragment);
    }

    boolean B(MenuItem menuItem) {
        if (this.f3640q < 1) {
            return false;
        }
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void B0() {
        a0(true);
        if (this.f3631h.isEnabled()) {
            X0();
        } else {
            this.f3630g.f();
        }
    }

    void C() {
        this.E = false;
        this.F = false;
        this.M.k(false);
        S(1);
    }

    void C0(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        p1(fragment);
    }

    boolean D(Menu menu, MenuInflater menuInflater) {
        if (this.f3640q < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null && H0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f3628e != null) {
            for (int i10 = 0; i10 < this.f3628e.size(); i10++) {
                Fragment fragment2 = (Fragment) this.f3628e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f3628e = arrayList;
        return z10;
    }

    void D0(Fragment fragment) {
        if (fragment.mAdded && G0(fragment)) {
            this.D = true;
        }
    }

    void E() {
        this.G = true;
        a0(true);
        X();
        S(-1);
        this.f3641r = null;
        this.f3642s = null;
        this.f3643t = null;
        if (this.f3630g != null) {
            this.f3631h.remove();
            this.f3630g = null;
        }
        androidx.activity.result.c cVar = this.f3649z;
        if (cVar != null) {
            cVar.c();
            this.A.c();
            this.B.c();
        }
    }

    public boolean E0() {
        return this.G;
    }

    void F() {
        S(1);
    }

    void G() {
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    void H(boolean z10) {
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
            }
        }
    }

    boolean H0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    void I(Fragment fragment) {
        Iterator it = this.f3639p.iterator();
        while (it.hasNext()) {
            ((r) it.next()).a(this, fragment);
        }
    }

    boolean I0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        n nVar = fragment.mFragmentManager;
        return fragment.equals(nVar.x0()) && I0(nVar.f3643t);
    }

    boolean J(MenuItem menuItem) {
        if (this.f3640q < 1) {
            return false;
        }
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    boolean J0(int i10) {
        return this.f3640q >= i10;
    }

    void K(Menu menu) {
        if (this.f3640q < 1) {
            return;
        }
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public boolean K0() {
        return this.E || this.F;
    }

    void L0(Fragment fragment, String[] strArr, int i10) {
        if (this.B == null) {
            this.f3641r.j(fragment, strArr, i10);
            return;
        }
        this.C.addLast(new m(fragment.mWho, i10));
        this.B.a(strArr);
    }

    void M() {
        S(5);
    }

    void M0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.f3649z == null) {
            this.f3641r.m(fragment, intent, i10, bundle);
            return;
        }
        this.C.addLast(new m(fragment.mWho, i10));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f3649z.a(intent);
    }

    void N(boolean z10) {
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
            }
        }
    }

    void N0(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        Intent intent2;
        if (this.A == null) {
            this.f3641r.n(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (F0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        androidx.activity.result.e a10 = new e.b(intentSender).b(intent2).c(i12, i11).a();
        this.C.addLast(new m(fragment.mWho, i10));
        if (F0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.A.a(a10);
    }

    boolean O(Menu menu) {
        boolean z10 = false;
        if (this.f3640q < 1) {
            return false;
        }
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null && H0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    void P() {
        t1();
        L(this.f3644u);
    }

    void P0(Fragment fragment) {
        if (!this.f3626c.c(fragment.mWho)) {
            if (F0(3)) {
                Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f3640q + "since it is not added to " + this);
                return;
            }
            return;
        }
        R0(fragment);
        View view = fragment.mView;
        if (view != null && fragment.mIsNewlyAdded && fragment.mContainer != null) {
            float f10 = fragment.mPostponedAlpha;
            if (f10 > 0.0f) {
                view.setAlpha(f10);
            }
            fragment.mPostponedAlpha = 0.0f;
            fragment.mIsNewlyAdded = false;
            f.d c10 = androidx.fragment.app.f.c(this.f3641r.f(), fragment, true, fragment.getPopDirection());
            if (c10 != null) {
                Animation animation = c10.f3600a;
                if (animation != null) {
                    fragment.mView.startAnimation(animation);
                } else {
                    c10.f3601b.setTarget(fragment.mView);
                    c10.f3601b.start();
                }
            }
        }
        if (fragment.mHiddenChanged) {
            u(fragment);
        }
    }

    void Q() {
        this.E = false;
        this.F = false;
        this.M.k(false);
        S(7);
    }

    void Q0(int i10, boolean z10) {
        androidx.fragment.app.k kVar;
        if (this.f3641r == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f3640q) {
            this.f3640q = i10;
            if (P) {
                this.f3626c.r();
            } else {
                Iterator it = this.f3626c.n().iterator();
                while (it.hasNext()) {
                    P0((Fragment) it.next());
                }
                for (u uVar : this.f3626c.k()) {
                    Fragment k10 = uVar.k();
                    if (!k10.mIsNewlyAdded) {
                        P0(k10);
                    }
                    if (k10.mRemoving && !k10.isInBackStack()) {
                        this.f3626c.q(uVar);
                    }
                }
            }
            r1();
            if (this.D && (kVar = this.f3641r) != null && this.f3640q == 7) {
                kVar.o();
                this.D = false;
            }
        }
    }

    void R() {
        this.E = false;
        this.F = false;
        this.M.k(false);
        S(5);
    }

    void R0(Fragment fragment) {
        S0(fragment, this.f3640q);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r2 != 5) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void S0(Fragment fragment, int i10) {
        ViewGroup viewGroup;
        u m10 = this.f3626c.m(fragment.mWho);
        int i11 = 1;
        if (m10 == null) {
            m10 = new u(this.f3638o, this.f3626c, fragment);
            m10.t(1);
        }
        if (fragment.mFromLayout && fragment.mInLayout && fragment.mState == 2) {
            i10 = Math.max(i10, 2);
        }
        int min = Math.min(i10, m10.d());
        int i12 = fragment.mState;
        if (i12 <= min) {
            if (i12 < min && !this.f3636m.isEmpty()) {
                n(fragment);
            }
            int i13 = fragment.mState;
            if (i13 != -1) {
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 4) {
                            }
                            if (min > 4) {
                                m10.u();
                            }
                            if (min > 5) {
                                m10.p();
                            }
                        }
                        if (min > 2) {
                            m10.a();
                        }
                        if (min > 4) {
                        }
                        if (min > 5) {
                        }
                    }
                    if (min > -1) {
                        m10.j();
                    }
                    if (min > 1) {
                        m10.f();
                    }
                    if (min > 2) {
                    }
                    if (min > 4) {
                    }
                    if (min > 5) {
                    }
                }
            } else if (min > -1) {
                m10.c();
            }
            if (min > 0) {
                m10.e();
            }
            if (min > -1) {
            }
            if (min > 1) {
            }
            if (min > 2) {
            }
            if (min > 4) {
            }
            if (min > 5) {
            }
        } else if (i12 > min) {
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 4) {
                            if (i12 != 5) {
                                if (i12 == 7) {
                                    if (min < 7) {
                                        m10.n();
                                    }
                                }
                            }
                            if (min < 5) {
                                m10.v();
                            }
                        }
                        if (min < 4) {
                            if (F0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mView != null && this.f3641r.k(fragment) && fragment.mSavedViewState == null) {
                                m10.s();
                            }
                        }
                    }
                    if (min < 2) {
                        View view = fragment.mView;
                        if (view != null && (viewGroup = fragment.mContainer) != null) {
                            viewGroup.endViewTransition(view);
                            fragment.mView.clearAnimation();
                            if (!fragment.isRemovingParent()) {
                                f.d c10 = (this.f3640q <= -1 || this.G || fragment.mView.getVisibility() != 0 || fragment.mPostponedAlpha < 0.0f) ? null : androidx.fragment.app.f.c(this.f3641r.f(), fragment, false, fragment.getPopDirection());
                                fragment.mPostponedAlpha = 0.0f;
                                ViewGroup viewGroup2 = fragment.mContainer;
                                View view2 = fragment.mView;
                                if (c10 != null) {
                                    androidx.fragment.app.f.a(fragment, c10, this.f3637n);
                                }
                                viewGroup2.removeView(view2);
                                if (F0(2)) {
                                    Log.v("FragmentManager", "Removing view " + view2 + " for fragment " + fragment + " from container " + viewGroup2);
                                }
                                if (viewGroup2 != fragment.mContainer) {
                                    return;
                                }
                            }
                        }
                        if (this.f3636m.get(fragment) == null) {
                            m10.h();
                        }
                    }
                }
                if (min < 1) {
                    if (this.f3636m.get(fragment) == null) {
                        m10.g();
                    }
                    if (i11 < 0) {
                        m10.i();
                    }
                    min = i11;
                }
            }
            i11 = min;
            if (i11 < 0) {
            }
            min = i11;
        }
        if (fragment.mState != min) {
            if (F0(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + min + " found " + fragment.mState);
            }
            fragment.mState = min;
        }
    }

    void T() {
        this.F = true;
        this.M.k(true);
        S(4);
    }

    void T0() {
        if (this.f3641r == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.M.k(false);
        for (Fragment fragment : this.f3626c.n()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    void U() {
        S(2);
    }

    void U0(androidx.fragment.app.h hVar) {
        View view;
        for (u uVar : this.f3626c.k()) {
            Fragment k10 = uVar.k();
            if (k10.mContainerId == hVar.getId() && (view = k10.mView) != null && view.getParent() == null) {
                k10.mContainer = hVar;
                uVar.b();
            }
        }
    }

    void V0(u uVar) {
        Fragment k10 = uVar.k();
        if (k10.mDeferStart) {
            if (this.f3625b) {
                this.H = true;
                return;
            }
            k10.mDeferStart = false;
            if (P) {
                uVar.m();
            } else {
                R0(k10);
            }
        }
    }

    public void W(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f3626c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f3628e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                Fragment fragment = (Fragment) this.f3628e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f3627d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f3627d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.x(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3632i.get());
        synchronized (this.f3624a) {
            try {
                int size3 = this.f3624a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        InterfaceC0055n interfaceC0055n = (InterfaceC0055n) this.f3624a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(interfaceC0055n);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3641r);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3642s);
        if (this.f3643t != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3643t);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3640q);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public void W0(int i10, int i11) {
        if (i10 >= 0) {
            Y(new o(null, i10, i11), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean X0() {
        return Y0(null, -1, 0);
    }

    void Y(InterfaceC0055n interfaceC0055n, boolean z10) {
        if (!z10) {
            if (this.f3641r == null) {
                if (!this.G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            p();
        }
        synchronized (this.f3624a) {
            try {
                if (this.f3641r == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f3624a.add(interfaceC0055n);
                    k1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean Z0(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        int i12;
        ArrayList arrayList3 = this.f3627d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i10 < 0 && (i11 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f3627d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i10 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f3627d.get(size2);
                    if ((str != null && str.equals(aVar.C())) || (i10 >= 0 && i10 == aVar.f3487v)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i11 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) this.f3627d.get(size2);
                        if (str == null || !str.equals(aVar2.C())) {
                            if (i10 < 0 || i10 != aVar2.f3487v) {
                                break;
                            }
                        }
                    }
                }
                i12 = size2;
            } else {
                i12 = -1;
            }
            if (i12 == this.f3627d.size() - 1) {
                return false;
            }
            for (int size3 = this.f3627d.size() - 1; size3 > i12; size3--) {
                arrayList.add(this.f3627d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    boolean a0(boolean z10) {
        Z(z10);
        boolean z11 = false;
        while (l0(this.I, this.J)) {
            z11 = true;
            this.f3625b = true;
            try {
                e1(this.I, this.J);
            } finally {
                q();
            }
        }
        t1();
        V();
        this.f3626c.b();
        return z11;
    }

    void b0(InterfaceC0055n interfaceC0055n, boolean z10) {
        if (z10 && (this.f3641r == null || this.G)) {
            return;
        }
        Z(z10);
        if (interfaceC0055n.a(this.I, this.J)) {
            this.f3625b = true;
            try {
                e1(this.I, this.J);
            } finally {
                q();
            }
        }
        t1();
        V();
        this.f3626c.b();
    }

    public void b1(l lVar, boolean z10) {
        this.f3638o.o(lVar, z10);
    }

    void c1(Fragment fragment, androidx.core.os.e eVar) {
        HashSet hashSet = (HashSet) this.f3636m.get(fragment);
        if (hashSet != null && hashSet.remove(eVar) && hashSet.isEmpty()) {
            this.f3636m.remove(fragment);
            if (fragment.mState < 5) {
                w(fragment);
                R0(fragment);
            }
        }
    }

    void d1(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z10 = !fragment.isInBackStack();
        if (!fragment.mDetached || z10) {
            this.f3626c.s(fragment);
            if (G0(fragment)) {
                this.D = true;
            }
            fragment.mRemoving = true;
            p1(fragment);
        }
    }

    void e(androidx.fragment.app.a aVar) {
        if (this.f3627d == null) {
            this.f3627d = new ArrayList();
        }
        this.f3627d.add(aVar);
    }

    public boolean e0() {
        boolean a02 = a0(true);
        k0();
        return a02;
    }

    void f(Fragment fragment, androidx.core.os.e eVar) {
        if (this.f3636m.get(fragment) == null) {
            this.f3636m.put(fragment, new HashSet());
        }
        ((HashSet) this.f3636m.get(fragment)).add(eVar);
    }

    void f1(Fragment fragment) {
        this.M.j(fragment);
    }

    u g(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        u v10 = v(fragment);
        fragment.mFragmentManager = this;
        this.f3626c.p(v10);
        if (!fragment.mDetached) {
            this.f3626c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (G0(fragment)) {
                this.D = true;
            }
        }
        return v10;
    }

    Fragment g0(String str) {
        return this.f3626c.f(str);
    }

    public void h(r rVar) {
        this.f3639p.add(rVar);
    }

    public Fragment h0(int i10) {
        return this.f3626c.g(i10);
    }

    void h1(Parcelable parcelable) {
        u uVar;
        if (parcelable == null) {
            return;
        }
        androidx.fragment.app.p pVar = (androidx.fragment.app.p) parcelable;
        if (pVar.f3673a == null) {
            return;
        }
        this.f3626c.t();
        Iterator it = pVar.f3673a.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            if (tVar != null) {
                Fragment d10 = this.M.d(tVar.f3695b);
                if (d10 != null) {
                    if (F0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + d10);
                    }
                    uVar = new u(this.f3638o, this.f3626c, d10, tVar);
                } else {
                    uVar = new u(this.f3638o, this.f3626c, this.f3641r.f().getClassLoader(), q0(), tVar);
                }
                Fragment k10 = uVar.k();
                k10.mFragmentManager = this;
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + k10.mWho + "): " + k10);
                }
                uVar.o(this.f3641r.f().getClassLoader());
                this.f3626c.p(uVar);
                uVar.t(this.f3640q);
            }
        }
        for (Fragment fragment : this.M.g()) {
            if (!this.f3626c.c(fragment.mWho)) {
                if (F0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + pVar.f3673a);
                }
                this.M.j(fragment);
                fragment.mFragmentManager = this;
                u uVar2 = new u(this.f3638o, this.f3626c, fragment);
                uVar2.t(1);
                uVar2.m();
                fragment.mRemoving = true;
                uVar2.m();
            }
        }
        this.f3626c.u(pVar.f3674b);
        if (pVar.f3675c != null) {
            this.f3627d = new ArrayList(pVar.f3675c.length);
            int i10 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = pVar.f3675c;
                if (i10 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.a a10 = bVarArr[i10].a(this);
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + a10.f3487v + "): " + a10);
                    PrintWriter printWriter = new PrintWriter(new b0("FragmentManager"));
                    a10.y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f3627d.add(a10);
                i10++;
            }
        } else {
            this.f3627d = null;
        }
        this.f3632i.set(pVar.f3676d);
        String str = pVar.f3677e;
        if (str != null) {
            Fragment g02 = g0(str);
            this.f3644u = g02;
            L(g02);
        }
        ArrayList arrayList = pVar.f3678f;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Bundle bundle = (Bundle) pVar.f3679g.get(i11);
                bundle.setClassLoader(this.f3641r.f().getClassLoader());
                this.f3633j.put(arrayList.get(i11), bundle);
            }
        }
        this.C = new ArrayDeque(pVar.f3680h);
    }

    void i(Fragment fragment) {
        this.M.b(fragment);
    }

    public Fragment i0(String str) {
        return this.f3626c.h(str);
    }

    int j() {
        return this.f3632i.getAndIncrement();
    }

    Fragment j0(String str) {
        return this.f3626c.i(str);
    }

    Parcelable j1() {
        int size;
        k0();
        X();
        a0(true);
        this.E = true;
        this.M.k(true);
        ArrayList v10 = this.f3626c.v();
        androidx.fragment.app.b[] bVarArr = null;
        if (v10.isEmpty()) {
            if (F0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList w10 = this.f3626c.w();
        ArrayList arrayList = this.f3627d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (int i10 = 0; i10 < size; i10++) {
                bVarArr[i10] = new androidx.fragment.app.b((androidx.fragment.app.a) this.f3627d.get(i10));
                if (F0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f3627d.get(i10));
                }
            }
        }
        androidx.fragment.app.p pVar = new androidx.fragment.app.p();
        pVar.f3673a = v10;
        pVar.f3674b = w10;
        pVar.f3675c = bVarArr;
        pVar.f3676d = this.f3632i.get();
        Fragment fragment = this.f3644u;
        if (fragment != null) {
            pVar.f3677e = fragment.mWho;
        }
        pVar.f3678f.addAll(this.f3633j.keySet());
        pVar.f3679g.addAll(this.f3633j.values());
        pVar.f3680h = new ArrayList(this.C);
        return pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void k(androidx.fragment.app.k kVar, androidx.fragment.app.g gVar, Fragment fragment) {
        r rVar;
        Object obj;
        String str;
        if (this.f3641r != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f3641r = kVar;
        this.f3642s = gVar;
        this.f3643t = fragment;
        if (fragment == null) {
            if (kVar instanceof r) {
                rVar = (r) kVar;
            }
            if (this.f3643t != null) {
                t1();
            }
            if (kVar instanceof androidx.activity.l) {
                androidx.activity.l lVar = (androidx.activity.l) kVar;
                OnBackPressedDispatcher onBackPressedDispatcher = lVar.getOnBackPressedDispatcher();
                this.f3630g = onBackPressedDispatcher;
                androidx.lifecycle.o oVar = lVar;
                if (fragment != null) {
                    oVar = fragment;
                }
                onBackPressedDispatcher.b(oVar, this.f3631h);
            }
            this.M = fragment == null ? fragment.mFragmentManager.n0(fragment) : kVar instanceof n0 ? q.f(((n0) kVar).getViewModelStore()) : new q(false);
            this.M.k(K0());
            this.f3626c.x(this.M);
            obj = this.f3641r;
            if (obj instanceof androidx.activity.result.d) {
                return;
            }
            ActivityResultRegistry activityResultRegistry = ((androidx.activity.result.d) obj).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f3649z = activityResultRegistry.j(str2 + "StartActivityForResult", new e.e(), new j());
            this.A = activityResultRegistry.j(str2 + "StartIntentSenderForResult", new k(), new a());
            this.B = activityResultRegistry.j(str2 + "RequestPermissions", new e.d(), new b());
            return;
        }
        rVar = new i(fragment);
        h(rVar);
        if (this.f3643t != null) {
        }
        if (kVar instanceof androidx.activity.l) {
        }
        this.M = fragment == null ? fragment.mFragmentManager.n0(fragment) : kVar instanceof n0 ? q.f(((n0) kVar).getViewModelStore()) : new q(false);
        this.M.k(K0());
        this.f3626c.x(this.M);
        obj = this.f3641r;
        if (obj instanceof androidx.activity.result.d) {
        }
    }

    void k1() {
        synchronized (this.f3624a) {
            try {
                ArrayList arrayList = this.L;
                boolean z10 = (arrayList == null || arrayList.isEmpty()) ? false : true;
                boolean z11 = this.f3624a.size() == 1;
                if (z10 || z11) {
                    this.f3641r.g().removeCallbacks(this.N);
                    this.f3641r.g().post(this.N);
                    t1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void l(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f3626c.a(fragment);
            if (F0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (G0(fragment)) {
                this.D = true;
            }
        }
    }

    void l1(Fragment fragment, boolean z10) {
        ViewGroup p02 = p0(fragment);
        if (p02 == null || !(p02 instanceof androidx.fragment.app.h)) {
            return;
        }
        ((androidx.fragment.app.h) p02).setDrawDisappearingViewsLast(!z10);
    }

    public w m() {
        return new androidx.fragment.app.a(this);
    }

    public int m0() {
        ArrayList arrayList = this.f3627d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public void m1(androidx.fragment.app.j jVar) {
        this.f3645v = jVar;
    }

    void n1(Fragment fragment, i.b bVar) {
        if (fragment.equals(g0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    boolean o() {
        boolean z10 = false;
        for (Fragment fragment : this.f3626c.l()) {
            if (fragment != null) {
                z10 = G0(fragment);
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    androidx.fragment.app.g o0() {
        return this.f3642s;
    }

    void o1(Fragment fragment) {
        if (fragment == null || (fragment.equals(g0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f3644u;
            this.f3644u = fragment;
            L(fragment2);
            L(this.f3644u);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public androidx.fragment.app.j q0() {
        androidx.fragment.app.j jVar = this.f3645v;
        if (jVar != null) {
            return jVar;
        }
        Fragment fragment = this.f3643t;
        return fragment != null ? fragment.mFragmentManager.q0() : this.f3646w;
    }

    void q1(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    v r0() {
        return this.f3626c;
    }

    public List s0() {
        return this.f3626c.n();
    }

    public void s1(l lVar) {
        this.f3638o.p(lVar);
    }

    void t(androidx.fragment.app.a aVar, boolean z10, boolean z11, boolean z12) {
        if (z10) {
            aVar.A(z12);
        } else {
            aVar.z();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z10));
        if (z11 && this.f3640q >= 1) {
            x.B(this.f3641r.f(), this.f3642s, arrayList, arrayList2, 0, 1, true, this.f3637n);
        }
        if (z12) {
            Q0(this.f3640q, true);
        }
        for (Fragment fragment : this.f3626c.l()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && aVar.D(fragment.mContainerId)) {
                float f10 = fragment.mPostponedAlpha;
                if (f10 > 0.0f) {
                    fragment.mView.setAlpha(f10);
                }
                if (z12) {
                    fragment.mPostponedAlpha = 0.0f;
                } else {
                    fragment.mPostponedAlpha = -1.0f;
                    fragment.mIsNewlyAdded = false;
                }
            }
        }
    }

    androidx.fragment.app.k t0() {
        return this.f3641r;
    }

    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f3643t;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            obj = this.f3643t;
        } else {
            androidx.fragment.app.k kVar = this.f3641r;
            if (kVar == null) {
                sb2.append(BuildConfig.TRAVIS);
                sb2.append("}}");
                return sb2.toString();
            }
            sb2.append(kVar.getClass().getSimpleName());
            sb2.append("{");
            obj = this.f3641r;
        }
        sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        sb2.append("}");
        sb2.append("}}");
        return sb2.toString();
    }

    LayoutInflater.Factory2 u0() {
        return this.f3629f;
    }

    u v(Fragment fragment) {
        u m10 = this.f3626c.m(fragment.mWho);
        if (m10 != null) {
            return m10;
        }
        u uVar = new u(this.f3638o, this.f3626c, fragment);
        uVar.o(this.f3641r.f().getClassLoader());
        uVar.t(this.f3640q);
        return uVar;
    }

    androidx.fragment.app.m v0() {
        return this.f3638o;
    }

    Fragment w0() {
        return this.f3643t;
    }

    void x(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (F0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f3626c.s(fragment);
            if (G0(fragment)) {
                this.D = true;
            }
            p1(fragment);
        }
    }

    public Fragment x0() {
        return this.f3644u;
    }

    void y() {
        this.E = false;
        this.F = false;
        this.M.k(false);
        S(4);
    }

    d0 y0() {
        d0 d0Var = this.f3647x;
        if (d0Var != null) {
            return d0Var;
        }
        Fragment fragment = this.f3643t;
        return fragment != null ? fragment.mFragmentManager.y0() : this.f3648y;
    }

    void z() {
        this.E = false;
        this.F = false;
        this.M.k(false);
        S(0);
    }
}
