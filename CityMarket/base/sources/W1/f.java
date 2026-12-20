package W1;

import N1.C;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnqueueRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f8754c = androidx.work.l.g("EnqueueRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N1.w f8755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N1.o f8756b;

    public f(@NonNull N1.w wVar) {
        this(wVar, new N1.o());
    }

    public f(@NonNull N1.w wVar, @NonNull N1.o oVar) {
        this.f8755a = wVar;
        this.f8756b = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01b3  */
    public static boolean a(@NonNull N1.w wVar) {
        boolean zA;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        List<N1.w> list = wVar.f4969g;
        String str = f8754c;
        if (list != null) {
            zA = false;
            for (N1.w wVar2 : list) {
                if (wVar2.f4970h) {
                    androidx.work.l.e().h(str, "Already enqueued work ids (" + TextUtils.join(", ", wVar2.f4967e) + ")");
                } else {
                    zA |= a(wVar2);
                }
            }
        } else {
            zA = false;
        }
        String[] strArr = (String[]) N1.w.c(wVar).toArray(new String[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C c10 = wVar.f4963a;
        WorkDatabase workDatabase = c10.f4883c;
        boolean z19 = strArr != null && strArr.length > 0;
        if (z19) {
            int length = strArr.length;
            int i10 = 0;
            z11 = false;
            z12 = false;
            z10 = true;
            while (true) {
                if (i10 < length) {
                    String str2 = strArr[i10];
                    V1.r rVarQ = workDatabase.v().q(str2);
                    if (rVarQ == null) {
                        androidx.work.l.e().c(str, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    } else {
                        WorkInfo$State workInfo$State = rVarQ.f8450b;
                        z10 &= workInfo$State == WorkInfo$State.SUCCEEDED;
                        if (workInfo$State == WorkInfo$State.FAILED) {
                            z12 = true;
                        } else if (workInfo$State == WorkInfo$State.CANCELLED) {
                            z11 = true;
                        }
                        i10++;
                    }
                }
                z13 = zA;
                z17 = true;
                z16 = false;
                wVar.f4970h = z17;
                return z13 | z16;
            }
        }
        z10 = true;
        z11 = false;
        z12 = false;
        String str3 = wVar.f4964b;
        boolean zIsEmpty = TextUtils.isEmpty(str3);
        if (zIsEmpty || z19) {
            z13 = zA;
            z14 = z19;
            z15 = false;
        } else {
            ArrayList arrayListE = workDatabase.v().e(str3);
            if (arrayListE.isEmpty()) {
                z13 = zA;
                z14 = z19;
            } else {
                ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.APPEND;
                ExistingWorkPolicy existingWorkPolicy2 = wVar.f4965c;
                if (existingWorkPolicy2 == existingWorkPolicy || existingWorkPolicy2 == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                    V1.b bVarQ = workDatabase.q();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = arrayListE.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        V1.r.b bVar = (V1.r.b) it.next();
                        boolean z20 = zA;
                        if (!bVarQ.d(bVar.f8469a)) {
                            WorkInfo$State workInfo$State2 = WorkInfo$State.SUCCEEDED;
                            WorkInfo$State workInfo$State3 = bVar.f8470b;
                            boolean z21 = (workInfo$State3 == workInfo$State2) & z10;
                            if (workInfo$State3 == WorkInfo$State.FAILED) {
                                z12 = true;
                            } else if (workInfo$State3 == WorkInfo$State.CANCELLED) {
                                z11 = true;
                            }
                            arrayList.add(bVar.f8469a);
                            z10 = z21;
                        }
                        bVarQ = bVarQ;
                        it = it2;
                        zA = z20;
                    }
                    z13 = zA;
                    List listEmptyList = arrayList;
                    listEmptyList = arrayList;
                    if (existingWorkPolicy2 == ExistingWorkPolicy.APPEND_OR_REPLACE && (z11 || z12)) {
                        V1.s sVarV = workDatabase.v();
                        Iterator it3 = sVarV.e(str3).iterator();
                        while (it3.hasNext()) {
                            sVarV.a(((V1.r.b) it3.next()).f8469a);
                        }
                        z11 = false;
                        z12 = false;
                        listEmptyList = Collections.emptyList();
                    }
                    strArr = (String[]) listEmptyList.toArray(strArr);
                    z14 = strArr.length > 0;
                } else {
                    if (existingWorkPolicy2 == ExistingWorkPolicy.KEEP) {
                        Iterator it4 = arrayListE.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                WorkInfo$State workInfo$State4 = ((V1.r.b) it4.next()).f8470b;
                                boolean z22 = z19;
                                if (workInfo$State4 == WorkInfo$State.ENQUEUED || workInfo$State4 == WorkInfo$State.RUNNING) {
                                    z13 = zA;
                                    z17 = true;
                                    z16 = false;
                                    wVar.f4970h = z17;
                                    return z13 | z16;
                                }
                                z19 = z22;
                            }
                        }
                    }
                    boolean z23 = z19;
                    new d(c10, str3, false).run();
                    V1.s sVarV2 = workDatabase.v();
                    Iterator it5 = arrayListE.iterator();
                    while (it5.hasNext()) {
                        sVarV2.a(((V1.r.b) it5.next()).f8469a);
                    }
                    z13 = zA;
                    z14 = z23;
                    z15 = true;
                }
            }
            z15 = false;
        }
        for (androidx.work.r rVar : wVar.f4966d) {
            V1.r workSpec = rVar.f16172b;
            if (!z14 || z10) {
                z18 = z15;
                workSpec.f8462n = jCurrentTimeMillis;
            } else if (z12) {
                z18 = z15;
                workSpec.f8450b = WorkInfo$State.FAILED;
            } else {
                z18 = z15;
                if (z11) {
                    workSpec.f8450b = WorkInfo$State.CANCELLED;
                } else {
                    workSpec.f8450b = WorkInfo$State.BLOCKED;
                }
            }
            long j10 = jCurrentTimeMillis;
            boolean z24 = workSpec.f8450b == WorkInfo$State.ENQUEUED ? true : z18;
            V1.s sVarV3 = workDatabase.v();
            List<N1.s> schedulers = c10.f4885e;
            boolean z25 = z24;
            Intrinsics.checkNotNullParameter(schedulers, "schedulers");
            Intrinsics.checkNotNullParameter(workSpec, "workSpec");
            sVarV3.h(workSpec);
            UUID uuid = rVar.f16171a;
            if (z14) {
                int length2 = strArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    int i12 = length2;
                    String str4 = strArr[i11];
                    C c11 = c10;
                    String string = uuid.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
                    workDatabase.q().c(new V1.a(string, str4));
                    i11++;
                    length2 = i12;
                    strArr = strArr;
                    c10 = c11;
                }
            }
            String[] strArr2 = strArr;
            C c12 = c10;
            V1.w wVarW = workDatabase.w();
            String string2 = uuid.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "id.toString()");
            wVarW.b(string2, rVar.f16173c);
            if (!zIsEmpty) {
                V1.m mVarT = workDatabase.t();
                String string3 = uuid.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "id.toString()");
                mVarT.a(new V1.l(str3, string3));
            }
            z15 = z25;
            jCurrentTimeMillis = j10;
            strArr = strArr2;
            c10 = c12;
        }
        z16 = z15;
        z17 = true;
        wVar.f4970h = z17;
        return z13 | z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N1.o oVar = this.f8756b;
        N1.w wVar = this.f8755a;
        try {
            wVar.getClass();
            C c10 = wVar.f4963a;
            if (N1.w.b(wVar, new HashSet())) {
                throw new IllegalStateException("WorkContinuation has cycles (" + wVar + ")");
            }
            WorkDatabase workDatabase = c10.f4883c;
            workDatabase.c();
            try {
                boolean zA = a(wVar);
                workDatabase.o();
                workDatabase.f();
                if (zA) {
                    l.a(c10.f4881a, RescheduleReceiver.class, true);
                    N1.t.a(c10.f4882b, c10.f4883c, c10.f4885e);
                }
                oVar.a(androidx.work.n.f16168a);
            } catch (Throwable th) {
                workDatabase.f();
                throw th;
            }
        } catch (Throwable th2) {
            oVar.a(new androidx.work.n.b.a(th2));
        }
    }
}
