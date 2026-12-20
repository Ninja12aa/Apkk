package P1;

import N1.C;
import N1.InterfaceC0917e;
import N1.u;
import N1.v;
import V1.h;
import V1.i;
import V1.k;
import V1.r;
import W1.q;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CommandHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements InterfaceC0917e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5876e = l.g("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5878b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5879c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f5880d;

    public b(@NonNull Context context, @NonNull v vVar) {
        this.f5877a = context;
        this.f5880d = vVar;
    }

    public static k c(@NonNull Intent intent) {
        return new k(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(@NonNull Intent intent, @NonNull k kVar) {
        intent.putExtra("KEY_WORKSPEC_ID", kVar.f8436a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", kVar.f8437b);
    }

    public final void a(@NonNull e eVar, @NonNull Intent intent, int i10) {
        List<u> listC;
        ArrayList arrayList;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            l.e().a(f5876e, "Handling constraints changed " + intent);
            c cVar = new c(this.f5877a, i10, eVar);
            e eVar2 = cVar.f5884c;
            ArrayList<r> arrayListI = eVar2.f5904e.f4883c.v().i();
            String str = ConstraintProxy.f16097a;
            Iterator it = arrayListI.iterator();
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            while (it.hasNext()) {
                androidx.work.c cVar2 = ((r) it.next()).f8458j;
                z10 |= cVar2.f16064d;
                z11 |= cVar2.f16062b;
                z12 |= cVar2.f16065e;
                z13 |= cVar2.f16061a != NetworkType.NOT_REQUIRED;
                if (z10 && z11 && z12 && z13) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f16098a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = cVar.f5882a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
            context.sendBroadcast(intent2);
            R1.e eVar3 = cVar.f5885d;
            eVar3.b(arrayListI);
            ArrayList<r> arrayList2 = new ArrayList(arrayListI.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (r rVar : arrayListI) {
                String str3 = rVar.f8449a;
                if (jCurrentTimeMillis >= rVar.a() && (!rVar.b() || eVar3.a(str3))) {
                    arrayList2.add(rVar);
                }
            }
            for (r rVar2 : arrayList2) {
                String str4 = rVar2.f8449a;
                k kVarA = V1.u.a(rVar2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, kVarA);
                l.e().a(c.f5881e, android.support.v4.media.session.c.k("Creating a delay_met command for workSpec with id (", str4, ")"));
                ((X1.b) eVar2.f5901b).f9329c.execute(new e.b(eVar2, intent3, cVar.f5883b));
            }
            eVar3.c();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            l.e().a(f5876e, "Handling reschedule " + intent + ", " + i10);
            eVar.f5904e.f();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            l.e().c(f5876e, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k kVarC = c(intent);
            String str5 = f5876e;
            l.e().a(str5, "Handling schedule work for " + kVarC);
            WorkDatabase workDatabase = eVar.f5904e.f4883c;
            workDatabase.c();
            try {
                r rVarQ = workDatabase.v().q(kVarC.f8436a);
                if (rVarQ == null) {
                    l.e().h(str5, "Skipping scheduling " + kVarC + " because it's no longer in the DB");
                } else if (rVarQ.f8450b.isFinished()) {
                    l.e().h(str5, "Skipping scheduling " + kVarC + "because it is finished.");
                } else {
                    long jA = rVarQ.a();
                    boolean zB = rVarQ.b();
                    Context context2 = this.f5877a;
                    if (zB) {
                        l.e().a(str5, "Opportunistically setting an alarm for " + kVarC + "at " + jA);
                        a.b(context2, workDatabase, kVarC, jA);
                        Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                        ((X1.b) eVar.f5901b).f9329c.execute(new e.b(eVar, intent4, i10));
                    } else {
                        l.e().a(str5, "Setting up Alarms for " + kVarC + "at " + jA);
                        a.b(context2, workDatabase, kVarC, jA);
                    }
                    workDatabase.o();
                }
                return;
            } finally {
                workDatabase.f();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f5879c) {
                try {
                    k kVarC2 = c(intent);
                    l lVarE = l.e();
                    String str6 = f5876e;
                    lVarE.a(str6, "Handing delay met for " + kVarC2);
                    if (this.f5878b.containsKey(kVarC2)) {
                        l.e().a(str6, "WorkSpec " + kVarC2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        d dVar = new d(this.f5877a, i10, eVar, this.f5880d.d(kVarC2));
                        this.f5878b.put(kVarC2, dVar);
                        dVar.f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                l.e().h(f5876e, "Ignoring intent " + intent);
                return;
            }
            k kVarC3 = c(intent);
            boolean z14 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            l.e().a(f5876e, "Handling onExecutionCompleted " + intent + ", " + i10);
            b(kVarC3, z14);
            return;
        }
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        boolean zContainsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
        v vVar = this.f5880d;
        if (zContainsKey) {
            int i11 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            arrayList = new ArrayList(1);
            u uVarB = vVar.b(new k(string, i11));
            if (uVarB != null) {
                listC = arrayList;
                arrayList.add(uVarB);
                listC = arrayList;
            }
        } else {
            listC = vVar.c(string);
        }
        listC = arrayList;
        for (u uVar : listC) {
            l.e().a(f5876e, B.l.k("Handing stopWork work for ", string));
            C c10 = eVar.f5904e;
            c10.f4884d.a(new q(c10, uVar, false));
            WorkDatabase workDatabase2 = eVar.f5904e.f4883c;
            k kVar = uVar.f4959a;
            String str7 = a.f5875a;
            i iVarS = workDatabase2.s();
            h hVarC = iVarS.c(kVar);
            if (hVarC != null) {
                a.a(this.f5877a, kVar, hVarC.f8431c);
                l.e().a(a.f5875a, "Removing SystemIdInfo for workSpecId (" + kVar + ")");
                iVarS.d(kVar);
            }
            eVar.b(uVar.f4959a, false);
        }
    }

    @Override // N1.InterfaceC0917e
    public final void b(@NonNull k kVar, boolean z10) {
        synchronized (this.f5879c) {
            try {
                d dVar = (d) this.f5878b.remove(kVar);
                this.f5880d.b(kVar);
                if (dVar != null) {
                    dVar.g(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
