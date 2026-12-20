package p297sb;

import E.z;
import W5.m;
import androidx.camera.camera2.pipe.internal.j;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.onesignal.notifications.internal.registration.impl.FCMInstallationIdFailureReason;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p252pe.e;
import p252pe.p;
import p252pe.t;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lsb/f;", "", "<init>", "()V", "a", "b", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f35890a = new f();

    /* JADX INFO: compiled from: PushRegistratorFCM.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lsb/f$a;", "", "", "enabled", "", "value", "<init>", "(ZLjava/lang/String;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f35891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f35892b;

        public a(boolean z10, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f35891a = z10;
            this.f35892b = value;
        }
    }

    /* JADX INFO: compiled from: PushRegistratorFCM.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lsb/f$b;", "", "", "senderId", "Lkotlin/Function0;", "Lcom/google/android/gms/tasks/Task;", "register", "installationId", "", "playServicesVersion", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f35893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Function0<Task<?>> f35894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Function0<Task<String>> f35895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Function0<Integer> f35896d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@Nullable String str, @NotNull Function0<? extends Task<?>> register, @NotNull Function0<? extends Task<String>> installationId, @NotNull Function0<Integer> playServicesVersion) {
            Intrinsics.checkNotNullParameter(register, "register");
            Intrinsics.checkNotNullParameter(installationId, "installationId");
            Intrinsics.checkNotNullParameter(playServicesVersion, "playServicesVersion");
            this.f35893a = str;
            this.f35894b = register;
            this.f35895c = installationId;
            this.f35896d = playServicesVersion;
        }
    }

    /* JADX INFO: compiled from: PushRegistratorFCM.kt */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35897a;

        static {
            int[] iArr = new int[FirebaseInstallationsException.Status.values().length];
            try {
                iArr[FirebaseInstallationsException.Status.BAD_CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FirebaseInstallationsException.Status.UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FirebaseInstallationsException.Status.TOO_MANY_REQUESTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35897a = iArr;
        }
    }

    private f() {
    }

    public static String a(String senderId, C3257a c3257a) throws ExecutionException, IOException {
        b bVar = c3257a.f35885b;
        if (bVar == null) {
            throw new C3258b(FCMInstallationIdFailureReason.NO_DEFAULT_FIREBASE_APP, "Firebase Installation ID registration cannot start because this app has no default FirebaseApp (" + c3257a.a() + "). Add google-services.json and apply the com.google.gms.google-services Gradle plugin. If another dependency enabled firebase_messaging_installation_id_enabled through manifest merging, override it to false in your application manifest to use the legacy FCM token API.", null, 4, null);
        }
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        String str = bVar.f35893a;
        if (!Intrinsics.a(str, senderId)) {
            throw new e(j.n("The default FirebaseApp uses sender id ", str, ", while OneSignal is configured with sender id ", senderId, ". Point both at the same Firebase project."));
        }
        if (!c3257a.f35886c) {
            throw new C3258b(FCMInstallationIdFailureReason.REGISTER_API_UNAVAILABLE, "Firebase Installation ID registration cannot start because FirebaseMessaging.register() is unavailable (" + c3257a.a() + "). Use firebase-messaging 25.1.2 or newer and ensure OneSignal's consumer ProGuard rules are applied. If another dependency enabled firebase_messaging_installation_id_enabled through manifest merging, override it to false in your application manifest to use the legacy FCM token API.", null, 4, null);
        }
        int iIntValue = bVar.f35896d.invoke().intValue();
        if (iIntValue < 261200000) {
            FCMInstallationIdFailureReason fCMInstallationIdFailureReason = FCMInstallationIdFailureReason.PLAY_SERVICES_OUTDATED;
            StringBuilder sbK = z.k(iIntValue, "Firebase Installation ID registration needs Google Play services 261200000 or newer, but this device has ", " (");
            sbK.append(c3257a.a());
            sbK.append("). It will be tried again on the next session.");
            throw new C3258b(fCMInstallationIdFailureReason, sbK.toString(), null, 4, null);
        }
        try {
            Task<?> taskInvoke = bVar.f35894b.invoke();
            try {
                m.a(taskInvoke);
                Task<String> taskInvoke2 = bVar.f35895c.invoke();
                try {
                    return (String) m.a(taskInvoke2);
                } catch (ExecutionException e10) {
                    Exception exception = taskInvoke2.getException();
                    if (exception == null) {
                        throw e10;
                    }
                    throw exception;
                }
            } catch (ExecutionException e11) {
                Exception exception2 = taskInvoke.getException();
                if (exception2 == null) {
                    throw e11;
                }
                throw exception2;
            }
        } catch (IOException e12) {
            e eVarH = t.h(p.d(e12, h.f35899a), g.f35898a);
            Intrinsics.checkNotNullParameter(eVarH, "<this>");
            e.a aVar = new e.a(eVarH);
            FirebaseInstallationsException firebaseInstallationsException = (FirebaseInstallationsException) (aVar.hasNext() ? aVar.next() : null);
            if (firebaseInstallationsException == null) {
                throw e12;
            }
            throw b(c3257a, e12, firebaseInstallationsException.f22152a);
        } catch (C3258b e13) {
            throw e13;
        } catch (Exception e14) {
            throw b(c3257a, e14, null);
        }
    }

    public static C3258b b(C3257a c3257a, Exception exc, FirebaseInstallationsException.Status status) {
        String str;
        int i10 = status == null ? -1 : c.f35897a[status.ordinal()];
        if (i10 != 1) {
            str = (i10 == 2 || i10 == 3) ? "Firebase Installations was unavailable and will be tried again on the next session. If it persists, verify the api_key and mobilesdk_app_id in google-services.json." : "If it persists, verify the api_key and mobilesdk_app_id in google-services.json, the com.google.gms.google-services Gradle plugin, and that the default Firebase project matches the OneSignal Android configuration.";
        } else {
            str = "Firebase rejected the api_key or mobilesdk_app_id in google-services.json.";
        }
        return new C3258b(FCMInstallationIdFailureReason.REGISTRATION_FAILED, "Firebase Installation ID registration failed and can be retried on the next session (" + c3257a.a() + "). " + str, exc);
    }
}
