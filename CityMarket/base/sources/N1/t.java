package N1;

import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4958a = androidx.work.l.g("Schedulers");

    private t() {
    }

    public static void a(@NonNull androidx.work.b bVar, @NonNull WorkDatabase workDatabase, List<s> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        V1.s sVarV = workDatabase.v();
        workDatabase.c();
        try {
            ArrayList arrayListG = sVarV.g(bVar.f16051h);
            ArrayList arrayListB = sVarV.b();
            if (arrayListG.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = arrayListG.iterator();
                while (it.hasNext()) {
                    sVarV.d(jCurrentTimeMillis, ((V1.r) it.next()).f8449a);
                }
            }
            workDatabase.o();
            workDatabase.f();
            if (arrayListG.size() > 0) {
                V1.r[] rVarArr = (V1.r[]) arrayListG.toArray(new V1.r[arrayListG.size()]);
                for (s sVar : list) {
                    if (sVar.a()) {
                        sVar.f(rVarArr);
                    }
                }
            }
            if (arrayListB.size() > 0) {
                V1.r[] rVarArr2 = (V1.r[]) arrayListB.toArray(new V1.r[arrayListB.size()]);
                for (s sVar2 : list) {
                    if (!sVar2.a()) {
                        sVar2.f(rVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.f();
            throw th;
        }
    }
}
