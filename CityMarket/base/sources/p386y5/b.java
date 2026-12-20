package p386y5;

import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f37842b = Executors.defaultThreadFactory();

    public b(@NonNull String str) {
        C3247p.i(str, "Name must not be null");
        this.f37841a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.f37842b.newThread(new d(runnable, 0));
        threadNewThread.setName(this.f37841a);
        return threadNewThread;
    }
}
