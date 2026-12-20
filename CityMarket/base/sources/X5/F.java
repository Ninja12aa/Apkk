package X5;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements OnCompleteListener, Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M5.e f9431d = new M5.e(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseArray f9432e = new SparseArray(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f9433f = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public G f9435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Task f9436c;

    public final void a() {
        if (this.f9436c == null || this.f9435b == null) {
            return;
        }
        f9432e.delete(this.f9434a);
        f9431d.removeCallbacks(this);
        G g10 = this.f9435b;
        if (g10 != null) {
            Task task = this.f9436c;
            int i10 = G.f9437d;
            g10.a(task);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task task) {
        this.f9436c = task;
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        f9432e.delete(this.f9434a);
    }
}
