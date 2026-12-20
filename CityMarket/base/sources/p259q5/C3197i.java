package p259q5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.C1464a;
import androidx.fragment.app.t;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p275r5.C3247p;

/* JADX INFO: renamed from: q5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3197i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final InterfaceC3199j f35126a;

    public C3197i(@NonNull InterfaceC3199j interfaceC3199j) {
        this.f35126a = interfaceC3199j;
    }

    @NonNull
    public static InterfaceC3199j c(@NonNull C3195h c3195h) {
        a1 a1Var;
        d1 d1Var;
        Activity activity = c3195h.f35119a;
        if (!(activity instanceof ActivityC1473j)) {
            if (activity == null) {
                throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
            }
            WeakHashMap weakHashMap = a1.f35060b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference == null || (a1Var = (a1) weakReference.get()) == null) {
                try {
                    a1Var = (a1) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                    if (a1Var == null || a1Var.isRemoving()) {
                        a1Var = new a1();
                        activity.getFragmentManager().beginTransaction().add(a1Var, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    }
                    weakHashMap.put(activity, new WeakReference(a1Var));
                } catch (ClassCastException e10) {
                    throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e10);
                }
            }
            return a1Var;
        }
        ActivityC1473j activityC1473j = (ActivityC1473j) activity;
        WeakHashMap weakHashMap2 = d1.f35081b;
        t supportFragmentManager = activityC1473j.getSupportFragmentManager();
        WeakHashMap weakHashMap3 = d1.f35081b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activityC1473j);
        if (weakReference2 == null || (d1Var = (d1) weakReference2.get()) == null) {
            try {
                d1Var = (d1) supportFragmentManager.E("SLifecycleFragmentImpl");
                if (d1Var == null || d1Var.isRemoving()) {
                    d1Var = new d1();
                    C1464a c1464a = new C1464a(supportFragmentManager);
                    c1464a.c(0, d1Var, "SLifecycleFragmentImpl", 1);
                    c1464a.f(true, true);
                }
                weakHashMap3.put(activityC1473j, new WeakReference(d1Var));
            } catch (ClassCastException e11) {
                throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e11);
            }
        }
        return d1Var;
    }

    public void a(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
    }

    @NonNull
    public final Activity b() {
        Activity activityB = this.f35126a.b();
        C3247p.h(activityB);
        return activityB;
    }

    public void d(int i10, int i11, Intent intent) {
    }

    public void e(Bundle bundle) {
    }

    public void f() {
    }

    public void g(@NonNull Bundle bundle) {
    }

    public void h() {
    }

    public void i() {
    }
}
