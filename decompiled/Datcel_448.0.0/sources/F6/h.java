package F6;

import D0.n;
import Z6.i;
import Z6.j;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.t;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;
import o4.C1031a;
import o4.C1033c;
import o4.C1034d;
import o4.C1036f;
import o4.C1043m;
import x7.C1502k;

/* loaded from: classes.dex */
public final class h implements V6.b, p, t, Application.ActivityLifecycleCallbacks, W6.a, i {

    /* renamed from: a, reason: collision with root package name */
    public r f2264a;

    /* renamed from: b, reason: collision with root package name */
    public j f2265b;

    /* renamed from: c, reason: collision with root package name */
    public b f2266c;

    /* renamed from: d, reason: collision with root package name */
    public Z6.h f2267d;

    /* renamed from: e, reason: collision with root package name */
    public a f2268e;

    /* renamed from: f, reason: collision with root package name */
    public Y6.i f2269f;

    /* renamed from: t, reason: collision with root package name */
    public Integer f2270t;

    /* renamed from: u, reason: collision with root package name */
    public C1031a f2271u;

    /* renamed from: v, reason: collision with root package name */
    public C1034d f2272v;

    @Override // Z6.i
    public final void a() {
        this.f2267d = null;
    }

    @Override // Z6.i
    public final void b(Object obj, Z6.h hVar) {
        this.f2267d = hVar;
    }

