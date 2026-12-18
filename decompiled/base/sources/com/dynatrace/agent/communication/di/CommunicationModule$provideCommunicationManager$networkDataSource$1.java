package com.dynatrace.agent.communication.di;

import com.dynatrace.agent.common.time.TimeProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: CommunicationModule.kt */
/* loaded from: classes.dex */
/* synthetic */ class CommunicationModule$provideCommunicationManager$networkDataSource$1 extends FunctionReferenceImpl implements Function0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public CommunicationModule$provideCommunicationManager$networkDataSource$1(Object obj) {
        super(0, obj, TimeProvider.class, "millisSinceEpoch", "millisSinceEpoch()J", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(((TimeProvider) this.receiver).millisSinceEpoch());
    }
}
