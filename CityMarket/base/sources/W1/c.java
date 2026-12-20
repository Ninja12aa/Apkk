package W1;

import N1.C;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f8748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8749c;

    public c(C c10, String str) {
        this.f8748b = c10;
        this.f8749c = str;
    }

    @Override // W1.e
    public final void b() {
        C c10 = this.f8748b;
        WorkDatabase workDatabase = c10.f4883c;
        workDatabase.c();
        try {
            Iterator it = workDatabase.v().s(this.f8749c).iterator();
            while (it.hasNext()) {
                e.a(c10, (String) it.next());
            }
            workDatabase.o();
            workDatabase.f();
            N1.t.a(c10.f4882b, c10.f4883c, c10.f4885e);
        } catch (Throwable th) {
            workDatabase.f();
            throw th;
        }
    }
}
