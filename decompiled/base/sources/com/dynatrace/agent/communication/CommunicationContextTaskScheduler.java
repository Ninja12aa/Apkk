package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.CommunicationState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: CommunicationContextTaskScheduler.kt */
/* loaded from: classes.dex */
public final class CommunicationContextTaskScheduler {
    private Job job;
    private final long schedulingTime;
    private final CoroutineScope scope;

    public /* synthetic */ CommunicationContextTaskScheduler(CoroutineScope coroutineScope, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, j);
    }

    private CommunicationContextTaskScheduler(CoroutineScope scope, long j) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.schedulingTime = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ CommunicationContextTaskScheduler(CoroutineScope coroutineScope, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, j, null);
        if ((i & 2) != 0) {
            Duration.Companion companion = Duration.Companion;
            j = DurationKt.toDuration(5, DurationUnit.MINUTES);
        }
    }

    public final void scheduleTask$com_dynatrace_agent_release(CommunicationState state, Function1 block) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.job == null && Intrinsics.areEqual(state, CommunicationState.Offline.INSTANCE)) {
            startTimer(block);
        } else {
            stopTimer();
        }
    }

    public final void stopExecution$com_dynatrace_agent_release() {
        stopTimer();
    }

    private final void startTimer(Function1 function1) {
        Job launch$default;
        stopTimer();
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new CommunicationContextTaskScheduler$startTimer$1(this, function1, null), 3, null);
        this.job = launch$default;
    }

    private final void stopTimer() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.job = null;
    }
}
