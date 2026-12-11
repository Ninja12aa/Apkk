package com.onesignal.logger;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: ILogTelemetry.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/onesignal/logger/ILogTelemetry;", "", "emit", "", "record", "Lcom/onesignal/logger/LogRecord;", "(Lcom/onesignal/logger/LogRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceFlush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdown", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ILogTelemetry {
    Object emit(LogRecord logRecord, Continuation<? super Unit> continuation) throws Exception;

    Object forceFlush(Continuation<? super Unit> continuation) throws Exception;

    void shutdown();
}
