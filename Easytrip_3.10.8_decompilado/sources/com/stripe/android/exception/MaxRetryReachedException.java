package com.stripe.android.exception;

import com.stripe.android.core.exception.StripeException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: MaxRetryReachedException.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/stripe/android/exception/MaxRetryReachedException;", "Lcom/stripe/android/core/exception/StripeException;", "message", "", "(Ljava/lang/String;)V", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MaxRetryReachedException extends StripeException {
    /* JADX WARN: Multi-variable type inference failed */
    public MaxRetryReachedException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ MaxRetryReachedException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public MaxRetryReachedException(String str) {
        super(null, null, 0, null, str, 15, null);
    }
}
