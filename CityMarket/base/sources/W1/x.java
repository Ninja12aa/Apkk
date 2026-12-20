package W1;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: compiled from: WorkProgressUpdater.java */
/* JADX INFO: loaded from: classes.dex */
public class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UUID f8796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.work.d f8797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.futures.b f8798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f8799d;

    public x(y yVar, UUID uuid, androidx.work.d dVar, androidx.work.impl.utils.futures.b bVar) {
        this.f8799d = yVar;
        this.f8796a = uuid;
        this.f8797b = dVar;
        this.f8798c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.work.impl.utils.futures.b bVar = this.f8798c;
        UUID uuid = this.f8796a;
        String string = uuid.toString();
        androidx.work.l lVarE = androidx.work.l.e();
        String str = y.f8800c;
        StringBuilder sb2 = new StringBuilder("Updating progress for ");
        sb2.append(uuid);
        sb2.append(" (");
        androidx.work.d dVar = this.f8797b;
        sb2.append(dVar);
        sb2.append(")");
        lVarE.a(str, sb2.toString());
        y yVar = this.f8799d;
        WorkDatabase workDatabase = yVar.f8801a;
        WorkDatabase workDatabase2 = yVar.f8801a;
        workDatabase.c();
        try {
            V1.r rVarQ = workDatabase2.v().q(string);
            if (rVarQ == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (rVarQ.f8450b == WorkInfo$State.RUNNING) {
                workDatabase2.u().b(new V1.o(string, dVar));
            } else {
                androidx.work.l.e().h(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            bVar.k(null);
            workDatabase2.o();
        } catch (Throwable th) {
            try {
                androidx.work.l.e().d(y.f8800c, "Error updating Worker progress", th);
                bVar.l(th);
            } finally {
                workDatabase2.f();
            }
        }
    }
}
