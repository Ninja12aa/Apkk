package androidx.work.impl.workers;

import F6.m;
import R1.c;
import V1.r;
import Y1.a;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.futures.b;
import androidx.work.k;
import androidx.work.l;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/k;", "LR1/c;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConstraintTrackingWorker extends k implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final WorkerParameters f16154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Object f16155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f16156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b<k.a> f16157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public k f16158j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.f16154f = workerParameters;
        this.f16155g = new Object();
        this.f16157i = b.j();
    }

    @Override // R1.c
    public final void d(@NotNull ArrayList workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        l.e().a(a.f9875a, "Constraints changed for " + workSpecs);
        synchronized (this.f16155g) {
            this.f16156h = true;
            Unit unit = Unit.f31176a;
        }
    }

    @Override // R1.c
    public final void e(@NotNull List<r> workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
    }

    @Override // androidx.work.k
    public final void onStopped() {
        super.onStopped();
        k kVar = this.f16158j;
        if (kVar == null || kVar.isStopped()) {
            return;
        }
        kVar.stop();
    }

    @Override // androidx.work.k
    @NotNull
    public final ListenableFuture<k.a> startWork() {
        getBackgroundExecutor().execute(new m(this, 16));
        b<k.a> future = this.f16157i;
        Intrinsics.checkNotNullExpressionValue(future, "future");
        return future;
    }
}
