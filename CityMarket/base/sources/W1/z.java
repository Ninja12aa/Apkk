package W1;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: compiled from: WorkTimer.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f8803e = androidx.work.l.g("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.p f8804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f8805b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f8806c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8807d = new Object();

    /* JADX INFO: compiled from: WorkTimer.java */
    public interface a {
        void a(@NonNull V1.k kVar);
    }

    /* JADX INFO: compiled from: WorkTimer.java */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z f8808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V1.k f8809b;

        public b(@NonNull z zVar, @NonNull V1.k kVar) {
            this.f8808a = zVar;
            this.f8809b = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.f8808a.f8807d) {
                try {
                    if (((b) this.f8808a.f8805b.remove(this.f8809b)) != null) {
                        a aVar = (a) this.f8808a.f8806c.remove(this.f8809b);
                        if (aVar != null) {
                            aVar.a(this.f8809b);
                        }
                    } else {
                        androidx.work.l.e().a("WrkTimerRunnable", "Timer with " + this.f8809b + " is already marked as complete.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public z(@NonNull androidx.work.p pVar) {
        this.f8804a = pVar;
    }

    public final void a(@NonNull V1.k kVar) {
        synchronized (this.f8807d) {
            try {
                if (((b) this.f8805b.remove(kVar)) != null) {
                    androidx.work.l.e().a(f8803e, "Stopping timer for " + kVar);
                    this.f8806c.remove(kVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
