package p192m2;

import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.util.log.LogLevel;
import com.medallia.digital.mobilesdk.C2606t1;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p051d3.g;
import p051d3.h;
import p051d3.i;
import p051d3.k;
import p083f3.d;
import p098g3.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.MatcherMatchResult;
import p174kotlin.text.Regex;
import p174kotlin.text.n;
import p208n2.a;
import p224o2.c;
import p252pe.p;

/* JADX INFO: compiled from: RemoteConfigResponseMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0012J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0012J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\rH\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0011H\u0012J\u001e\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\rH\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/emarsys/config/RemoteConfigResponseMapper;", "Lcom/emarsys/core/Mapper;", "Lcom/emarsys/core/response/ResponseModel;", "Lcom/emarsys/config/model/RemoteConfig;", "randomProvider", "Lcom/emarsys/core/provider/random/RandomProvider;", "clientIdProvider", "Lcom/emarsys/core/provider/clientid/ClientIdProvider;", "<init>", "(Lcom/emarsys/core/provider/random/RandomProvider;Lcom/emarsys/core/provider/clientid/ClientIdProvider;)V", "map", "responseModel", "extractOverrideJson", "Lorg/json/JSONObject;", "remoteConfigJson", "mapJsonToRemoteConfig", "validateUrl", "", "url", "calculateLogLevel", "Lcom/emarsys/core/util/log/LogLevel;", "jsonResponse", "convertLogLevelStringToLogLevel", "logLevel", "extractFeatures", "", "Lcom/emarsys/common/feature/InnerFeature;", "", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class m implements c<Z2.c, a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final P2.a f33220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final O2.a f33221b;

    public m(@NotNull P2.a randomProvider, @NotNull O2.a clientIdProvider) {
        Intrinsics.checkNotNullParameter(randomProvider, "randomProvider");
        Intrinsics.checkNotNullParameter(clientIdProvider, "clientIdProvider");
        this.f33220a = randomProvider;
        this.f33221b = clientIdProvider;
    }

    public static String d(String str) {
        if (str != null) {
            String host = new URL(str).getHost();
            Intrinsics.c(host);
            if (n.i(host, ".emarsys.net", false) || n.i(host, ".emarsys.com", false)) {
                return str.toString();
            }
        }
        return null;
    }

    @Override // p224o2.c
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a(@NotNull Z2.c responseModel) throws Exception {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        a aVar = new a(null, null, null, null, null, null, null, null, null, 511, null);
        try {
            if (responseModel.f10167e == null) {
                throw new IllegalArgumentException("Remote Config response body should not be null!");
            }
            String str = responseModel.f10167e;
            Intrinsics.c(str);
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("overrides");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(this.f33221b.a()) : null;
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectC = g.c(jSONObject.optJSONObject("serviceUrls"), jSONObjectOptJSONObject2.optJSONObject("serviceUrls"));
                JSONObject jSONObjectC2 = g.c(jSONObject.optJSONObject("luckyLogger"), jSONObjectOptJSONObject2.optJSONObject("luckyLogger"));
                JSONObject jSONObjectC3 = g.c(jSONObject.optJSONObject("features"), jSONObjectOptJSONObject2.optJSONObject("features"));
                jSONObject = g.c(jSONObject, jSONObjectOptJSONObject2);
                jSONObject.put("serviceUrls", jSONObjectC);
                jSONObject.put("luckyLogger", jSONObjectC2);
                jSONObject.put("features", jSONObjectC3);
            }
            return c(jSONObject);
        } catch (Exception e10) {
            if (e10 instanceof JSONException) {
                d.a aVar2 = d.f27256h;
                b bVar = new b(e10, null, 2, null);
                aVar2.getClass();
                d.a.b(bVar);
                return aVar;
            }
            if (!(e10 instanceof IllegalArgumentException)) {
                throw e10;
            }
            d.a aVar3 = d.f27256h;
            b bVar2 = new b(e10, null, 2, null);
            aVar3.getClass();
            d.a.b(bVar2);
            return aVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x0104  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e8  */
    public final a c(JSONObject jSONObject) throws JSONException {
        LogLevel logLevel;
        LogLevel logLevel2;
        HashMap mapA;
        Iterator<String> itKeys;
        String string;
        InnerFeature innerFeatureValueOf;
        a aVar = new a(null, null, null, null, null, null, null, null, null, 511, null);
        if (jSONObject.has("serviceUrls")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("serviceUrls");
            Intrinsics.c(jSONObject2);
            aVar = a.a(aVar, d(h.a("eventService", jSONObject2)), d(h.a("clientService", jSONObject2)), d(h.a("predictService", jSONObject2)), d(h.a("mobileEngageV2Service", jSONObject2)), d(h.a("deepLinkService", jSONObject2)), d(h.a("inboxService", jSONObject2)), d(h.a("messageInboxService", jSONObject2)), null, null, 384);
        }
        a aVar2 = aVar;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("luckyLogger");
        String strOptString = jSONObject.optString("logLevel");
        if (jSONObjectOptJSONObject != null) {
            double d10 = jSONObjectOptJSONObject.getDouble("threshold");
            this.f33220a.getClass();
            p267qd.c.f35413a.getClass();
            if (p267qd.c.f35414b.d() <= d10 && d10 > 0.0d) {
                strOptString = jSONObjectOptJSONObject.getString("logLevel");
            }
        }
        Intrinsics.c(strOptString);
        Locale locale = Locale.ENGLISH;
        switch (p246p8.a.i(locale, "ENGLISH", strOptString, locale, "toLowerCase(...)")) {
            case "metric":
                logLevel2 = LogLevel.METRIC;
                logLevel = logLevel2;
                break;
            case "info":
                logLevel2 = LogLevel.INFO;
                logLevel = logLevel2;
                break;
            case "warn":
                logLevel2 = LogLevel.WARN;
                logLevel = logLevel2;
                break;
            case "debug":
                logLevel2 = LogLevel.DEBUG;
                logLevel = logLevel2;
                break;
            case "error":
                logLevel2 = LogLevel.ERROR;
                logLevel = logLevel2;
                break;
            case "trace":
                logLevel2 = LogLevel.TRACE;
                logLevel = logLevel2;
                break;
            default:
                logLevel = null;
                break;
        }
        a aVarA = a.a(aVar2, null, null, null, null, null, null, null, logLevel, null, 383);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("features");
        if (jSONObjectOptJSONObject2 == null || (itKeys = jSONObjectOptJSONObject2.keys()) == null) {
            mapA = null;
        } else {
            p252pe.a<String> aVarA2 = p.a(itKeys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String input : aVarA2) {
                InnerFeature.Companion companion = InnerFeature.INSTANCE;
                Intrinsics.c(input);
                Regex regex = k.f26447a;
                Intrinsics.checkNotNullParameter(input, "<this>");
                A3.a transform = new A3.a(7);
                Regex regex2 = k.f26447a;
                regex2.getClass();
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(transform, "transform");
                Intrinsics.checkNotNullParameter(input, "input");
                Matcher matcher = regex2.f32941a.matcher(input);
                Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                MatcherMatchResult matcherMatchResult = !matcher.find(0) ? null : new MatcherMatchResult(matcher, input);
                if (matcherMatchResult == null) {
                    string = input.toString();
                } else {
                    int length = input.length();
                    StringBuilder sb2 = new StringBuilder(length);
                    int i10 = 0;
                    do {
                        sb2.append((CharSequence) input, i10, matcherMatchResult.b().f31263a);
                        sb2.append((CharSequence) transform.invoke(matcherMatchResult));
                        i10 = matcherMatchResult.b().f31264b + 1;
                        Matcher matcher2 = matcherMatchResult.f32959a;
                        int iEnd = matcher2.end() + (matcher2.end() == matcher2.start() ? 1 : 0);
                        CharSequence charSequence = matcherMatchResult.f32960b;
                        if (iEnd <= charSequence.length()) {
                            Matcher matcher3 = matcher2.pattern().matcher(charSequence);
                            Intrinsics.checkNotNullExpressionValue(matcher3, "matcher(...)");
                            matcherMatchResult = !matcher3.find(iEnd) ? null : new MatcherMatchResult(matcher3, charSequence);
                        } else {
                            matcherMatchResult = null;
                        }
                        if (i10 < length) {
                        }
                        if (i10 < length) {
                            sb2.append((CharSequence) input, i10, length);
                        }
                        string = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    } while (matcherMatchResult != null);
                    if (i10 < length) {
                        sb2.append((CharSequence) input, i10, length);
                    }
                    string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String enumAsString = string.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(enumAsString, "toUpperCase(...)");
                companion.getClass();
                Intrinsics.checkNotNullParameter(enumAsString, "enumAsString");
                try {
                    innerFeatureValueOf = InnerFeature.valueOf(enumAsString);
                } catch (IllegalArgumentException unused) {
                    innerFeatureValueOf = null;
                }
                linkedHashMap.put(innerFeatureValueOf, Boolean.valueOf(jSONObjectOptJSONObject2.getBoolean(input)));
            }
            mapA = i.a(linkedHashMap);
        }
        return a.a(aVarA, null, null, null, null, null, null, null, null, mapA, C2606t1.f25309c);
    }
}