    public final void c(Y6.i iVar, I7.a aVar) {
        if (this.f2271u == null) {
            iVar.a(null, "REQUIRE_CHECK_FOR_UPDATE", "Call checkForUpdate first!");
            throw new IllegalArgumentException("kotlin.Unit");
        }
        a aVar2 = this.f2268e;
        if ((aVar2 != null ? aVar2.w() : null) == null) {
            iVar.a(null, "REQUIRE_FOREGROUND_ACTIVITY", "in_app_update requires a foreground activity");
            throw new IllegalArgumentException("kotlin.Unit");
        }
        if (this.f2272v != null) {
            aVar.invoke();
        } else {
            iVar.a(null, "REQUIRE_CHECK_FOR_UPDATE", "Call checkForUpdate first!");
            throw new IllegalArgumentException("kotlin.Unit");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        Y6.i iVar;
        if (i9 != 1276) {
            return false;
        }
        Integer num = this.f2270t;
        if (num != null && num.intValue() == 1) {
            if (i10 == -1) {
                Y6.i iVar2 = this.f2269f;
                if (iVar2 != null) {
                    iVar2.c(null);
                }
            } else if (i10 == 0) {
                Y6.i iVar3 = this.f2269f;
                if (iVar3 != null) {
                    iVar3.a(null, "USER_DENIED_UPDATE", String.valueOf(i10));
                }
            } else if (i10 == 1 && (iVar = this.f2269f) != null) {
                iVar.a(null, "IN_APP_UPDATE_FAILED", "Some other error prevented either the user from providing consent or the update to proceed.");
            }
            this.f2269f = null;
            return true;
        }
        Integer num2 = this.f2270t;
        if (num2 == null || num2.intValue() != 0) {
            return false;
        }
        if (i10 == 0) {
            Y6.i iVar4 = this.f2269f;
            if (iVar4 != null) {
                iVar4.a(null, "USER_DENIED_UPDATE", String.valueOf(i10));
            }
            this.f2269f = null;
            return true;
        }
        if (i10 != 1) {
            return true;
        }
        Y6.i iVar5 = this.f2269f;
        if (iVar5 != null) {
            iVar5.a(null, "IN_APP_UPDATE_FAILED", String.valueOf(i10));
        }
        this.f2269f = null;
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Task a2;
        k.f(activity, "activity");
        C1034d c1034d = this.f2272v;
        if (c1034d == null || (a2 = c1034d.a()) == null) {
            return;
        }
        a2.addOnSuccessListener(new d(new c(0, this, activity), 0));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        k.f(activity, "activity");
        k.f(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        k.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        k.f(activity, "activity");
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b activityPluginBinding) {
        k.f(activityPluginBinding, "activityPluginBinding");
        this.f2268e = new L5.c(activityPluginBinding);
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        k.f(flutterPluginBinding, "flutterPluginBinding");
        Z6.f fVar = flutterPluginBinding.f7108c;
        r rVar = new r(fVar, "de.ffuf.in_app_update/methods");
        this.f2264a = rVar;
        rVar.b(this);
        j jVar = new j(fVar, "de.ffuf.in_app_update/stateEvents");
        this.f2265b = jVar;
        jVar.a(this);
        b bVar = new b(this, 0);
        this.f2266c = bVar;
        C1034d c1034d = this.f2272v;
        if (c1034d != null) {
            c1034d.b(bVar);
        }
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f2268e = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f2268e = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        r rVar = this.f2264a;
        if (rVar == null) {
            k.k("channel");
            throw null;
        }
        rVar.b(null);
        j jVar = this.f2265b;
        if (jVar == null) {
            k.k("event");
            throw null;
        }
        jVar.a(null);
        C1034d c1034d = this.f2272v;
        if (c1034d != null) {
            b bVar = this.f2266c;
            if (bVar == null) {
                k.k("installStateUpdatedListener");
                throw null;
            }
            synchronized (c1034d) {
                C1033c c1033c = c1034d.f14635b;
                synchronized (c1033c) {
                    c1033c.f14629a.d("unregisterListener", new Object[0]);
                    c1033c.f14632d.remove(bVar);
                    c1033c.a();
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        C1036f c1036f;
        Application application;
        k.f(call, "call");
        String str = call.f8214a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1873373639:
                    if (str.equals("performImmediateUpdate")) {
                        final Y6.i iVar = (Y6.i) qVar;
                        final int i9 = 1;
                        c(iVar, new I7.a(this) { // from class: F6.f

                            /* renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ h f2260b;

                            {
                                this.f2260b = this;
                            }

                            @Override // I7.a
                            public final Object invoke() {
                                switch (i9) {
                                    case 0:
                                        h hVar = this.f2260b;
                                        hVar.f2270t = 0;
                                        hVar.f2269f = iVar;
                                        if (hVar.f2272v != null) {
                                            C1031a c1031a = hVar.f2271u;
                                            k.c(c1031a);
                                            a aVar = hVar.f2268e;
                                            k.c(aVar);
                                            C1034d.c(c1031a, aVar.w(), C1043m.a(0));
                                        }
                                        C1034d c1034d = hVar.f2272v;
                                        if (c1034d != null) {
                                            c1034d.b(new b(hVar, 1));
                                        }
                                        break;
                                    default:
                                        h hVar2 = this.f2260b;
                                        hVar2.f2270t = 1;
                                        hVar2.f2269f = iVar;
                                        if (hVar2.f2272v != null) {
                                            C1031a c1031a2 = hVar2.f2271u;
                                            k.c(c1031a2);
                                            a aVar2 = hVar2.f2268e;
                                            k.c(aVar2);
                                            C1034d.c(c1031a2, aVar2.w(), C1043m.a(1));
                                        }
                                        break;
                                }
                                return C1502k.f17666a;
                            }
                        });
                        return;
                    }
                    break;
                case -1541164682:
                    if (str.equals("startFlexibleUpdate")) {
                        final Y6.i iVar2 = (Y6.i) qVar;
                        final int i10 = 0;
                        c(iVar2, new I7.a(this) { // from class: F6.f

                            /* renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ h f2260b;

                            {
                                this.f2260b = this;
                            }

                            @Override // I7.a
                            public final Object invoke() {
                                switch (i10) {
                                    case 0:
                                        h hVar = this.f2260b;
                                        hVar.f2270t = 0;
                                        hVar.f2269f = iVar2;
                                        if (hVar.f2272v != null) {
                                            C1031a c1031a = hVar.f2271u;
                                            k.c(c1031a);
                                            a aVar = hVar.f2268e;
                                            k.c(aVar);
                                            C1034d.c(c1031a, aVar.w(), C1043m.a(0));
                                        }
                                        C1034d c1034d = hVar.f2272v;
                                        if (c1034d != null) {
                                            c1034d.b(new b(hVar, 1));
                                        }
                                        break;
                                    default:
                                        h hVar2 = this.f2260b;
                                        hVar2.f2270t = 1;
                                        hVar2.f2269f = iVar2;
                                        if (hVar2.f2272v != null) {
                                            C1031a c1031a2 = hVar2.f2271u;
                                            k.c(c1031a2);
                                            a aVar2 = hVar2.f2268e;
                                            k.c(aVar2);
                                            C1034d.c(c1031a2, aVar2.w(), C1043m.a(1));
                                        }
                                        break;
                                }
                                return C1502k.f17666a;
                            }
                        });
                        return;
                    }
                    break;
                case -1317168438:
                    if (str.equals("checkForUpdate")) {
                        a aVar = this.f2268e;
                        if ((aVar != null ? aVar.w() : null) == null) {
                            ((Y6.i) qVar).a(null, "REQUIRE_FOREGROUND_ACTIVITY", "in_app_update requires a foreground activity");
                            throw new IllegalArgumentException("kotlin.Unit");
                        }
                        a aVar2 = this.f2268e;
                        if (aVar2 != null) {
                            aVar2.B(this);
                        }
                        a aVar3 = this.f2268e;
                        if (aVar3 != null && (application = aVar3.w().getApplication()) != null) {
                            application.registerActivityLifecycleCallbacks(this);
                        }
                        a aVar4 = this.f2268e;
                        k.c(aVar4);
                        Context w9 = aVar4.w();
                        synchronized (AbstractC1032b.class) {
                            try {
                                if (AbstractC1032b.f14623a == null) {
                                    Context applicationContext = w9.getApplicationContext();
                                    if (applicationContext != null) {
                                        w9 = applicationContext;
                                    }
                                    AbstractC1032b.f14623a = new C1036f(new u3.k(w9, (byte) 0));
                                }
                                c1036f = AbstractC1032b.f14623a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        C1034d c1034d = (C1034d) c1036f.f14640a.zza();
                        this.f2272v = c1034d;
                        k.c(c1034d);
                        Task a2 = c1034d.a();
                        k.e(a2, "getAppUpdateInfo(...)");
                        Y6.i iVar3 = (Y6.i) qVar;
                        a2.addOnSuccessListener(new d(new c(1, this, iVar3), 1));
                        a2.addOnFailureListener(new g(iVar3, 0));
                        return;
                    }
                    break;
                case -193504755:
                    if (str.equals("completeFlexibleUpdate")) {
                        c((Y6.i) qVar, new e(this, 0));
                        return;
                    }
                    break;
            }
        }
        ((Y6.i) qVar).b();
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b activityPluginBinding) {
        k.f(activityPluginBinding, "activityPluginBinding");
        this.f2268e = new n(activityPluginBinding, 3);
    }
}
