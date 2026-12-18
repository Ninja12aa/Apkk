package com.dynatrace.agent.exitreason;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.exitreason.convertor.ExitReasonConverter;
import com.dynatrace.agent.metrics.MetricsRepository;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.storage.preference.DataStoreExitReasonTimestampDataSource;
import com.dynatrace.agent.storage.preference.MetricsData;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ExitReasonProcessor.kt */
/* loaded from: classes.dex */
public final class ExitReasonProcessor {
    private final Context context;
    private final ExitReasonConverter exitReasonEventConvertor;
    private final DataStoreExitReasonTimestampDataSource exitReasonTimestampDataSource;
    private final boolean isAnrReportingEnabled;
    private final boolean isNativeCrashReportingEnabled;
    private final MetricsRepository metricsRepository;
    private final long retentionTime;
    private final RumEventDispatcher rumEventDispatcher;
    private final SessionInformationProvider sessionInformationProvider;
    private final TimeProvider timeProvider;

    public ExitReasonProcessor(ExitReasonConverter exitReasonEventConvertor, DataStoreExitReasonTimestampDataSource exitReasonTimestampDataSource, TimeProvider timeProvider, long j, Context context, RumEventDispatcher rumEventDispatcher, SessionInformationProvider sessionInformationProvider, MetricsRepository metricsRepository, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(exitReasonEventConvertor, "exitReasonEventConvertor");
        Intrinsics.checkNotNullParameter(exitReasonTimestampDataSource, "exitReasonTimestampDataSource");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rumEventDispatcher, "rumEventDispatcher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(metricsRepository, "metricsRepository");
        this.exitReasonEventConvertor = exitReasonEventConvertor;
        this.exitReasonTimestampDataSource = exitReasonTimestampDataSource;
        this.timeProvider = timeProvider;
        this.retentionTime = j;
        this.context = context;
        this.rumEventDispatcher = rumEventDispatcher;
        this.sessionInformationProvider = sessionInformationProvider;
        this.metricsRepository = metricsRepository;
        this.isNativeCrashReportingEnabled = z;
        this.isAnrReportingEnabled = z2;
    }

