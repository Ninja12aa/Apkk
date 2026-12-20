package N1;

import android.annotation.SuppressLint;
import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: WorkerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f4895b;

    public F(G g10, String str) {
        this.f4895b = g10;
        this.f4894a = str;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"SyntheticAccessor"})
    public final void run() {
        String str = this.f4894a;
        G g10 = this.f4895b;
        try {
            try {
                androidx.work.k.a aVar = g10.f4913q.get();
                if (aVar == null) {
                    androidx.work.l.e().c(G.f4896s, g10.f4901e.f8451c + " returned a null result. Treating it as a failure.");
                } else {
                    androidx.work.l.e().a(G.f4896s, g10.f4901e.f8451c + " returned a " + aVar + ".");
                    g10.f4904h = aVar;
                }
            } catch (InterruptedException e10) {
                e = e10;
                androidx.work.l.e().d(G.f4896s, str + " failed because it threw an exception/error", e);
            } catch (CancellationException e11) {
                androidx.work.l lVarE = androidx.work.l.e();
                String str2 = G.f4896s;
                String str3 = str + " was cancelled";
                if (((androidx.work.l.a) lVarE).f16166c <= 4) {
                    Log.i(str2, str3, e11);
                }
            } catch (ExecutionException e12) {
                e = e12;
                androidx.work.l.e().d(G.f4896s, str + " failed because it threw an exception/error", e);
            }
            g10.b();
        } catch (Throwable th) {
            g10.b();
            throw th;
        }
    }
}
