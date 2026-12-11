package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6060a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6061b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f6062c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public m0 f6063d;

    public final void a(H h6) {
        if (this.f6060a.contains(h6)) {
            throw new IllegalStateException("Fragment already added: " + h6);
        }
        synchronized (this.f6060a) {
            this.f6060a.add(h6);
        }
        h6.mAdded = true;
    }

    public final H b(String str) {
        q0 q0Var = (q0) this.f6061b.get(str);
        if (q0Var != null) {
            return q0Var.f6056c;
        }
        return null;
    }

    public final H c(String str) {
        H findFragmentByWho;
        for (q0 q0Var : this.f6061b.values()) {
            if (q0Var != null && (findFragmentByWho = q0Var.f6056c.findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (q0 q0Var : this.f6061b.values()) {
            if (q0Var != null) {
                arrayList.add(q0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (q0 q0Var : this.f6061b.values()) {
            if (q0Var != null) {
                arrayList.add(q0Var.f6056c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.f6060a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f6060a) {
            arrayList = new ArrayList(this.f6060a);
        }
        return arrayList;
    }

    public final void g(q0 q0Var) {
        H h6 = q0Var.f6056c;
        String str = h6.mWho;
        HashMap hashMap = this.f6061b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(h6.mWho, q0Var);
        if (h6.mRetainInstanceChangedWhileDetached) {
            if (h6.mRetainInstance) {
                this.f6063d.c(h6);
            } else {
                this.f6063d.g(h6);
            }
            h6.mRetainInstanceChangedWhileDetached = false;
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + h6);
        }
    }

    public final void h(q0 q0Var) {
        H h6 = q0Var.f6056c;
        if (h6.mRetainInstance) {
            this.f6063d.g(h6);
        }
        HashMap hashMap = this.f6061b;
        if (hashMap.get(h6.mWho) == q0Var && ((q0) hashMap.put(h6.mWho, null)) != null && j0.J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + h6);
        }
    }

    public final Bundle i(Bundle bundle, String str) {
        HashMap hashMap = this.f6062c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }
}
