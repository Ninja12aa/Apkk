package T9;

import E.z;
import F.E;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.onesignal.common.threading.C;
import com.onesignal.debug.internal.crash.BlockClassification;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AndroidLogAnrDetector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fBE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LT9/a;", "LCa/b;", "LCa/d;", "crashReporter", "LCa/j;", "logger", "", "anrThresholdMs", "checkIntervalMs", "backgroundThresholdMs", "Lkotlin/Function0;", "", "isAppInForeground", "<init>", "(LCa/d;LCa/j;JJJLkotlin/jvm/functions/Function0;)V", "b", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Ca.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7967k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ca.d f7968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ca.j f7969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function0<Boolean> f7971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Handler f7972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f7973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final R9.a f7974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Thread f7975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public F6.m f7976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public E f7977j;

    /* JADX INFO: renamed from: T9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidLogAnrDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C0108a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0108a f7978a = new C0108a();

        public C0108a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: AndroidLogAnrDetector.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LT9/a$b;", "", "<init>", "()V", "", "FROZEN_PROCESS_SLACK_MS", "J", "MIN_TIME_BETWEEN_ANR_REPORTS_MS", "", "TAG", "Ljava/lang/String;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
    }

    public a(@NotNull Ca.d crashReporter, @NotNull Ca.j logger, long j10, long j11, long j12, @NotNull Function0<Boolean> isAppInForeground) {
        Intrinsics.checkNotNullParameter(crashReporter, "crashReporter");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(isAppInForeground, "isAppInForeground");
        this.f7968a = crashReporter;
        this.f7969b = logger;
        this.f7970c = j11;
        this.f7971d = isAppInForeground;
        this.f7972e = new Handler(Looper.getMainLooper());
        this.f7973f = new AtomicBoolean(false);
        this.f7974g = new R9.a(j10, j11, j12, 2000L, 30000L, new z(6));
    }

    public /* synthetic */ a(Ca.d dVar, Ca.j jVar, long j10, long j11, long j12, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, jVar, (i10 & 4) != 0 ? 5000L : j10, (i10 & 8) != 0 ? 2000L : j11, (i10 & 16) != 0 ? 10000L : j12, (i10 & 32) != 0 ? C0108a.f7978a : function0);
    }

    public final void a() throws InterruptedException {
        boolean zBooleanValue;
        R9.c dVar;
        BlockClassification blockClassification;
        E e10 = this.f7977j;
        if (e10 == null) {
            return;
        }
        this.f7972e.post(e10);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Thread.sleep(this.f7970c);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        Ca.j jVar = this.f7969b;
        try {
            zBooleanValue = this.f7971d.invoke().booleanValue();
        } catch (Throwable th) {
            jVar.b("AndroidLogAnrDetector: could not resolve app state (" + th.getMessage() + "), assuming foreground");
            zBooleanValue = true;
        }
        R9.a aVar = this.f7974g;
        boolean andSet = aVar.f6504j.getAndSet(false);
        AtomicLong atomicLong = aVar.f6501g;
        AtomicLong atomicLong2 = aVar.f6502h;
        AtomicLong atomicLong3 = aVar.f6503i;
        R9.d dVar2 = aVar.f6500f;
        if (andSet) {
            try {
                ((z) dVar2).getClass();
                atomicLong.set(SystemClock.uptimeMillis());
            } catch (Throwable unused) {
            }
            atomicLong2.set(0L);
            atomicLong3.set(0L);
            dVar = R9.c.e.f6513a;
        } else {
            ((z) dVar2).getClass();
            long jUptimeMillis3 = SystemClock.uptimeMillis() - atomicLong.get();
            long j10 = zBooleanValue ? aVar.f6495a : aVar.f6497c;
            long j11 = aVar.f6496b;
            if (jUptimeMillis2 - j11 > aVar.f6498d) {
                blockClassification = BlockClassification.FROZEN_PROCESS;
            } else if (jUptimeMillis3 <= j10) {
                blockClassification = BlockClassification.RESPONSIVE;
            } else {
                blockClassification = zBooleanValue ? BlockClassification.FOREGROUND_ANR : BlockClassification.BACKGROUND_WARNING;
            }
            int i10 = R9.a.b.f6505a[blockClassification.ordinal()];
            if (i10 == 1) {
                atomicLong.set(SystemClock.uptimeMillis());
                dVar = new R9.c.d(jUptimeMillis2, j11);
            } else if (i10 == 2) {
                atomicLong2.set(0L);
                atomicLong3.set(0L);
                dVar = R9.c.e.f6513a;
            } else if (i10 == 3) {
                dVar = aVar.a(jUptimeMillis3, atomicLong2, true);
            } else {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar = aVar.a(jUptimeMillis3, atomicLong3, false);
            }
        }
        if (dVar instanceof R9.c.e) {
            return;
        }
        if (dVar instanceof R9.c.d) {
            StringBuilder sb2 = new StringBuilder("AndroidLogAnrDetector: watchdog overslept ");
            R9.c.d dVar3 = (R9.c.d) dVar;
            sb2.append(dVar3.f6511a);
            sb2.append("ms (expected ");
            sb2.append(dVar3.f6512b);
            sb2.append("ms); process was frozen, not blocked");
            jVar.b(sb2.toString());
            return;
        }
        if (dVar instanceof R9.c.b) {
            StringBuilder sb3 = new StringBuilder("AndroidLogAnrDetector: block still ongoing (");
            R9.c.b bVar = (R9.c.b) dVar;
            sb3.append(bVar.f6507a);
            sb3.append("ms), already reported ");
            sb3.append(bVar.f6508b);
            sb3.append("ms ago");
            jVar.b(sb3.toString());
            return;
        }
        boolean z10 = dVar instanceof R9.c.C0105c;
        Ca.d dVar4 = this.f7968a;
        if (z10) {
            StringBuilder sb4 = new StringBuilder("AndroidLogAnrDetector: ANR detected! Main thread unresponsive for ");
            R9.c.C0105c c0105c = (R9.c.C0105c) dVar;
            sb4.append(c0105c.f6510a);
            sb4.append("ms (foreground)");
            jVar.c(sb4.toString());
            long j12 = c0105c.f6510a;
            try {
                Thread thread = Looper.getMainLooper().getThread();
                Intrinsics.checkNotNullExpressionValue(thread, "getThread(...)");
                StackTraceElement[] stackTrace = thread.getStackTrace();
                Intrinsics.c(stackTrace);
                if (c.a(stackTrace)) {
                    String name = thread.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    C.f25610a.getClass();
                    dVar4.a(R9.b.a(name, stackTrace, j12, C.a()));
                    jVar.c("AndroidLogAnrDetector: ANR report saved");
                } else {
                    jVar.b("AndroidLogAnrDetector: ANR not OneSignal-related, skipping report");
                }
                return;
            } catch (Throwable th2) {
                jVar.a("AndroidLogAnrDetector: failed to report ANR: " + th2.getMessage());
                return;
            }
        }
        if (dVar instanceof R9.c.a) {
            StringBuilder sb5 = new StringBuilder("AndroidLogAnrDetector: main thread blocked ");
            R9.c.a aVar2 = (R9.c.a) dVar;
            sb5.append(aVar2.f6506a);
            sb5.append("ms while backgrounded — warning, not ANR");
            jVar.c(sb5.toString());
            long j13 = aVar2.f6506a;
            try {
                Thread thread2 = Looper.getMainLooper().getThread();
                Intrinsics.checkNotNullExpressionValue(thread2, "getThread(...)");
                StackTraceElement[] stackTrace2 = thread2.getStackTrace();
                Intrinsics.c(stackTrace2);
                if (c.a(stackTrace2)) {
                    String name2 = thread2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    C.f25610a.getClass();
                    dVar4.b(R9.b.b(name2, stackTrace2, j13, C.a()));
                    jVar.c("AndroidLogAnrDetector: background block warning recorded");
                } else {
                    jVar.b("AndroidLogAnrDetector: background block not OneSignal-related, skipping");
                }
            } catch (Throwable th3) {
                jVar.a("AndroidLogAnrDetector: failed to record background block: " + th3.getMessage());
            }
        }
    }

    @Override // Ca.b
    public final void start() {
        boolean andSet = this.f7973f.getAndSet(true);
        Ca.j jVar = this.f7969b;
        if (andSet) {
            jVar.d("AndroidLogAnrDetector: already monitoring, skipping start");
            return;
        }
        R9.a aVar = this.f7974g;
        aVar.f6504j.set(false);
        AtomicLong atomicLong = aVar.f6501g;
        ((z) aVar.f6500f).getClass();
        atomicLong.set(SystemClock.uptimeMillis());
        this.f7977j = new E(this, 5);
        this.f7976i = new F6.m(this, 10);
        Thread thread = new Thread(this.f7976i, "OneSignal-Log-ANR-Watchdog");
        thread.setDaemon(true);
        thread.start();
        this.f7975h = thread;
        jVar.c("AndroidLogAnrDetector: ANR detection started");
    }

    @Override // Ca.b
    public final void stop() {
        boolean andSet = this.f7973f.getAndSet(false);
        Ca.j jVar = this.f7969b;
        if (!andSet) {
            jVar.d("AndroidLogAnrDetector: not monitoring, skipping stop");
            return;
        }
        Thread thread = this.f7975h;
        if (thread != null) {
            thread.interrupt();
        }
        this.f7975h = null;
        this.f7976i = null;
        E e10 = this.f7977j;
        if (e10 != null) {
            this.f7972e.removeCallbacks(e10);
        }
        this.f7977j = null;
        jVar.c("AndroidLogAnrDetector: ANR detection stopped");
    }
}
