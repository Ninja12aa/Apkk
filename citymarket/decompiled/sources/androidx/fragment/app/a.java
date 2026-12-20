package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.fragment.app.w;
import androidx.lifecycle.i;
import java.io.PrintWriter;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class a extends w implements n.InterfaceC0055n {

    /* renamed from: t, reason: collision with root package name */
    final n f3485t;

    /* renamed from: u, reason: collision with root package name */
    boolean f3486u;

    /* renamed from: v, reason: collision with root package name */
    int f3487v;

    a(n nVar) {
        super(nVar.q0(), nVar.t0() != null ? nVar.t0().f().getClassLoader() : null);
        this.f3487v = -1;
        this.f3485t = nVar;
    }

    private static boolean F(w.a aVar) {
        Fragment fragment = aVar.f3738b;
        return (fragment == null || !fragment.mAdded || fragment.mView == null || fragment.mDetached || fragment.mHidden || !fragment.isPostponed()) ? false : true;
    }

    void A(boolean z10) {
        for (int size = this.f3720c.size() - 1; size >= 0; size--) {
            w.a aVar = (w.a) this.f3720c.get(size);
            Fragment fragment = aVar.f3738b;
            if (fragment != null) {
                fragment.setPopDirection(true);
                fragment.setNextTransition(n.i1(this.f3725h));
                fragment.setSharedElementNames(this.f3734q, this.f3733p);
            }
            switch (aVar.f3737a) {
                case 1:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.l1(fragment, true);
                    this.f3485t.d1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3737a);
                case 3:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.g(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.q1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.l1(fragment, true);
                    this.f3485t.C0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.l(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.l1(fragment, true);
                    this.f3485t.x(fragment);
                    break;
                case 8:
                    this.f3485t.o1(null);
                    break;
                case 9:
                    this.f3485t.o1(fragment);
                    break;
                case 10:
                    this.f3485t.n1(fragment, aVar.f3743g);
                    break;
            }
            if (!this.f3735r && aVar.f3737a != 3 && fragment != null && !n.P) {
                this.f3485t.P0(fragment);
            }
        }
        if (this.f3735r || !z10 || n.P) {
            return;
        }
        n nVar = this.f3485t;
        nVar.Q0(nVar.f3640q, true);
    }

    Fragment B(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f3720c.size()) {
            w.a aVar = (w.a) this.f3720c.get(i10);
            int i11 = aVar.f3737a;
            if (i11 != 1) {
                if (i11 == 2) {
                    Fragment fragment3 = aVar.f3738b;
                    int i12 = fragment3.mContainerId;
                    boolean z10 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = (Fragment) arrayList.get(size);
                        if (fragment4.mContainerId == i12) {
                            if (fragment4 == fragment3) {
                                z10 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f3720c.add(i10, new w.a(9, fragment4));
                                    i10++;
                                    fragment2 = null;
                                }
                                w.a aVar2 = new w.a(3, fragment4);
                                aVar2.f3739c = aVar.f3739c;
                                aVar2.f3741e = aVar.f3741e;
                                aVar2.f3740d = aVar.f3740d;
                                aVar2.f3742f = aVar.f3742f;
                                this.f3720c.add(i10, aVar2);
                                arrayList.remove(fragment4);
                                i10++;
                            }
                        }
                    }
                    if (z10) {
                        this.f3720c.remove(i10);
                        i10--;
                    } else {
                        aVar.f3737a = 1;
                        arrayList.add(fragment3);
                    }
                } else if (i11 == 3 || i11 == 6) {
                    arrayList.remove(aVar.f3738b);
                    Fragment fragment5 = aVar.f3738b;
                    if (fragment5 == fragment2) {
                        this.f3720c.add(i10, new w.a(9, fragment5));
                        i10++;
                        fragment2 = null;
                    }
                } else if (i11 != 7) {
                    if (i11 == 8) {
                        this.f3720c.add(i10, new w.a(9, fragment2));
                        i10++;
                        fragment2 = aVar.f3738b;
                    }
                }
                i10++;
            }
            arrayList.add(aVar.f3738b);
            i10++;
        }
        return fragment2;
    }

    public String C() {
        return this.f3728k;
    }

    boolean D(int i10) {
        int size = this.f3720c.size();
        for (int i11 = 0; i11 < size; i11++) {
            Fragment fragment = ((w.a) this.f3720c.get(i11)).f3738b;
            int i12 = fragment != null ? fragment.mContainerId : 0;
            if (i12 != 0 && i12 == i10) {
                return true;
            }
        }
        return false;
    }

    boolean E(ArrayList arrayList, int i10, int i11) {
        if (i11 == i10) {
            return false;
        }
        int size = this.f3720c.size();
        int i12 = -1;
        for (int i13 = 0; i13 < size; i13++) {
            Fragment fragment = ((w.a) this.f3720c.get(i13)).f3738b;
            int i14 = fragment != null ? fragment.mContainerId : 0;
            if (i14 != 0 && i14 != i12) {
                for (int i15 = i10; i15 < i11; i15++) {
                    a aVar = (a) arrayList.get(i15);
                    int size2 = aVar.f3720c.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        Fragment fragment2 = ((w.a) aVar.f3720c.get(i16)).f3738b;
                        if ((fragment2 != null ? fragment2.mContainerId : 0) == i14) {
                            return true;
                        }
                    }
                }
                i12 = i14;
            }
        }
        return false;
    }

    boolean G() {
        for (int i10 = 0; i10 < this.f3720c.size(); i10++) {
            if (F((w.a) this.f3720c.get(i10))) {
                return true;
            }
        }
        return false;
    }

    public void H() {
        if (this.f3736s != null) {
            for (int i10 = 0; i10 < this.f3736s.size(); i10++) {
                ((Runnable) this.f3736s.get(i10)).run();
            }
            this.f3736s = null;
        }
    }

    void I(Fragment.l lVar) {
        for (int i10 = 0; i10 < this.f3720c.size(); i10++) {
            w.a aVar = (w.a) this.f3720c.get(i10);
            if (F(aVar)) {
                aVar.f3738b.setOnStartEnterTransitionListener(lVar);
            }
        }
    }

    Fragment J(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f3720c.size() - 1; size >= 0; size--) {
            w.a aVar = (w.a) this.f3720c.get(size);
            int i10 = aVar.f3737a;
            if (i10 != 1) {
                if (i10 != 3) {
                    switch (i10) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f3738b;
                            break;
                        case 10:
                            aVar.f3744h = aVar.f3743g;
                            break;
                    }
                }
                arrayList.add(aVar.f3738b);
            }
            arrayList.remove(aVar.f3738b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.n.InterfaceC0055n
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (n.F0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f3726i) {
            return true;
        }
        this.f3485t.e(this);
        return true;
    }

    @Override // androidx.fragment.app.w
    public int h() {
        return w(false);
    }

    @Override // androidx.fragment.app.w
    public int i() {
        return w(true);
    }

    @Override // androidx.fragment.app.w
    public void j() {
        m();
        this.f3485t.b0(this, false);
    }

    @Override // androidx.fragment.app.w
    public void k() {
        m();
        this.f3485t.b0(this, true);
    }

    @Override // androidx.fragment.app.w
    public w l(Fragment fragment) {
        n nVar = fragment.mFragmentManager;
        if (nVar == null || nVar == this.f3485t) {
            return super.l(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.w
    void n(int i10, Fragment fragment, String str, int i11) {
        super.n(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f3485t;
    }

    @Override // androidx.fragment.app.w
    public w o(Fragment fragment) {
        n nVar = fragment.mFragmentManager;
        if (nVar == null || nVar == this.f3485t) {
            return super.o(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.w
    public w t(Fragment fragment, i.b bVar) {
        if (fragment.mFragmentManager != this.f3485t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f3485t);
        }
        if (bVar == i.b.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar != i.b.DESTROYED) {
            return super.t(fragment, bVar);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3487v >= 0) {
            sb2.append(" #");
            sb2.append(this.f3487v);
        }
        if (this.f3728k != null) {
            sb2.append(" ");
            sb2.append(this.f3728k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    void v(int i10) {
        if (this.f3726i) {
            if (n.F0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f3720c.size();
            for (int i11 = 0; i11 < size; i11++) {
                w.a aVar = (w.a) this.f3720c.get(i11);
                Fragment fragment = aVar.f3738b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (n.F0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f3738b + " to " + aVar.f3738b.mBackStackNesting);
                    }
                }
            }
        }
    }

    int w(boolean z10) {
        if (this.f3486u) {
            throw new IllegalStateException("commit already called");
        }
        if (n.F0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new b0("FragmentManager"));
            x("  ", printWriter);
            printWriter.close();
        }
        this.f3486u = true;
        this.f3487v = this.f3726i ? this.f3485t.j() : -1;
        this.f3485t.Y(this, z10);
        return this.f3487v;
    }

    public void x(String str, PrintWriter printWriter) {
        y(str, printWriter, true);
    }

    public void y(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3728k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3487v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3486u);
            if (this.f3725h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3725h));
            }
            if (this.f3721d != 0 || this.f3722e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3721d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3722e));
            }
            if (this.f3723f != 0 || this.f3724g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3723f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3724g));
            }
            if (this.f3729l != 0 || this.f3730m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3729l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3730m);
            }
            if (this.f3731n != 0 || this.f3732o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3731n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3732o);
            }
        }
        if (this.f3720c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f3720c.size();
        for (int i10 = 0; i10 < size; i10++) {
            w.a aVar = (w.a) this.f3720c.get(i10);
            switch (aVar.f3737a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f3737a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f3738b);
            if (z10) {
                if (aVar.f3739c != 0 || aVar.f3740d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f3739c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f3740d));
                }
                if (aVar.f3741e != 0 || aVar.f3742f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f3741e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f3742f));
                }
            }
        }
    }

    void z() {
        int size = this.f3720c.size();
        for (int i10 = 0; i10 < size; i10++) {
            w.a aVar = (w.a) this.f3720c.get(i10);
            Fragment fragment = aVar.f3738b;
            if (fragment != null) {
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f3725h);
                fragment.setSharedElementNames(this.f3733p, this.f3734q);
            }
            switch (aVar.f3737a) {
                case 1:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.l1(fragment, false);
                    this.f3485t.g(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3737a);
                case 3:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.d1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.C0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.l1(fragment, false);
                    this.f3485t.q1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.x(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3739c, aVar.f3740d, aVar.f3741e, aVar.f3742f);
                    this.f3485t.l1(fragment, false);
                    this.f3485t.l(fragment);
                    break;
                case 8:
                    this.f3485t.o1(fragment);
                    break;
                case 9:
                    this.f3485t.o1(null);
                    break;
                case 10:
                    this.f3485t.n1(fragment, aVar.f3744h);
                    break;
            }
            if (!this.f3735r && aVar.f3737a != 1 && fragment != null && !n.P) {
                this.f3485t.P0(fragment);
            }
        }
        if (this.f3735r || n.P) {
            return;
        }
        n nVar = this.f3485t;
        nVar.Q0(nVar.f3640q, true);
    }
}
