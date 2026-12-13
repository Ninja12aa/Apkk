package l0;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0942a implements InterfaceC0927J {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13854a;

    /* renamed from: b, reason: collision with root package name */
    public int f13855b;

    /* renamed from: c, reason: collision with root package name */
    public int f13856c;

    /* renamed from: d, reason: collision with root package name */
    public int f13857d;

    /* renamed from: e, reason: collision with root package name */
    public int f13858e;

    /* renamed from: f, reason: collision with root package name */
    public int f13859f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13860g;

    /* renamed from: h, reason: collision with root package name */
    public String f13861h;

    /* renamed from: i, reason: collision with root package name */
    public int f13862i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f13863j;

    /* renamed from: k, reason: collision with root package name */
    public int f13864k;
    public CharSequence l;
    public ArrayList m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f13865n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13866o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f13867p;

    /* renamed from: q, reason: collision with root package name */
    public final C0930M f13868q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13869r;

    /* renamed from: s, reason: collision with root package name */
    public int f13870s;

    public C0942a(C0930M c0930m) {
        c0930m.G();
        C0967z c0967z = c0930m.f13790w;
        if (c0967z != null) {
            c0967z.f14014c.getClassLoader();
        }
        this.f13854a = new ArrayList();
        this.f13866o = false;
        this.f13870s = -1;
        this.f13868q = c0930m;
    }

    @Override // l0.InterfaceC0927J
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f13860g) {
            return true;
        }
        this.f13868q.f13773d.add(this);
        return true;
    }

    public final void b(C0939W c0939w) {
        this.f13854a.add(c0939w);
        c0939w.f13839d = this.f13855b;
        c0939w.f13840e = this.f13856c;
        c0939w.f13841f = this.f13857d;
        c0939w.f13842g = this.f13858e;
    }

    public final void c(int i9) {
        if (this.f13860g) {
            if (C0930M.J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i9);
            }
            ArrayList arrayList = this.f13854a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C0939W c0939w = (C0939W) arrayList.get(i10);
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0939w.f13837b;
                if (abstractComponentCallbacksC0965x != null) {
                    abstractComponentCallbacksC0965x.f13970F += i9;
                    if (C0930M.J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c0939w.f13837b + " to " + c0939w.f13837b.f13970F);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.f13854a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            C0939W c0939w = (C0939W) arrayList.get(size);
            if (c0939w.f13838c) {
                if (c0939w.f13836a == 8) {
                    c0939w.f13838c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i9 = c0939w.f13837b.f13976L;
                    c0939w.f13836a = 2;
                    c0939w.f13838c = false;
                    for (int i10 = size - 1; i10 >= 0; i10--) {
                        C0939W c0939w2 = (C0939W) arrayList.get(i10);
                        if (c0939w2.f13838c && c0939w2.f13837b.f13976L == i9) {
                            arrayList.remove(i10);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z8, boolean z9) {
        if (this.f13869r) {
            throw new IllegalStateException("commit already called");
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C0941Y());
            g("  ", printWriter, true);
            printWriter.close();
        }
        this.f13869r = true;
        boolean z10 = this.f13860g;
        C0930M c0930m = this.f13868q;
        if (z10) {
            this.f13870s = c0930m.f13780k.getAndIncrement();
        } else {
            this.f13870s = -1;
        }
        if (z9) {
            c0930m.x(this, z8);
        }
        return this.f13870s;
    }

    public final void f(int i9, AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x, String str, int i10) {
        String str2 = abstractComponentCallbacksC0965x.f13991a0;
        if (str2 != null) {
            m0.d.c(abstractComponentCallbacksC0965x, str2);
        }
        Class<?> cls = abstractComponentCallbacksC0965x.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = abstractComponentCallbacksC0965x.f13977M;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + abstractComponentCallbacksC0965x + ": was " + abstractComponentCallbacksC0965x.f13977M + " now " + str);
            }
            abstractComponentCallbacksC0965x.f13977M = str;
        }
        if (i9 != 0) {
            if (i9 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC0965x + " with tag " + str + " to container view with no id");
            }
            int i11 = abstractComponentCallbacksC0965x.f13975K;
            if (i11 != 0 && i11 != i9) {
                throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC0965x + ": was " + abstractComponentCallbacksC0965x.f13975K + " now " + i9);
            }
            abstractComponentCallbacksC0965x.f13975K = i9;
            abstractComponentCallbacksC0965x.f13976L = i9;
        }
        b(new C0939W(i10, abstractComponentCallbacksC0965x));
        abstractComponentCallbacksC0965x.f13971G = this.f13868q;
    }

    public final void g(String str, PrintWriter printWriter, boolean z8) {
        String str2;
        if (z8) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f13861h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f13870s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f13869r);
            if (this.f13859f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f13859f));
            }
            if (this.f13855b != 0 || this.f13856c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f13855b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f13856c));
            }
            if (this.f13857d != 0 || this.f13858e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f13857d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f13858e));
            }
            if (this.f13862i != 0 || this.f13863j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f13862i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f13863j);
            }
            if (this.f13864k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f13864k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.f13854a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0939W c0939w = (C0939W) arrayList.get(i9);
            switch (c0939w.f13836a) {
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
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c0939w.f13836a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i9);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(StringUtils.SPACE);
            printWriter.println(c0939w.f13837b);
            if (z8) {
                if (c0939w.f13839d != 0 || c0939w.f13840e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c0939w.f13839d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c0939w.f13840e));
                }
                if (c0939w.f13841f != 0 || c0939w.f13842g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c0939w.f13841f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c0939w.f13842g));
                }
            }
        }
    }

    public final void h(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        C0930M c0930m = abstractComponentCallbacksC0965x.f13971G;
        if (c0930m == null || c0930m == this.f13868q) {
            b(new C0939W(3, abstractComponentCallbacksC0965x));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + abstractComponentCallbacksC0965x.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f13870s >= 0) {
            sb.append(" #");
            sb.append(this.f13870s);
        }
        if (this.f13861h != null) {
            sb.append(StringUtils.SPACE);
            sb.append(this.f13861h);
        }
        sb.append("}");
        return sb.toString();
    }
}
