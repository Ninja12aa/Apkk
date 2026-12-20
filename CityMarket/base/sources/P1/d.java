package P1;

import F.E;
import N1.u;
import T1.m;
import V1.k;
import V1.r;
import W1.o;
import W1.s;
import W1.z;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p183l7.h;

/* JADX INFO: compiled from: DelayMetCommandHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements R1.c, z.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f5886m = l.g("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f5889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f5890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final R1.e f5891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f5894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final X1.b.a f5895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PowerManager.WakeLock f5896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f5898l;

    public d(@NonNull Context context, int i10, @NonNull e eVar, @NonNull u uVar) {
        this.f5887a = context;
        this.f5888b = i10;
        this.f5890d = eVar;
        this.f5889c = uVar.f4959a;
        this.f5898l = uVar;
        m mVar = eVar.f5904e.f4890j;
        X1.b bVar = (X1.b) eVar.f5901b;
        this.f5894h = bVar.f9327a;
        this.f5895i = bVar.f9329c;
        this.f5891e = new R1.e(mVar, this);
        this.f5897k = false;
        this.f5893g = 0;
        this.f5892f = new Object();
    }

    public static void b(d dVar) {
        k kVar = dVar.f5889c;
        String str = kVar.f8436a;
        int i10 = dVar.f5893g;
        String str2 = f5886m;
        if (i10 >= 2) {
            l.e().a(str2, "Already stopped work for " + str);
            return;
        }
        dVar.f5893g = 2;
        l.e().a(str2, "Stopping work for WorkSpec " + str);
        String str3 = b.f5876e;
        Context context = dVar.f5887a;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        b.d(intent, kVar);
        X1.b.a aVar = dVar.f5895i;
        e eVar = dVar.f5890d;
        int i11 = dVar.f5888b;
        aVar.execute(new e.b(eVar, intent, i11));
        if (!eVar.f5903d.d(kVar.f8436a)) {
            l.e().a(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        l.e().a(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        b.d(intent2, kVar);
        aVar.execute(new e.b(eVar, intent2, i11));
    }

    @Override // W1.z.a
    public final void a(@NonNull k kVar) {
        l.e().a(f5886m, "Exceeded time limits on execution for " + kVar);
        this.f5894h.execute(new E(this, 4));
    }

    public final void c() {
        synchronized (this.f5892f) {
            try {
                this.f5891e.c();
                this.f5890d.f5902c.a(this.f5889c);
                PowerManager.WakeLock wakeLock = this.f5896j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    l.e().a(f5886m, "Releasing wakelock " + this.f5896j + "for WorkSpec " + this.f5889c);
                    this.f5896j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // R1.c
    public final void d(@NonNull ArrayList arrayList) {
        this.f5894h.execute(new E(this, 4));
    }

    @Override // R1.c
    public final void e(@NonNull List<r> list) {
        Iterator<r> it = list.iterator();
        while (it.hasNext()) {
            if (V1.u.a(it.next()).equals(this.f5889c)) {
                this.f5894h.execute(new F6.m(this, 9));
                return;
            }
        }
    }

    public final void f() {
        String str = this.f5889c.f8436a;
        this.f5896j = s.a(this.f5887a, h.g(B.l.l(str, " ("), this.f5888b, ")"));
        l lVarE = l.e();
        String str2 = "Acquiring wakelock " + this.f5896j + "for WorkSpec " + str;
        String str3 = f5886m;
        lVarE.a(str3, str2);
        this.f5896j.acquire();
        r rVarQ = this.f5890d.f5904e.f4883c.v().q(str);
        if (rVarQ == null) {
            this.f5894h.execute(new E(this, 4));
            return;
        }
        boolean zB = rVarQ.b();
        this.f5897k = zB;
        if (zB) {
            this.f5891e.b(Collections.singletonList(rVarQ));
            return;
        }
        l.e().a(str3, "No constraints for " + str);
        e(Collections.singletonList(rVarQ));
    }

    public final void g(boolean z10) {
        l lVarE = l.e();
        StringBuilder sb2 = new StringBuilder("onExecuted ");
        k kVar = this.f5889c;
        sb2.append(kVar);
        sb2.append(", ");
        sb2.append(z10);
        lVarE.a(f5886m, sb2.toString());
        c();
        X1.b.a aVar = this.f5895i;
        int i10 = this.f5888b;
        e eVar = this.f5890d;
        Context context = this.f5887a;
        if (z10) {
            String str = b.f5876e;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            b.d(intent, kVar);
            aVar.execute(new e.b(eVar, intent, i10));
        }
        if (this.f5897k) {
            String str2 = b.f5876e;
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            aVar.execute(new e.b(eVar, intent2, i10));
        }
    }
}
