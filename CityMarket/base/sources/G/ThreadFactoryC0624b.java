package G;

import java.util.concurrent.ThreadFactory;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: renamed from: G.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0624b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ThreadFactory f2325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p300se.c f2327c;

    public /* synthetic */ ThreadFactoryC0624b(ThreadFactory threadFactory, String str, p300se.c cVar) {
        this.f2325a = threadFactory;
        this.f2326b = str;
        this.f2327c = cVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        C0626d c0626d = C0626d.f2330a;
        Thread threadNewThread = this.f2325a.newThread(runnable);
        Intrinsics.checkNotNullExpressionValue(threadNewThread, "newThread(...)");
        threadNewThread.setName(this.f2326b + StringsKt.K(2, String.valueOf(this.f2327c.b())));
        return threadNewThread;
    }
}
