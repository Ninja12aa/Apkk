package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.i;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.utils.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class SystemAlarmService extends i implements SystemAlarmDispatcher.CommandsCompletedListener {

    /* renamed from: g, reason: collision with root package name */
    private static final String f5030g = androidx.work.i.f("SystemAlarmService");

    /* renamed from: e, reason: collision with root package name */
    private SystemAlarmDispatcher f5031e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5032f;

    private void e() {
        SystemAlarmDispatcher systemAlarmDispatcher = new SystemAlarmDispatcher(this);
        this.f5031e = systemAlarmDispatcher;
        systemAlarmDispatcher.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.CommandsCompletedListener
    public void a() {
        this.f5032f = true;
        androidx.work.i.c().a(f5030g, "All commands completed in dispatcher", new Throwable[0]);
        k.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f5032f = false;
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f5032f = true;
        this.f5031e.j();
    }

    @Override // androidx.lifecycle.i, android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        if (this.f5032f) {
            androidx.work.i.c().d(f5030g, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f5031e.j();
            e();
            this.f5032f = false;
        }
        if (intent != null) {
            this.f5031e.a(intent, i7);
            return 3;
        }
        return 3;
    }
}
