package io.sentry.android.replay.util;

import io.sentry.ProfilingTraceData;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReplayExecutorService.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\u0019\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"Lio/sentry/android/replay/util/CompletedFuture;", "Ljava/util/concurrent/Future;", "", "()V", "cancel", "", "mayInterruptIfRunning", "get", ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, "", "unit", "Ljava/util/concurrent/TimeUnit;", "isCancelled", "isDone", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CompletedFuture implements Future<Unit> {
    public static final int $stable = 0;
    public static final CompletedFuture INSTANCE = new CompletedFuture();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return false;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: get, reason: avoid collision after fix types in other method */
    public void get2() {
    }

    @Override // java.util.concurrent.Future
    /* renamed from: get, reason: avoid collision after fix types in other method */
    public void get2(long timeout, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    private CompletedFuture() {
    }

    @Override // java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Unit get() {
        get2();
        return Unit.INSTANCE;
    }

    @Override // java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Unit get(long j, TimeUnit timeUnit) {
        get2(j, timeUnit);
        return Unit.INSTANCE;
    }
}
