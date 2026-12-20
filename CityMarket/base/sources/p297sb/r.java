package p297sb;

import com.onesignal.notifications.internal.registration.impl.FCMInstallationIdFailureReason;

/* JADX INFO: compiled from: PushRegistratorAbstractGoogle.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35936a;

    static {
        int[] iArr = new int[FCMInstallationIdFailureReason.values().length];
        try {
            iArr[FCMInstallationIdFailureReason.NO_DEFAULT_FIREBASE_APP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FCMInstallationIdFailureReason.REGISTER_API_UNAVAILABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FCMInstallationIdFailureReason.PLAY_SERVICES_OUTDATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FCMInstallationIdFailureReason.REGISTRATION_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f35936a = iArr;
    }
}
