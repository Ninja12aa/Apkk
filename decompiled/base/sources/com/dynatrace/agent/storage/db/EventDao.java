package com.dynatrace.agent.storage.db;

import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: EventDao.kt */
/* loaded from: classes.dex */
public interface EventDao {
    Object delete(List list, Continuation continuation);

    Object deleteAll(Continuation continuation);

    Object deleteById(List list, Continuation continuation);

    Object deleteOutdated(long j, long j2, Continuation continuation);

    Object fetchEventMetadata(boolean z, int i, Continuation continuation);

    Object fetchEventRecordByIds(List list, Continuation continuation);

    Object put(EventRecord eventRecord, Continuation continuation);
}
