package com.dynatrace.agent.communication.preprocessing;

import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.communication.filter.EventRecordSizeFilter;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.agent.storage.db.EventDatabaseDataSource;
import com.dynatrace.agent.storage.db.EventMetadata;
import com.dynatrace.agent.storage.db.EventRecord;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;

/* compiled from: DispatchableDataProvider.kt */
/* loaded from: classes.dex */
public final class DispatchableDataProvider {
    private final EndPointInfo activeEndpoint;
    private final EventDatabaseDataSource databaseDataSource;
    private final int envelopeSize;
    private final EventRecordSizeFilter eventRecordSizeFilter;
    private final TimeProvider timeProvider;

    public DispatchableDataProvider(EndPointInfo activeEndpoint, EventDatabaseDataSource databaseDataSource, int i, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(activeEndpoint, "activeEndpoint");
        Intrinsics.checkNotNullParameter(databaseDataSource, "databaseDataSource");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.activeEndpoint = activeEndpoint;
        this.databaseDataSource = databaseDataSource;
        this.envelopeSize = i;
        this.timeProvider = timeProvider;
        this.eventRecordSizeFilter = new EventRecordSizeFilter(i);
    }

    public final EndPointInfo getActiveEndpoint() {
        return this.activeEndpoint;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0091, code lost:
    
        if (r1 == r3) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object selectData(long j, Continuation continuation) {
        DispatchableDataProvider$selectData$1 dispatchableDataProvider$selectData$1;
        int i;
        long j2;
        List list;
        List list2;
        DispatchableDataProvider dispatchableDataProvider;
        boolean z;
        List list3;
        List list4;
        DispatchableDataProvider dispatchableDataProvider2;
        Object loadEventData$com_dynatrace_agent_release;
        long j3;
        List list5;
        List list6;
        DispatchableDataProvider dispatchableDataProvider3;
        List list7;
        DispatchableDataProvider dispatchableDataProvider4 = this;
        if (continuation instanceof DispatchableDataProvider$selectData$1) {
            dispatchableDataProvider$selectData$1 = (DispatchableDataProvider$selectData$1) continuation;
            int i2 = dispatchableDataProvider$selectData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dispatchableDataProvider$selectData$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dispatchableDataProvider$selectData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = dispatchableDataProvider$selectData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    EventDatabaseDataSource eventDatabaseDataSource = dispatchableDataProvider4.databaseDataSource;
                    dispatchableDataProvider$selectData$1.L$0 = dispatchableDataProvider4;
                    j2 = j;
                    dispatchableDataProvider$selectData$1.J$0 = j2;
                    dispatchableDataProvider$selectData$1.label = 1;
                    obj = dispatchableDataProvider4.preSelectData$com_dynatrace_agent_release(eventDatabaseDataSource, 1000, dispatchableDataProvider$selectData$1);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            z = dispatchableDataProvider$selectData$1.Z$0;
                            j2 = dispatchableDataProvider$selectData$1.J$0;
                            list3 = (List) dispatchableDataProvider$selectData$1.L$3;
                            list4 = (List) dispatchableDataProvider$selectData$1.L$2;
                            list = (List) dispatchableDataProvider$selectData$1.L$1;
                            dispatchableDataProvider2 = (DispatchableDataProvider) dispatchableDataProvider$selectData$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            CollectionsKt.toMutableList((Collection) list).removeAll(list3);
                            dispatchableDataProvider = dispatchableDataProvider2;
                            list2 = list4;
                            EventDatabaseDataSource eventDatabaseDataSource2 = dispatchableDataProvider.databaseDataSource;
                            dispatchableDataProvider$selectData$1.L$0 = dispatchableDataProvider;
                            dispatchableDataProvider$selectData$1.L$1 = list;
                            dispatchableDataProvider$selectData$1.L$2 = list2;
                            dispatchableDataProvider$selectData$1.L$3 = list3;
                            dispatchableDataProvider$selectData$1.J$0 = j2;
                            dispatchableDataProvider$selectData$1.Z$0 = z;
                            dispatchableDataProvider$selectData$1.label = 3;
                            loadEventData$com_dynatrace_agent_release = dispatchableDataProvider.loadEventData$com_dynatrace_agent_release(list2, eventDatabaseDataSource2, dispatchableDataProvider$selectData$1);
                            if (loadEventData$com_dynatrace_agent_release != coroutine_suspended) {
                                j3 = j2;
                                list5 = list;
                                list6 = list2;
                                dispatchableDataProvider3 = dispatchableDataProvider;
                                obj = loadEventData$com_dynatrace_agent_release;
                                list7 = (List) obj;
                                if (list7.isEmpty()) {
                                }
                            }
                        }
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        z = dispatchableDataProvider$selectData$1.Z$0;
                        j3 = dispatchableDataProvider$selectData$1.J$0;
                        list3 = (List) dispatchableDataProvider$selectData$1.L$3;
                        list6 = (List) dispatchableDataProvider$selectData$1.L$2;
                        list5 = (List) dispatchableDataProvider$selectData$1.L$1;
                        dispatchableDataProvider3 = (DispatchableDataProvider) dispatchableDataProvider$selectData$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        list7 = (List) obj;
                        if (list7.isEmpty()) {
                            boolean z2 = z || list5.size() - list3.size() > list6.size();
                            Utility.devLog("dtxCommunication", "data selection: selected " + list7.size() + " records, more pending: " + z2 + ", selection: " + list6);
                            return TuplesKt.to(dispatchableDataProvider3.toDispatchableData(list7, dispatchableDataProvider3.activeEndpoint), Boxing.boxBoolean(z2));
                        }
                        Utility.devLog("dtxCommunication", "data selection: all data records were too big");
                        dispatchableDataProvider$selectData$1.L$0 = null;
                        dispatchableDataProvider$selectData$1.L$1 = null;
                        dispatchableDataProvider$selectData$1.L$2 = null;
                        dispatchableDataProvider$selectData$1.L$3 = null;
                        dispatchableDataProvider$selectData$1.label = 4;
                        Object selectData = dispatchableDataProvider3.selectData(j3, dispatchableDataProvider$selectData$1);
                        return selectData == coroutine_suspended ? coroutine_suspended : selectData;
                    }
                    j2 = dispatchableDataProvider$selectData$1.J$0;
                    dispatchableDataProvider4 = (DispatchableDataProvider) dispatchableDataProvider$selectData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Pair pair = (Pair) obj;
                boolean booleanValue = ((Boolean) pair.component1()).booleanValue();
                list = (List) pair.component2();
                if (!list.isEmpty()) {
                    Utility.devLog("dtxCommunication", "data selection: no dispatchable data found");
                    return TuplesKt.to(null, Boxing.boxBoolean(false));
                }
                Pair filterTooBigRecords$com_dynatrace_agent_release = dispatchableDataProvider4.eventRecordSizeFilter.filterTooBigRecords$com_dynatrace_agent_release(list, j2);
                list2 = (List) filterTooBigRecords$com_dynatrace_agent_release.component1();
                List list8 = (List) filterTooBigRecords$com_dynatrace_agent_release.component2();
                if (!list8.isEmpty()) {
                    Utility.devLog("dtxCommunication", "data selection: need to drop " + list8.size() + " records because they exceed size limit: " + list8);
                    EventDatabaseDataSource eventDatabaseDataSource3 = dispatchableDataProvider4.databaseDataSource;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                    Iterator it = list8.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Boxing.boxLong(((EventMetadata) it.next()).getId()));
                    }
                    dispatchableDataProvider$selectData$1.L$0 = dispatchableDataProvider4;
                    dispatchableDataProvider$selectData$1.L$1 = list;
                    dispatchableDataProvider$selectData$1.L$2 = list2;
                    dispatchableDataProvider$selectData$1.L$3 = list8;
                    dispatchableDataProvider$selectData$1.J$0 = j2;
                    dispatchableDataProvider$selectData$1.Z$0 = booleanValue;
                    dispatchableDataProvider$selectData$1.label = 2;
                    if (eventDatabaseDataSource3.deleteIds(arrayList, dispatchableDataProvider$selectData$1) != coroutine_suspended) {
                        list4 = list2;
                        dispatchableDataProvider2 = dispatchableDataProvider4;
                        z = booleanValue;
                        list3 = list8;
                        CollectionsKt.toMutableList((Collection) list).removeAll(list3);
                        dispatchableDataProvider = dispatchableDataProvider2;
                        list2 = list4;
                        EventDatabaseDataSource eventDatabaseDataSource22 = dispatchableDataProvider.databaseDataSource;
                        dispatchableDataProvider$selectData$1.L$0 = dispatchableDataProvider;
                        dispatchableDataProvider$selectData$1.L$1 = list;
                        dispatchableDataProvider$selectData$1.L$2 = list2;
                        dispatchableDataProvider$selectData$1.L$3 = list3;
                        dispatchableDataProvider$selectData$1.J$0 = j2;
                        dispatchableDataProvider$selectData$1.Z$0 = z;
                        dispatchableDataProvider$selectData$1.label = 3;
                        loadEventData$com_dynatrace_agent_release = dispatchableDataProvider.loadEventData$com_dynatrace_agent_release(list2, eventDatabaseDataSource22, dispatchableDataProvider$selectData$1);
                        if (loadEventData$com_dynatrace_agent_release != coroutine_suspended) {
                        }
                    }
                }
                dispatchableDataProvider = dispatchableDataProvider4;
                z = booleanValue;
                list3 = list8;
                EventDatabaseDataSource eventDatabaseDataSource222 = dispatchableDataProvider.databaseDataSource;
                dispatchableDataProvider$selectData$1.L$0 = dispatchableDataProvider;
                dispatchableDataProvider$selectData$1.L$1 = list;
                dispatchableDataProvider$selectData$1.L$2 = list2;
                dispatchableDataProvider$selectData$1.L$3 = list3;
                dispatchableDataProvider$selectData$1.J$0 = j2;
                dispatchableDataProvider$selectData$1.Z$0 = z;
                dispatchableDataProvider$selectData$1.label = 3;
                loadEventData$com_dynatrace_agent_release = dispatchableDataProvider.loadEventData$com_dynatrace_agent_release(list2, eventDatabaseDataSource222, dispatchableDataProvider$selectData$1);
                if (loadEventData$com_dynatrace_agent_release != coroutine_suspended) {
                }
            }
        }
        dispatchableDataProvider$selectData$1 = new DispatchableDataProvider$selectData$1(dispatchableDataProvider4, continuation);
        Object obj2 = dispatchableDataProvider$selectData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dispatchableDataProvider$selectData$1.label;
        if (i != 0) {
        }
        Pair pair2 = (Pair) obj2;
        boolean booleanValue2 = ((Boolean) pair2.component1()).booleanValue();
        list = (List) pair2.component2();
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object preSelectData$com_dynatrace_agent_release(EventDatabaseDataSource eventDatabaseDataSource, int i, Continuation continuation) {
        DispatchableDataProvider$preSelectData$1 dispatchableDataProvider$preSelectData$1;
        int i2;
        Ref$BooleanRef ref$BooleanRef;
        boolean isEmpty;
        int i3;
        Ref$BooleanRef ref$BooleanRef2;
        Collection collection;
        List list;
        if (continuation instanceof DispatchableDataProvider$preSelectData$1) {
            dispatchableDataProvider$preSelectData$1 = (DispatchableDataProvider$preSelectData$1) continuation;
            int i4 = dispatchableDataProvider$preSelectData$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dispatchableDataProvider$preSelectData$1.label = i4 - Integer.MIN_VALUE;
                Object obj = dispatchableDataProvider$preSelectData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = dispatchableDataProvider$preSelectData$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                    ref$BooleanRef3.element = true;
                    dispatchableDataProvider$preSelectData$1.L$0 = eventDatabaseDataSource;
                    dispatchableDataProvider$preSelectData$1.L$1 = ref$BooleanRef3;
                    dispatchableDataProvider$preSelectData$1.I$0 = i;
                    dispatchableDataProvider$preSelectData$1.label = 1;
                    Object fetchEventMetadata = eventDatabaseDataSource.fetchEventMetadata(true, i, dispatchableDataProvider$preSelectData$1);
                    if (fetchEventMetadata != coroutine_suspended) {
                        ref$BooleanRef = ref$BooleanRef3;
                        obj = fetchEventMetadata;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = dispatchableDataProvider$preSelectData$1.I$0;
                    ref$BooleanRef2 = (Ref$BooleanRef) dispatchableDataProvider$preSelectData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    list = (List) obj;
                    if (list.size() < i3) {
                        ref$BooleanRef2.element = false;
                    }
                    ref$BooleanRef = ref$BooleanRef2;
                    collection = list;
                    return new Pair(Boxing.boxBoolean(ref$BooleanRef.element), (List) collection);
                }
                i = dispatchableDataProvider$preSelectData$1.I$0;
                Ref$BooleanRef ref$BooleanRef4 = (Ref$BooleanRef) dispatchableDataProvider$preSelectData$1.L$1;
                EventDatabaseDataSource eventDatabaseDataSource2 = (EventDatabaseDataSource) dispatchableDataProvider$preSelectData$1.L$0;
                ResultKt.throwOnFailure(obj);
                ref$BooleanRef = ref$BooleanRef4;
                eventDatabaseDataSource = eventDatabaseDataSource2;
                Collection collection2 = (Collection) obj;
                isEmpty = collection2.isEmpty();
                collection = collection2;
                if (isEmpty) {
                    dispatchableDataProvider$preSelectData$1.L$0 = ref$BooleanRef;
                    dispatchableDataProvider$preSelectData$1.L$1 = null;
                    dispatchableDataProvider$preSelectData$1.I$0 = i;
                    dispatchableDataProvider$preSelectData$1.label = 2;
                    obj = eventDatabaseDataSource.fetchEventMetadata(false, i, dispatchableDataProvider$preSelectData$1);
                    if (obj != coroutine_suspended) {
                        i3 = i;
                        ref$BooleanRef2 = ref$BooleanRef;
                        list = (List) obj;
                        if (list.size() < i3) {
                        }
                        ref$BooleanRef = ref$BooleanRef2;
                        collection = list;
                    }
                    return coroutine_suspended;
                }
                return new Pair(Boxing.boxBoolean(ref$BooleanRef.element), (List) collection);
            }
        }
        dispatchableDataProvider$preSelectData$1 = new DispatchableDataProvider$preSelectData$1(this, continuation);
        Object obj2 = dispatchableDataProvider$preSelectData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = dispatchableDataProvider$preSelectData$1.label;
        if (i2 != 0) {
        }
        Collection collection22 = (Collection) obj2;
        isEmpty = collection22.isEmpty();
        collection = collection22;
        if (isEmpty) {
        }
        return new Pair(Boxing.boxBoolean(ref$BooleanRef.element), (List) collection);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadEventData$com_dynatrace_agent_release(List list, EventDatabaseDataSource eventDatabaseDataSource, Continuation continuation) {
        DispatchableDataProvider$loadEventData$1 dispatchableDataProvider$loadEventData$1;
        int i;
        List list2;
        if (continuation instanceof DispatchableDataProvider$loadEventData$1) {
            dispatchableDataProvider$loadEventData$1 = (DispatchableDataProvider$loadEventData$1) continuation;
            int i2 = dispatchableDataProvider$loadEventData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dispatchableDataProvider$loadEventData$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dispatchableDataProvider$loadEventData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = dispatchableDataProvider$loadEventData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (list.isEmpty()) {
                        return CollectionsKt.emptyList();
                    }
                    List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Boxing.boxLong(((EventMetadata) it.next()).getId()));
                    }
                    dispatchableDataProvider$loadEventData$1.L$0 = list;
                    dispatchableDataProvider$loadEventData$1.label = 1;
                    obj = eventDatabaseDataSource.fetchEventRecordByIds(arrayList, dispatchableDataProvider$loadEventData$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) dispatchableDataProvider$loadEventData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                list2 = (List) obj;
                if (list2.size() != list.size()) {
                    Utility.devLog("dtxCommunication", "ALERT! actual record size does not match metadata size");
                }
                return list2;
            }
        }
        dispatchableDataProvider$loadEventData$1 = new DispatchableDataProvider$loadEventData$1(this, continuation);
        Object obj2 = dispatchableDataProvider$loadEventData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dispatchableDataProvider$loadEventData$1.label;
        if (i != 0) {
        }
        list2 = (List) obj2;
        if (list2.size() != list.size()) {
        }
        return list2;
    }

    public final Object sanitizeDataSource(Continuation continuation) {
        long j;
        EventDatabaseDataSource eventDatabaseDataSource = this.databaseDataSource;
        long millisSinceEpoch = this.timeProvider.millisSinceEpoch();
        j = DispatchableDataProviderKt.RETENTION_TIME;
        Object deleteAllBefore = eventDatabaseDataSource.deleteAllBefore(millisSinceEpoch, Duration.m467getInWholeMillisecondsimpl(j), continuation);
        return deleteAllBefore == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteAllBefore : Unit.INSTANCE;
    }

    private final DispatchableData toDispatchableData(List list, EndPointInfo endPointInfo) {
        return new DispatchableData(endPointInfo, list, ((EventRecord) CollectionsKt.first(list)).isPriorityData());
    }
}
