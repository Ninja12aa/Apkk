package com.mastercard.gateway.android.sdk;

import org.jetbrains.annotations.NotNull;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/mastercard/gateway/android/sdk/AuthenticationRecommendation;", "", "(Ljava/lang/String;I)V", "PROCEED", "DO_NOT_PROCEED", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum AuthenticationRecommendation {
    PROCEED,
    DO_NOT_PROCEED;

    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    @NotNull
    public static p092fd.a<AuthenticationRecommendation> getEntries() {
        return $ENTRIES;
    }
}
