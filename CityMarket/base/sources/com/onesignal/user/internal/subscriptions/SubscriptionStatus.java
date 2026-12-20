package com.onesignal.user.internal.subscriptions;

import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 com.onesignal.user.internal.subscriptions.SubscriptionStatus, still in use, count: 1, list:
  (r4v0 com.onesignal.user.internal.subscriptions.SubscriptionStatus) from 0x012c: FILLED_NEW_ARRAY (r2v25 'elements' com.onesignal.user.internal.subscriptions.SubscriptionStatus[]) = 
  (r4v0 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
  (r5v0 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
  (r6v0 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
  (r7v0 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
  (r8v0 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
  (r9v1 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
  (r10v1 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
  (r11v3 com.onesignal.user.internal.subscriptions.SubscriptionStatus)
 elemType: com.onesignal.user.internal.subscriptions.SubscriptionStatus
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: SubscriptionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "", "isRetryableTokenError", "()Z", "Companion", "a", "SUBSCRIBED", "NO_PERMISSION", "UNSUBSCRIBE", "MISSING_JETPACK_LIBRARY", "MISSING_FIREBASE_FCM_LIBRARY", "OUTDATED_JETPACK_LIBRARY", "INVALID_FCM_SENDER_ID", "OUTDATED_GOOGLE_PLAY_SERVICES_APP", "FIREBASE_FCM_INIT_ERROR", "FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE", "FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER", "FIREBASE_FCM_ERROR_MISC_EXCEPTION", "MANUALLY_UNSUBSCRIBED", "HMS_TOKEN_TIMEOUT", "HMS_ARGUMENTS_INVALID", "HMS_API_EXCEPTION_OTHER", "MISSING_HMS_PUSHKIT_LIBRARY", "FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED", "DISABLED_FROM_REST_API", "FIREBASE_FCM_FID_DEFAULT_APP_MISSING", "FIREBASE_FCM_FID_REGISTER_API_UNAVAILABLE", "FIREBASE_FCM_FID_REGISTRATION_FAILED", "ERROR", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SubscriptionStatus {
    SUBSCRIBED(1),
    NO_PERMISSION(0),
    UNSUBSCRIBE(-2),
    MISSING_JETPACK_LIBRARY(-3),
    MISSING_FIREBASE_FCM_LIBRARY(-4),
    OUTDATED_JETPACK_LIBRARY(-5),
    INVALID_FCM_SENDER_ID(-6),
    OUTDATED_GOOGLE_PLAY_SERVICES_APP(-7),
    FIREBASE_FCM_INIT_ERROR(-8),
    FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE(-9),
    FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER(-11),
    FIREBASE_FCM_ERROR_MISC_EXCEPTION(-12),
    MANUALLY_UNSUBSCRIBED(-22),
    HMS_TOKEN_TIMEOUT(-25),
    HMS_ARGUMENTS_INVALID(-26),
    HMS_API_EXCEPTION_OTHER(-27),
    MISSING_HMS_PUSHKIT_LIBRARY(-28),
    FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED(-29),
    DISABLED_FROM_REST_API(-31),
    FIREBASE_FCM_FID_DEFAULT_APP_MISSING(-32),
    FIREBASE_FCM_FID_REGISTER_API_UNAVAILABLE(-33),
    FIREBASE_FCM_FID_REGISTRATION_FAILED(-34),
    ERROR(9999);


    @NotNull
    private static final Set<SubscriptionStatus> REMOTE_DISABLES;

    @NotNull
    private static final Set<SubscriptionStatus> RETRYABLE_TOKEN_ERRORS;
    private final int value;
    private static final /* synthetic */ a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.onesignal.user.internal.subscriptions.SubscriptionStatus$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SubscriptionModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus$a;", "", "<init>", "()V", "", "Lcom/onesignal/user/internal/subscriptions/SubscriptionStatus;", "REMOTE_DISABLES", "Ljava/util/Set;", "RETRYABLE_TOKEN_ERRORS", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static SubscriptionStatus a(int i10) {
            SubscriptionStatus subscriptionStatus;
            SubscriptionStatus[] subscriptionStatusArrValues = SubscriptionStatus.values();
            int length = subscriptionStatusArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    subscriptionStatus = null;
                    break;
                }
                subscriptionStatus = subscriptionStatusArrValues[i11];
                if (subscriptionStatus.getValue() == i10) {
                    break;
                }
                i11++;
            }
            if (subscriptionStatus != null) {
                return subscriptionStatus;
            }
            SubscriptionStatus subscriptionStatus2 = SubscriptionStatus.SUBSCRIBED;
            return i10 < subscriptionStatus2.getValue() ? SubscriptionStatus.ERROR : subscriptionStatus2;
        }

        @Nullable
        public static SubscriptionStatus b(@Nullable Integer num) {
            Object next;
            Iterator it = SubscriptionStatus.REMOTE_DISABLES.iterator();
            while (it.hasNext()) {
                next = it.next();
                int value = ((SubscriptionStatus) next).getValue();
                if (num != null && value == num.intValue()) {
                    return (SubscriptionStatus) next;
                }
            }
            next = null;
            return (SubscriptionStatus) next;
        }
    }

    static {
        SubscriptionStatus[] elements = {new SubscriptionStatus(-8), new SubscriptionStatus(-9), new SubscriptionStatus(-11), new SubscriptionStatus(-12), new SubscriptionStatus(-25), new SubscriptionStatus(-27), new SubscriptionStatus(-29), new SubscriptionStatus(-34)};
        Intrinsics.checkNotNullParameter(elements, "elements");
        RETRYABLE_TOKEN_ERRORS = C2978n.I(elements);
        SubscriptionStatus[] elements2 = {new SubscriptionStatus(-22), new SubscriptionStatus(-31)};
        Intrinsics.checkNotNullParameter(elements2, "elements");
        REMOTE_DISABLES = C2978n.I(elements2);
    }

    private SubscriptionStatus(int i10) {
        super(str, i);
        this.value = i10;
    }

    @NotNull
    public static a<SubscriptionStatus> getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionStatus valueOf(String str) {
        return (SubscriptionStatus) Enum.valueOf(SubscriptionStatus.class, str);
    }

    public static SubscriptionStatus[] values() {
        return (SubscriptionStatus[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean isRetryableTokenError() {
        return RETRYABLE_TOKEN_ERRORS.contains(this);
    }
}
