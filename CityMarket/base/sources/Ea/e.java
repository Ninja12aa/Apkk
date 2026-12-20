package Ea;

import Ca.o;
import androidx.datastore.preferences.protobuf.C1443e;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import com.onesignal.logger.LogSeverity;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p316te.C3279g;
import p316te.G;

/* JADX INFO: compiled from: LogCrashReporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LEa/e;", "LCa/d;", "LCa/h;", "crashTelemetry", "LCa/j;", "logger", "<init>", "(LCa/h;LCa/j;)V", "a", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e implements Ca.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ca.h f1707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ca.j f1708b;

    /* JADX INFO: compiled from: LogCrashReporter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LEa/e$a;", "", "<init>", "()V", "", "OSSDK_CRASH_FATAL", "Ljava/lang/String;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LogCrashReporter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.logger.crash.LogCrashReporter$save$1", f = "LogCrashReporter.kt", l = {59, AbstractActivityC2525f2.f24701q}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1709a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ o f1711c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(o oVar, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f1711c = oVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return e.this.new b(this.f1711c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f1709a;
            e eVar = e.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.f31176a;
            }
            q.b(obj);
            Ca.h hVar = eVar.f1707a;
            this.f1709a = 1;
            if (hVar.c(this.f1711c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            Ca.h hVar2 = eVar.f1707a;
            this.f1709a = 2;
            if (hVar2.b() == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    public e(@NotNull Ca.h crashTelemetry, @NotNull Ca.j logger) {
        Intrinsics.checkNotNullParameter(crashTelemetry, "crashTelemetry");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f1707a = crashTelemetry;
        this.f1708b = logger;
    }

    @Override // Ca.d
    public final void a(@NotNull Ca.a crash) throws Exception {
        Intrinsics.checkNotNullParameter(crash, "crash");
        c(crash, LogSeverity.FATAL, true);
    }

    @Override // Ca.d
    public final void b(@NotNull Ca.a crash) throws Exception {
        Intrinsics.checkNotNullParameter(crash, "crash");
        c(crash, LogSeverity.WARN, false);
    }

    public final void c(Ca.a aVar, LogSeverity logSeverity, boolean z10) throws Exception {
        String str = z10 ? "crash report" : "non-fatal report";
        StringBuilder sbQ = C1443e.q("LogCrashReporter: saving ", str, " for ");
        String str2 = aVar.f1007b;
        sbQ.append(str2);
        String string = sbQ.toString();
        Ca.j jVar = this.f1708b;
        jVar.c(string);
        String str3 = aVar.f1008c;
        try {
            C3279g.f(new b(new o(logSeverity, StringsKt.G(str3) ? str2 : str3, I.h(new Pair("exception.message", str3), new Pair("exception.stacktrace", aVar.f1009d), new Pair("exception.type", str2), new Pair("ossdk.exception.thread.name", aVar.f1006a)), H.d(new Pair("ossdk.crash.fatal", Boolean.valueOf(z10))), null, 16, null), null));
            jVar.c("LogCrashReporter: " + str + " saved and flushed");
        } catch (Exception e10) {
            StringBuilder sbQ2 = C1443e.q("LogCrashReporter: failed to save ", str, ": ");
            sbQ2.append(e10.getMessage());
            jVar.a(sbQ2.toString());
            throw e10;
        }
    }
}
