package G;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0623a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadFactoryC0624b f2324b;

    public /* synthetic */ ThreadFactoryC0623a(int i10, ThreadFactoryC0624b threadFactoryC0624b) {
        this.f2323a = i10;
        this.f2324b = threadFactoryC0624b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        final int i10;
        int i11;
        C0626d.f2330a.getClass();
        int[] iArr = C0626d.f2331b;
        int length = iArr.length;
        int i12 = 0;
        while (true) {
            i10 = this.f2323a;
            if (i12 >= length) {
                i11 = 10;
                break;
            }
            if (i10 >= iArr[i12]) {
                i11 = i12 + 1;
                break;
            }
            i12++;
        }
        Thread threadNewThread = this.f2324b.newThread(new Runnable() { // from class: G.c
            @Override // java.lang.Runnable
            public final void run() {
                C0626d c0626d = C0626d.f2330a;
                Process.setThreadPriority(i10);
                runnable.run();
            }
        });
        Intrinsics.checkNotNullExpressionValue(threadNewThread, "newThread(...)");
        threadNewThread.setPriority(i11);
        return threadNewThread;
    }
}
