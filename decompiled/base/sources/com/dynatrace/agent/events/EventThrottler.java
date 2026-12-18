package com.dynatrace.agent.events;

import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.events.EventThrottler;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* compiled from: EventThrottler.kt */
/* loaded from: classes.dex */
public final class EventThrottler {
    private final CoroutineScope coroutineScope;
    private volatile int dropCounter;
    private final List eventBuckets;
    private final LinkedList eventWindow;
    private final EventThrottlerType.EventInvalid invalidEventThrottlerType;
    private final Set invalidEvents;
    private final ReentrantLock lock;
    private final int maxEventsPerWindow;
    private final int summaryInterval;
    private final SummaryReceiver summaryReceiver;
    private final TimeProvider timeProvider;
    private final int windowSizeSeconds;

    /* compiled from: EventThrottler.kt */
    /* loaded from: classes.dex */
    public interface SummaryReceiver {

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class DefaultImpls {
            public static void onInvalidEventSummary(SummaryReceiver summaryReceiver, String summary) {
                Intrinsics.checkNotNullParameter(summary, "summary");
            }
        }

        void onDroppedEventSummary(String str);

        void onInvalidEventSummary(String str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventThrottler(TimeProvider timeProvider, int i, SummaryReceiver summaryReceiver) {
        this(timeProvider, i, 0, 0, null, summaryReceiver, 28, null);
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(summaryReceiver, "summaryReceiver");
    }

    public EventThrottler(TimeProvider timeProvider, int i, int i2, int i3, CoroutineScope coroutineScope, SummaryReceiver summaryReceiver) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(summaryReceiver, "summaryReceiver");
        this.timeProvider = timeProvider;
        this.maxEventsPerWindow = i;
        this.windowSizeSeconds = i2;
        this.summaryInterval = i3;
        this.coroutineScope = coroutineScope;
        this.summaryReceiver = summaryReceiver;
        this.eventWindow = new LinkedList();
        this.lock = new ReentrantLock();
        this.eventBuckets = CollectionsKt.listOf((Object[]) new EventThrottlerType[]{new EventThrottlerType.EventApi(), new EventThrottlerType.EventWrq(), new EventThrottlerType.EventErr(), new EventThrottlerType.EventOth(), new EventThrottlerType.EventBiz(), new EventThrottlerType.EventSfm()});
        this.invalidEventThrottlerType = new EventThrottlerType.EventInvalid();
        this.invalidEvents = new LinkedHashSet();
    }

    public /* synthetic */ EventThrottler(TimeProvider timeProvider, int i, int i2, int i3, CoroutineScope coroutineScope, SummaryReceiver summaryReceiver, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(timeProvider, i, (i4 & 4) != 0 ? 60 : i2, (i4 & 8) != 0 ? 60 : i3, (i4 & 16) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()) : coroutineScope, summaryReceiver);
    }

