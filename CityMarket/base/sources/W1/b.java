package W1;

import N1.C;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f8746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f8747c;

    public b(C c10, UUID uuid) {
        this.f8746b = c10;
        this.f8747c = uuid;
    }

    @Override // W1.e
    public final void b() {
        C c10 = this.f8746b;
        WorkDatabase workDatabase = c10.f4883c;
        workDatabase.c();
        try {
            e.a(c10, this.f8747c.toString());
            workDatabase.o();
            workDatabase.f();
            N1.t.a(c10.f4882b, c10.f4883c, c10.f4885e);
        } catch (Throwable th) {
            workDatabase.f();
            throw th;
        }
    }
}
