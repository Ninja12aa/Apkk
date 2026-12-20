package com.onesignal.common;

import com.medallia.digital.mobilesdk.X2;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NetworkUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/onesignal/common/NetworkUtils;", "", "<init>", "()V", "ResponseStatusType", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NetworkUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final NetworkUtils f25603a = new NetworkUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f25604b = 3;

    /* JADX INFO: compiled from: NetworkUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/common/NetworkUtils$ResponseStatusType;", "", "(Ljava/lang/String;I)V", "INVALID", "RETRYABLE", "UNAUTHORIZED", "MISSING", "CONFLICT", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum ResponseStatusType {
        INVALID,
        RETRYABLE,
        UNAUTHORIZED,
        MISSING,
        CONFLICT;

        private static final /* synthetic */ a $ENTRIES = b.a(values());

        @NotNull
        public static a<ResponseStatusType> getEntries() {
            return $ENTRIES;
        }
    }

    private NetworkUtils() {
    }

    @NotNull
    public static ResponseStatusType a(int i10) {
        if (i10 == 409) {
            return ResponseStatusType.CONFLICT;
        }
        if (i10 != 410) {
            if (i10 == 429) {
                return ResponseStatusType.RETRYABLE;
            }
            switch (i10) {
                case 400:
                case 402:
                    return ResponseStatusType.INVALID;
                case 401:
                case X2.f24466h /* 403 */:
                    return ResponseStatusType.UNAUTHORIZED;
                case 404:
                    break;
                default:
                    return ResponseStatusType.RETRYABLE;
            }
        }
        return ResponseStatusType.MISSING;
    }
}
