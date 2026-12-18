package com.dynatrace.agent.events;

import com.dynatrace.agent.events.EventThrottler;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventThrottler.kt */
/* loaded from: classes.dex */
public final class EventThrottler$processInvalidEvent$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ EventThrottler this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventThrottler$processInvalidEvent$1(EventThrottler eventThrottler, Continuation continuation) {
        super(2, continuation);
        this.this$0 = eventThrottler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EventThrottler$processInvalidEvent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EventThrottler$processInvalidEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        ReentrantLock reentrantLock;
        Set set;
        Set set2;
        EventThrottler.SummaryReceiver summaryReceiver;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = Duration.Companion;
            i = this.this$0.summaryInterval;
            long duration = DurationKt.toDuration(i, DurationUnit.SECONDS);
            this.label = 1;
            if (DelayKt.m497delayVtjQ1oo(duration, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        reentrantLock = this.this$0.lock;
        EventThrottler eventThrottler = this.this$0;
        reentrantLock.lock();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("Detected invalid event(s) with ids [");
            set = eventThrottler.invalidEvents;
            sb.append(CollectionsKt.joinToString$default(CollectionsKt.sorted(set), ",", null, null, 0, null, null, 62, null));
            sb.append(']');
            String sb2 = sb.toString();
            set2 = eventThrottler.invalidEvents;
            set2.clear();
            summaryReceiver = eventThrottler.summaryReceiver;
            summaryReceiver.onInvalidEventSummary(sb2);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
