package p264qa;

import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObservabilityConfigEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqa/e;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f35336a = new e();

    private e() {
    }

    @NotNull
    public static d a(@Nullable c cVar, @NotNull c cVar2) {
        LogLevel logLevel;
        Intrinsics.checkNotNullParameter(cVar2, "new");
        boolean z10 = false;
        if (cVar != null && cVar.f35329a) {
            z10 = true;
        }
        boolean z11 = cVar2.f35329a;
        LogLevel logLevel2 = cVar2.f35330b;
        if (!z10 && z11) {
            if (logLevel2 == null) {
                logLevel2 = LogLevel.ERROR;
            }
            return new d.b(logLevel2);
        }
        if (z10 && !z11) {
            return d.a.f35331a;
        }
        if (z10 && z11) {
            if ((cVar != null ? cVar.f35330b : null) != logLevel2) {
                if (cVar == null || (logLevel = cVar.f35330b) == null) {
                    logLevel = LogLevel.ERROR;
                }
                if (logLevel2 == null) {
                    logLevel2 = LogLevel.ERROR;
                }
                return new d.C0446d(logLevel, logLevel2);
            }
        }
        return d.c.f35333a;
    }
}
