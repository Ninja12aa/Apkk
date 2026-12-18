package com.dynatrace.agent.communication.mapper;

import com.dynatrace.agent.communication.protocol.EventRequestEnvelope;
import com.dynatrace.agent.storage.db.EventRecord;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DbRecordsToRequestBodyMapperImpl.kt */
/* loaded from: classes.dex */
public final class DbRecordsToRequestBodyMapperImpl implements DbRecordsToRequestBodyMapper {
    private final int dataVersion;

    public DbRecordsToRequestBodyMapperImpl(int i) {
        this.dataVersion = i;
    }

    public int getDataVersion() {
        return this.dataVersion;
    }

    @Override // com.dynatrace.agent.common.Mapper
    public String map(List input) {
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb = new StringBuilder(EventRequestEnvelope.INSTANCE.buildEnvelopeHeader$com_dynatrace_agent_release(getDataVersion()));
        Iterator it = input.iterator();
        while (it.hasNext()) {
            sb.append(((EventRecord) it.next()).getEvent() + ',');
        }
        if (!input.isEmpty()) {
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(StringsKt.getLastIndex(sb)), "deleteCharAt(...)");
        }
        sb.append(EventRequestEnvelope.INSTANCE.getEnvelopeSuffix$com_dynatrace_agent_release());
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
