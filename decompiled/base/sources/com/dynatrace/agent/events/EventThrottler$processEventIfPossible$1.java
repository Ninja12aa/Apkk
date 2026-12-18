package com.dynatrace.agent.events;

import com.dynatrace.agent.events.EventThrottler;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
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
public final class EventThrottler$processEventIfPossible$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ EventThrottler this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventThrottler$processEventIfPossible$1(EventThrottler eventThrottler, Continuation continuation) {
        super(2, continuation);
        this.this$0 = eventThrottler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EventThrottler$processEventIfPossible$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EventThrottler$processEventIfPossible$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        ReentrantLock reentrantLock;
        List list;
        String generateMessage;
        List<EventThrottler.EventThrottlerType> list2;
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
            list = eventThrottler.eventBuckets;
            generateMessage = eventThrottler.generateMessage(list);
            eventThrottler.dropCounter = 0;
            list2 = eventThrottler.eventBuckets;
            for (EventThrottler.EventThrottlerType eventThrottlerType : list2) {
                eventThrottlerType.setDroppedEvent(0);
                eventThrottlerType.setSendEvent(0);
            }
            summaryReceiver = eventThrottler.summaryReceiver;
            summaryReceiver.onDroppedEventSummary(generateMessage);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
