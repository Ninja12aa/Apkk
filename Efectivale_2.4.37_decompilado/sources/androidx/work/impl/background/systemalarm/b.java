package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.i;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.model.k;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements ExecutionListener {

    /* renamed from: g, reason: collision with root package name */
    private static final String f5034g = i.f("CommandHandler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f5035b;

    /* renamed from: e, reason: collision with root package name */
    private final Map f5036e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final Object f5037f = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        this.f5035b = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent c(Context context, String str, boolean z6) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z6);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent e(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent f(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    private void g(Intent intent, int i6, SystemAlarmDispatcher systemAlarmDispatcher) {
        i.c().a(f5034g, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new c(this.f5035b, i6, systemAlarmDispatcher).a();
    }

    private void h(Intent intent, int i6, SystemAlarmDispatcher systemAlarmDispatcher) {
        Bundle extras = intent.getExtras();
        synchronized (this.f5037f) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                i c7 = i.c();
                String str = f5034g;
                c7.a(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (!this.f5036e.containsKey(string)) {
                    d dVar = new d(this.f5035b, i6, string, systemAlarmDispatcher);
                    this.f5036e.put(string, dVar);
                    dVar.e();
                } else {
                    i.c().a(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(Intent intent, int i6) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z6 = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        i.c().a(f5034g, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i6)), new Throwable[0]);
        d(string, z6);
    }

    private void j(Intent intent, int i6, SystemAlarmDispatcher systemAlarmDispatcher) {
        i.c().a(f5034g, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i6)), new Throwable[0]);
        systemAlarmDispatcher.g().u();
    }

    private void k(Intent intent, int i6, SystemAlarmDispatcher systemAlarmDispatcher) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        i c7 = i.c();
        String str = f5034g;
        c7.a(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase q6 = systemAlarmDispatcher.g().q();
        q6.c();
        try {
            k n6 = q6.B().n(string);
            if (n6 == null) {
                i.c().h(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (n6.f5171b.a()) {
                i.c().h(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long a7 = n6.a();
            if (!n6.b()) {
                i.c().a(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(a7)), new Throwable[0]);
                a.c(this.f5035b, systemAlarmDispatcher.g(), string, a7);
            } else {
                i.c().a(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(a7)), new Throwable[0]);
                a.c(this.f5035b, systemAlarmDispatcher.g(), string, a7);
                systemAlarmDispatcher.k(new SystemAlarmDispatcher.b(systemAlarmDispatcher, a(this.f5035b), i6));
            }
            q6.r();
        } finally {
            q6.g();
        }
    }

    private void l(Intent intent, SystemAlarmDispatcher systemAlarmDispatcher) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        i.c().a(f5034g, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        systemAlarmDispatcher.g().z(string);
        a.a(this.f5035b, systemAlarmDispatcher.g(), string);
        systemAlarmDispatcher.d(string, false);
    }

    private static boolean m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.work.impl.ExecutionListener
    public void d(String str, boolean z6) {
        synchronized (this.f5037f) {
            try {
                ExecutionListener executionListener = (ExecutionListener) this.f5036e.remove(str);
                if (executionListener != null) {
                    executionListener.d(str, z6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        boolean z6;
        synchronized (this.f5037f) {
            z6 = !this.f5036e.isEmpty();
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(Intent intent, int i6, SystemAlarmDispatcher systemAlarmDispatcher) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g(intent, i6, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            j(intent, i6, systemAlarmDispatcher);
            return;
        }
        if (!m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            i.c().b(f5034g, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k(intent, i6, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            h(intent, i6, systemAlarmDispatcher);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            l(intent, systemAlarmDispatcher);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            i(intent, i6);
        } else {
            i.c().h(f5034g, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }
}
