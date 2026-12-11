package com.onesignal.logger;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* compiled from: LogLoggingHelper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/onesignal/logger/LogLoggingHelper;", "", "()V", "log", "", "telemetry", "Lcom/onesignal/logger/ILogTelemetry;", "level", "", "message", "exceptionType", "exceptionMessage", "exceptionStacktrace", "(Lcom/onesignal/logger/ILogTelemetry;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogLoggingHelper {
    public static final LogLoggingHelper INSTANCE = new LogLoggingHelper();

    private LogLoggingHelper() {
    }

    public static /* synthetic */ Object log$default(LogLoggingHelper logLoggingHelper, ILogTelemetry iLogTelemetry, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        return logLoggingHelper.log(iLogTelemetry, str, str2, str3, str4, str5, continuation);
    }

    public final Object log(ILogTelemetry iLogTelemetry, String str, String str2, String str3, String str4, String str5, Continuation<? super Unit> continuation) throws Exception {
        Map createMapBuilder = MapsKt.createMapBuilder();
        createMapBuilder.put("log.message", str2);
        createMapBuilder.put("log.level", str);
        if (str3 != null) {
            createMapBuilder.put("exception.type", str3);
        }
        if (str4 != null) {
            createMapBuilder.put("exception.message", str4);
        }
        if (str5 != null) {
            createMapBuilder.put("exception.stacktrace", str5);
        }
        Object emit = iLogTelemetry.emit(new LogRecord(LogSeverity.INSTANCE.fromLevelName(str), str2, MapsKt.build(createMapBuilder), null, null, 24, null), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }
}
