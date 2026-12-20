package p338v4;

import N3.k;
import com.emarsys.mobileengage.util.EventType;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p051d3.m;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestPayloadUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u001e\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u0007JK\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\f\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0010J:\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\f\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u0007JS\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0015JS\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0015JF\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u001e\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u0007J,\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0006\u0010\"\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0007¨\u0006$"}, d2 = {"Lcom/emarsys/mobileengage/util/RequestPayloadUtils;", "", "<init>", "()V", "createSetPushTokenPayload", "", "", "pushToken", "createTrackDeviceInfoPayload", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "createCustomEventPayload", Constants.EVENT_NAME, "eventAttributes", "triggerTimestamp", "", "(Ljava/lang/String;Ljava/util/Map;Lcom/emarsys/mobileengage/MobileEngageRequestContext;Ljava/lang/Long;)Ljava/util/Map;", "createInternalCustomEventPayload", "createEventPayload", "eventType", "Lcom/emarsys/mobileengage/util/EventType;", "(Lcom/emarsys/mobileengage/util/EventType;Ljava/lang/String;Ljava/util/Map;Lcom/emarsys/mobileengage/MobileEngageRequestContext;Ljava/lang/Long;)Ljava/util/Map;", "createEvent", "createCompositeRequestModelPayload", "events", "", "displayedIams", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "buttonClicks", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "doNotDisturb", "", "createRefreshContactTokenPayload", "createInlineInAppPayload", "viewId", "clicks", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f36629a = new b();

    private b() {
    }

    public static Map a(EventType eventType, String str, Map map, k kVar, Long l9) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(eventType, "<this>");
        String strName = eventType.name();
        Locale localeForLanguageTag = Locale.forLanguageTag("en_US");
        Intrinsics.checkNotNullExpressionValue(localeForLanguageTag, "forLanguageTag(...)");
        String lowerCase = strName.toLowerCase(localeForLanguageTag);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Pair pair = new Pair(S0.f24292a, lowerCase);
        Pair pair2 = new Pair(Constants.NAME, str);
        if (l9 != null) {
            jCurrentTimeMillis = l9.longValue();
        } else {
            kVar.f4997e.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        LinkedHashMap linkedHashMapI = I.i(pair, pair2, new Pair(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, m.a(jCurrentTimeMillis)));
        if (map != null && !map.isEmpty()) {
            linkedHashMapI.put("attributes", map);
        }
        String str2 = kVar.f5004l.f36517a;
        if (str2 != null) {
            linkedHashMapI.put("sessionId", str2);
        }
        EmptyList emptyList = EmptyList.f31207a;
        return I.h(new Pair("clicks", emptyList), new Pair("viewedMessages", emptyList), new Pair("events", C2979o.c(linkedHashMapI)));
    }
}
