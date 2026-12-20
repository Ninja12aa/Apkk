package U1;

import N1.C;
import N1.InterfaceC0917e;
import V1.k;
import V1.r;
import V1.u;
import W1.q;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p183l7.h;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements R1.c, InterfaceC0917e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f8266j = l.g("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f8267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.a f8268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f8270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f8271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f8272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f8273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R1.d f8274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SystemForegroundService f8275i;

    public c(@NonNull Context context) {
        this.f8269c = new Object();
        C cB = C.b(context);
        this.f8267a = cB;
        this.f8268b = cB.f4884d;
        this.f8270d = null;
        this.f8271e = new LinkedHashMap();
        this.f8273g = new HashSet();
        this.f8272f = new HashMap();
        this.f8274h = new R1.e(cB.f4890j, this);
        cB.f4886f.a(this);
    }

    public c(@NonNull Context context, @NonNull C c10, @NonNull R1.d dVar) {
        this.f8269c = new Object();
        this.f8267a = c10;
        this.f8268b = c10.f4884d;
        this.f8270d = null;
        this.f8271e = new LinkedHashMap();
        this.f8273g = new HashSet();
        this.f8272f = new HashMap();
        this.f8274h = dVar;
        c10.f4886f.a(this);
    }

    @NonNull
    public static Intent a(@NonNull Context context, @NonNull k kVar, @NonNull androidx.work.e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.f16083a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.f16084b);
        intent.putExtra("KEY_NOTIFICATION", eVar.f16085c);
        intent.putExtra("KEY_WORKSPEC_ID", kVar.f8436a);
        intent.putExtra("KEY_GENERATION", kVar.f8437b);
        return intent;
    }

    @NonNull
    public static Intent c(@NonNull Context context, @NonNull k kVar, @NonNull androidx.work.e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", kVar.f8436a);
        intent.putExtra("KEY_GENERATION", kVar.f8437b);
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.f16083a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.f16084b);
        intent.putExtra("KEY_NOTIFICATION", eVar.f16085c);
        return intent;
    }

    @Override // N1.InterfaceC0917e
    public final void b(@NonNull k kVar, boolean z10) {
        Map.Entry entry;
        synchronized (this.f8269c) {
            try {
                r rVar = (r) this.f8272f.remove(kVar);
                if (rVar != null ? this.f8273g.remove(rVar) : false) {
                    ((R1.e) this.f8274h).b(this.f8273g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        androidx.work.e eVar = (androidx.work.e) this.f8271e.remove(kVar);
        if (kVar.equals(this.f8270d) && this.f8271e.size() > 0) {
            Iterator it = this.f8271e.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f8270d = (k) entry.getKey();
            if (this.f8275i != null) {
                androidx.work.e eVar2 = (androidx.work.e) entry.getValue();
                SystemForegroundService systemForegroundService = this.f8275i;
                systemForegroundService.f16112b.post(new androidx.work.impl.foreground.a(systemForegroundService, eVar2.f16083a, eVar2.f16085c, eVar2.f16084b));
                SystemForegroundService systemForegroundService2 = this.f8275i;
                systemForegroundService2.f16112b.post(new e(systemForegroundService2, eVar2.f16083a));
            }
        }
        SystemForegroundService systemForegroundService3 = this.f8275i;
        if (eVar == null || systemForegroundService3 == null) {
            return;
        }
        l.e().a(f8266j, "Removing Notification (id: " + eVar.f16083a + ", workSpecId: " + kVar + ", notificationType: " + eVar.f16084b);
        systemForegroundService3.f16112b.post(new e(systemForegroundService3, eVar.f16083a));
    }

    @Override // R1.c
    public final void d(@NonNull ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            String str = rVar.f8449a;
            l.e().a(f8266j, B.l.k("Constraints unmet for WorkSpec ", str));
            k kVarA = u.a(rVar);
            C c10 = this.f8267a;
            c10.f4884d.a(new q(c10, new N1.u(kVarA), true));
        }
    }

    @Override // R1.c
    public final void e(@NonNull List<r> list) {
    }

    public final void f(@NonNull Intent intent) {
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        k kVar = new k(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        l lVarE = l.e();
        StringBuilder sb2 = new StringBuilder("Notifying with (id:");
        sb2.append(intExtra);
        sb2.append(", workSpecId: ");
        sb2.append(stringExtra);
        sb2.append(", notificationType :");
        lVarE.a(f8266j, h.g(sb2, intExtra2, ")"));
        if (notification == null || this.f8275i == null) {
            return;
        }
        androidx.work.e eVar = new androidx.work.e(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f8271e;
        linkedHashMap.put(kVar, eVar);
        if (this.f8270d == null) {
            this.f8270d = kVar;
            SystemForegroundService systemForegroundService = this.f8275i;
            systemForegroundService.f16112b.post(new androidx.work.impl.foreground.a(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.f8275i;
        systemForegroundService2.f16112b.post(new d(systemForegroundService2, intExtra, notification));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i10 |= ((androidx.work.e) ((Map.Entry) it.next()).getValue()).f16084b;
        }
        androidx.work.e eVar2 = (androidx.work.e) linkedHashMap.get(this.f8270d);
        if (eVar2 != null) {
            SystemForegroundService systemForegroundService3 = this.f8275i;
            systemForegroundService3.f16112b.post(new androidx.work.impl.foreground.a(systemForegroundService3, eVar2.f16083a, eVar2.f16085c, i10));
        }
    }

    public final void g() {
        this.f8275i = null;
        synchronized (this.f8269c) {
            ((R1.e) this.f8274h).c();
        }
        this.f8267a.f4886f.e(this);
    }
}
