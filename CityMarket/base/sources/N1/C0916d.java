package N1;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: N1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultRunnableScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class C0916d implements androidx.work.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4926a;

    public C0916d() {
        this.f4926a = A0.g.a(Looper.getMainLooper());
    }

    public C0916d(@NonNull Handler handler) {
        this.f4926a = handler;
    }
}
