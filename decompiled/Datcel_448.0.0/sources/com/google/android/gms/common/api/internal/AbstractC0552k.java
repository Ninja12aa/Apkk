package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import l0.AbstractActivityC0918A;
import l0.C0930M;
import l0.C0942a;

/* renamed from: com.google.android.gms.common.api.internal.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0552k {
    protected final InterfaceC0553l mLifecycleFragment;

    public AbstractC0552k(InterfaceC0553l interfaceC0553l) {
        this.mLifecycleFragment = interfaceC0553l;
    }

    public static InterfaceC0553l getFragment(Activity activity) {
        return getFragment(new C0551j(activity));
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity getActivity() {
        Activity e9 = this.mLifecycleFragment.e();
        com.google.android.gms.common.internal.D.g(e9);
        return e9;
    }

    public void onActivityResult(int i9, int i10, Intent intent) {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
    }

    public abstract void onStop();

    public static InterfaceC0553l getFragment(C0551j c0551j) {
        X x8;
        Y y8;
        Activity activity = c0551j.f10071a;
        if (!(activity instanceof AbstractActivityC0918A)) {
            if (activity == null) {
                throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
            }
            WeakHashMap weakHashMap = X.f10039b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (x8 = (X) weakReference.get()) != null) {
                return x8;
            }
            try {
                X x9 = (X) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (x9 == null || x9.isRemoving()) {
                    x9 = new X();
                    activity.getFragmentManager().beginTransaction().add(x9, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(x9));
                return x9;
            } catch (ClassCastException e9) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e9);
            }
        }
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) activity;
        WeakHashMap weakHashMap2 = Y.f10041l0;
        C0930M p9 = abstractActivityC0918A.p();
        WeakHashMap weakHashMap3 = Y.f10041l0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(abstractActivityC0918A);
        if (weakReference2 != null && (y8 = (Y) weakReference2.get()) != null) {
            return y8;
        }
        try {
            Y y9 = (Y) p9.C("SLifecycleFragmentImpl");
            if (y9 == null || y9.f14009y) {
                y9 = new Y();
                C0942a c0942a = new C0942a(p9);
                c0942a.f(0, y9, "SLifecycleFragmentImpl", 1);
                c0942a.e(true, true);
            }
            weakHashMap3.put(abstractActivityC0918A, new WeakReference(y9));
            return y9;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    public static InterfaceC0553l getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}
