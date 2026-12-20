package com.medallia.mobile.sdk.internal.time;

import p174kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTimestamp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"getTimestamp", "", "medallia-mobile-bridge-sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AndroidTimestampKt {
    public static final long getTimestamp() {
        return System.currentTimeMillis();
    }
}
