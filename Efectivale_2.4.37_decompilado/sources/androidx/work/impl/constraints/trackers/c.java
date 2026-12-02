package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.i;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c extends d {

    /* renamed from: h, reason: collision with root package name */
    private static final String f5080h = i.f("BrdcstRcvrCnstrntTrckr");

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f5081g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.h(context, intent);
            }
        }
    }

    public c(Context context, TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        this.f5081g = new a();
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void e() {
        i.c().a(f5080h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f5085b.registerReceiver(this.f5081g, g());
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void f() {
        i.c().a(f5080h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f5085b.unregisterReceiver(this.f5081g);
    }

    public abstract IntentFilter g();

    public abstract void h(Context context, Intent intent);
}
