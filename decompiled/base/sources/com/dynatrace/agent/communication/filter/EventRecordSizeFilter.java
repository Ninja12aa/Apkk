package com.dynatrace.agent.communication.filter;

import com.dynatrace.agent.storage.db.EventMetadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EventRecordSizeFilter.kt */
/* loaded from: classes.dex */
public final class EventRecordSizeFilter {
    private final int envelopeSize;

    public EventRecordSizeFilter(int i) {
        this.envelopeSize = i;
    }

    public final Pair filterTooBigRecords$com_dynatrace_agent_release(List metadata, long j) {
        List filterByBodySize$com_dynatrace_agent_release;
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        if (metadata.isEmpty()) {
            return new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        List mutableList = CollectionsKt.toMutableList((Collection) metadata);
        ArrayList arrayList = new ArrayList();
        do {
            filterByBodySize$com_dynatrace_agent_release = filterByBodySize$com_dynatrace_agent_release(mutableList, j, this.envelopeSize);
            if (filterByBodySize$com_dynatrace_agent_release.isEmpty()) {
                EventMetadata eventMetadata = (EventMetadata) CollectionsKt.first(mutableList);
                arrayList.add(eventMetadata);
                mutableList.remove(eventMetadata);
            }
            if (!filterByBodySize$com_dynatrace_agent_release.isEmpty()) {
                break;
            }
        } while (!mutableList.isEmpty());
        return new Pair(filterByBodySize$com_dynatrace_agent_release, arrayList);
    }

    public final List filterByBodySize$com_dynatrace_agent_release(List metadata, long j, int i) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        if (metadata.isEmpty()) {
            return metadata;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = metadata.iterator();
        while (it.hasNext()) {
            EventMetadata eventMetadata = (EventMetadata) it.next();
            i += eventMetadata.getEventSizeBytes() + 1;
            if (i - 1 > j) {
                break;
            }
            arrayList.add(eventMetadata);
        }
        return arrayList;
    }
}
