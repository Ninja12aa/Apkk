package com.dynatrace.agent.communication;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: RequestScheduler.kt */
/* loaded from: classes.dex */
public final class RequestScheduler {
    private Job job;
    private final CoroutineScope scope;

    public RequestScheduler(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: schedule-KLykuaI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m166scheduleKLykuaI(long j, Function1 function1, Continuation continuation) {
        RequestScheduler$schedule$1 requestScheduler$schedule$1;
        int i;
        Job launch$default;
        if (continuation instanceof RequestScheduler$schedule$1) {
            requestScheduler$schedule$1 = (RequestScheduler$schedule$1) continuation;
            int i2 = requestScheduler$schedule$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                requestScheduler$schedule$1.label = i2 - Integer.MIN_VALUE;
                Object obj = requestScheduler$schedule$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = requestScheduler$schedule$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Job job = this.job;
                    if (job != null) {
                        requestScheduler$schedule$1.L$0 = this;
                        requestScheduler$schedule$1.L$1 = function1;
                        requestScheduler$schedule$1.J$0 = j;
                        requestScheduler$schedule$1.label = 1;
                        if (JobKt.cancelAndJoin(job, requestScheduler$schedule$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = requestScheduler$schedule$1.J$0;
                    function1 = (Function1) requestScheduler$schedule$1.L$1;
                    this = (RequestScheduler) requestScheduler$schedule$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new RequestScheduler$schedule$2(j, function1, null), 3, null);
                this.job = launch$default;
                return Unit.INSTANCE;
            }
        }
        requestScheduler$schedule$1 = new RequestScheduler$schedule$1(this, continuation);
        Object obj2 = requestScheduler$schedule$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = requestScheduler$schedule$1.label;
        if (i != 0) {
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new RequestScheduler$schedule$2(j, function1, null), 3, null);
        this.job = launch$default;
        return Unit.INSTANCE;
    }

    public final Object stopExecution(Continuation continuation) {
        Job job = this.job;
        if (job == null) {
            return Unit.INSTANCE;
        }
        Object cancelAndJoin = JobKt.cancelAndJoin(job, continuation);
        return cancelAndJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? cancelAndJoin : Unit.INSTANCE;
    }
}
