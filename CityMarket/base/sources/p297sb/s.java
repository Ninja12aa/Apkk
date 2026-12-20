package p297sb;

import W5.m;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.core.internal.device.IDeviceService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p174kotlin.text.StringsKt;
import p174kotlin.text.StringsKt__StringsKt;
import p174kotlin.text.n;
import p183l7.f;
import p183l7.k;
import p215n9.e;
import p311t9.b;
import p311t9.c;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lsb/s;", "Lsb/n;", "Lt9/b;", "_configModelStore", "Ln9/e;", "_applicationService", "Lsb/i;", "upgradePrompt", "Lcom/onesignal/core/internal/device/IDeviceService;", "deviceService", "<init>", "(Lt9/b;Ln9/e;Lsb/i;Lcom/onesignal/core/internal/device/IDeviceService;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class s extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f35937m = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f35938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f35939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f35940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f35941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public f f35942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f35943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public f f35944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public String f35945l;

    /* JADX INFO: compiled from: PushRegistratorFCM.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lsb/s$a;", "", "<init>", "()V", "", "FCM_APP_NAME", "Ljava/lang/String;", "FCM_DEFAULT_API_KEY_BASE64", "FCM_DEFAULT_APP_ID", "FCM_DEFAULT_PROJECT_ID", "INSTALLATION_ID_ENABLED_METADATA", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull b _configModelStore, @NotNull e _applicationService, @NotNull i upgradePrompt, @NotNull IDeviceService deviceService) {
        super(deviceService, _configModelStore, upgradePrompt);
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(upgradePrompt, "upgradePrompt");
        Intrinsics.checkNotNullParameter(deviceService, "deviceService");
        this.f35938e = _applicationService;
        c fcmParams = _configModelStore.f().getFcmParams();
        String projectId = fcmParams.getProjectId();
        this.f35939f = projectId == null ? "onesignal-shared-public" : projectId;
        String appId = fcmParams.getAppId();
        this.f35940g = appId == null ? "1:754795614042:android:c682b8144a8dd52bc1ad63" : appId;
        byte[] bArrDecode = Base64.decode("QUl6YVN5QW5UTG41LV80TWMyYTJQLWRLVWVFLWFCdGd5Q3JqbFlV", 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        String str = new String(bArrDecode, Charsets.UTF_8);
        String apiKey = fcmParams.getApiKey();
        this.f35941h = apiKey != null ? apiKey : str;
    }

    public static String i(f fVar) {
        f fVar2 = f.f35890a;
        fVar.a();
        k kVar = fVar.f33071c;
        String str = kVar.f33088e;
        fVar.a();
        String applicationId = kVar.f33085b;
        Intrinsics.checkNotNullExpressionValue(applicationId, "getApplicationId(...)");
        fVar2.getClass();
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (str != null) {
            return str;
        }
        if (!n.q(applicationId, "1:", false)) {
            return applicationId;
        }
        String str2 = (String) CollectionsKt.K(1, StringsKt__StringsKt.split$default(applicationId, new String[]{":"}, false, 0, 6, null));
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        return str2;
    }

    @Override // p297sb.n
    @Nullable
    public final String d(@NotNull String senderId) throws Exception {
        f fVarH = h();
        f fVar = f.f35890a;
        t installationIdFlag = new t(this);
        u legacyToken = new u(this, senderId, fVarH);
        v installationIdApiAvailable = v.f35949a;
        w installationIdRegistration = new w(fVarH, this);
        fVar.getClass();
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(installationIdFlag, "installationIdFlag");
        Intrinsics.checkNotNullParameter(legacyToken, "legacyToken");
        Intrinsics.checkNotNullParameter(installationIdApiAvailable, "installationIdApiAvailable");
        Intrinsics.checkNotNullParameter(installationIdRegistration, "installationIdRegistration");
        f.a aVar = (f.a) installationIdFlag.invoke();
        boolean zBooleanValue = ((Boolean) installationIdApiAvailable.invoke()).booleanValue();
        boolean z10 = aVar.f35891a;
        String str = aVar.f35892b;
        if (z10 && zBooleanValue) {
            return f.a(senderId, new C3257a(str, (f.b) installationIdRegistration.invoke(), zBooleanValue));
        }
        try {
            Task<String> taskInvoke = legacyToken.invoke();
            try {
                return (String) m.a(taskInvoke);
            } catch (ExecutionException e10) {
                Exception exception = taskInvoke.getException();
                if (exception == null) {
                    throw e10;
                }
                throw exception;
            }
        } catch (IllegalStateException e11) {
            String message = e11.getMessage();
            if (message != null && StringsKt.B(message, "API disabled", false) && StringsKt.B(message, "register()", false)) {
                return f.a(senderId, new C3257a(str, (f.b) installationIdRegistration.invoke(), zBooleanValue));
            }
            throw e11;
        }
    }

    @Override // p297sb.n
    @Nullable
    public final String g(@Nullable String str) {
        if (str != null) {
            return str;
        }
        f fVarH = h();
        if (fVarH != null) {
            return i(fVarH);
        }
        return null;
    }

    public final f h() {
        Object next;
        List<f> apps = f.getApps(this.f35938e.f());
        Intrinsics.checkNotNullExpressionValue(apps, "getApps(...)");
        Iterator<T> it = apps.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.a(((f) next).getName(), "[DEFAULT]")) {
                return (f) next;
            }
        }
        next = null;
        return (f) next;
    }

    public final Task<String> j(String str) {
        f fVarJ = this.f35942i;
        if (fVarJ == null) {
            k.b bVar = new k.b();
            bVar.f33096e = str;
            bVar.c(this.f35940g);
            bVar.b(this.f35941h);
            bVar.f33099h = this.f35939f;
            k kVarA = bVar.a();
            Intrinsics.checkNotNullExpressionValue(kVarA, "build(...)");
            fVarJ = f.j(this.f35938e.f(), "ONESIGNAL_SDK_FCM_APP_NAME", kVarA);
            Intrinsics.checkNotNullExpressionValue(fVarJ, "initializeApp(...)");
            this.f35942i = fVarJ;
            this.f35943j = str;
        } else if (!Intrinsics.a(this.f35943j, str)) {
            fVarJ.b();
            this.f35942i = null;
            this.f35943j = null;
            k.b bVar2 = new k.b();
            bVar2.f33096e = str;
            bVar2.c(this.f35940g);
            bVar2.b(this.f35941h);
            bVar2.f33099h = this.f35939f;
            k kVarA2 = bVar2.a();
            Intrinsics.checkNotNullExpressionValue(kVarA2, "build(...)");
            fVarJ = f.j(this.f35938e.f(), "ONESIGNAL_SDK_FCM_APP_NAME", kVarA2);
            Intrinsics.checkNotNullExpressionValue(fVarJ, "initializeApp(...)");
            this.f35942i = fVarJ;
            this.f35943j = str;
        }
        Task<String> taskD = ((FirebaseMessaging) fVarJ.c(FirebaseMessaging.class)).d();
        Intrinsics.checkNotNullExpressionValue(taskD, "getToken(...)");
        return taskD;
    }
}
