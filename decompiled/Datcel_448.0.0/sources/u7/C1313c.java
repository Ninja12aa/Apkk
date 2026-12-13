package u7;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.WeakHashMap;
import u1.C1279b;

/* renamed from: u7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1313c {

    /* renamed from: a, reason: collision with root package name */
    public final C1279b f16652a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f16653b = new WeakHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f16654c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f16655d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ReferenceQueue f16656e = new ReferenceQueue();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f16657f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Handler f16658g;

    /* renamed from: h, reason: collision with root package name */
    public final com.google.android.material.timepicker.e f16659h;

    /* renamed from: i, reason: collision with root package name */
    public long f16660i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f16661j;

    /* renamed from: k, reason: collision with root package name */
    public final long f16662k;

    public C1313c(C1279b c1279b) {
        this.f16652a = c1279b;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f16658g = handler;
        com.google.android.material.timepicker.e eVar = new com.google.android.material.timepicker.e(this, 17);
        this.f16659h = eVar;
        this.f16660i = 65536L;
        this.f16662k = 3000L;
        handler.postDelayed(eVar, 3000L);
    }

    public final void a(Object instance, long j9) {
        kotlin.jvm.internal.k.f(instance, "instance");
        f();
        c(instance, j9);
    }

    public final long b(Object instance) {
        kotlin.jvm.internal.k.f(instance, "instance");
        f();
        if (!d(instance)) {
            long j9 = this.f16660i;
            this.f16660i = 1 + j9;
            c(instance, j9);
            return j9;
        }
        throw new IllegalArgumentException(("Instance of " + instance.getClass() + " has already been added.").toString());
    }

    public final void c(Object obj, long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException(("Identifier must be >= 0: " + j9).toString());
        }
        HashMap hashMap = this.f16654c;
        if (hashMap.containsKey(Long.valueOf(j9))) {
            throw new IllegalArgumentException(("Identifier has already been added: " + j9).toString());
        }
        C1312b c1312b = new C1312b(obj, this.f16656e);
        this.f16653b.put(c1312b, Long.valueOf(j9));
        hashMap.put(Long.valueOf(j9), c1312b);
        this.f16657f.put(c1312b, Long.valueOf(j9));
        this.f16655d.put(Long.valueOf(j9), obj);
    }

    public final boolean d(Object obj) {
        f();
        return obj != null && this.f16653b.containsKey(new C1312b(obj));
    }

    public final Object e(long j9) {
        f();
        C1312b c1312b = (C1312b) this.f16654c.get(Long.valueOf(j9));
        if (c1312b != null) {
            return c1312b.get();
        }
        return null;
    }

    public final void f() {
        if (this.f16661j) {
            Log.w("PigeonInstanceManager", "The manager was used after calls to the PigeonFinalizationListener has been stopped.");
        }
    }
}
