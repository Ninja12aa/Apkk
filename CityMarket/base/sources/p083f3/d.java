package p083f3;

import C2.c;
import android.content.Context;
import com.emarsys.core.storage.i;
import com.emarsys.core.util.log.LogLevel;
import org.jetbrains.annotations.NotNull;
import p098g3.e;
import p174kotlin.Metadata;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 #2\u00020\u0001:\u0001#BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0012J2\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001cH\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0012J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0012J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/emarsys/core/util/log/Logger;", "", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "shardRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/shard/ShardModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "logLevelStorage", "Lcom/emarsys/core/storage/Storage;", "", "verboseConsoleLoggingEnabled", "", "context", "Landroid/content/Context;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/core/storage/Storage;ZLandroid/content/Context;)V", "handleLog", "", "logLevel", "Lcom/emarsys/core/util/log/LogLevel;", "logEntry", "Lcom/emarsys/core/util/log/entry/LogEntry;", "onCompleted", "Lkotlin/Function0;", "logToConsole", "persistLog", "currentThreadName", "shouldLogBasedOnRemoteConfig", "isNotLogLog", "isAppStartLog", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f27256h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final ArrayDeque<e> f27257i = new ArrayDeque<>(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J2.a f27258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<p019b3.a, C2.d> f27259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Q2.a f27260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final R2.a f27261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final i<String> f27262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Context f27264g;

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0007J\u001a\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0007J\u001a\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/emarsys/core/util/log/Logger$Companion;", "", "<init>", "()V", "TAG", "", "queue", "Lkotlin/collections/ArrayDeque;", "Lcom/emarsys/core/util/log/entry/LogEntry;", "getQueue", "()Lkotlin/collections/ArrayDeque;", "log", "", "logEntry", "info", "strict", "", "error", "debug", "metric", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void a(@NotNull e logEntry, boolean z10) {
            Intrinsics.checkNotNullParameter(logEntry, "logEntry");
            G2.a.f2408a.getClass();
            if (G2.a.C0032a.f2410b != null) {
                if (!z10) {
                    d.a(((j) G2.b.a()).q(), LogLevel.DEBUG, logEntry);
                } else if (Intrinsics.a(((j) G2.b.a()).q().f27262e.get(), "DEBUG")) {
                    d.a(((j) G2.b.a()).q(), LogLevel.DEBUG, logEntry);
                }
            }
        }

        public static void b(@NotNull e logEntry) {
            Intrinsics.checkNotNullParameter(logEntry, "logEntry");
            G2.a.f2408a.getClass();
            if (G2.a.C0032a.f2410b != null) {
                d.a(((j) G2.b.a()).q(), LogLevel.ERROR, logEntry);
            }
        }

        public static void c(a aVar, e logEntry) {
            aVar.getClass();
            Intrinsics.checkNotNullParameter(logEntry, "logEntry");
            G2.a.f2408a.getClass();
            if (G2.a.C0032a.f2410b != null) {
                d.a(((j) G2.b.a()).q(), LogLevel.INFO, logEntry);
            }
        }
    }

    /* JADX INFO: compiled from: Logger.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27265a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.TRACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f27265a = iArr;
        }
    }

    public d(@NotNull J2.a concurrentHandlerHolder, @NotNull c<p019b3.a, C2.d> shardRepository, @NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider, @NotNull i<String> logLevelStorage, boolean z10, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(shardRepository, "shardRepository");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(logLevelStorage, "logLevelStorage");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f27258a = concurrentHandlerHolder;
        this.f27259b = shardRepository;
        this.f27260c = timestampProvider;
        this.f27261d = uuidProvider;
        this.f27262e = logLevelStorage;
        this.f27263f = z10;
        this.f27264g = context;
    }

    public static void a(d dVar, LogLevel logLevel, e logEntry) {
        dVar.getClass();
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(logEntry, "logEntry");
        dVar.f27258a.f3391a.a(new p083f3.b(logLevel, logEntry, dVar, Thread.currentThread().getName(), (Object) null, 0));
    }
}
