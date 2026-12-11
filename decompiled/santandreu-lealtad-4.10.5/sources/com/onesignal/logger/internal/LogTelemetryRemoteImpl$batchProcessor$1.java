package com.onesignal.logger.internal;

import com.onesignal.logger.otlp.EncodableRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: LogTelemetryRemoteImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
/* synthetic */ class LogTelemetryRemoteImpl$batchProcessor$1 extends FunctionReferenceImpl implements Function2<List<? extends EncodableRecord>, Continuation<? super Unit>, Object>, SuspendFunction {
    LogTelemetryRemoteImpl$batchProcessor$1(Object obj) {
        super(2, obj, LogTelemetryRemoteImpl.class, "exportBatch", "exportBatch(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends EncodableRecord> list, Continuation<? super Unit> continuation) {
        return invoke2((List<EncodableRecord>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<EncodableRecord> list, Continuation<? super Unit> continuation) {
        Object exportBatch;
        exportBatch = ((LogTelemetryRemoteImpl) this.receiver).exportBatch(list, continuation);
        return exportBatch;
    }
}
