package p264qa;

import Ca.k;
import Ca.l;
import Ca.p;
import T9.o;
import T9.q;
import T9.r;
import android.content.Context;
import com.onesignal.debug.LogLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p203md.n;

/* JADX INFO: compiled from: LoggerLifecycleManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B¿\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012 \b\u0002\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012 \b\u0002\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00130\u0012\u0012 \b\u0002\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u0012\u0012\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\t¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lqa/a;", "Li9/e;", "Lt9/a;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lz9/b;", "featureManagerProvider", "Lkotlin/Function2;", "LCa/k;", "platformProviderFactory", "LCa/j;", "logger", "Lkotlin/Function1;", "", "LCa/e;", "fileStoreFactory", "Lkotlin/Function3;", "LCa/c;", "crashHandlerFactory", "LCa/b;", "anrDetectorFactory", "LCa/f;", "LCa/i;", "remoteTelemetryFactory", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;LCa/j;Lkotlin/jvm/functions/Function1;Lmd/n;Lmd/n;Lkotlin/jvm/functions/Function2;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p136i9.e<p311t9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f35300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<p406z9.b> f35301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function2<Context, Function0<? extends p406z9.b>, k> f35302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Ca.j f35303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Function1<String, Ca.e> f35304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final n<k, Ca.e, Ca.j, Ca.c> f35305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final n<k, Ca.e, Ca.j, Ca.b> f35306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Function2<k, Ca.f, Ca.i> f35307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Object f35308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final r f35310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public Ca.c f35312m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public Ca.b f35313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public Ca.i f35314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public l f35315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public p264qa.c f35316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public LogLevel f35317r;

    /* JADX INFO: renamed from: qa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/content/Context;", "ctx", "Lkotlin/Function0;", "Lz9/b;", "fm", "LT9/o;", "invoke", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)LT9/o;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class C0445a extends Lambda implements Function2<Context, Function0<? extends p406z9.b>, o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0445a f35318a = new C0445a();

        public C0445a() {
            super(2);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final o invoke(Context context, Function0<? extends p406z9.b> function0) {
            Context ctx = context;
            Function0<? extends p406z9.b> fm = function0;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(fm, "fm");
            return q.a(fm, ctx);
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "path", "LT9/e;", "invoke", "(Ljava/lang/String;)LT9/e;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, T9.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f35319a = new b();

        public b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final T9.e invoke(String str) {
            String path = str;
            Intrinsics.checkNotNullParameter(path, "path");
            return new T9.e(path);
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"LCa/k;", "pp", "LCa/e;", "store", "LCa/j;", "log", "LT9/b;", "invoke", "(LCa/k;LCa/e;LCa/j;)LT9/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements n<k, Ca.e, Ca.j, T9.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f35320a = new c();

        public c() {
            super(3);
        }

        @Override // p203md.n
        public final T9.b a(k kVar, Ca.e eVar, Ca.j jVar) {
            k pp = kVar;
            Ca.e store = eVar;
            Ca.j log = jVar;
            Intrinsics.checkNotNullParameter(pp, "pp");
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(log, "log");
            return new T9.b(B8.h.k(pp, store, log), log);
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"LCa/k;", "pp", "LCa/e;", "store", "LCa/j;", "log", "LT9/a;", "invoke", "(LCa/k;LCa/e;LCa/j;)LT9/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements n<k, Ca.e, Ca.j, T9.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f35321a = new d();

        public d() {
            super(3);
        }

        @Override // p203md.n
        public final T9.a a(k kVar, Ca.e eVar, Ca.j jVar) {
            k pp = kVar;
            Ca.e store = eVar;
            Ca.j log = jVar;
            Intrinsics.checkNotNullParameter(pp, "pp");
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(log, "log");
            return new T9.a(B8.h.k(pp, store, log), log, 5000L, 2000L, 10000L, new p264qa.b(pp));
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LCa/k;", "pp", "LCa/f;", "sender", "LCa/i;", "invoke", "(LCa/k;LCa/f;)LCa/i;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<k, Ca.f, Ca.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f35322a = new e();

        public e() {
            super(2);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Ca.i invoke(k kVar, Ca.f fVar) {
            k pp = kVar;
            Ca.f sender = fVar;
            Intrinsics.checkNotNullParameter(pp, "pp");
            Intrinsics.checkNotNullParameter(sender, "sender");
            p.f1022a.getClass();
            return p.a(pp, sender);
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/onesignal/debug/LogLevel;", "invoke", "(Lcom/onesignal/debug/LogLevel;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class f extends Lambda implements Function1<LogLevel, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f35323a = new f();

        public f() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Boolean invoke(LogLevel logLevel) {
            LogLevel it = logLevel;
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LCa/e;", "invoke", "()LCa/e;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function0<Ca.e> {
        public g() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Ca.e invoke() {
            a aVar = a.this;
            return aVar.f35304e.invoke(aVar.f().h());
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class h extends Lambda implements Function0<Boolean> {
        public h() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            a.this.f().getClass();
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LCa/k;", "invoke", "()LCa/k;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class i extends Lambda implements Function0<k> {
        public i() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final k invoke() {
            a aVar = a.this;
            return aVar.f35302c.invoke(aVar.f35300a, aVar.f35301b);
        }
    }

    /* JADX INFO: compiled from: LoggerLifecycleManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "level", "Lcom/onesignal/debug/LogLevel;", "invoke", "(Lcom/onesignal/debug/LogLevel;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class j extends Lambda implements Function1<LogLevel, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LogLevel f35327a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(LogLevel logLevel) {
            super(1);
            this.f35327a = logLevel;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Boolean invoke(LogLevel logLevel) {
            LogLevel level = logLevel;
            Intrinsics.checkNotNullParameter(level, "level");
            LogLevel logLevel2 = LogLevel.NONE;
            LogLevel logLevel3 = this.f35327a;
            return Boolean.valueOf(logLevel3 != logLevel2 && level.compareTo(logLevel3) <= 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull Context context, @NotNull Function0<? extends p406z9.b> featureManagerProvider, @NotNull Function2<? super Context, ? super Function0<? extends p406z9.b>, ? extends k> platformProviderFactory, @NotNull Ca.j logger, @NotNull Function1<? super String, ? extends Ca.e> fileStoreFactory, @NotNull n<? super k, ? super Ca.e, ? super Ca.j, ? extends Ca.c> crashHandlerFactory, @NotNull n<? super k, ? super Ca.e, ? super Ca.j, ? extends Ca.b> anrDetectorFactory, @NotNull Function2<? super k, ? super Ca.f, ? extends Ca.i> remoteTelemetryFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureManagerProvider, "featureManagerProvider");
        Intrinsics.checkNotNullParameter(platformProviderFactory, "platformProviderFactory");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(fileStoreFactory, "fileStoreFactory");
        Intrinsics.checkNotNullParameter(crashHandlerFactory, "crashHandlerFactory");
        Intrinsics.checkNotNullParameter(anrDetectorFactory, "anrDetectorFactory");
        Intrinsics.checkNotNullParameter(remoteTelemetryFactory, "remoteTelemetryFactory");
        this.f35300a = context;
        this.f35301b = featureManagerProvider;
        this.f35302c = platformProviderFactory;
        this.f35303d = logger;
        this.f35304e = fileStoreFactory;
        this.f35305f = crashHandlerFactory;
        this.f35306g = anrDetectorFactory;
        this.f35307h = remoteTelemetryFactory;
        this.f35308i = new Object();
        this.f35309j = m.b(new i());
        this.f35310k = new r(logger, new h());
        this.f35311l = m.b(new g());
    }

    public /* synthetic */ a(Context context, Function0 function0, Function2 function2, Ca.j jVar, Function1 function1, n nVar, n nVar2, Function2 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, (i10 & 4) != 0 ? C0445a.f35318a : function2, (i10 & 8) != 0 ? new T9.d() : jVar, (i10 & 16) != 0 ? b.f35319a : function1, (i10 & 32) != 0 ? c.f35320a : nVar, (i10 & 64) != 0 ? d.f35321a : nVar2, (i10 & 128) != 0 ? e.f35322a : function3);
    }

    @Override // p136i9.e
    public final void a(@NotNull p136i9.h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public final void b(p264qa.d dVar, p264qa.c cVar) {
        boolean zE;
        boolean z10 = cVar.f35329a;
        if (!z10 && (this.f35312m != null || this.f35313n != null || this.f35314o != null)) {
            d();
            this.f35316q = cVar;
            return;
        }
        boolean z11 = dVar instanceof qa.d.b;
        LogLevel logLevel = cVar.f35330b;
        if (z11) {
            if (logLevel == null) {
                logLevel = LogLevel.ERROR;
            }
            zE = e(logLevel);
        } else if (dVar instanceof p264qa.d.C0446d) {
            LogLevel logLevel2 = ((p264qa.d.C0446d) dVar).f35335b;
            S9.a.d("OneSignal: Updating logger module log level to " + logLevel2, null);
            try {
                i(logLevel2);
                zE = true;
            } catch (Throwable th) {
                Dc.a.r(th, new StringBuilder("OneSignal: Failed to update logger log level: "), th);
                zE = false;
            }
        } else {
            if (dVar instanceof qa.d.a) {
                d();
            } else {
                if (!(dVar instanceof qa.d.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (logLevel == null) {
                    logLevel = LogLevel.ERROR;
                }
                if (z10 && (this.f35312m == null || this.f35313n == null || this.f35314o == null || this.f35317r != logLevel)) {
                    zE = e(logLevel);
                } else {
                    S9.a.b("OneSignal: logger config unchanged");
                }
            }
            zE = true;
        }
        if (zE) {
            this.f35316q = cVar;
        }
    }

    public final void c(@NotNull l recorder) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        synchronized (this.f35308i) {
            try {
                l lVar = this.f35315p;
                this.f35315p = recorder;
                Ca.i iVar = this.f35314o;
                S9.a.b("OneSignal: event recorder handed over, remote telemetry is ".concat(iVar == null ? "not live yet" : "already live"));
                if (iVar == null) {
                    return;
                }
                if (lVar != null && lVar != recorder) {
                    try {
                        lVar.a(iVar);
                    } catch (Throwable th) {
                        S9.a.i("OneSignal: Error detaching the replaced event recorder: " + th.getMessage(), th);
                    }
                }
                try {
                    recorder.b(iVar);
                    S9.a.d("OneSignal: event recorder attached to the live remote telemetry", null);
                } catch (Throwable th2) {
                    S9.a.i("OneSignal: Failed to attach the event recorder to the live remote telemetry: " + th2.getMessage(), th2);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void d() {
        S9.a.d("OneSignal: Disabling logger module features", null);
        try {
            Ca.b bVar = this.f35313n;
            this.f35313n = null;
            if (bVar != null) {
                bVar.stop();
            }
        } catch (Throwable th) {
            Dc.a.r(th, new StringBuilder("OneSignal: Error stopping logger ANR detector: "), th);
        }
        try {
            Ca.c cVar = this.f35312m;
            this.f35312m = null;
            if (cVar != null) {
                cVar.unregister();
            }
        } catch (Throwable th2) {
            Dc.a.r(th2, new StringBuilder("OneSignal: Error unregistering logger crash handler: "), th2);
        }
        try {
            l lVar = this.f35315p;
            Ca.i iVar = this.f35314o;
            if (lVar != null && iVar != null) {
                lVar.a(iVar);
                S9.a.d("OneSignal: event recorder detached from the remote telemetry", null);
            }
        } catch (Throwable th3) {
            Dc.a.r(th3, new StringBuilder("OneSignal: Error detaching the event recorder: "), th3);
        }
        try {
            Ca.i iVar2 = this.f35314o;
            this.f35314o = null;
            this.f35317r = null;
            S9.a aVar = S9.a.f7866a;
            f shouldSend = f.f35323a;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(shouldSend, "shouldSend");
            S9.a.f7869d = null;
            S9.a.f7870e = shouldSend;
            if (iVar2 != null) {
                iVar2.shutdown();
            }
        } catch (Throwable th4) {
            Dc.a.r(th4, new StringBuilder("OneSignal: Error disabling logger logging: "), th4);
        }
    }

    public final boolean e(LogLevel logLevel) {
        boolean z10;
        S9.a.d("OneSignal: Enabling logger module features at level " + logLevel, null);
        boolean z11 = false;
        try {
            h();
            z10 = true;
        } catch (Throwable th) {
            Dc.a.r(th, new StringBuilder("OneSignal: Failed to start logger crash handler: "), th);
            z10 = false;
        }
        try {
            g();
        } catch (Throwable th2) {
            Dc.a.r(th2, new StringBuilder("OneSignal: Failed to start logger ANR detector: "), th2);
            z10 = false;
        }
        try {
            if (this.f35314o == null || this.f35317r != logLevel) {
                i(logLevel);
            }
            z11 = z10;
        } catch (Throwable th3) {
            Dc.a.r(th3, new StringBuilder("OneSignal: Failed to start logger logging: "), th3);
        }
        if (!z11) {
            S9.a.i("OneSignal: Some logger features did not start; will retry on the next config refresh", null);
        }
        return z11;
    }

    public final k f() {
        return (k) this.f35309j.getValue();
    }

    public final void g() {
        if (this.f35313n != null) {
            return;
        }
        Ca.b bVarA = this.f35306g.a(f(), (Ca.e) this.f35311l.getValue(), this.f35303d);
        try {
            bVarA.start();
            this.f35313n = bVarA;
            S9.a.d("OneSignal: logger ANR detector started", null);
        } catch (Throwable th) {
            try {
                bVarA.stop();
            } catch (Throwable th2) {
                Dc.a.r(th2, new StringBuilder("OneSignal: Error unwinding a partially started logger ANR detector: "), th2);
            }
            throw th;
        }
    }

    public final void h() {
        if (this.f35312m != null) {
            return;
        }
        Ca.c cVarA = this.f35305f.a(f(), (Ca.e) this.f35311l.getValue(), this.f35303d);
        try {
            cVarA.a();
            this.f35312m = cVarA;
            S9.a.d("OneSignal: logger crash handler initialized — logs at: " + f().h(), null);
        } catch (Throwable th) {
            try {
                cVarA.unregister();
            } catch (Throwable th2) {
                Dc.a.r(th2, new StringBuilder("OneSignal: Error unwinding a partially initialized logger crash handler: "), th2);
            }
            throw th;
        }
    }

    public final void i(LogLevel logLevel) {
        Ca.i iVarInvoke = this.f35307h.invoke(f(), this.f35310k);
        j shouldSend = new j(logLevel);
        Ca.i iVar = this.f35314o;
        this.f35314o = iVarInvoke;
        this.f35317r = logLevel;
        S9.a.f7866a.getClass();
        Intrinsics.checkNotNullParameter(shouldSend, "shouldSend");
        S9.a.f7869d = iVarInvoke;
        S9.a.f7870e = shouldSend;
        try {
            l lVar = this.f35315p;
            if (lVar != null) {
                lVar.b(iVarInvoke);
                S9.a.d("OneSignal: event recorder attached to the remote telemetry at level " + logLevel, null);
            }
        } catch (Throwable th) {
            Dc.a.r(th, new StringBuilder("OneSignal: Failed to attach the event recorder: "), th);
        }
        if (iVar != null) {
            try {
                iVar.shutdown();
            } catch (Throwable th2) {
                Dc.a.r(th2, new StringBuilder("OneSignal: Error shutting down previous logger telemetry: "), th2);
            }
        }
        S9.a.d("OneSignal: logger module logging active at level " + logLevel, null);
    }

    @Override // p136i9.e
    public final void j(p136i9.g gVar, String tag) {
        p311t9.a model = (p311t9.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "HYDRATE")) {
            R9.e.f6514a.getClass();
            if (R9.e.f6515b) {
                try {
                    p264qa.c cVar = new p264qa.c(model.getRemoteLoggingParams().isEnabled(), model.getRemoteLoggingParams().getLogLevel());
                    synchronized (this.f35308i) {
                        p264qa.e eVar = p264qa.e.f35336a;
                        p264qa.c cVar2 = this.f35316q;
                        eVar.getClass();
                        b(p264qa.e.a(cVar2, cVar), cVar);
                        Unit unit = Unit.f31176a;
                    }
                } catch (Throwable th) {
                    Dc.a.r(th, new StringBuilder("OneSignal: Failed to refresh logger module from remote config: "), th);
                }
            }
        }
    }
}