    public final Object process(Continuation continuation) {
        List historicalProcessExitReasons;
        MetricsData metricsFromPreviousSession = this.metricsRepository.getMetricsFromPreviousSession();
        if (metricsFromPreviousSession == null) {
            Utility.devLog("dtxStartStop", "ANR and native crash reporting disabled because we do not have metrics from previous session");
            return Unit.INSTANCE;
        }
        boolean isGrailEventsCanBeCaptured = this.sessionInformationProvider.collectSessionInfo().isGrailEventsCanBeCaptured();
        boolean z = (this.isNativeCrashReportingEnabled || this.isAnrReportingEnabled) && isGrailEventsCanBeCaptured;
        Object systemService = this.context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(null, 0, 0);
        Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
        if (historicalProcessExitReasons.isEmpty()) {
            Utility.devLog("dtxCrashTracker", "there are no exit reasons");
            return Unit.INSTANCE;
        }
        if (!z) {
            Utility.devLog("dtxCrashTracker", "ANR and native crash reporting disabled because:isNativeCrashReportingEnabled=" + this.isNativeCrashReportingEnabled + ", isAnrReportingEnabled=" + this.isAnrReportingEnabled + ",isGrailEventsCanBeCaptured=" + isGrailEventsCanBeCaptured);
            Object saveCrashTimestamp = this.exitReasonTimestampDataSource.saveCrashTimestamp(this.timeProvider.millisSinceEpoch(), continuation);
            return saveCrashTimestamp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? saveCrashTimestamp : Unit.INSTANCE;
        }
        if (metricsFromPreviousSession.getSessionActive() && metricsFromPreviousSession.getCrashReportingOptIn()) {
            Utility.devLog("dtxCrashTracker", "start processing exit reasons");
            Object processExitReasons = processExitReasons(historicalProcessExitReasons, metricsFromPreviousSession, continuation);
            return processExitReasons == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? processExitReasons : Unit.INSTANCE;
        }
        Utility.devLog("dtxCrashTracker", "ANRs or native crashes are not reported because previous session should not capture it: sessionActive=" + metricsFromPreviousSession.getSessionActive() + ", crashReportingOptIn=" + metricsFromPreviousSession.getCrashReportingOptIn());
        Object saveCrashTimestamp2 = this.exitReasonTimestampDataSource.saveCrashTimestamp(this.timeProvider.millisSinceEpoch(), continuation);
        return saveCrashTimestamp2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? saveCrashTimestamp2 : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x006d, code lost:
    
        if (r1 == r3) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processExitReasons(List list, MetricsData metricsData, Continuation continuation) {
        ExitReasonProcessor$processExitReasons$1 exitReasonProcessor$processExitReasons$1;
        int i;
        List list2;
        MetricsData metricsData2;
        int size;
        int i2;
        ExitReasonProcessor exitReasonProcessor;
        Iterator it;
        MetricsData metricsData3;
        long timestamp;
        long timestamp2;
        ExitReasonProcessor exitReasonProcessor2 = this;
        if (continuation instanceof ExitReasonProcessor$processExitReasons$1) {
            exitReasonProcessor$processExitReasons$1 = (ExitReasonProcessor$processExitReasons$1) continuation;
            int i3 = exitReasonProcessor$processExitReasons$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                exitReasonProcessor$processExitReasons$1.label = i3 - Integer.MIN_VALUE;
                Object obj = exitReasonProcessor$processExitReasons$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = exitReasonProcessor$processExitReasons$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DataStoreExitReasonTimestampDataSource dataStoreExitReasonTimestampDataSource = exitReasonProcessor2.exitReasonTimestampDataSource;
                    exitReasonProcessor$processExitReasons$1.L$0 = exitReasonProcessor2;
                    list2 = list;
                    exitReasonProcessor$processExitReasons$1.L$1 = list2;
                    metricsData2 = metricsData;
                    exitReasonProcessor$processExitReasons$1.L$2 = metricsData2;
                    exitReasonProcessor$processExitReasons$1.label = 1;
                    obj = dataStoreExitReasonTimestampDataSource.getCrashTimestamp(exitReasonProcessor$processExitReasons$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = (Iterator) exitReasonProcessor$processExitReasons$1.L$2;
                        MetricsData metricsData4 = (MetricsData) exitReasonProcessor$processExitReasons$1.L$1;
                        exitReasonProcessor = (ExitReasonProcessor) exitReasonProcessor$processExitReasons$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        metricsData3 = metricsData4;
                        while (it.hasNext()) {
                            EventWithTimestamp eventWithTimestamp = (EventWithTimestamp) it.next();
                            exitReasonProcessor.rumEventDispatcher.dispatchEvent(eventWithTimestamp.getEvent(), eventWithTimestamp.getTimestamp(), new SessionInformationMetrics(metricsData3.getInstanceId(), metricsData3.getSessionId(), true, true, true, true), metricsData3);
                            DataStoreExitReasonTimestampDataSource dataStoreExitReasonTimestampDataSource2 = exitReasonProcessor.exitReasonTimestampDataSource;
                            long timestamp3 = eventWithTimestamp.getTimestamp();
                            exitReasonProcessor$processExitReasons$1.L$0 = exitReasonProcessor;
                            exitReasonProcessor$processExitReasons$1.L$1 = metricsData3;
                            exitReasonProcessor$processExitReasons$1.L$2 = it;
                            exitReasonProcessor$processExitReasons$1.label = 2;
                            if (dataStoreExitReasonTimestampDataSource2.saveCrashTimestamp(timestamp3, exitReasonProcessor$processExitReasons$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    MetricsData metricsData5 = (MetricsData) exitReasonProcessor$processExitReasons$1.L$2;
                    list2 = (List) exitReasonProcessor$processExitReasons$1.L$1;
                    ExitReasonProcessor exitReasonProcessor3 = (ExitReasonProcessor) exitReasonProcessor$processExitReasons$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    metricsData2 = metricsData5;
                    exitReasonProcessor2 = exitReasonProcessor3;
                }
                long longValue = ((Number) obj).longValue();
                long millisSinceEpoch = exitReasonProcessor2.timeProvider.millisSinceEpoch() - exitReasonProcessor2.retentionTime;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    ApplicationExitInfo m = ExitReasonProcessor$$ExternalSyntheticApiModelOutline1.m(obj2);
                    timestamp = m.getTimestamp();
                    if (timestamp > longValue) {
                        timestamp2 = m.getTimestamp();
                        if (timestamp2 > millisSinceEpoch) {
                            arrayList.add(obj2);
                        }
                    }
                }
                List reversed = CollectionsKt.reversed(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : reversed) {
                    if (exitReasonProcessor2.shouldBeProcessed(ExitReasonProcessor$$ExternalSyntheticApiModelOutline1.m(obj3))) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                size = arrayList2.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList2.get(i2);
                    i2++;
                    EventWithTimestamp buildEventOrNull = exitReasonProcessor2.buildEventOrNull(ExitReasonProcessor$$ExternalSyntheticApiModelOutline1.m(obj4));
                    if (buildEventOrNull != null) {
                        arrayList3.add(buildEventOrNull);
                    }
                }
                exitReasonProcessor = exitReasonProcessor2;
                it = arrayList3.iterator();
                metricsData3 = metricsData2;
                while (it.hasNext()) {
                }
                return Unit.INSTANCE;
            }
        }
        exitReasonProcessor$processExitReasons$1 = new ExitReasonProcessor$processExitReasons$1(exitReasonProcessor2, continuation);
        Object obj5 = exitReasonProcessor$processExitReasons$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = exitReasonProcessor$processExitReasons$1.label;
        if (i != 0) {
        }
        long longValue2 = ((Number) obj5).longValue();
        long millisSinceEpoch2 = exitReasonProcessor2.timeProvider.millisSinceEpoch() - exitReasonProcessor2.retentionTime;
        ArrayList arrayList4 = new ArrayList();
        while (r4.hasNext()) {
        }
        List reversed2 = CollectionsKt.reversed(arrayList4);
        ArrayList arrayList22 = new ArrayList();
        while (r1.hasNext()) {
        }
        ArrayList arrayList32 = new ArrayList();
        size = arrayList22.size();
        i2 = 0;
        while (i2 < size) {
        }
        exitReasonProcessor = exitReasonProcessor2;
        it = arrayList32.iterator();
        metricsData3 = metricsData2;
        while (it.hasNext()) {
        }
        return Unit.INSTANCE;
    }

    private final boolean shouldBeProcessed(ApplicationExitInfo applicationExitInfo) {
        int reason;
        reason = applicationExitInfo.getReason();
        if (reason == 5) {
            return this.isNativeCrashReportingEnabled;
        }
        if (reason != 6) {
            return false;
        }
        return this.isAnrReportingEnabled;
    }

    private final EventWithTimestamp buildEventOrNull(ApplicationExitInfo applicationExitInfo) {
        int reason;
        JSONObject convertNativeCrash;
        long timestamp;
        reason = applicationExitInfo.getReason();
        if (reason != 5) {
            convertNativeCrash = reason != 6 ? null : this.exitReasonEventConvertor.convertAnr(applicationExitInfo);
        } else {
            convertNativeCrash = this.exitReasonEventConvertor.convertNativeCrash(applicationExitInfo);
        }
        if (convertNativeCrash == null) {
            return null;
        }
        timestamp = applicationExitInfo.getTimestamp();
        return new EventWithTimestamp(convertNativeCrash, timestamp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExitReasonProcessor.kt */
    /* loaded from: classes.dex */
    public static final class EventWithTimestamp {
        private final JSONObject event;
        private final long timestamp;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EventWithTimestamp)) {
                return false;
            }
            EventWithTimestamp eventWithTimestamp = (EventWithTimestamp) obj;
            return Intrinsics.areEqual(this.event, eventWithTimestamp.event) && this.timestamp == eventWithTimestamp.timestamp;
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "EventWithTimestamp(event=" + this.event + ", timestamp=" + this.timestamp + ')';
        }

        public EventWithTimestamp(JSONObject event, long j) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            this.timestamp = j;
        }

        public final JSONObject getEvent() {
            return this.event;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }
    }
}
