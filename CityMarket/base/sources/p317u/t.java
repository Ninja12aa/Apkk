package p317u;

import A0.d;
import android.os.CancellationSignal;

/* JADX INFO: compiled from: CancellationSignalProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f36460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CancellationSignal f36461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f36462c;

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    public class a implements c {
        public a(t tVar) {
        }
    }

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    public static class b {
        private b() {
        }

        public static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        public static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    public interface c {
    }

    public t() {
        this.f36460a = new a(this);
    }

    public t(c cVar) {
        this.f36460a = cVar;
    }
}
