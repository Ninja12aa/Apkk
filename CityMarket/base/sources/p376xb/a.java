package p376xb;

import android.content.BroadcastReceiver;
import android.os.SystemClock;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p207n1.m;
import p316te.Q0;

/* JADX INFO: compiled from: BroadcastCompletion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lxb/a;", "", "", "receiverName", "Landroid/content/BroadcastReceiver$PendingResult;", "pendingResult", "", "timeoutMs", "<init>", "(Ljava/lang/String;Landroid/content/BroadcastReceiver$PendingResult;Ljava/lang/Long;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final ScheduledThreadPoolExecutor f37401f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f37402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final BroadcastReceiver.PendingResult f37403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f37405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ScheduledFuture<?> f37406e;

    /* JADX INFO: renamed from: xb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BroadcastCompletion.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lxb/a$a;", "", "<init>", "()V", "", "RECONSTRUCTIBLE_WORK_TIMEOUT_MS", "J", "SOFT_DEADLINE_MS", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "deadlineExecutor", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0494a {
        private C0494a() {
        }

        public /* synthetic */ C0494a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0494a(null);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new Q0());
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setKeepAliveTime(30L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        f37401f = scheduledThreadPoolExecutor;
    }

    public a(@NotNull String receiverName, @Nullable BroadcastReceiver.PendingResult pendingResult, @Nullable Long l9) {
        ScheduledFuture<?> scheduledFutureSchedule;
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        this.f37402a = receiverName;
        this.f37403b = pendingResult;
        this.f37404c = SystemClock.elapsedRealtime();
        this.f37405d = new AtomicBoolean(false);
        if (l9 != null) {
            scheduledFutureSchedule = f37401f.schedule(new m(this, 4), l9.longValue(), TimeUnit.MILLISECONDS);
        } else {
            scheduledFutureSchedule = null;
        }
        this.f37406e = scheduledFutureSchedule;
    }

    public /* synthetic */ a(String str, BroadcastReceiver.PendingResult pendingResult, Long l9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, pendingResult, (i10 & 4) != 0 ? null : l9);
    }

    public final void a(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.f37405d.compareAndSet(false, true)) {
            ScheduledFuture<?> scheduledFuture = this.f37406e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            BroadcastReceiver.PendingResult pendingResult = this.f37403b;
            if (pendingResult != null) {
                pendingResult.finish();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f37404c;
            String str = this.f37402a;
            if (jElapsedRealtime >= 4000) {
                S9.a.i(str + " durable handoff finished after " + jElapsedRealtime + "ms (" + reason + ')', null);
                return;
            }
            S9.a.b(str + " durable handoff finished after " + jElapsedRealtime + "ms (" + reason + ')');
        }
    }
}
