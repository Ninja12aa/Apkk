package p242p4;

import C2.c;
import C2.d;
import H2.b;
import N3.k;
import androidx.camera.camera2.pipe.internal.j;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.request.model.RequestMethod;
import com.emarsys.mobileengage.util.EventType;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyMap;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: MobileEngageRequestModelFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0012J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016J!\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0019J7\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00112\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0002\u0010 J&\u0010!\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00112\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001dH\u0016J\b\u0010\"\u001a\u00020\u000fH\u0016J$\u0010#\u001a\u00020\u000f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010\u0002\u001a\u00020\u0003H\u0012J\b\u0010%\u001a\u00020\u000fH\u0016J\b\u0010&\u001a\u00020\u000fH\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "clientServiceProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "eventServiceProvider", "messageInboxServiceProvider", "buttonClickedRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;Lcom/emarsys/core/database/repository/Repository;)V", "createSetPushTokenRequest", "Lcom/emarsys/core/request/model/RequestModel;", "pushToken", "", "validateApplicationCode", "createRemovePushTokenRequest", "createTrackDeviceInfoRequest", "createSetContactRequest", "contactFieldId", "", "contactFieldValue", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/emarsys/core/request/model/RequestModel;", "createCustomEventRequest", Constants.EVENT_NAME, "eventAttributes", "", "triggerTimestamp", "", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Long;)Lcom/emarsys/core/request/model/RequestModel;", "createInternalCustomEventRequest", "createRefreshContactTokenRequest", "createEvent", "payload", "createFetchInboxMessagesRequest", "createFetchGeofenceRequest", "createFetchInlineInAppMessagesRequest", "viewId", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f34399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f34400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f34401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b f34402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final c<p099g4.a, d> f34403e;

    public a(@NotNull k requestContext, @NotNull b clientServiceProvider, @NotNull b eventServiceProvider, @NotNull b messageInboxServiceProvider, @NotNull c<p099g4.a, d> buttonClickedRepository) {
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(clientServiceProvider, "clientServiceProvider");
        Intrinsics.checkNotNullParameter(eventServiceProvider, "eventServiceProvider");
        Intrinsics.checkNotNullParameter(messageInboxServiceProvider, "messageInboxServiceProvider");
        Intrinsics.checkNotNullParameter(buttonClickedRepository, "buttonClickedRepository");
        this.f34399a = requestContext;
        this.f34400b = clientServiceProvider;
        this.f34401c = eventServiceProvider;
        this.f34402d = messageInboxServiceProvider;
        this.f34403e = buttonClickedRepository;
    }

    public final W2.b a(Map<String, ? extends Object> payload, k kVar) {
        String applicationCode = f();
        W2.b.a aVar = new W2.b.a(kVar.f4997e, kVar.f4998f);
        String strA = this.f34401c.a();
        X3.a.f9333a.getClass();
        Intrinsics.checkNotNullParameter(applicationCode, "applicationCode");
        aVar.e(strA + j.n(W0.f24417c, I2.a.c(InnerFeature.EVENT_SERVICE_V4) ? "v4" : "v3", "/apps/", applicationCode, "/client/events"));
        aVar.c(RequestMethod.POST);
        Intrinsics.checkNotNullParameter(payload, "payload");
        aVar.f8821c = payload;
        return aVar.a();
    }

    @NotNull
    public final W2.b b() {
        String applicationCode = f();
        k kVar = this.f34399a;
        W2.b.a aVar = new W2.b.a(kVar.f4997e, kVar.f4998f);
        aVar.c(RequestMethod.GET);
        String strA = this.f34400b.a();
        X3.a.f9333a.getClass();
        Intrinsics.checkNotNullParameter(applicationCode, "applicationCode");
        aVar.e(strA + ("/v3/apps/" + applicationCode + "/geo-fences"));
        return aVar.a();
    }

    @NotNull
    public final W2.b c(@NotNull String eventName, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        p338v4.b bVar = p338v4.b.f36629a;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        k requestContext = this.f34399a;
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        EventType eventType = EventType.INTERNAL;
        p338v4.b.f36629a.getClass();
        return a(p338v4.b.a(eventType, eventName, map, requestContext, null), requestContext);
    }

    @NotNull
    public final W2.b d(@Nullable Integer num, @Nullable String str) {
        String strF = f();
        k kVar = this.f34399a;
        W2.b.a aVar = new W2.b.a(kVar.f4997e, kVar.f4998f);
        String strA = this.f34400b.a();
        X3.a.f9333a.getClass();
        aVar.e(strA + X3.a.a(strF) + "/contact");
        aVar.c(RequestMethod.POST);
        if (kVar.a()) {
            LinkedHashMap payload = new LinkedHashMap();
            if (num != null) {
                payload.put("contactFieldId", num);
            }
            if (str != null) {
                payload.put("contactFieldValue", str);
            }
            Intrinsics.checkNotNullParameter(payload, "payload");
            aVar.f8821c = payload;
        } else {
            HashMap queryParams = new HashMap();
            queryParams.put("anonymous", "true");
            EmptyMap payload2 = I.f();
            Intrinsics.checkNotNullParameter(payload2, "payload");
            aVar.f8821c = payload2;
            Intrinsics.checkNotNullParameter(queryParams, "queryParams");
            aVar.f8826h = queryParams;
        }
        return aVar.a();
    }

    @NotNull
    public final W2.b e() {
        String strF = f();
        k requestContext = this.f34399a;
        W2.b.a aVar = new W2.b.a(requestContext.f4997e, requestContext.f4998f);
        String strA = this.f34400b.a();
        X3.a.f9333a.getClass();
        aVar.e(strA + X3.a.a(strF));
        aVar.c(RequestMethod.POST);
        p338v4.b bVar = p338v4.b.f36629a;
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        F2.c cVar = requestContext.f4996d;
        LinkedHashMap payload = I.i(new Pair("platform", cVar.f1977g ? "android" : "android-huawei"), new Pair("applicationVersion", cVar.a()), new Pair("deviceModel", cVar.f1982l), new Pair("osVersion", cVar.f1983m), new Pair("sdkVersion", cVar.f1986p), new Pair("language", cVar.f1979i), new Pair("timezone", cVar.f1980j));
        p288s2.b bVar2 = cVar.f1975e;
        LinkedHashMap linkedHashMapI = I.i(new Pair("areNotificationsEnabled", Boolean.valueOf(bVar2.c())), new Pair("importance", Integer.valueOf(bVar2.b())));
        ArrayList arrayList = new ArrayList();
        p051d3.a.f26437a.getClass();
        for (p288s2.a aVar2 : bVar2.a()) {
            arrayList.add(I.h(new Pair("channelId", aVar2.f35753a), new Pair("importance", Integer.valueOf(aVar2.f35754b)), new Pair("canShowBadge", Boolean.valueOf(aVar2.f35756d)), new Pair("canBypassDnd", Boolean.valueOf(aVar2.f35755c)), new Pair("shouldVibrate", Boolean.valueOf(aVar2.f35757e)), new Pair("shouldShowLights", Boolean.valueOf(aVar2.f35758f))));
        }
        linkedHashMapI.put("channelSettings", arrayList);
        payload.put("pushSettings", linkedHashMapI);
        Intrinsics.checkNotNullParameter(payload, "payload");
        aVar.f8821c = payload;
        return aVar.a();
    }

    public final String f() {
        k kVar = this.f34399a;
        String str = kVar.f4993a;
        if (str == null || StringsKt.G(str)) {
            throw new IllegalArgumentException("Application Code must not be null!");
        }
        String str2 = kVar.f4993a;
        Intrinsics.c(str2);
        return str2;
    }
}
