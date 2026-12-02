package com.stripe.android.networking;

import com.stripe.android.core.networking.NetworkConstantsKt;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* compiled from: PaymentNetworkConstants.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u0003\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"PAYMENT_RETRY_CODES", "", "", "getPAYMENT_RETRY_CODES", "()Ljava/lang/Iterable;", "payments-core_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaymentNetworkConstantsKt {
    private static final Iterable<Integer> PAYMENT_RETRY_CODES = new IntRange(NetworkConstantsKt.HTTP_TOO_MANY_REQUESTS, NetworkConstantsKt.HTTP_TOO_MANY_REQUESTS);

    public static final Iterable<Integer> getPAYMENT_RETRY_CODES() {
        return PAYMENT_RETRY_CODES;
    }
}
