package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f3533a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f3534b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f3535c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private e0 f3536d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(e0 e0Var) {
        this.f3536d = e0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle B(String str, Bundle bundle) {
        if (bundle != null) {
            return (Bundle) this.f3535c.put(str, bundle);
        }
        return (Bundle) this.f3535c.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment) {
        if (!this.f3533a.contains(fragment)) {
            synchronized (this.f3533a) {
                this.f3533a.add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f3534b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(String str) {
        if (this.f3534b.get(str) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i6) {
        for (f0 f0Var : this.f3534b.values()) {
            if (f0Var != null) {
                f0Var.s(i6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f3534b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (f0 f0Var : this.f3534b.values()) {
                printWriter.print(str);
                if (f0Var != null) {
                    Fragment k6 = f0Var.k();
                    printWriter.println(k6);
                    k6.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f3533a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size; i6++) {
                Fragment fragment = (Fragment) this.f3533a.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment f(String str) {
        f0 f0Var = (f0) this.f3534b.get(str);
        if (f0Var != null) {
            return f0Var.k();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment g(int i6) {
        for (int size = this.f3533a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f3533a.get(size);
            if (fragment != null && fragment.mFragmentId == i6) {
                return fragment;
            }
        }
        for (f0 f0Var : this.f3534b.values()) {
            if (f0Var != null) {
                Fragment k6 = f0Var.k();
                if (k6.mFragmentId == i6) {
                    return k6;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment h(String str) {
        if (str != null) {
            for (int size = this.f3533a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f3533a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (f0 f0Var : this.f3534b.values()) {
                if (f0Var != null) {
                    Fragment k6 = f0Var.k();
                    if (str.equals(k6.mTag)) {
                        return k6;
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment i(String str) {
        Fragment findFragmentByWho;
        for (f0 f0Var : this.f3534b.values()) {
            if (f0Var != null && (findFragmentByWho = f0Var.k().findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f3533a.indexOf(fragment);
        for (int i6 = indexOf - 1; i6 >= 0; i6--) {
            Fragment fragment2 = (Fragment) this.f3533a.get(i6);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f3533a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f3533a.get(indexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List k() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : this.f3534b.values()) {
            if (f0Var != null) {
                arrayList.add(f0Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List l() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : this.f3534b.values()) {
            if (f0Var != null) {
                arrayList.add(f0Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HashMap m() {
        return this.f3535c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0 n(String str) {
        return (f0) this.f3534b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List o() {
        ArrayList arrayList;
        if (this.f3533a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f3533a) {
            arrayList = new ArrayList(this.f3533a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0 p() {
        return this.f3536d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle q(String str) {
        return (Bundle) this.f3535c.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(f0 f0Var) {
        Fragment k6 = f0Var.k();
        if (!c(k6.mWho)) {
            this.f3534b.put(k6.mWho, f0Var);
            if (k6.mRetainInstanceChangedWhileDetached) {
                if (k6.mRetainInstance) {
                    this.f3536d.d(k6);
                } else {
                    this.f3536d.o(k6);
                }
                k6.mRetainInstanceChangedWhileDetached = false;
            }
            if (FragmentManager.K0(2)) {
                k6.toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(f0 f0Var) {
        Fragment k6 = f0Var.k();
        if (k6.mRetainInstance) {
            this.f3536d.o(k6);
        }
        if (this.f3534b.get(k6.mWho) == f0Var && ((f0) this.f3534b.put(k6.mWho, null)) != null && FragmentManager.K0(2)) {
            k6.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        ArrayList arrayList = this.f3533a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            f0 f0Var = (f0) this.f3534b.get(((Fragment) obj).mWho);
            if (f0Var != null) {
                f0Var.m();
            }
        }
        for (f0 f0Var2 : this.f3534b.values()) {
            if (f0Var2 != null) {
                f0Var2.m();
                Fragment k6 = f0Var2.k();
                if (k6.mRemoving && !k6.isInBackStack()) {
                    if (k6.mBeingSaved && !this.f3535c.containsKey(k6.mWho)) {
                        B(k6.mWho, f0Var2.q());
                    }
                    s(f0Var2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(Fragment fragment) {
        synchronized (this.f3533a) {
            this.f3533a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v() {
        this.f3534b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(List list) {
        this.f3533a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment f6 = f(str);
                if (f6 != null) {
                    if (FragmentManager.K0(2)) {
                        f6.toString();
                    }
                    a(f6);
                } else {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(HashMap hashMap) {
        this.f3535c.clear();
        this.f3535c.putAll(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f3534b.size());
        for (f0 f0Var : this.f3534b.values()) {
            if (f0Var != null) {
                Fragment k6 = f0Var.k();
                B(k6.mWho, f0Var.q());
                arrayList.add(k6.mWho);
                if (FragmentManager.K0(2)) {
                    k6.toString();
                    Objects.toString(k6.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList z() {
        synchronized (this.f3533a) {
            try {
                if (this.f3533a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f3533a.size());
                ArrayList arrayList2 = this.f3533a;
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    Fragment fragment = (Fragment) obj;
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.K0(2)) {
                        fragment.toString();
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
