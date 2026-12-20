package W1;

import N1.C;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f8750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f8752d;

    public d(C c10, String str, boolean z10) {
        this.f8750b = c10;
        this.f8751c = str;
        this.f8752d = z10;
    }

    @Override // W1.e
    public final void b() {
        C c10 = this.f8750b;
        WorkDatabase workDatabase = c10.f4883c;
        workDatabase.c();
        try {
            Iterator it = workDatabase.v().o(this.f8751c).iterator();
            while (it.hasNext()) {
                e.a(c10, (String) it.next());
            }
            workDatabase.o();
            workDatabase.f();
            if (this.f8752d) {
                N1.t.a(c10.f4882b, c10.f4883c, c10.f4885e);
            }
        } catch (Throwable th) {
            workDatabase.f();
            throw th;
        }
    }
}
