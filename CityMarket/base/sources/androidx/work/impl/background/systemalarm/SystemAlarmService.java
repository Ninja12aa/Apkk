package androidx.work.impl.background.systemalarm;

import P1.e;
import W1.s;
import W1.t;
import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.ServiceC1497u;
import androidx.work.l;
import java.util.LinkedHashMap;
import java.util.Map;
import p174kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends ServiceC1497u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f16103d = l.g("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f16104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16105c;

    public final void a() {
        this.f16105c = true;
        l.e().a(f16103d, "All commands completed in dispatcher");
        String str = s.f8776a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (t.f8777a) {
            linkedHashMap.putAll(t.f8778b);
            Unit unit = Unit.f31176a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                l.e().h(s.f8776a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.ServiceC1497u, android.app.Service
    public final void onCreate() {
        super.onCreate();
        e eVar = new e(this);
        this.f16104b = eVar;
        if (eVar.f5908i != null) {
            l.e().c(e.f5899j, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            eVar.f5908i = this;
        }
        this.f16105c = false;
    }

    @Override // androidx.lifecycle.ServiceC1497u, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f16105c = true;
        e eVar = this.f16104b;
        eVar.getClass();
        l.e().a(e.f5899j, "Destroying SystemAlarmDispatcher");
        eVar.f5903d.e(eVar);
        eVar.f5908i = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f16105c) {
            l.e().f(f16103d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            e eVar = this.f16104b;
            eVar.getClass();
            l lVarE = l.e();
            String str = e.f5899j;
            lVarE.a(str, "Destroying SystemAlarmDispatcher");
            eVar.f5903d.e(eVar);
            eVar.f5908i = null;
            e eVar2 = new e(this);
            this.f16104b = eVar2;
            if (eVar2.f5908i != null) {
                l.e().c(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                eVar2.f5908i = this;
            }
            this.f16105c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f16104b.a(i11, intent);
        return 3;
    }
}
