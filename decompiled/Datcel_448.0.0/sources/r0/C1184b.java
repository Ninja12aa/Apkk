package r0;

import android.util.Log;
import com.google.firebase.storage.v;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: r0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1184b extends FutureTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RunnableC1183a f15662a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184b(RunnableC1183a runnableC1183a, v vVar) {
        super(vVar);
        this.f15662a = runnableC1183a;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        RunnableC1183a runnableC1183a = this.f15662a;
        try {
            Object obj = get();
            if (runnableC1183a.f15660d.get()) {
                return;
            }
            runnableC1183a.a(obj);
        } catch (InterruptedException e9) {
            Log.w("AsyncTask", e9);
        } catch (CancellationException unused) {
            if (runnableC1183a.f15660d.get()) {
                return;
            }
            runnableC1183a.a(null);
        } catch (ExecutionException e10) {
            throw new RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
        } catch (Throwable th) {
            throw new RuntimeException("An error occurred while executing doInBackground()", th);
        }
    }
}
