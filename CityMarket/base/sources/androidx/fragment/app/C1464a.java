package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1464a extends B implements t.n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t f14984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f14985r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14986s;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1464a(@NonNull C1464a c1464a) {
        C1477n c1477nI = c1464a.f14984q.I();
        o<?> oVar = c1464a.f14984q.f15173x;
        super(c1477nI, oVar != null ? oVar.f15114b.getClassLoader() : null, c1464a);
        this.f14986s = -1;
        this.f14984q = c1464a.f14984q;
        this.f14985r = c1464a.f14985r;
        this.f14986s = c1464a.f14986s;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1464a(@NonNull t tVar) {
        C1477n c1477nI = tVar.I();
        o<?> oVar = tVar.f15173x;
        super(c1477nI, oVar != null ? oVar.f15114b.getClassLoader() : null);
        this.f14986s = -1;
        this.f14984q = tVar;
    }

    @Override // androidx.fragment.app.t.n
    public final boolean a(@NonNull ArrayList<C1464a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f14906g) {
            return true;
        }
        this.f14984q.f15153d.add(this);
        return true;
    }

    @Override // androidx.fragment.app.B
    public final void c(int i10, ComponentCallbacksC1470g componentCallbacksC1470g, String str, int i11) {
        super.c(i10, componentCallbacksC1470g, str, i11);
        componentCallbacksC1470g.mFragmentManager = this.f14984q;
    }

    public final void d(int i10) {
        if (this.f14906g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            ArrayList<B.a> arrayList = this.f14900a;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                B.a aVar = arrayList.get(i11);
                ComponentCallbacksC1470g componentCallbacksC1470g = aVar.f14917b;
                if (componentCallbacksC1470g != null) {
                    componentCallbacksC1470g.mBackStackNesting += i10;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f14917b + " to " + aVar.f14917b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final void e() {
        ArrayList<B.a> arrayList = this.f14900a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            B.a aVar = arrayList.get(size);
            if (aVar.f14918c) {
                if (aVar.f14916a == 8) {
                    aVar.f14918c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i10 = aVar.f14917b.mContainerId;
                    aVar.f14916a = 2;
                    aVar.f14918c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        B.a aVar2 = arrayList.get(i11);
                        if (aVar2.f14918c && aVar2.f14917b.mContainerId == i10) {
                            arrayList.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int f(boolean z10, boolean z11) {
        if (this.f14985r) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new K("FragmentManager"));
            g("  ", printWriter, true);
            printWriter.close();
        }
        this.f14985r = true;
        boolean z12 = this.f14906g;
        t tVar = this.f14984q;
        if (z12) {
            this.f14986s = tVar.f15160k.getAndIncrement();
        } else {
            this.f14986s = -1;
        }
        if (z11) {
            tVar.y(this, z10);
        }
        return this.f14986s;
    }

    public final void g(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f14907h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f14986s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f14985r);
            if (this.f14905f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f14905f));
            }
            if (this.f14901b != 0 || this.f14902c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f14901b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f14902c));
            }
            if (this.f14903d != 0 || this.f14904e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f14903d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f14904e));
            }
            if (this.f14908i != 0 || this.f14909j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f14908i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f14909j);
            }
            if (this.f14910k != 0 || this.f14911l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f14910k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f14911l);
            }
        }
        ArrayList<B.a> arrayList = this.f14900a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            B.a aVar = arrayList.get(i10);
            switch (aVar.f14916a) {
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
                    str2 = "cmd=" + aVar.f14916a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f14917b);
            if (z10) {
                if (aVar.f14919d != 0 || aVar.f14920e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f14919d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f14920e));
                }
                if (aVar.f14921f != 0 || aVar.f14922g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f14921f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f14922g));
                }
            }
        }
    }

    @NonNull
    public final void h(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        t tVar = componentCallbacksC1470g.mFragmentManager;
        if (tVar == null || tVar == this.f14984q) {
            b(new B.a(3, componentCallbacksC1470g));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC1470g.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f14986s >= 0) {
            sb2.append(" #");
            sb2.append(this.f14986s);
        }
        if (this.f14907h != null) {
            sb2.append(" ");
            sb2.append(this.f14907h);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
