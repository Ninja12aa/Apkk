package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.q;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.l;
import i1.n;

/* loaded from: classes.dex */
public class SystemAlarmService extends q implements e.c {

    /* renamed from: d, reason: collision with root package name */
    private static final String f5064d = l.f("SystemAlarmService");

    /* renamed from: b, reason: collision with root package name */
    private e f5065b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5066c;

    private void e() {
        e eVar = new e(this);
        this.f5065b = eVar;
        eVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    public void a() {
        this.f5066c = true;
        l.c().a(f5064d, "All commands completed in dispatcher", new Throwable[0]);
        n.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.q, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f5066c = false;
    }

    @Override // androidx.lifecycle.q, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f5066c = true;
        this.f5065b.j();
    }

    @Override // androidx.lifecycle.q, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f5066c) {
            l.c().d(f5064d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f5065b.j();
            e();
            this.f5066c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f5065b.a(intent, i11);
        return 3;
    }
}
