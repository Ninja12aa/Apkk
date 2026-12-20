package R9;

import E.z;
import android.os.SystemClock;
import com.onesignal.debug.internal.crash.BlockClassification;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnrCheckEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"LR9/a;", "", "", "anrThresholdMs", "checkIntervalMs", "backgroundThresholdMs", "frozenSlackMs", "dedupWindowMs", "LR9/d;", "clock", "<init>", "(JJJJJLR9/d;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final d f6500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final AtomicLong f6501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final AtomicLong f6502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final AtomicLong f6503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f6504j;

    /* JADX INFO: renamed from: R9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnrCheckEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LR9/a$a;", "", "<init>", "()V", "", "NEVER_REPORTED", "J", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0104a {
        private C0104a() {
        }

        public /* synthetic */ C0104a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AnrCheckEvaluator.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6505a;

        static {
            int[] iArr = new int[BlockClassification.values().length];
            try {
                iArr[BlockClassification.FROZEN_PROCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlockClassification.RESPONSIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlockClassification.FOREGROUND_ANR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlockClassification.BACKGROUND_WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f6505a = iArr;
        }
    }

    static {
        new C0104a(null);
    }

    public a(long j10, long j11, long j12, long j13, long j14, @NotNull d clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.f6495a = j10;
        this.f6496b = j11;
        this.f6497c = j12;
        this.f6498d = j13;
        this.f6499e = j14;
        this.f6500f = clock;
        ((z) clock).getClass();
        int i10 = T9.a.f7967k;
        this.f6501g = new AtomicLong(SystemClock.uptimeMillis());
        this.f6502h = new AtomicLong(0L);
        this.f6503i = new AtomicLong(0L);
        this.f6504j = new AtomicBoolean(false);
    }

    public final c a(long j10, AtomicLong atomicLong, boolean z10) {
        ((z) this.f6500f).getClass();
        int i10 = T9.a.f7967k;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j11 = atomicLong.get();
        if (j11 != 0) {
            long j12 = jUptimeMillis - j11;
            if (j12 <= this.f6499e) {
                return new c.b(j10, j12, z10);
            }
        }
        atomicLong.set(jUptimeMillis);
        return z10 ? new c.C0105c(j10) : new c.a(j10);
    }
}
