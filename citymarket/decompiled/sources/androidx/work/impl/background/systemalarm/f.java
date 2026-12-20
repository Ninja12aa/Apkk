package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.work.l;
import h1.p;

/* loaded from: classes.dex */
public class f implements a1.e {

    /* renamed from: b, reason: collision with root package name */
    private static final String f5103b = l.f("SystemAlarmScheduler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f5104a;

    public f(Context context) {
        this.f5104a = context.getApplicationContext();
    }

    private void b(p pVar) {
        l.c().a(f5103b, String.format("Scheduling work with workSpecId %s", pVar.f28359a), new Throwable[0]);
        this.f5104a.startService(b.f(this.f5104a, pVar.f28359a));
    }

    @Override // a1.e
    public boolean a() {
        return true;
    }

    @Override // a1.e
    public void d(String str) {
        this.f5104a.startService(b.g(this.f5104a, str));
    }

    @Override // a1.e
    public void e(p... pVarArr) {
        for (p pVar : pVarArr) {
            b(pVar);
        }
    }
}
