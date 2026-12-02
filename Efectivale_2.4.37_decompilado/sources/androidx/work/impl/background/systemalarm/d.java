package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.i;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.k;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements WorkConstraintsCallback, ExecutionListener, WorkTimer.TimeLimitExceededListener {

    /* renamed from: m, reason: collision with root package name */
    private static final String f5043m = i.f("DelayMetCommandHandler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f5044b;

    /* renamed from: e, reason: collision with root package name */
    private final int f5045e;

    /* renamed from: f, reason: collision with root package name */
    private final String f5046f;

    /* renamed from: g, reason: collision with root package name */
    private final SystemAlarmDispatcher f5047g;

    /* renamed from: h, reason: collision with root package name */
    private final androidx.work.impl.constraints.b f5048h;

    /* renamed from: k, reason: collision with root package name */
    private PowerManager.WakeLock f5051k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f5052l = false;

    /* renamed from: j, reason: collision with root package name */
    private int f5050j = 0;

    /* renamed from: i, reason: collision with root package name */
    private final Object f5049i = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, int i6, String str, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.f5044b = context;
        this.f5045e = i6;
        this.f5047g = systemAlarmDispatcher;
        this.f5046f = str;
        this.f5048h = new androidx.work.impl.constraints.b(context, systemAlarmDispatcher.f(), this);
    }

    private void c() {
        synchronized (this.f5049i) {
            try {
                this.f5048h.e();
                this.f5047g.h().c(this.f5046f);
                PowerManager.WakeLock wakeLock = this.f5051k;
                if (wakeLock != null && wakeLock.isHeld()) {
                    i.c().a(f5043m, String.format("Releasing wakelock %s for WorkSpec %s", this.f5051k, this.f5046f), new Throwable[0]);
                    this.f5051k.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g() {
        synchronized (this.f5049i) {
            try {
                if (this.f5050j < 2) {
                    this.f5050j = 2;
                    i c7 = i.c();
                    String str = f5043m;
                    c7.a(str, String.format("Stopping work for WorkSpec %s", this.f5046f), new Throwable[0]);
                    Intent f6 = b.f(this.f5044b, this.f5046f);
                    SystemAlarmDispatcher systemAlarmDispatcher = this.f5047g;
                    systemAlarmDispatcher.k(new SystemAlarmDispatcher.b(systemAlarmDispatcher, f6, this.f5045e));
                    if (this.f5047g.e().g(this.f5046f)) {
                        i.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f5046f), new Throwable[0]);
                        Intent e6 = b.e(this.f5044b, this.f5046f);
                        SystemAlarmDispatcher systemAlarmDispatcher2 = this.f5047g;
                        systemAlarmDispatcher2.k(new SystemAlarmDispatcher.b(systemAlarmDispatcher2, e6, this.f5045e));
                    } else {
                        i.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f5046f), new Throwable[0]);
                    }
                } else {
                    i.c().a(f5043m, String.format("Already stopped work for %s", this.f5046f), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.utils.WorkTimer.TimeLimitExceededListener
    public void a(String str) {
        i.c().a(f5043m, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void b(List list) {
        g();
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        i.c().a(f5043m, String.format("onExecuted %s, %s", str, Boolean.valueOf(z6)), new Throwable[0]);
        c();
        if (z6) {
            Intent e6 = b.e(this.f5044b, this.f5046f);
            SystemAlarmDispatcher systemAlarmDispatcher = this.f5047g;
            systemAlarmDispatcher.k(new SystemAlarmDispatcher.b(systemAlarmDispatcher, e6, this.f5045e));
        }
        if (this.f5052l) {
            Intent a7 = b.a(this.f5044b);
            SystemAlarmDispatcher systemAlarmDispatcher2 = this.f5047g;
            systemAlarmDispatcher2.k(new SystemAlarmDispatcher.b(systemAlarmDispatcher2, a7, this.f5045e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        this.f5051k = k.b(this.f5044b, String.format("%s (%s)", this.f5046f, Integer.valueOf(this.f5045e)));
        i c7 = i.c();
        String str = f5043m;
        c7.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f5051k, this.f5046f), new Throwable[0]);
        this.f5051k.acquire();
        androidx.work.impl.model.k n6 = this.f5047g.g().q().B().n(this.f5046f);
        if (n6 == null) {
            g();
            return;
        }
        boolean b7 = n6.b();
        this.f5052l = b7;
        if (!b7) {
            i.c().a(str, String.format("No constraints for %s", this.f5046f), new Throwable[0]);
            f(Collections.singletonList(this.f5046f));
        } else {
            this.f5048h.d(Collections.singletonList(n6));
        }
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void f(List list) {
        if (!list.contains(this.f5046f)) {
            return;
        }
        synchronized (this.f5049i) {
            try {
                if (this.f5050j == 0) {
                    this.f5050j = 1;
                    i.c().a(f5043m, String.format("onAllConstraintsMet for %s", this.f5046f), new Throwable[0]);
                    if (this.f5047g.e().j(this.f5046f)) {
                        this.f5047g.h().b(this.f5046f, 600000L, this);
                    } else {
                        c();
                    }
                } else {
                    i.c().a(f5043m, String.format("Already started work for %s", this.f5046f), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
