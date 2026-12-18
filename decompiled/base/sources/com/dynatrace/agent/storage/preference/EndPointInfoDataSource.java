package com.dynatrace.agent.storage.preference;

import com.dynatrace.agent.storage.db.EndPointInfo;
import kotlin.coroutines.Continuation;

/* compiled from: EndPointInfoDataSource.kt */
/* loaded from: classes.dex */
public interface EndPointInfoDataSource {
    Object clearPreferences(Continuation continuation);

    Object getEndPointInfo(Continuation continuation);

    Object setEndPointInfo(EndPointInfo endPointInfo, Continuation continuation);
}
