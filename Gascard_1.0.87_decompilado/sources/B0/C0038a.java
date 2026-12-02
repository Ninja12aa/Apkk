package B0;

import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0038a implements V {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f488a;

    /* renamed from: b, reason: collision with root package name */
    public int f489b;

    /* renamed from: c, reason: collision with root package name */
    public int f490c;

    /* renamed from: d, reason: collision with root package name */
    public int f491d;

    /* renamed from: e, reason: collision with root package name */
    public int f492e;

    /* renamed from: f, reason: collision with root package name */
    public int f493f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f494g;

    /* renamed from: h, reason: collision with root package name */
    public String f495h;

    /* renamed from: i, reason: collision with root package name */
    public int f496i;
    public CharSequence j;

    /* renamed from: k, reason: collision with root package name */
    public int f497k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f498l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f499m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f500n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f501o;

    /* renamed from: p, reason: collision with root package name */
    public final Y f502p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f503q;

    /* renamed from: r, reason: collision with root package name */
    public int f504r;

    public C0038a(Y y2) {
        y2.H();
        G g6 = y2.f475v;
        if (g6 != null) {
            g6.f400Q.getClassLoader();
        }
        this.f488a = new ArrayList();
        this.f501o = false;
        this.f504r = -1;
        this.f502p = y2;
    }

    @Override // B0.V
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Y.K(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f494g) {
            this.f502p.f458d.add(this);
            return true;
        }
        return true;
    }

    public final void b(g0 g0Var) {
        this.f488a.add(g0Var);
        g0Var.f564d = this.f489b;
        g0Var.f565e = this.f490c;
        g0Var.f566f = this.f491d;
        g0Var.f567g = this.f492e;
    }

    public final void c(int i6) {
        if (this.f494g) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i6);
            }
            ArrayList arrayList = this.f488a;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                g0 g0Var = (g0) arrayList.get(i7);
                C c6 = g0Var.f562b;
                if (c6 != null) {
                    c6.f378k0 += i6;
                    if (Y.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + g0Var.f562b + " to " + g0Var.f562b.f378k0);
                    }
                }
            }
        }
    }

    public final int d(boolean z3) {
        if (!this.f503q) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new i0());
                f("  ", printWriter, true);
                printWriter.close();
            }
            this.f503q = true;
            boolean z4 = this.f494g;
            Y y2 = this.f502p;
            if (z4) {
                this.f504r = y2.j.getAndIncrement();
            } else {
                this.f504r = -1;
            }
            y2.y(this, z3);
            return this.f504r;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void e(int i6, C c6, String str) {
        String str2 = c6.f353F0;
        if (str2 != null) {
            C0.c.c(c6, str2);
        }
        Class<?> cls = c6.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = c6.f385r0;
                if (str3 != null && !str.equals(str3)) {
                    throw new IllegalStateException("Can't change tag of fragment " + c6 + ": was " + c6.f385r0 + " now " + str);
                }
                c6.f385r0 = str;
            }
            if (i6 != 0) {
                if (i6 != -1) {
                    int i7 = c6.f383p0;
                    if (i7 != 0 && i7 != i6) {
                        throw new IllegalStateException("Can't change container ID of fragment " + c6 + ": was " + c6.f383p0 + " now " + i6);
                    }
                    c6.f383p0 = i6;
                    c6.f384q0 = i6;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + c6 + " with tag " + str + " to container view with no id");
                }
            }
            b(new g0(1, c6));
            c6.f379l0 = this.f502p;
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void f(String str, PrintWriter printWriter, boolean z3) {
        String str2;
        if (z3) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f495h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f504r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f503q);
            if (this.f493f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f493f));
            }
            if (this.f489b != 0 || this.f490c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f489b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f490c));
            }
            if (this.f491d != 0 || this.f492e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f491d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f492e));
            }
            if (this.f496i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f496i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.f497k != 0 || this.f498l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f497k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f498l);
            }
        }
        ArrayList arrayList = this.f488a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                g0 g0Var = (g0) arrayList.get(i6);
                switch (g0Var.f561a) {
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
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        str2 = "DETACH";
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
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
                        str2 = "cmd=" + g0Var.f561a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(g0Var.f562b);
                if (z3) {
                    if (g0Var.f564d != 0 || g0Var.f565e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(g0Var.f564d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(g0Var.f565e));
                    }
                    if (g0Var.f566f != 0 || g0Var.f567g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(g0Var.f566f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(g0Var.f567g));
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(RecognitionOptions.ITF);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f504r >= 0) {
            sb.append(" #");
            sb.append(this.f504r);
        }
        if (this.f495h != null) {
            sb.append(" ");
            sb.append(this.f495h);
        }
        sb.append("}");
        return sb.toString();
    }
}
