package androidx.fragment.app;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import j$.util.Objects;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a extends h0 implements FragmentManager.BackStackEntry, FragmentManager.OpGenerator {

    /* renamed from: t, reason: collision with root package name */
    final FragmentManager f3493t;

    /* renamed from: u, reason: collision with root package name */
    boolean f3494u;

    /* renamed from: v, reason: collision with root package name */
    int f3495v;

    /* renamed from: w, reason: collision with root package name */
    boolean f3496w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(FragmentManager fragmentManager) {
        super(r0, r1);
        ClassLoader classLoader;
        u v02 = fragmentManager.v0();
        if (fragmentManager.x0() != null) {
            classLoader = fragmentManager.x0().f().getClassLoader();
        } else {
            classLoader = null;
        }
        this.f3495v = -1;
        this.f3496w = false;
        this.f3493t = fragmentManager;
    }

    public void A() {
        if (this.f3557s != null) {
            for (int i6 = 0; i6 < this.f3557s.size(); i6++) {
                ((Runnable) this.f3557s.get(i6)).run();
            }
            this.f3557s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment B(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f3541c.size() - 1; size >= 0; size--) {
            h0.a aVar = (h0.a) this.f3541c.get(size);
            int i6 = aVar.f3558a;
            if (i6 != 1) {
                if (i6 != 3) {
                    switch (i6) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f3559b;
                            break;
                        case 10:
                            aVar.f3566i = aVar.f3565h;
                            break;
                    }
                }
                arrayList.add(aVar.f3559b);
            }
            arrayList.remove(aVar.f3559b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.OpGenerator
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.K0(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f3547i) {
            this.f3493t.i(this);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.h0
    public int h() {
        return t(false);
    }

    @Override // androidx.fragment.app.h0
    public int i() {
        return t(true);
    }

    @Override // androidx.fragment.app.h0
    public void j() {
        l();
        this.f3493t.d0(this, false);
    }

    @Override // androidx.fragment.app.h0
    public void k() {
        l();
        this.f3493t.d0(this, true);
    }

    @Override // androidx.fragment.app.h0
    void m(int i6, Fragment fragment, String str, int i7) {
        super.m(i6, fragment, str, i7);
        fragment.mFragmentManager = this.f3493t;
    }

    @Override // androidx.fragment.app.h0
    public h0 n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager != null && fragmentManager != this.f3493t) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        return super.n(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i6) {
        if (this.f3547i) {
            if (FragmentManager.K0(2)) {
                toString();
            }
            int size = this.f3541c.size();
            for (int i7 = 0; i7 < size; i7++) {
                h0.a aVar = (h0.a) this.f3541c.get(i7);
                Fragment fragment = aVar.f3559b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i6;
                    if (FragmentManager.K0(2)) {
                        Objects.toString(aVar.f3559b);
                        int i8 = aVar.f3559b.mBackStackNesting;
                    }
                }
            }
        }
    }

    int t(boolean z6) {
        if (!this.f3494u) {
            if (FragmentManager.K0(2)) {
                toString();
                PrintWriter printWriter = new PrintWriter(new m0("FragmentManager"));
                u("  ", printWriter);
                printWriter.close();
            }
            this.f3494u = true;
            if (this.f3547i) {
                this.f3495v = this.f3493t.m();
            } else {
                this.f3495v = -1;
            }
            this.f3493t.a0(this, z6);
            return this.f3495v;
        }
        throw new IllegalStateException("commit already called");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3495v >= 0) {
            sb.append(" #");
            sb.append(this.f3495v);
        }
        if (this.f3549k != null) {
            sb.append(" ");
            sb.append(this.f3549k);
        }
        sb.append("}");
        return sb.toString();
    }

    public void u(String str, PrintWriter printWriter) {
        v(str, printWriter, true);
    }

    public void v(String str, PrintWriter printWriter, boolean z6) {
        String str2;
        if (z6) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3549k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3495v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3494u);
            if (this.f3546h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3546h));
            }
            if (this.f3542d != 0 || this.f3543e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3542d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3543e));
            }
            if (this.f3544f != 0 || this.f3545g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3544f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3545g));
            }
            if (this.f3550l != 0 || this.f3551m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3550l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3551m);
            }
            if (this.f3552n != 0 || this.f3553o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3552n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3553o);
            }
        }
        if (!this.f3541c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f3541c.size();
            for (int i6 = 0; i6 < size; i6++) {
                h0.a aVar = (h0.a) this.f3541c.get(i6);
                switch (aVar.f3558a) {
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
                        str2 = "cmd=" + aVar.f3558a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(aVar.f3559b);
                if (z6) {
                    if (aVar.f3561d != 0 || aVar.f3562e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f3561d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f3562e));
                    }
                    if (aVar.f3563f != 0 || aVar.f3564g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f3563f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f3564g));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        int size = this.f3541c.size();
        for (int i6 = 0; i6 < size; i6++) {
            h0.a aVar = (h0.a) this.f3541c.get(i6);
            Fragment fragment = aVar.f3559b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f3496w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f3546h);
                fragment.setSharedElementNames(this.f3554p, this.f3555q);
            }
            switch (aVar.f3558a) {
                case 1:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.o1(fragment, false);
                    this.f3493t.j(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3558a);
                case 3:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.g1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.H0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.o1(fragment, false);
                    this.f3493t.s1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.y(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.o1(fragment, false);
                    this.f3493t.o(fragment);
                    break;
                case 8:
                    this.f3493t.q1(fragment);
                    break;
                case 9:
                    this.f3493t.q1(null);
                    break;
                case 10:
                    this.f3493t.p1(fragment, aVar.f3566i);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        for (int size = this.f3541c.size() - 1; size >= 0; size--) {
            h0.a aVar = (h0.a) this.f3541c.get(size);
            Fragment fragment = aVar.f3559b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f3496w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.l1(this.f3546h));
                fragment.setSharedElementNames(this.f3555q, this.f3554p);
            }
            switch (aVar.f3558a) {
                case 1:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.o1(fragment, true);
                    this.f3493t.g1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3558a);
                case 3:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.s1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.o1(fragment, true);
                    this.f3493t.H0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.o(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3561d, aVar.f3562e, aVar.f3563f, aVar.f3564g);
                    this.f3493t.o1(fragment, true);
                    this.f3493t.y(fragment);
                    break;
                case 8:
                    this.f3493t.q1(null);
                    break;
                case 9:
                    this.f3493t.q1(fragment);
                    break;
                case 10:
                    this.f3493t.p1(fragment, aVar.f3565h);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment y(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i6 = 0;
        while (i6 < this.f3541c.size()) {
            h0.a aVar = (h0.a) this.f3541c.get(i6);
            int i7 = aVar.f3558a;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3 && i7 != 6) {
                        if (i7 != 7) {
                            if (i7 == 8) {
                                this.f3541c.add(i6, new h0.a(9, fragment2, true));
                                aVar.f3560c = true;
                                i6++;
                                fragment2 = aVar.f3559b;
                            }
                        }
                    } else {
                        arrayList.remove(aVar.f3559b);
                        Fragment fragment3 = aVar.f3559b;
                        if (fragment3 == fragment2) {
                            this.f3541c.add(i6, new h0.a(9, fragment3));
                            i6++;
                            fragment2 = null;
                        }
                    }
                } else {
                    Fragment fragment4 = aVar.f3559b;
                    int i8 = fragment4.mContainerId;
                    boolean z6 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment5 = (Fragment) arrayList.get(size);
                        if (fragment5.mContainerId == i8) {
                            if (fragment5 == fragment4) {
                                z6 = true;
                            } else {
                                if (fragment5 == fragment2) {
                                    this.f3541c.add(i6, new h0.a(9, fragment5, true));
                                    i6++;
                                    fragment2 = null;
                                }
                                h0.a aVar2 = new h0.a(3, fragment5, true);
                                aVar2.f3561d = aVar.f3561d;
                                aVar2.f3563f = aVar.f3563f;
                                aVar2.f3562e = aVar.f3562e;
                                aVar2.f3564g = aVar.f3564g;
                                this.f3541c.add(i6, aVar2);
                                arrayList.remove(fragment5);
                                i6++;
                            }
                        }
                    }
                    if (z6) {
                        this.f3541c.remove(i6);
                        i6--;
                    } else {
                        aVar.f3558a = 1;
                        aVar.f3560c = true;
                        arrayList.add(fragment4);
                    }
                }
                i6++;
            }
            arrayList.add(aVar.f3559b);
            i6++;
        }
        return fragment2;
    }

    public String z() {
        return this.f3549k;
    }
}
