package p180l4;

import O3.d;
import O3.e;
import R3.a;
import R3.b;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p051d3.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.c;

/* JADX INFO: compiled from: MessageInboxResponseMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0012J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u000bH\u0012J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0012¨\u0006\u0012"}, d2 = {"Lcom/emarsys/mobileengage/inbox/MessageInboxResponseMapper;", "Lcom/emarsys/core/Mapper;", "Lcom/emarsys/core/response/ResponseModel;", "Lcom/emarsys/mobileengage/api/inbox/InboxResult;", "<init>", "()V", "map", "responseModel", "inboxMessage", "Lcom/emarsys/mobileengage/api/inbox/Message;", "inboxMessageResponse", "Lorg/json/JSONObject;", "parseTags", "", "", "createActionModel", "Lcom/emarsys/mobileengage/api/action/ActionModel;", "actionJson", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class g implements c<Z2.c, a> {
    /* JADX WARN: Code duplicated, block: B:66:0x022d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0230 A[SYNTHETIC] */
    public static b b(JSONObject jSONObject) throws JSONException {
        Map<String, String> mapD;
        String str;
        String str2;
        long j10;
        String str3;
        ArrayList arrayList;
        JSONArray jSONArrayOptJSONArray;
        String str4;
        String str5;
        long j11;
        String str6;
        Object dVar;
        Object bVar;
        URL url;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("tags");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            int length = jSONArrayOptJSONArray2.length();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArrayOptJSONArray2.getString(i10);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList2.add(string);
            }
        }
        String string2 = jSONObject.getString("id");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = jSONObject.getString("campaignId");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = jSONObject.isNull("collapseId") ? null : jSONObject.getString("collapseId");
        String string5 = jSONObject.getString("title");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = jSONObject.getString("body");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String strA = h.a("imageUrl", jSONObject);
        String strA2 = h.a("imageAltText", jSONObject);
        long j12 = jSONObject.getLong("receivedAt");
        Long lValueOf = Long.valueOf(jSONObject.getLong("updatedAt"));
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        ArrayList arrayList3 = arrayList2;
        Intrinsics.checkNotNullParameter("expiresAt", Constants.KEY);
        Long lValueOf2 = jSONObject.isNull("expiresAt") ? null : Long.valueOf(jSONObject.getLong("expiresAt"));
        if (jSONObject.isNull("tags")) {
            arrayList3 = null;
        }
        Long l9 = lValueOf2;
        if (jSONObject.isNull("properties")) {
            mapD = null;
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("properties");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            mapD = p051d3.g.d(jSONObject2);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ems");
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("actions")) == null) {
            str = string6;
            str2 = strA;
            j10 = j12;
            str3 = strA2;
            arrayList = null;
        } else {
            p051d3.g.f26445a.getClass();
            Intrinsics.checkNotNullParameter(jSONArrayOptJSONArray, "<this>");
            int length2 = jSONArrayOptJSONArray.length();
            ArrayList arrayList4 = new ArrayList(length2);
            int i11 = 0;
            while (i11 < length2) {
                arrayList4.add(jSONArrayOptJSONArray.getJSONObject(i11));
                i11++;
                length2 = length2;
            }
            arrayList = new ArrayList();
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject3 = (JSONObject) it.next();
                Iterator it2 = it;
                String strOptString = jSONObject3.optString(S0.f24292a);
                if (strOptString != null) {
                    j11 = j12;
                    str6 = strA2;
                    switch (strOptString.hashCode()) {
                        case -1198421327:
                            str4 = string6;
                            str5 = strA;
                            if (strOptString.equals("MEAppEvent")) {
                                String string7 = jSONObject3.getString("id");
                                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                String string8 = jSONObject3.getString("title");
                                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                                String string9 = jSONObject3.getString(S0.f24292a);
                                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                                String string10 = jSONObject3.getString(io.flutter.plugins.firebase.analytics.Constants.NAME);
                                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                                JSONObject jSONObject4 = (!jSONObject3.has("payload") || jSONObject3.isNull("payload")) ? new JSONObject() : jSONObject3.getJSONObject("payload");
                                Intrinsics.c(jSONObject4);
                                bVar = new O3.b(string7, string8, string9, string10, p051d3.g.g(jSONObject4));
                                dVar = bVar;
                                break;
                            }
                            break;
                        case -958641558:
                            str4 = string6;
                            str5 = strA;
                            if (strOptString.equals("Dismiss")) {
                                String string11 = jSONObject3.getString("id");
                                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                                String string12 = jSONObject3.getString("title");
                                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                                String string13 = jSONObject3.getString(S0.f24292a);
                                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                                dVar = new d(string11, string12, string13);
                                break;
                            }
                            break;
                        case -934042383:
                            str5 = strA;
                            if (strOptString.equals("MECustomEvent")) {
                                String string14 = jSONObject3.getString("id");
                                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                                str4 = string6;
                                String string15 = jSONObject3.getString("title");
                                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                                String string16 = jSONObject3.getString(S0.f24292a);
                                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                                String string17 = jSONObject3.getString(io.flutter.plugins.firebase.analytics.Constants.NAME);
                                Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                                JSONObject jSONObject5 = jSONObject3.getJSONObject("payload");
                                Intrinsics.checkNotNullExpressionValue(jSONObject5, "getJSONObject(...)");
                                bVar = new O3.c(string14, string15, string16, string17, p051d3.g.g(jSONObject5));
                                dVar = bVar;
                            } else {
                                str4 = string6;
                            }
                            break;
                        case 309565658:
                            if (strOptString.equals("OpenExternalUrl")) {
                                try {
                                    url = new URL(jSONObject3.getString("url"));
                                } catch (Exception unused) {
                                    url = new URL("https://");
                                }
                                String string18 = jSONObject3.getString("id");
                                Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                                str5 = strA;
                                String string19 = jSONObject3.getString("title");
                                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                                String string20 = jSONObject3.getString(S0.f24292a);
                                Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                                dVar = new e(string18, string19, string20, url);
                                str4 = string6;
                                break;
                            }
                        default:
                            str4 = string6;
                            str5 = strA;
                            break;
                    }
                    if (dVar != null) {
                        arrayList.add(dVar);
                    }
                    it = it2;
                    strA2 = str6;
                    strA = str5;
                    j12 = j11;
                    string6 = str4;
                } else {
                    str4 = string6;
                    str5 = strA;
                    j11 = j12;
                    str6 = strA2;
                }
                dVar = null;
                if (dVar != null) {
                    arrayList.add(dVar);
                }
                it = it2;
                strA2 = str6;
                strA = str5;
                j12 = j11;
                string6 = str4;
            }
            str = string6;
            str2 = strA;
            j10 = j12;
            str3 = strA2;
        }
        return new b(string2, string3, string4, string5, str, str2, str3, j10, lValueOf, l9, arrayList3, mapD, arrayList);
    }

    @NotNull
    public static a c(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectB = responseModel.b();
        JSONArray jSONArrayOptJSONArray = jSONObjectB != null ? jSONObjectB.optJSONArray("messages") : null;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                    Intrinsics.c(jSONObject);
                    arrayList.add(b(jSONObject));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
        return new a(arrayList);
    }

    @Override // p224o2.c
    public final /* bridge */ /* synthetic */ a a(Z2.c cVar) {
        return c(cVar);
    }
}
