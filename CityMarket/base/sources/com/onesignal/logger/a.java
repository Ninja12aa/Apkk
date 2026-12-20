package com.onesignal.logger;

import Ca.g;
import Ca.o;
import S9.b;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013ad.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogLoggingHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/logger/a;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f25908a = new a();

    private a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    @Nullable
    public static Object a(@NotNull g gVar, @NotNull String level, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull b bVar) {
        LogSeverity logSeverity;
        d builder = new d();
        builder.put("log.message", str);
        builder.put("log.level", level);
        if (str2 != null) {
            builder.put("exception.type", str2);
        }
        if (str3 != null) {
            builder.put("exception.message", str3);
        }
        if (str4 != null) {
            builder.put("exception.stacktrace", str4);
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        d dVarC = builder.c();
        LogSeverity.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(level, "level");
        String upperCase = level.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase) {
            case "INFO":
                logSeverity = LogSeverity.INFO;
                break;
            case "WARN":
                logSeverity = LogSeverity.WARN;
                break;
            case "DEBUG":
                logSeverity = LogSeverity.DEBUG;
                break;
            case "ERROR":
                logSeverity = LogSeverity.ERROR;
                break;
            case "FATAL":
                logSeverity = LogSeverity.FATAL;
                break;
            case "VERBOSE":
                logSeverity = LogSeverity.TRACE;
                break;
            default:
                logSeverity = LogSeverity.INFO;
                break;
        }
        Object objC = gVar.c(new o(logSeverity, str, dVarC, null, null, 24, null), bVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f31176a;
    }
}
