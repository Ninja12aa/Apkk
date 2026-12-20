package p247p9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lp9/e;", "", "", "googleProjectNumber", "", "enterprise", "useIdentityVerification", "Lorg/json/JSONArray;", "notificationChannels", "firebaseAnalytics", "restoreTTLFilter", "clearGroupOnSummaryClick", "receiveReceiptEnabled", "disableGMSMissingPrompt", "unsubscribeWhenNotificationsDisabled", "locationShared", "requiresUserPrivacyConsent", "", "opRepoExecutionInterval", "Lp9/d;", "influenceParams", "Lp9/a;", "fcmParams", "Lp9/f;", "remoteLoggingParams", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lorg/json/JSONArray;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Lp9/d;Lp9/a;Lp9/f;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f34466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Boolean f34467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Boolean f34468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final JSONArray f34469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Boolean f34470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Boolean f34471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final Boolean f34472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Boolean f34473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Boolean f34474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Boolean f34475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final Boolean f34476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final Boolean f34477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final Long f34478m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final d f34479n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final a f34480o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final f f34481p;

    public e(@Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable JSONArray jSONArray, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Boolean bool9, @Nullable Boolean bool10, @Nullable Long l9, @NotNull d influenceParams, @NotNull a fcmParams, @NotNull f remoteLoggingParams) {
        Intrinsics.checkNotNullParameter(influenceParams, "influenceParams");
        Intrinsics.checkNotNullParameter(fcmParams, "fcmParams");
        Intrinsics.checkNotNullParameter(remoteLoggingParams, "remoteLoggingParams");
        this.f34466a = str;
        this.f34467b = bool;
        this.f34468c = bool2;
        this.f34469d = jSONArray;
        this.f34470e = bool3;
        this.f34471f = bool4;
        this.f34472g = bool5;
        this.f34473h = bool6;
        this.f34474i = bool7;
        this.f34475j = bool8;
        this.f34476k = bool9;
        this.f34477l = bool10;
        this.f34478m = l9;
        this.f34479n = influenceParams;
        this.f34480o = fcmParams;
        this.f34481p = remoteLoggingParams;
    }

    public /* synthetic */ e(String str, Boolean bool, Boolean bool2, JSONArray jSONArray, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Long l9, d dVar, a aVar, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : jSONArray, (i10 & 16) != 0 ? null : bool3, (i10 & 32) != 0 ? null : bool4, (i10 & 64) != 0 ? null : bool5, (i10 & 128) != 0 ? null : bool6, (i10 & 256) != 0 ? null : bool7, (i10 & 512) != 0 ? null : bool8, (i10 & 1024) != 0 ? null : bool9, (i10 & 2048) != 0 ? null : bool10, (i10 & 4096) != 0 ? null : l9, dVar, aVar, fVar);
    }
}
