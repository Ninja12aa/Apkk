package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import u.AbstractC1781v;

/* renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0643a implements InterfaceC0656g0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5895a;

    /* renamed from: b, reason: collision with root package name */
    public int f5896b;

    /* renamed from: c, reason: collision with root package name */
    public int f5897c;

    /* renamed from: d, reason: collision with root package name */
    public int f5898d;

    /* renamed from: e, reason: collision with root package name */
    public int f5899e;

    /* renamed from: f, reason: collision with root package name */
    public int f5900f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5901g;

    /* renamed from: h, reason: collision with root package name */
    public String f5902h;

    /* renamed from: i, reason: collision with root package name */
    public int f5903i;
    public CharSequence j;

    /* renamed from: k, reason: collision with root package name */
    public int f5904k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f5905l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f5906m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f5907n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5908o;

    /* renamed from: p, reason: collision with root package name */
    public final j0 f5909p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5910q;

    /* renamed from: r, reason: collision with root package name */
    public int f5911r;

    public C0643a(j0 j0Var) {
        j0Var.G();
        T t3 = j0Var.f5990v;
        if (t3 != null) {
            t3.f5883T.getClassLoader();
        }
        this.f5895a = new ArrayList();
        this.f5908o = false;
        this.f5911r = -1;
        this.f5909p = j0Var;
    }

    @Override // androidx.fragment.app.InterfaceC0656g0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (j0.J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f5901g) {
            return true;
        }
        this.f5909p.f5973d.add(this);
        return true;
    }

    public final void b(s0 s0Var) {
        this.f5895a.add(s0Var);
        s0Var.f6068d = this.f5896b;
        s0Var.f6069e = this.f5897c;
        s0Var.f6070f = this.f5898d;
        s0Var.f6071g = this.f5899e;
    }

    public final void c(int i5) {
        if (this.f5901g) {
            if (j0.J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i5);
            }
            ArrayList arrayList = this.f5895a;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                s0 s0Var = (s0) arrayList.get(i6);
                H h6 = s0Var.f6066b;
                if (h6 != null) {
                    h6.mBackStackNesting += i5;
                    if (j0.J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + s0Var.f6066b + " to " + s0Var.f6066b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final int d(boolean z2) {
        if (this.f5910q) {
            throw new IllegalStateException("commit already called");
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C0());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f5910q = true;
        boolean z6 = this.f5901g;
        j0 j0Var = this.f5909p;
        if (z6) {
            this.f5911r = j0Var.j.getAndIncrement();
        } else {
            this.f5911r = -1;
        }
        j0Var.x(this, z2);
        return this.f5911r;
    }

    public final void e(int i5, H h6, String str) {
        String str2 = h6.mPreviousWho;
        if (str2 != null) {
            M0.d.c(h6, str2);
        }
        Class<?> cls = h6.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = h6.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(h6);
                sb.append(": was ");
                throw new IllegalStateException(AbstractC1781v.f(sb, h6.mTag, " now ", str));
            }
            h6.mTag = str;
        }
        if (i5 != 0) {
            if (i5 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + h6 + " with tag " + str + " to container view with no id");
            }
            int i6 = h6.mFragmentId;
            if (i6 != 0 && i6 != i5) {
                throw new IllegalStateException("Can't change container ID of fragment " + h6 + ": was " + h6.mFragmentId + " now " + i5);
            }
            h6.mFragmentId = i5;
            h6.mContainerId = i5;
        }
        b(new s0(h6, 1));
        h6.mFragmentManager = this.f5909p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f5902h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f5911r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f5910q);
            if (this.f5900f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f5900f));
            }
            if (this.f5896b != 0 || this.f5897c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5896b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5897c));
            }
            if (this.f5898d != 0 || this.f5899e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5898d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5899e));
            }
            if (this.f5903i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5903i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.f5904k != 0 || this.f5905l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5904k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f5905l);
            }
        }
        ArrayList arrayList = this.f5895a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            s0 s0Var = (s0) arrayList.get(i5);
            switch (s0Var.f6065a) {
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
                    str2 = "cmd=" + s0Var.f6065a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i5);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(s0Var.f6066b);
            if (z2) {
                if (s0Var.f6068d != 0 || s0Var.f6069e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(s0Var.f6068d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(s0Var.f6069e));
                }
                if (s0Var.f6070f != 0 || s0Var.f6071g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(s0Var.f6070f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(s0Var.f6071g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f5911r >= 0) {
            sb.append(" #");
            sb.append(this.f5911r);
        }
        if (this.f5902h != null) {
            sb.append(" ");
            sb.append(this.f5902h);
        }
        sb.append("}");
        return sb.toString();
    }
}
