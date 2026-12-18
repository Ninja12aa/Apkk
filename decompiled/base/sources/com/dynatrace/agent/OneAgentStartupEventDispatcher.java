package com.dynatrace.agent;

import com.dynatrace.agent.common.InstrumentationFlavor;
import com.dynatrace.agent.di.SelfMonitoringComponent;
import com.dynatrace.agent.events.enrichment.JsonObjectExtensionsKt;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.android.agent.util.Utility;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* compiled from: OneAgentStartupEventDispatcher.kt */
/* loaded from: classes.dex */
public final class OneAgentStartupEventDispatcher {
    public static final Companion Companion = new Companion(null);
    private final long cacheTimeMillis;
    private SessionInformationMetrics cachedMetrics;
    private final RumEventDispatcher dispatcher;
    private boolean isFirstStartupEventDispatched;
    private JSONObject pendingEvent;
    private Job pendingJob;
    private final boolean requiresMergedAppStart;
    private final CoroutineScope scope;
    private final SelfMonitoringComponent selfMonitoring;

    /* compiled from: OneAgentStartupEventDispatcher.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentationFlavor.values().length];
            try {
                iArr[InstrumentationFlavor.REACT_NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentationFlavor.FLUTTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OneAgentStartupEventDispatcher(long j, OneAgentConfiguration oneAgentConfiguration, CoroutineScope scope, RumEventDispatcher dispatcher, SelfMonitoringComponent selfMonitoring) {
        Intrinsics.checkNotNullParameter(oneAgentConfiguration, "oneAgentConfiguration");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(selfMonitoring, "selfMonitoring");
        this.cacheTimeMillis = j;
        this.scope = scope;
        this.dispatcher = dispatcher;
        this.selfMonitoring = selfMonitoring;
        int i = WhenMappings.$EnumSwitchMapping$0[oneAgentConfiguration.getInstrumentationFlavor().ordinal()];
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        this.requiresMergedAppStart = z;
    }

    public final void dispatchNativeEvent(JSONObject jsonObject, long j, long j2, SessionInformationMetrics sessionInformationMetrics) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(sessionInformationMetrics, "sessionInformationMetrics");
        JSONObject deepCopy = JsonObjectExtensionsKt.deepCopy(jsonObject);
        deepCopy.put("start_time", j);
        deepCopy.put("duration", j2);
        synchronized (this) {
            try {
                if (this.requiresMergedAppStart && !this.isFirstStartupEventDispatched) {
                    this.isFirstStartupEventDispatched = true;
                    this.cachedMetrics = sessionInformationMetrics;
                    this.pendingEvent = deepCopy;
                    launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new OneAgentStartupEventDispatcher$dispatchNativeEvent$1$1(this, sessionInformationMetrics, null), 3, null);
                    this.pendingJob = launch$default;
                } else {
                    verifyDataPrivacyAndSendEvent(deepCopy, sessionInformationMetrics);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyDataPrivacyAndSendEvent(JSONObject jSONObject, SessionInformationMetrics sessionInformationMetrics) {
        if (sessionInformationMetrics.getEventReporting()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new OneAgentStartupEventDispatcher$verifyDataPrivacyAndSendEvent$1(this, jSONObject, sessionInformationMetrics, null), 3, null);
        } else {
            Utility.devLog("dtxDispatchingEvents", "startup shouldn't be collected, DataCollectionLevel is Off");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetPendingEvent() {
        this.pendingEvent = null;
        this.pendingJob = null;
        this.cachedMetrics = null;
    }

    /* compiled from: OneAgentStartupEventDispatcher.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
