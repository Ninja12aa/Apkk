package com.dynatrace.agent.storage.db;

import com.dynatrace.android.agent.util.Utility;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EventDatabaseDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class EventDatabaseDataSourceImpl implements EventDatabaseDataSource {
    private static final Companion Companion = new Companion(null);
    private final EventDao dao;

    public EventDatabaseDataSourceImpl(EventDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        com.dynatrace.android.agent.util.Utility.devLog("dtxStorage", "operation was not completed for DB: put", r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.dynatrace.agent.storage.db.EventDatabaseDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object put(EventRecord eventRecord, Continuation continuation) {
        EventDatabaseDataSourceImpl$put$1 eventDatabaseDataSourceImpl$put$1;
        int i;
        if (continuation instanceof EventDatabaseDataSourceImpl$put$1) {
            eventDatabaseDataSourceImpl$put$1 = (EventDatabaseDataSourceImpl$put$1) continuation;
            int i2 = eventDatabaseDataSourceImpl$put$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eventDatabaseDataSourceImpl$put$1.label = i2 - Integer.MIN_VALUE;
                Object obj = eventDatabaseDataSourceImpl$put$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = eventDatabaseDataSourceImpl$put$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Utility.devLog("dtxStorage", "db event put: " + eventRecord);
                    EventDao eventDao = this.dao;
                    eventDatabaseDataSourceImpl$put$1.label = 1;
                    if (eventDao.put(eventRecord, eventDatabaseDataSourceImpl$put$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        eventDatabaseDataSourceImpl$put$1 = new EventDatabaseDataSourceImpl$put$1(this, continuation);
        Object obj2 = eventDatabaseDataSourceImpl$put$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = eventDatabaseDataSourceImpl$put$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.dynatrace.agent.storage.db.EventDatabaseDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object fetchEventMetadata(boolean z, int i, Continuation continuation) {
        EventDatabaseDataSourceImpl$fetchEventMetadata$1 eventDatabaseDataSourceImpl$fetchEventMetadata$1;
        int i2;
        List emptyList;
        List list;
        if (continuation instanceof EventDatabaseDataSourceImpl$fetchEventMetadata$1) {
            eventDatabaseDataSourceImpl$fetchEventMetadata$1 = (EventDatabaseDataSourceImpl$fetchEventMetadata$1) continuation;
            int i3 = eventDatabaseDataSourceImpl$fetchEventMetadata$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eventDatabaseDataSourceImpl$fetchEventMetadata$1.label = i3 - Integer.MIN_VALUE;
                Object obj = eventDatabaseDataSourceImpl$fetchEventMetadata$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = eventDatabaseDataSourceImpl$fetchEventMetadata$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    emptyList = CollectionsKt.emptyList();
                    try {
                        EventDao eventDao = this.dao;
                        eventDatabaseDataSourceImpl$fetchEventMetadata$1.L$0 = emptyList;
                        eventDatabaseDataSourceImpl$fetchEventMetadata$1.Z$0 = z;
                        eventDatabaseDataSourceImpl$fetchEventMetadata$1.I$0 = i;
                        eventDatabaseDataSourceImpl$fetchEventMetadata$1.label = 1;
                        Object fetchEventMetadata = eventDao.fetchEventMetadata(z, i, eventDatabaseDataSourceImpl$fetchEventMetadata$1);
                        if (fetchEventMetadata == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = fetchEventMetadata;
                        list = emptyList;
                    } catch (Exception e) {
                        e = e;
                        list = emptyList;
                        Utility.devLog("dtxStorage", "operation was not completed for DB: fetchEventMetadata", e);
                        return list;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = eventDatabaseDataSourceImpl$fetchEventMetadata$1.I$0;
                    z = eventDatabaseDataSourceImpl$fetchEventMetadata$1.Z$0;
                    list = (List) eventDatabaseDataSourceImpl$fetchEventMetadata$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Exception e2) {
                        e = e2;
                        Utility.devLog("dtxStorage", "operation was not completed for DB: fetchEventMetadata", e);
                        return list;
                    }
                }
                emptyList = (List) obj;
                Utility.devLog("dtxStorage", "db event fetchEventMetadata: " + emptyList + ", isPriority: " + z + ", limitRows: " + i);
                return emptyList;
            }
        }
        eventDatabaseDataSourceImpl$fetchEventMetadata$1 = new EventDatabaseDataSourceImpl$fetchEventMetadata$1(this, continuation);
        Object obj2 = eventDatabaseDataSourceImpl$fetchEventMetadata$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = eventDatabaseDataSourceImpl$fetchEventMetadata$1.label;
        if (i2 != 0) {
        }
        emptyList = (List) obj2;
        Utility.devLog("dtxStorage", "db event fetchEventMetadata: " + emptyList + ", isPriority: " + z + ", limitRows: " + i);
        return emptyList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.dynatrace.agent.storage.db.EventDatabaseDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object fetchEventRecordByIds(List list, Continuation continuation) {
        EventDatabaseDataSourceImpl$fetchEventRecordByIds$1 eventDatabaseDataSourceImpl$fetchEventRecordByIds$1;
        int i;
        List emptyList;
        List list2;
        if (continuation instanceof EventDatabaseDataSourceImpl$fetchEventRecordByIds$1) {
            eventDatabaseDataSourceImpl$fetchEventRecordByIds$1 = (EventDatabaseDataSourceImpl$fetchEventRecordByIds$1) continuation;
            int i2 = eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.label = i2 - Integer.MIN_VALUE;
                Object obj = eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    emptyList = CollectionsKt.emptyList();
                    try {
                        EventDao eventDao = this.dao;
                        eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.L$0 = list;
                        eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.L$1 = emptyList;
                        eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.label = 1;
                        Object fetchEventRecordByIds = eventDao.fetchEventRecordByIds(list, eventDatabaseDataSourceImpl$fetchEventRecordByIds$1);
                        if (fetchEventRecordByIds == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = fetchEventRecordByIds;
                        list2 = emptyList;
                    } catch (Exception e) {
                        e = e;
                        list2 = emptyList;
                        Utility.devLog("dtxStorage", "operation was not completed for DB: fetchEventRecordByIds", e);
                        return list2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.L$1;
                    list = (List) eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Exception e2) {
                        e = e2;
                        Utility.devLog("dtxStorage", "operation was not completed for DB: fetchEventRecordByIds", e);
                        return list2;
                    }
                }
                emptyList = (List) obj;
                Utility.devLog("dtxStorage", "db event fetchEventRecordByIds: " + emptyList + ", recordIds: " + list);
                return emptyList;
            }
        }
        eventDatabaseDataSourceImpl$fetchEventRecordByIds$1 = new EventDatabaseDataSourceImpl$fetchEventRecordByIds$1(this, continuation);
        Object obj2 = eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = eventDatabaseDataSourceImpl$fetchEventRecordByIds$1.label;
        if (i != 0) {
        }
        emptyList = (List) obj2;
        Utility.devLog("dtxStorage", "db event fetchEventRecordByIds: " + emptyList + ", recordIds: " + list);
        return emptyList;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|8|(1:(1:11)(2:17|18))(3:19|20|(1:22))|12|13|14))|26|6|7|8|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        com.dynatrace.android.agent.util.Utility.devLog("dtxStorage", "operation was not completed for DB: deleteAllBefore", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    @Override // com.dynatrace.agent.storage.db.EventDatabaseDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deleteAllBefore(long j, long j2, Continuation continuation) {
        EventDatabaseDataSourceImpl$deleteAllBefore$1 eventDatabaseDataSourceImpl$deleteAllBefore$1;
        int i;
        if (continuation instanceof EventDatabaseDataSourceImpl$deleteAllBefore$1) {
            eventDatabaseDataSourceImpl$deleteAllBefore$1 = (EventDatabaseDataSourceImpl$deleteAllBefore$1) continuation;
            int i2 = eventDatabaseDataSourceImpl$deleteAllBefore$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eventDatabaseDataSourceImpl$deleteAllBefore$1.label = i2 - Integer.MIN_VALUE;
                EventDatabaseDataSourceImpl$deleteAllBefore$1 eventDatabaseDataSourceImpl$deleteAllBefore$12 = eventDatabaseDataSourceImpl$deleteAllBefore$1;
                Object obj = eventDatabaseDataSourceImpl$deleteAllBefore$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = eventDatabaseDataSourceImpl$deleteAllBefore$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Utility.devLog("dtxStorage", "db event deleteAllBefore, now: " + j + ", retentionTime: " + j2);
                    EventDao eventDao = this.dao;
                    eventDatabaseDataSourceImpl$deleteAllBefore$12.label = 1;
                    if (eventDao.deleteOutdated(j, j2, eventDatabaseDataSourceImpl$deleteAllBefore$12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        eventDatabaseDataSourceImpl$deleteAllBefore$1 = new EventDatabaseDataSourceImpl$deleteAllBefore$1(this, continuation);
        EventDatabaseDataSourceImpl$deleteAllBefore$1 eventDatabaseDataSourceImpl$deleteAllBefore$122 = eventDatabaseDataSourceImpl$deleteAllBefore$1;
        Object obj2 = eventDatabaseDataSourceImpl$deleteAllBefore$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = eventDatabaseDataSourceImpl$deleteAllBefore$122.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        com.dynatrace.android.agent.util.Utility.devLog("dtxStorage", "operation was not completed for DB: delete", r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.dynatrace.agent.storage.db.EventDatabaseDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object delete(List list, Continuation continuation) {
        EventDatabaseDataSourceImpl$delete$1 eventDatabaseDataSourceImpl$delete$1;
        int i;
        if (continuation instanceof EventDatabaseDataSourceImpl$delete$1) {
            eventDatabaseDataSourceImpl$delete$1 = (EventDatabaseDataSourceImpl$delete$1) continuation;
            int i2 = eventDatabaseDataSourceImpl$delete$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eventDatabaseDataSourceImpl$delete$1.label = i2 - Integer.MIN_VALUE;
                Object obj = eventDatabaseDataSourceImpl$delete$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = eventDatabaseDataSourceImpl$delete$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Utility.devLog("dtxStorage", "db event delete, eventRecords: " + list);
                    EventDao eventDao = this.dao;
                    eventDatabaseDataSourceImpl$delete$1.label = 1;
                    if (eventDao.delete(list, eventDatabaseDataSourceImpl$delete$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        eventDatabaseDataSourceImpl$delete$1 = new EventDatabaseDataSourceImpl$delete$1(this, continuation);
        Object obj2 = eventDatabaseDataSourceImpl$delete$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = eventDatabaseDataSourceImpl$delete$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        com.dynatrace.android.agent.util.Utility.devLog("dtxStorage", "operation was not completed for DB: deleteIds", r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.dynatrace.agent.storage.db.EventDatabaseDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deleteIds(List list, Continuation continuation) {
        EventDatabaseDataSourceImpl$deleteIds$1 eventDatabaseDataSourceImpl$deleteIds$1;
        int i;
        if (continuation instanceof EventDatabaseDataSourceImpl$deleteIds$1) {
            eventDatabaseDataSourceImpl$deleteIds$1 = (EventDatabaseDataSourceImpl$deleteIds$1) continuation;
            int i2 = eventDatabaseDataSourceImpl$deleteIds$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eventDatabaseDataSourceImpl$deleteIds$1.label = i2 - Integer.MIN_VALUE;
                Object obj = eventDatabaseDataSourceImpl$deleteIds$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = eventDatabaseDataSourceImpl$deleteIds$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Utility.devLog("dtxStorage", "db event deleteIds, recordIds: " + list);
                    EventDao eventDao = this.dao;
                    eventDatabaseDataSourceImpl$deleteIds$1.label = 1;
                    if (eventDao.deleteById(list, eventDatabaseDataSourceImpl$deleteIds$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        eventDatabaseDataSourceImpl$deleteIds$1 = new EventDatabaseDataSourceImpl$deleteIds$1(this, continuation);
        Object obj2 = eventDatabaseDataSourceImpl$deleteIds$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = eventDatabaseDataSourceImpl$deleteIds$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        com.dynatrace.android.agent.util.Utility.devLog("dtxStorage", "operation was not completed for DB: deleteAll", r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.dynatrace.agent.storage.db.EventDatabaseDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deleteAll(Continuation continuation) {
        EventDatabaseDataSourceImpl$deleteAll$1 eventDatabaseDataSourceImpl$deleteAll$1;
        int i;
        if (continuation instanceof EventDatabaseDataSourceImpl$deleteAll$1) {
            eventDatabaseDataSourceImpl$deleteAll$1 = (EventDatabaseDataSourceImpl$deleteAll$1) continuation;
            int i2 = eventDatabaseDataSourceImpl$deleteAll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eventDatabaseDataSourceImpl$deleteAll$1.label = i2 - Integer.MIN_VALUE;
                Object obj = eventDatabaseDataSourceImpl$deleteAll$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = eventDatabaseDataSourceImpl$deleteAll$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Utility.devLog("dtxStorage", "db event deleteAll");
                    EventDao eventDao = this.dao;
                    eventDatabaseDataSourceImpl$deleteAll$1.label = 1;
                    if (eventDao.deleteAll(eventDatabaseDataSourceImpl$deleteAll$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        eventDatabaseDataSourceImpl$deleteAll$1 = new EventDatabaseDataSourceImpl$deleteAll$1(this, continuation);
        Object obj2 = eventDatabaseDataSourceImpl$deleteAll$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = eventDatabaseDataSourceImpl$deleteAll$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* compiled from: EventDatabaseDataSourceImpl.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
