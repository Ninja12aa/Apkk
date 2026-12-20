package com.onesignal;

import com.onesignal.w3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
class s2 {

    /* renamed from: a, reason: collision with root package name */
    private Set f25567a;

    /* renamed from: b, reason: collision with root package name */
    private final h7.d f25568b;

    /* renamed from: c, reason: collision with root package name */
    private final z2 f25569c;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setPriority(10);
            s2.this.f25568b.b().g("notification", "notification_id");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setPriority(10);
            Iterator it = s2.this.f25568b.b().d().iterator();
            while (it.hasNext()) {
                s2.this.p((i7.b) it.next());
            }
        }
    }

    class c implements z3 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i7.b f25572a;

        c(i7.b bVar) {
            this.f25572a = bVar;
        }

        @Override // com.onesignal.z3
        public void a(int i10, String str, Throwable th) {
        }

        @Override // com.onesignal.z3
        public void onSuccess(String str) {
            s2.this.f25568b.b().i(this.f25572a);
        }
    }

    class d implements z3 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i7.b f25574a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f25575b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25576c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Thread.currentThread().setPriority(10);
                d dVar = d.this;
                dVar.f25574a.f(dVar.f25575b);
                s2.this.f25568b.b().a(d.this.f25574a);
            }
        }

        d(i7.b bVar, w3.b0 b0Var, long j10, String str) {
            this.f25574a = bVar;
            this.f25575b = j10;
            this.f25576c = str;
        }

        @Override // com.onesignal.z3
        public void a(int i10, String str, Throwable th) {
            new Thread(new a(), "OS_SAVE_OUTCOMES").start();
            w3.g1(w3.w.WARN, "Sending outcome with name: " + this.f25576c + " failed with status code: " + i10 + " and response: " + str + "\nOutcome event was cached and will be reattempted on app cold start");
        }

        @Override // com.onesignal.z3
        public void onSuccess(String str) {
            s2.this.k(this.f25574a);
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i7.b f25579a;

        e(i7.b bVar) {
            this.f25579a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setPriority(10);
            s2.this.f25568b.b().c(this.f25579a);
        }
    }

    static /* synthetic */ class f {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25581a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f25582b;

        static {
            int[] iArr = new int[f7.b.values().length];
            f25582b = iArr;
            try {
                iArr[f7.b.IAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25582b[f7.b.NOTIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[f7.c.values().length];
            f25581a = iArr2;
            try {
                iArr2[f7.c.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25581a[f7.c.INDIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25581a[f7.c.UNATTRIBUTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25581a[f7.c.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public s2(z2 z2Var, h7.d dVar) {
        this.f25569c = z2Var;
        this.f25568b = dVar;
        g();
    }

    private List f(String str, List list) {
        List b10 = this.f25568b.b().b(str, list);
        if (b10.size() > 0) {
            return b10;
        }
        return null;
    }

    private void g() {
        this.f25567a = OSUtils.K();
        Set h10 = this.f25568b.b().h();
        if (h10 != null) {
            this.f25567a = h10;
        }
    }

    private List h(List list) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f7.a aVar = (f7.a) it.next();
            if (aVar.d().c()) {
                w3.g1(w3.w.DEBUG, "Outcomes disabled for channel: " + aVar.c().toString());
                arrayList.remove(aVar);
            }
        }
        return arrayList;
    }

    private void i(i7.b bVar) {
        new Thread(new e(bVar), "OS_SAVE_UNIQUE_OUTCOME_NOTIFICATIONS").start();
    }

    private void j() {
        this.f25568b.b().e(this.f25567a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(i7.b bVar) {
        if (bVar.e()) {
            j();
        } else {
            i(bVar);
        }
    }

    private void l(String str, float f10, List list, w3.b0 b0Var) {
        long currentTimeMillis = w3.z0().getCurrentTimeMillis() / 1000;
        int e10 = new OSUtils().e();
        String str2 = w3.f25642d;
        Iterator it = list.iterator();
        boolean z10 = false;
        i7.e eVar = null;
        i7.e eVar2 = null;
        while (it.hasNext()) {
            f7.a aVar = (f7.a) it.next();
            int i10 = f.f25581a[aVar.d().ordinal()];
            if (i10 == 1) {
                if (eVar == null) {
                    eVar = new i7.e();
                }
                eVar = t(aVar, eVar);
            } else if (i10 == 2) {
                if (eVar2 == null) {
                    eVar2 = new i7.e();
                }
                eVar2 = t(aVar, eVar2);
            } else if (i10 == 3) {
                z10 = true;
            } else if (i10 == 4) {
                w3.a(w3.w.VERBOSE, "Outcomes disabled for channel: " + aVar.c());
                if (b0Var != null) {
                    b0Var.a(null);
                    return;
                }
                return;
            }
        }
        if (eVar != null || eVar2 != null || z10) {
            i7.b bVar = new i7.b(str, new i7.d(eVar, eVar2), f10, 0L);
            this.f25568b.b().f(str2, e10, bVar, new d(bVar, b0Var, currentTimeMillis, str));
        } else {
            w3.a(w3.w.VERBOSE, "Outcomes disabled for all channels");
            if (b0Var != null) {
                b0Var.a(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(i7.b bVar) {
        int e10 = new OSUtils().e();
        this.f25568b.b().f(w3.f25642d, e10, bVar, new c(bVar));
    }

    private void s(String str, List list, w3.b0 b0Var) {
        List h10 = h(list);
        if (h10.isEmpty()) {
            w3.a(w3.w.DEBUG, "Unique Outcome disabled for current session");
            return;
        }
        Iterator it = h10.iterator();
        while (it.hasNext()) {
            if (((f7.a) it.next()).d().a()) {
                List f10 = f(str, h10);
                if (f10 != null) {
                    l(str, 0.0f, f10, b0Var);
                    return;
                }
                w3.a(w3.w.DEBUG, "Measure endpoint will not send because unique outcome already sent for: \nSessionInfluences: " + h10.toString() + "\nOutcome name: " + str);
                if (b0Var != null) {
                    b0Var.a(null);
                    return;
                }
                return;
            }
        }
        if (!this.f25567a.contains(str)) {
            this.f25567a.add(str);
            l(str, 0.0f, h10, b0Var);
            return;
        }
        w3.a(w3.w.DEBUG, "Measure endpoint will not send because unique outcome already sent for: \nSession: " + f7.c.UNATTRIBUTED + "\nOutcome name: " + str);
        if (b0Var != null) {
            b0Var.a(null);
        }
    }

    private i7.e t(f7.a aVar, i7.e eVar) {
        int i10 = f.f25582b[aVar.c().ordinal()];
        if (i10 == 1) {
            eVar.c(aVar.b());
        } else if (i10 == 2) {
            eVar.d(aVar.b());
        }
        return eVar;
    }

    void d() {
        new Thread(new a(), "OS_DELETE_CACHED_UNIQUE_OUTCOMES_NOTIFICATIONS_THREAD").start();
    }

    void e() {
        w3.a(w3.w.DEBUG, "OneSignal cleanOutcomes for session");
        this.f25567a = OSUtils.K();
        j();
    }

    void m(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u1 u1Var = (u1) it.next();
            String a10 = u1Var.a();
            if (u1Var.c()) {
                r(a10, null);
            } else if (u1Var.b() > 0.0f) {
                o(a10, u1Var.b(), null);
            } else {
                n(a10, null);
            }
        }
    }

    void n(String str, w3.b0 b0Var) {
        l(str, 0.0f, this.f25569c.e(), b0Var);
    }

    void o(String str, float f10, w3.b0 b0Var) {
        l(str, f10, this.f25569c.e(), b0Var);
    }

    void q() {
        new Thread(new b(), "OS_SEND_SAVED_OUTCOMES").start();
    }

    void r(String str, w3.b0 b0Var) {
        s(str, this.f25569c.e(), b0Var);
    }
}
