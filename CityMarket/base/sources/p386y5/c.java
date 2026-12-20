package p386y5;

import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f37844b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadFactory f37845c = Executors.defaultThreadFactory();

    public c(@NonNull String str) {
        C3247p.i(str, "Name must not be null");
        this.f37843a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.f37845c.newThread(new d(runnable, 0));
        int andIncrement = this.f37844b.getAndIncrement();
        int length = String.valueOf(andIncrement).length();
        String str = this.f37843a;
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + length + 1);
        sb2.append(str);
        sb2.append("[");
        sb2.append(andIncrement);
        sb2.append("]");
        threadNewThread.setName(sb2.toString());
        return threadNewThread;
    }
}
