package Ae;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p316te.J;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\u0010\u0007\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\u00060\u0003j\u0002`\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/scheduling/TaskImpl;", "Lkotlinx/coroutines/scheduling/Task;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "submissionTime", "", "taskContext", "", "Lkotlinx/coroutines/scheduling/TaskContext;", "<init>", "(Ljava/lang/Runnable;JZ)V", "run", "", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Runnable f193c;

    public h(@NotNull Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f193c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f193c.run();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f193c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(J.d(runnable));
        sb2.append(", ");
        sb2.append(this.f191a);
        sb2.append(", ");
        boolean z10 = this.f192b;
        String str = i.f194a;
        return p183l7.h.h(sb2, z10 ? "Blocking" : "Non-blocking", ']');
    }
}
