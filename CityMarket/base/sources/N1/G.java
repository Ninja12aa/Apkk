package N1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: WorkerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class G implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f4896s = androidx.work.l.g("WorkerWrapper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<s> f4899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WorkerParameters.a f4900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V1.r f4901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.k f4902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final X1.a f4903g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.work.b f4905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U1.a f4906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WorkDatabase f4907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final V1.s f4908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final V1.b f4909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<String> f4910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f4911o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f4914r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public androidx.work.k.a f4904h = new androidx.work.k.a.C0206a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final androidx.work.impl.utils.futures.b<Boolean> f4912p = androidx.work.impl.utils.futures.b.j();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final androidx.work.impl.utils.futures.b<androidx.work.k.a> f4913q = androidx.work.impl.utils.futures.b.j();

    /* JADX INFO: compiled from: WorkerWrapper.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f4915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final U1.a f4916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final X1.a f4917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public final androidx.work.b f4918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public final WorkDatabase f4919e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NonNull
        public final V1.r f4920f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<s> f4921g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List<String> f4922h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NonNull
        public WorkerParameters.a f4923i = new WorkerParameters.a();

        public a(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull X1.a aVar, @NonNull U1.a aVar2, @NonNull WorkDatabase workDatabase, @NonNull V1.r rVar, @NonNull List<String> list) {
            this.f4915a = context.getApplicationContext();
            this.f4917c = aVar;
            this.f4916b = aVar2;
            this.f4918d = bVar;
            this.f4919e = workDatabase;
            this.f4920f = rVar;
            this.f4922h = list;
        }
    }

    public G(@NonNull a aVar) {
        this.f4897a = aVar.f4915a;
        this.f4903g = aVar.f4917c;
        this.f4906j = aVar.f4916b;
        V1.r rVar = aVar.f4920f;
        this.f4901e = rVar;
        this.f4898b = rVar.f8449a;
        this.f4899c = aVar.f4921g;
        this.f4900d = aVar.f4923i;
        this.f4902f = null;
        this.f4905i = aVar.f4918d;
        WorkDatabase workDatabase = aVar.f4919e;
        this.f4907k = workDatabase;
        this.f4908l = workDatabase.v();
        this.f4909m = workDatabase.q();
        this.f4910n = aVar.f4922h;
    }

    public final void a(androidx.work.k.a aVar) {
        boolean z10 = aVar instanceof androidx.work.k.a.c;
        V1.r rVar = this.f4901e;
        String str = f4896s;
        if (!z10) {
            if (aVar instanceof androidx.work.k.a.b) {
                androidx.work.l.e().f(str, "Worker result RETRY for " + this.f4911o);
                c();
                return;
            }
            androidx.work.l.e().f(str, "Worker result FAILURE for " + this.f4911o);
            if (rVar.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        androidx.work.l.e().f(str, "Worker result SUCCESS for " + this.f4911o);
        if (rVar.c()) {
            d();
            return;
        }
        V1.b bVar = this.f4909m;
        String str2 = this.f4898b;
        V1.s sVar = this.f4908l;
        WorkDatabase workDatabase = this.f4907k;
        workDatabase.c();
        try {
            sVar.l(str2, WorkInfo$State.SUCCEEDED);
            sVar.j(str2, ((androidx.work.k.a.c) this.f4904h).f16163a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str3 : bVar.a(str2)) {
                if (sVar.p(str3) == WorkInfo$State.BLOCKED && bVar.b(str3)) {
                    androidx.work.l.e().f(str, "Setting status to enqueued for " + str3);
                    sVar.l(str3, WorkInfo$State.ENQUEUED);
                    sVar.k(jCurrentTimeMillis, str3);
                }
            }
            workDatabase.o();
        } finally {
            workDatabase.f();
            e(false);
        }
    }

    public final void b() {
        boolean zH = h();
        WorkDatabase workDatabase = this.f4907k;
        String str = this.f4898b;
        if (!zH) {
            workDatabase.c();
            try {
                WorkInfo$State workInfo$StateP = this.f4908l.p(str);
                workDatabase.u().a(str);
                if (workInfo$StateP == null) {
                    e(false);
                } else if (workInfo$StateP == WorkInfo$State.RUNNING) {
                    a(this.f4904h);
                } else if (!workInfo$StateP.isFinished()) {
                    c();
                }
                workDatabase.o();
                workDatabase.f();
            } catch (Throwable th) {
                workDatabase.f();
                throw th;
            }
        }
        List<s> list = this.f4899c;
        if (list != null) {
            Iterator<s> it = list.iterator();
            while (it.hasNext()) {
                it.next().c(str);
            }
            t.a(this.f4905i, workDatabase, list);
        }
    }

    public final void c() {
        String str = this.f4898b;
        V1.s sVar = this.f4908l;
        WorkDatabase workDatabase = this.f4907k;
        workDatabase.c();
        try {
            sVar.l(str, WorkInfo$State.ENQUEUED);
            sVar.k(System.currentTimeMillis(), str);
            sVar.d(-1L, str);
            workDatabase.o();
        } finally {
            workDatabase.f();
            e(true);
        }
    }

    public final void d() {
        String str = this.f4898b;
        V1.s sVar = this.f4908l;
        WorkDatabase workDatabase = this.f4907k;
        workDatabase.c();
        try {
            sVar.k(System.currentTimeMillis(), str);
            sVar.l(str, WorkInfo$State.ENQUEUED);
            sVar.r(str);
            sVar.c(str);
            sVar.d(-1L, str);
            workDatabase.o();
        } finally {
            workDatabase.f();
            e(false);
        }
    }

    public final void e(boolean z10) {
        boolean zContainsKey;
        this.f4907k.c();
        try {
            if (!this.f4907k.v().n()) {
                W1.l.a(this.f4897a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f4908l.l(this.f4898b, WorkInfo$State.ENQUEUED);
                this.f4908l.d(-1L, this.f4898b);
            }
            if (this.f4901e != null && this.f4902f != null) {
                U1.a aVar = this.f4906j;
                String str = this.f4898b;
                q qVar = (q) aVar;
                synchronized (qVar.f4953l) {
                    zContainsKey = qVar.f4947f.containsKey(str);
                }
                if (zContainsKey) {
                    U1.a aVar2 = this.f4906j;
                    String str2 = this.f4898b;
                    q qVar2 = (q) aVar2;
                    synchronized (qVar2.f4953l) {
                        qVar2.f4947f.remove(str2);
                        qVar2.i();
                    }
                }
            }
            this.f4907k.o();
            this.f4907k.f();
            this.f4912p.k(Boolean.valueOf(z10));
        } catch (Throwable th) {
            this.f4907k.f();
            throw th;
        }
    }

    public final void f() {
        V1.s sVar = this.f4908l;
        String str = this.f4898b;
        WorkInfo$State workInfo$StateP = sVar.p(str);
        WorkInfo$State workInfo$State = WorkInfo$State.RUNNING;
        String str2 = f4896s;
        if (workInfo$StateP == workInfo$State) {
            androidx.work.l.e().a(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            e(true);
            return;
        }
        androidx.work.l.e().a(str2, "Status for " + str + " is " + workInfo$StateP + " ; not doing any work");
        e(false);
    }

    public final void g() {
        String str = this.f4898b;
        WorkDatabase workDatabase = this.f4907k;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                V1.s sVar = this.f4908l;
                if (zIsEmpty) {
                    sVar.j(str, ((androidx.work.k.a.C0206a) this.f4904h).f16162a);
                    workDatabase.o();
                    return;
                } else {
                    String str2 = (String) linkedList.remove();
                    if (sVar.p(str2) != WorkInfo$State.CANCELLED) {
                        sVar.l(str2, WorkInfo$State.FAILED);
                    }
                    linkedList.addAll(this.f4909m.a(str2));
                }
            }
        } finally {
            workDatabase.f();
            e(false);
        }
    }

    public final boolean h() {
        if (!this.f4914r) {
            return false;
        }
        androidx.work.l.e().a(f4896s, "Work interrupted for " + this.f4911o);
        WorkInfo$State workInfo$StateP = this.f4908l.p(this.f4898b);
        if (workInfo$StateP == null) {
            e(false);
        } else {
            e(!workInfo$StateP.isFinished());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[Catch: all -> 0x007d, TryCatch #2 {all -> 0x007d, blocks: (B:14:0x0050, B:17:0x005a, B:21:0x0080, B:23:0x0086, B:25:0x008a, B:33:0x00be, B:30:0x0093, B:32:0x009f), top: B:79:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[Catch: all -> 0x007d, TryCatch #2 {all -> 0x007d, blocks: (B:14:0x0050, B:17:0x005a, B:21:0x0080, B:23:0x0086, B:25:0x008a, B:33:0x00be, B:30:0x0093, B:32:0x009f), top: B:79:0x0050 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x009f, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.work.d dVarA;
        boolean z10;
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        String str = this.f4898b;
        sb2.append(str);
        sb2.append(", tags={ ");
        boolean z11 = true;
        for (String str2 : this.f4910n) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str2);
        }
        sb2.append(" } ]");
        this.f4911o = sb2.toString();
        V1.r rVar = this.f4901e;
        if (h()) {
            return;
        }
        WorkDatabase workDatabase = this.f4907k;
        workDatabase.c();
        try {
            WorkInfo$State workInfo$State = rVar.f8450b;
            WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
            String str3 = rVar.f8451c;
            String str4 = f4896s;
            if (workInfo$State == workInfo$State2) {
                if (!rVar.c()) {
                    if (rVar.f8450b == workInfo$State2 && rVar.f8459k > 0) {
                        if (System.currentTimeMillis() < rVar.a()) {
                            androidx.work.l.e().a(str4, "Delaying execution for " + str3 + " because it is being executed before schedule.");
                            e(true);
                            workDatabase.o();
                        }
                    }
                } else if (System.currentTimeMillis() < rVar.a()) {
                    androidx.work.l.e().a(str4, "Delaying execution for " + str3 + " because it is being executed before schedule.");
                    e(true);
                    workDatabase.o();
                }
                workDatabase.o();
                workDatabase.f();
                boolean zC = rVar.c();
                V1.s sVar = this.f4908l;
                androidx.work.b bVar = this.f4905i;
                if (zC) {
                    dVarA = rVar.f8453e;
                } else {
                    androidx.work.h hVar = bVar.f16047d;
                    String str5 = rVar.f8452d;
                    hVar.getClass();
                    String str6 = androidx.work.g.f16086a;
                    androidx.work.g gVar = null;
                    try {
                        gVar = (androidx.work.g) Class.forName(str5).getDeclaredConstructor(null).newInstance(null);
                    } catch (Exception e10) {
                        androidx.work.l.e().d(androidx.work.g.f16086a, B.l.k("Trouble instantiating + ", str5), e10);
                    }
                    if (gVar == null) {
                        androidx.work.l.e().c(str4, "Could not create Input Merger " + rVar.f8452d);
                        g();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rVar.f8453e);
                    arrayList.addAll(sVar.t(str));
                    dVarA = gVar.a(arrayList);
                }
                androidx.work.d dVar = dVarA;
                UUID uuidFromString = UUID.fromString(str);
                ExecutorService executorService = bVar.f16044a;
                X1.a aVar = this.f4903g;
                W1.y yVar = new W1.y(workDatabase, aVar);
                W1.w wVar = new W1.w(workDatabase, this.f4906j, aVar);
                WorkerParameters.a aVar2 = this.f4900d;
                X1.a aVar3 = this.f4903g;
                List<String> list = this.f4910n;
                int i10 = rVar.f8459k;
                int i11 = rVar.f8468t;
                androidx.work.s sVar2 = bVar.f16046c;
                WorkerParameters workerParameters = new WorkerParameters(uuidFromString, dVar, list, aVar2, i10, i11, executorService, aVar3, sVar2, yVar, wVar);
                if (this.f4902f == null) {
                    this.f4902f = sVar2.a(this.f4897a, str3, workerParameters);
                }
                androidx.work.k kVar = this.f4902f;
                if (kVar == null) {
                    androidx.work.l.e().c(str4, "Could not create Worker " + str3);
                    g();
                    return;
                }
                if (kVar.isUsed()) {
                    androidx.work.l.e().c(str4, "Received an already-used Worker " + str3 + "; Worker Factory should return new instances");
                    g();
                    return;
                }
                this.f4902f.setUsed();
                workDatabase.c();
                try {
                    if (sVar.p(str) == WorkInfo$State.ENQUEUED) {
                        sVar.l(str, WorkInfo$State.RUNNING);
                        sVar.u(str);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    workDatabase.o();
                    workDatabase.f();
                    if (!z10) {
                        f();
                        return;
                    }
                    if (h()) {
                        return;
                    }
                    W1.u uVar = new W1.u(this.f4897a, this.f4901e, this.f4902f, workerParameters.f16038j, this.f4903g);
                    X1.b bVar2 = (X1.b) aVar;
                    bVar2.f9329c.execute(uVar);
                    androidx.work.impl.utils.futures.b<Void> bVar3 = uVar.f8780a;
                    A3.f fVar = new A3.f(8, this, bVar3);
                    W1.r rVar2 = new W1.r();
                    androidx.work.impl.utils.futures.b<androidx.work.k.a> bVar4 = this.f4913q;
                    bVar4.c(fVar, rVar2);
                    bVar3.c(new E(this, bVar3), bVar2.f9329c);
                    bVar4.c(new F(this, this.f4911o), bVar2.f9327a);
                    return;
                } catch (Throwable th) {
                    workDatabase.f();
                    throw th;
                }
            }
            f();
            workDatabase.o();
            androidx.work.l.e().a(str4, str3 + " is not in ENQUEUED state. Nothing more to do");
            workDatabase.f();
        } catch (Throwable th2) {
            workDatabase.f();
            throw th2;
        }
    }
}
