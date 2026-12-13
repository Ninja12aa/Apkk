package u2;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;
import q2.m;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: f, reason: collision with root package name */
    public static final c f16508f = new c();

    /* renamed from: g, reason: collision with root package name */
    public static g f16509g;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f16510a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final Set f16511b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f16512c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f16513d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f16514e;

    public g() {
        Set newSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        kotlin.jvm.internal.k.e(newSetFromMap, "newSetFromMap(WeakHashMap())");
        this.f16511b = newSetFromMap;
        this.f16512c = new LinkedHashSet();
        this.f16513d = new HashSet();
        this.f16514e = new HashMap();
    }

    public final void a(Activity activity) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new m("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.f16511b.add(activity);
            this.f16513d.clear();
            HashSet hashSet = (HashSet) this.f16514e.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.f16513d = hashSet;
            }
            if (O2.a.b(this)) {
                return;
            }
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    b();
                } else {
                    this.f16510a.post(new com.google.android.material.timepicker.e(this, 16));
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    public final void b() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            for (Activity activity : this.f16511b) {
                if (activity != null) {
                    this.f16512c.add(new f(D2.e.n(activity), this.f16510a, this.f16513d, activity.getClass().getSimpleName()));
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void c(Activity activity) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new m("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.f16511b.remove(activity);
            this.f16512c.clear();
            HashMap hashMap = this.f16514e;
            Integer valueOf = Integer.valueOf(activity.hashCode());
            Object clone = this.f16513d.clone();
            kotlin.jvm.internal.k.d(clone, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.String> }");
            hashMap.put(valueOf, (HashSet) clone);
            this.f16513d.clear();
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