    public final boolean acceptEvent(int i) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            EventThrottlerType findByProtocolId = findByProtocolId(this.eventBuckets, i);
            if (findByProtocolId instanceof EventThrottlerType.EventInvalid) {
                processInvalidEvent(i);
            }
            boolean processEventIfPossible = processEventIfPossible(findByProtocolId);
            reentrantLock.unlock();
            return processEventIfPossible;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean acceptEvent(JSONObject jsonEvent) {
        Intrinsics.checkNotNullParameter(jsonEvent, "jsonEvent");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return processEventIfPossible(findByCharacteristics(this.eventBuckets, jsonEvent));
        } finally {
            reentrantLock.unlock();
        }
    }

    private final void processInvalidEvent(int i) {
        if (this.invalidEvents.isEmpty()) {
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new EventThrottler$processInvalidEvent$1(this, null), 3, null);
        }
        this.invalidEvents.add(Integer.valueOf(i));
    }

    private final boolean processEventIfPossible(EventThrottlerType eventThrottlerType) {
        long millisSinceEpoch = this.timeProvider.millisSinceEpoch();
        LinkedList linkedList = this.eventWindow;
        Duration.Companion companion = Duration.Companion;
        m173moveWindowSxA4cEA(linkedList, millisSinceEpoch, DurationKt.toDuration(this.windowSizeSeconds, DurationUnit.SECONDS));
        if (this.eventWindow.size() < this.maxEventsPerWindow) {
            this.eventWindow.add(Long.valueOf(millisSinceEpoch));
            eventThrottlerType.setSendEvent(eventThrottlerType.getSendEvent() + 1);
            return true;
        }
        this.dropCounter++;
        eventThrottlerType.setDroppedEvent(eventThrottlerType.getDroppedEvent() + 1);
        if (this.dropCounter != 1) {
            return false;
        }
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new EventThrottler$processEventIfPossible$1(this, null), 3, null);
        return false;
    }

    /* renamed from: moveWindow-SxA4cEA, reason: not valid java name */
    private final void m173moveWindowSxA4cEA(LinkedList linkedList, long j, long j2) {
        long m467getInWholeMillisecondsimpl = j - Duration.m467getInWholeMillisecondsimpl(j2);
        while (!linkedList.isEmpty()) {
            Object peek = linkedList.peek();
            Intrinsics.checkNotNull(peek);
            if (((Number) peek).longValue() > m467getInWholeMillisecondsimpl) {
                return;
            } else {
                linkedList.poll();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventThrottler.kt */
    /* loaded from: classes.dex */
    public static abstract class EventThrottlerType {
        private int droppedEvent;
        private int sendEvent;
        private final String type;

        public /* synthetic */ EventThrottlerType(int i, int i2, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, str);
        }

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class EventApi extends EventThrottlerType {
            public EventApi() {
                super(0, 0, "API", 3, null);
            }
        }

        private EventThrottlerType(int i, int i2, String str) {
            this.sendEvent = i;
            this.droppedEvent = i2;
            this.type = str;
        }

        public /* synthetic */ EventThrottlerType(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, str, null);
        }

        public final int getDroppedEvent() {
            return this.droppedEvent;
        }

        public final int getSendEvent() {
            return this.sendEvent;
        }

        public final String getType() {
            return this.type;
        }

        public final void setDroppedEvent(int i) {
            this.droppedEvent = i;
        }

        public final void setSendEvent(int i) {
            this.sendEvent = i;
        }

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class EventWrq extends EventThrottlerType {
            public EventWrq() {
                super(0, 0, "WRQ", 3, null);
            }
        }

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class EventErr extends EventThrottlerType {
            public EventErr() {
                super(0, 0, "ERR", 3, null);
            }
        }

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class EventOth extends EventThrottlerType {
            public EventOth() {
                super(0, 0, "OTH", 3, null);
            }
        }

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class EventBiz extends EventThrottlerType {
            public EventBiz() {
                super(0, 0, "BIZ", 3, null);
            }
        }

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class EventSfm extends EventThrottlerType {
            public EventSfm() {
                super(0, 0, "SFM", 3, null);
            }
        }

        /* compiled from: EventThrottler.kt */
        /* loaded from: classes.dex */
        public static final class EventInvalid extends EventThrottlerType {
            public EventInvalid() {
                super(0, 0, "INVALID", 3, null);
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x002c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EventThrottlerType findByProtocolId(List list, int i) {
        Iterator it;
        if (i != 1) {
            if (i != 6) {
                if (i == 30) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        EventThrottlerType eventThrottlerType = (EventThrottlerType) it2.next();
                        if (eventThrottlerType instanceof EventThrottlerType.EventWrq) {
                            return eventThrottlerType;
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                if (i != 40 && i != 50) {
                    if (i != 60) {
                        if (i == 90) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                EventThrottlerType eventThrottlerType2 = (EventThrottlerType) it3.next();
                                if (eventThrottlerType2 instanceof EventThrottlerType.EventSfm) {
                                    return eventThrottlerType2;
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        if (i != 42 && i != 43) {
                            if (i != 97) {
                                if (i == 98) {
                                    Iterator it4 = list.iterator();
                                    while (it4.hasNext()) {
                                        EventThrottlerType eventThrottlerType3 = (EventThrottlerType) it4.next();
                                        if (eventThrottlerType3 instanceof EventThrottlerType.EventBiz) {
                                            return eventThrottlerType3;
                                        }
                                    }
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                                switch (i) {
                                    default:
                                        switch (i) {
                                            case 19:
                                                break;
                                            case 20:
                                            case 21:
                                            case 22:
                                                break;
                                            default:
                                                return this.invalidEventThrottlerType;
                                        }
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            EventThrottlerType eventThrottlerType4 = (EventThrottlerType) it.next();
                                            if (eventThrottlerType4 instanceof EventThrottlerType.EventApi) {
                                                return eventThrottlerType4;
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                            }
                        }
                    }
                }
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    EventThrottlerType eventThrottlerType5 = (EventThrottlerType) it5.next();
                    if (eventThrottlerType5 instanceof EventThrottlerType.EventErr) {
                        return eventThrottlerType5;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                EventThrottlerType eventThrottlerType6 = (EventThrottlerType) it6.next();
                if (eventThrottlerType6 instanceof EventThrottlerType.EventOth) {
                    return eventThrottlerType6;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        it = list.iterator();
        while (it.hasNext()) {
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final EventThrottlerType findByCharacteristics(List list, JSONObject jSONObject) {
        if (jSONObject.optBoolean("characteristics.is_self_monitoring")) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EventThrottlerType eventThrottlerType = (EventThrottlerType) it.next();
                if (eventThrottlerType instanceof EventThrottlerType.EventSfm) {
                    return eventThrottlerType;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (jSONObject.optBoolean("characteristics.has_request")) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                EventThrottlerType eventThrottlerType2 = (EventThrottlerType) it2.next();
                if (eventThrottlerType2 instanceof EventThrottlerType.EventWrq) {
                    return eventThrottlerType2;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (jSONObject.optBoolean("characteristics.has_error")) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                EventThrottlerType eventThrottlerType3 = (EventThrottlerType) it3.next();
                if (eventThrottlerType3 instanceof EventThrottlerType.EventErr) {
                    return eventThrottlerType3;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (jSONObject.optBoolean("characteristics.is_api_reported")) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                EventThrottlerType eventThrottlerType4 = (EventThrottlerType) it4.next();
                if (eventThrottlerType4 instanceof EventThrottlerType.EventApi) {
                    return eventThrottlerType4;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            EventThrottlerType eventThrottlerType5 = (EventThrottlerType) it5.next();
            if (eventThrottlerType5 instanceof EventThrottlerType.EventOth) {
                return eventThrottlerType5;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String generateMessage(List list) {
        return "Dropped " + this.dropCounter + " events, current limit: " + this.maxEventsPerWindow + " - type sent: [" + CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.dynatrace.agent.events.EventThrottler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence generateMessage$lambda$13;
                generateMessage$lambda$13 = EventThrottler.generateMessage$lambda$13((EventThrottler.EventThrottlerType) obj);
                return generateMessage$lambda$13;
            }
        }, 30, null) + "], dropped: [" + CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.dynatrace.agent.events.EventThrottler$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence generateMessage$lambda$14;
                generateMessage$lambda$14 = EventThrottler.generateMessage$lambda$14((EventThrottler.EventThrottlerType) obj);
                return generateMessage$lambda$14;
            }
        }, 30, null) + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateMessage$lambda$13(EventThrottlerType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getType() + ':' + it.getSendEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateMessage$lambda$14(EventThrottlerType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getType() + ':' + it.getDroppedEvent();
    }
}
