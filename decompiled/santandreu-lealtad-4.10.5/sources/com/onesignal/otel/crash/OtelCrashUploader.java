package com.onesignal.otel.crash;

import com.google.firebase.messaging.Constants;
import com.onesignal.otel.IOtelLogger;
import com.onesignal.otel.IOtelOpenTelemetryRemote;
import com.onesignal.otel.IOtelPlatformProvider;
import com.onesignal.otel.config.OtelConfigCrashFile;
import io.opentelemetry.sdk.logs.data.LogRecordData;
import io.opentelemetry.sdk.logs.export.LogRecordExporter;
import io.sentry.SentryEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: OtelCrashUploader.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ2\u0010\t\u001a,\u0012(\u0012&\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f\u0018\u00010\u000e0\u000b0\nH\u0002J\u000e\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J!\u0010\u0016\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000e0\u0018H\u0000¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u001b\u0010\u001b\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0000¢\u0006\u0002\b\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/onesignal/otel/crash/OtelCrashUploader;", "", "openTelemetryRemote", "Lcom/onesignal/otel/IOtelOpenTelemetryRemote;", "platformProvider", "Lcom/onesignal/otel/IOtelPlatformProvider;", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/otel/IOtelLogger;", "(Lcom/onesignal/otel/IOtelOpenTelemetryRemote;Lcom/onesignal/otel/IOtelPlatformProvider;Lcom/onesignal/otel/IOtelLogger;)V", "getReports", "", "", "Lio/opentelemetry/sdk/logs/data/LogRecordData;", "kotlin.jvm.PlatformType", "", "internalStart", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logDiskFiles", Constants.ScionAnalytics.PARAM_LABEL, "", "logDiskFiles$com_onesignal_otel", "sendCrashReports", "reports", "", "sendCrashReports$com_onesignal_otel", "start", "summarizeRecords", "batch", "summarizeRecords$com_onesignal_otel", "Companion", "com.onesignal.otel"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OtelCrashUploader {
    private static final int MAX_BODY_PREVIEW_CHARS = 120;
    private static final int MAX_PREVIEW_ATTR_KEYS = 8;
    private static final int MAX_PREVIEW_RECORDS = 3;
    public static final long SEND_TIMEOUT_SECONDS = 30;
    private final IOtelLogger logger;
    private final IOtelOpenTelemetryRemote openTelemetryRemote;
    private final IOtelPlatformProvider platformProvider;

    public OtelCrashUploader(IOtelOpenTelemetryRemote openTelemetryRemote, IOtelPlatformProvider platformProvider, IOtelLogger logger) {
        Intrinsics.checkNotNullParameter(openTelemetryRemote, "openTelemetryRemote");
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.openTelemetryRemote = openTelemetryRemote;
        this.platformProvider = platformProvider;
        this.logger = logger;
    }

    private final Iterator<Collection<LogRecordData>> getReports() {
        Iterator<Collection<LogRecordData>> it = OtelConfigCrashFile.SdkLoggerProviderConfig.INSTANCE.getFileLogRecordStorage(this.platformProvider.getCrashStoragePath(), this.platformProvider.getMinFileAgeForReadMillis()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        return it;
    }

    public final Object start(Continuation<? super Unit> continuation) {
        String remoteLogLevel = this.platformProvider.getRemoteLogLevel();
        if (remoteLogLevel == null || Intrinsics.areEqual(remoteLogLevel, "NONE")) {
            this.logger.info("OtelCrashUploader: remote logging disabled (level: " + remoteLogLevel + ')');
            return Unit.INSTANCE;
        }
        this.logger.info("OtelCrashUploader: starting path=" + this.platformProvider.getCrashStoragePath() + " minFileAgeMs=" + this.platformProvider.getMinFileAgeForReadMillis() + " level=" + remoteLogLevel);
        logDiskFiles$com_onesignal_otel("before-read");
        Object internalStart = internalStart(continuation);
        return internalStart == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? internalStart : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object internalStart(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.onesignal.otel.crash.OtelCrashUploader$internalStart$1
            if (r0 == 0) goto L14
            r0 = r7
            com.onesignal.otel.crash.OtelCrashUploader$internalStart$1 r0 = (com.onesignal.otel.crash.OtelCrashUploader$internalStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.onesignal.otel.crash.OtelCrashUploader$internalStart$1 r0 = new com.onesignal.otel.crash.OtelCrashUploader$internalStart$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.onesignal.otel.crash.OtelCrashUploader r0 = (com.onesignal.otel.crash.OtelCrashUploader) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Iterator r7 = r6.getReports()
            r6.sendCrashReports$com_onesignal_otel(r7)
            com.onesignal.otel.IOtelPlatformProvider r7 = r6.platformProvider
            long r4 = r7.getMinFileAgeForReadMillis()
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            r0 = r6
        L52:
            java.util.Iterator r7 = r0.getReports()
            r0.sendCrashReports$com_onesignal_otel(r7)
            java.lang.String r7 = "after-upload-passes"
            r0.logDiskFiles$com_onesignal_otel(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.otel.crash.OtelCrashUploader.internalStart(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void sendCrashReports$com_onesignal_otel(Iterator<? extends Collection<? extends LogRecordData>> reports) {
        Intrinsics.checkNotNullParameter(reports, "reports");
        LogRecordExporter logExporter = this.openTelemetryRemote.getLogExporter();
        boolean z = false;
        int i = 0;
        while (reports.hasNext() && !z) {
            Collection<LogRecordData> collection = (Collection) reports.next();
            this.logger.info("OtelCrashUploader: posting batch records=" + collection.size() + " preview=[" + summarizeRecords$com_onesignal_otel(collection) + AbstractJsonLexerKt.END_LIST);
            boolean isSuccess = logExporter.export(collection).join(30L, TimeUnit.SECONDS).isSuccess();
            boolean z2 = !isSuccess;
            if (isSuccess) {
                i++;
            }
            this.logger.info("OtelCrashUploader: batch done failed=" + z2);
            z = z2;
        }
        this.logger.info("OtelCrashUploader: pass complete sentBatches=" + i + " stoppedOnFailure=" + z);
    }

    public final void logDiskFiles$com_onesignal_otel(String label) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(label, "label");
        File file = new File(this.platformProvider.getCrashStoragePath());
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            ArrayList arrayList2 = new ArrayList();
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    arrayList2.add(file2);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            arrayList = CollectionsKt.emptyList();
        }
        if (arrayList.isEmpty()) {
            this.logger.info("OtelCrashUploader: disk " + label + " — no files in " + file.getPath());
        } else {
            this.logger.info("OtelCrashUploader: disk " + label + " count=" + arrayList.size() + " [" + CollectionsKt.joinToString$default(arrayList, "; ", null, null, 0, null, new Function1<File, CharSequence>() { // from class: com.onesignal.otel.crash.OtelCrashUploader$logDiskFiles$summary$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(File file3) {
                    return "name=" + file3.getName() + " bytes=" + file3.length();
                }
            }, 30, null) + AbstractJsonLexerKt.END_LIST);
        }
    }

    public final String summarizeRecords$com_onesignal_otel(Collection<? extends LogRecordData> batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        return CollectionsKt.joinToString$default(CollectionsKt.take(batch, 3), " | ", null, null, 0, null, new Function1<LogRecordData, CharSequence>() { // from class: com.onesignal.otel.crash.OtelCrashUploader$summarizeRecords$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(LogRecordData record) {
                Object m1873constructorimpl;
                Intrinsics.checkNotNullParameter(record, "record");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    m1873constructorimpl = Result.m1873constructorimpl(record.getBody().asString());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m1873constructorimpl = Result.m1873constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl)) {
                    m1873constructorimpl = null;
                }
                String str = (String) m1873constructorimpl;
                return "severity=" + record.getSeverityText() + " body=" + (str != null ? StringsKt.take(str, 120) : null) + " attrs=[" + CollectionsKt.joinToString$default(CollectionsKt.take(record.getAttributes().asMap().keySet(), 8), ",", null, null, 0, null, null, 62, null) + AbstractJsonLexerKt.END_LIST;
            }
        }, 30, null);
    }
}
