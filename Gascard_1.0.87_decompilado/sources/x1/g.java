package x1;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;
import t1.n;
import u1.RunnableC1772g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: f, reason: collision with root package name */
    public static final c f14024f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static g f14025g;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f14026a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final Set f14027b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f14028c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f14029d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f14030e;

    public g() {
        Set newSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        G5.i.e("newSetFromMap(WeakHashMap())", newSetFromMap);
        this.f14027b = newSetFromMap;
        this.f14028c = new LinkedHashSet();
        this.f14029d = new HashSet();
        this.f14030e = new HashMap();
    }

    public final void a(Activity activity) {
        if (!R1.a.b(this)) {
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    this.f14027b.add(activity);
                    this.f14029d.clear();
                    HashSet hashSet = (HashSet) this.f14030e.get(Integer.valueOf(activity.hashCode()));
                    if (hashSet != null) {
                        this.f14029d = hashSet;
                    }
                    if (!R1.a.b(this)) {
                        try {
                            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                                b();
                            } else {
                                this.f14026a.post(new RunnableC1772g(5, this));
                            }
                            return;
                        } catch (Throwable th) {
                            R1.a.a(th, this);
                            return;
                        }
                    }
                    return;
                }
                throw new n("Can't add activity to CodelessMatcher on non-UI thread");
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    public final void b() {
        if (!R1.a.b(this)) {
            try {
                for (Activity activity : this.f14027b) {
                    if (activity != null) {
                        this.f14028c.add(new f(G1.e.a(activity), this.f14026a, this.f14029d, activity.getClass().getSimpleName()));
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void c(Activity activity) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                this.f14027b.remove(activity);
                this.f14028c.clear();
                HashMap hashMap = this.f14030e;
                Integer valueOf = Integer.valueOf(activity.hashCode());
                Object clone = this.f14029d.clone();
                G5.i.d("null cannot be cast to non-null type java.util.HashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.String> }", clone);
                hashMap.put(valueOf, (HashSet) clone);
                this.f14029d.clear();
                return;
            }
            throw new n("Can't remove activity from CodelessMatcher on non-UI thread");
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
