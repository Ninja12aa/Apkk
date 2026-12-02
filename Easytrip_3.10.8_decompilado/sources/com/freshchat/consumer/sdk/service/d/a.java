package com.freshchat.consumer.sdk.service.d;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.FlowBusinessHourType;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.beans.Participant;
import com.freshchat.consumer.sdk.beans.Tag;
import com.freshchat.consumer.sdk.c.j;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.aa;
import com.freshchat.consumer.sdk.j.ah;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.k;
import com.freshchat.consumer.sdk.j.q;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    private static boolean a(Context context, com.freshchat.consumer.sdk.b.a.a aVar) {
        boolean z;
        JSONObject cm;
        com.freshchat.consumer.sdk.c.c cVar;
        JSONArray jSONArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i;
        int i2;
        JSONArray jSONArray2;
        ArrayList arrayList5;
        String str;
        ArrayList arrayList6;
        String str2 = RemoteMessageConst.Notification.CHANNEL_ID;
        if (aVar.isValid() && aVar.cn() && (cm = aVar.cm()) != null) {
            try {
                cVar = new com.freshchat.consumer.sdk.c.c(context);
                jSONArray = cm.getJSONArray("channels");
            } catch (JSONException unused) {
            }
            if (jSONArray != null) {
                int length = jSONArray.length();
                ArrayList arrayList7 = new ArrayList();
                try {
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = arrayList7;
                    ArrayList arrayList10 = new ArrayList();
                    int i3 = 0;
                    while (i3 < length) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i3);
                            i = length;
                            i2 = i3;
                            try {
                                long j = jSONObject.getLong(str2);
                                jSONArray2 = jSONArray;
                                try {
                                    String str3 = str2;
                                    try {
                                        Channel updatedAt = new Channel().setId(j).setName(jSONObject.getString("name")).setPosition(jSONObject.getInt("position")).setChannelType(jSONObject.getString("type")).setIconUrl(jSONObject.optString("iconUrl")).setDefault(jSONObject.getBoolean("defaultChannel")).setRestricted(jSONObject.optBoolean("restricted")).setHidden(jSONObject.optBoolean("hidden")).setUpdatedAt(jSONObject.getLong("updated"));
                                        if (jSONObject.has("operatingHoursId")) {
                                            updatedAt.setOperatingHoursId(jSONObject.getLong("operatingHoursId"));
                                        }
                                        if (jSONObject.has("flowId")) {
                                            updatedAt.setFlowId(jSONObject.getString("flowId"));
                                        }
                                        if (jSONObject.has("flowVersionId")) {
                                            updatedAt.setFlowVersionId(jSONObject.getString("flowVersionId"));
                                        }
                                        if (jSONObject.has("serviceAccountId")) {
                                            updatedAt.setServiceAccountId(jSONObject.getLong("serviceAccountId"));
                                        }
                                        if (jSONObject.has("flowBusinessHourType")) {
                                            updatedAt.setFlowBusinessHourType(FlowBusinessHourType.get(jSONObject.getString("flowBusinessHourType")));
                                        }
                                        if (jSONObject.has("flowMessages")) {
                                            updatedAt.setFlowMessagesJson(jSONObject.getString("flowMessages"));
                                        }
                                        if (jSONObject.has("channelAlias")) {
                                            updatedAt.setChannelAlias(jSONObject.getString("channelAlias"));
                                        }
                                        if (jSONObject.has("serviceAccount")) {
                                            JSONObject jSONObject2 = jSONObject.getJSONObject("serviceAccount");
                                            Participant participant = new Participant();
                                            participant.setFirstName(jSONObject2.getString("firstName"));
                                            if (jSONObject2.has("name")) {
                                                participant.setFirstName(jSONObject2.getString("name"));
                                            }
                                            participant.setAlias(jSONObject2.getString("id"));
                                            if (jSONObject2.has("profilePicUrl")) {
                                                participant.setProfilePicUrl(jSONObject2.getString("profilePicUrl"));
                                            }
                                            arrayList8.add(participant);
                                        }
                                        JSONObject optJSONObject = jSONObject.optJSONObject("welcomeMessage");
                                        if (optJSONObject != null) {
                                            Message b = c.b(optJSONObject);
                                            b.setChannelId(j);
                                            arrayList4 = arrayList8;
                                            try {
                                                b.setRead(true);
                                                b.setAlias(j + "_welcome_message");
                                                b.setMessageUserAlias("agent");
                                                b.setMessageUserType(2);
                                                updatedAt.setLatestOrWelcomeMessage(b);
                                            } catch (JSONException e) {
                                                e = e;
                                                arrayList5 = arrayList9;
                                                arrayList6 = arrayList10;
                                                str = str3;
                                                ai.e("FRESHCHAT", "Exception occurred", e);
                                                i3 = i2 + 1;
                                                arrayList9 = arrayList5;
                                                arrayList10 = arrayList6;
                                                str2 = str;
                                                length = i;
                                                jSONArray = jSONArray2;
                                                arrayList8 = arrayList4;
                                            }
                                        } else {
                                            arrayList4 = arrayList8;
                                        }
                                        arrayList5 = arrayList9;
                                        try {
                                            arrayList5.add(updatedAt);
                                            str = str3;
                                            try {
                                                List<Tag> a = f.a(jSONObject.getString(str), jSONObject.optJSONArray("tags"), Tag.TaggedType.CHANNEL);
                                                if (k.a(a)) {
                                                    arrayList6 = arrayList10;
                                                    try {
                                                        arrayList6.addAll(a);
                                                    } catch (JSONException e2) {
                                                        e = e2;
                                                        ai.e("FRESHCHAT", "Exception occurred", e);
                                                        i3 = i2 + 1;
                                                        arrayList9 = arrayList5;
                                                        arrayList10 = arrayList6;
                                                        str2 = str;
                                                        length = i;
                                                        jSONArray = jSONArray2;
                                                        arrayList8 = arrayList4;
                                                    }
                                                } else {
                                                    arrayList6 = arrayList10;
                                                }
                                            } catch (JSONException e3) {
                                                e = e3;
                                                arrayList6 = arrayList10;
                                                ai.e("FRESHCHAT", "Exception occurred", e);
                                                i3 = i2 + 1;
                                                arrayList9 = arrayList5;
                                                arrayList10 = arrayList6;
                                                str2 = str;
                                                length = i;
                                                jSONArray = jSONArray2;
                                                arrayList8 = arrayList4;
                                            }
                                        } catch (JSONException e4) {
                                            e = e4;
                                            arrayList6 = arrayList10;
                                            str = str3;
                                            ai.e("FRESHCHAT", "Exception occurred", e);
                                            i3 = i2 + 1;
                                            arrayList9 = arrayList5;
                                            arrayList10 = arrayList6;
                                            str2 = str;
                                            length = i;
                                            jSONArray = jSONArray2;
                                            arrayList8 = arrayList4;
                                        }
                                    } catch (JSONException e5) {
                                        e = e5;
                                        arrayList4 = arrayList8;
                                    }
                                } catch (JSONException e6) {
                                    e = e6;
                                    arrayList4 = arrayList8;
                                    str = str2;
                                    arrayList5 = arrayList9;
                                    arrayList6 = arrayList10;
                                    ai.e("FRESHCHAT", "Exception occurred", e);
                                    i3 = i2 + 1;
                                    arrayList9 = arrayList5;
                                    arrayList10 = arrayList6;
                                    str2 = str;
                                    length = i;
                                    jSONArray = jSONArray2;
                                    arrayList8 = arrayList4;
                                }
                            } catch (JSONException e7) {
                                e = e7;
                                arrayList4 = arrayList8;
                                str = str2;
                                jSONArray2 = jSONArray;
                            }
                        } catch (JSONException e8) {
                            e = e8;
                            arrayList4 = arrayList8;
                            i = length;
                            i2 = i3;
                            jSONArray2 = jSONArray;
                            arrayList5 = arrayList9;
                            str = str2;
                        }
                        i3 = i2 + 1;
                        arrayList9 = arrayList5;
                        arrayList10 = arrayList6;
                        str2 = str;
                        length = i;
                        jSONArray = jSONArray2;
                        arrayList8 = arrayList4;
                    }
                    arrayList = arrayList8;
                    arrayList2 = arrayList9;
                    arrayList3 = arrayList10;
                } catch (JSONException unused2) {
                }
                try {
                    new j(context).a(Tag.TaggedType.CHANNEL);
                    cVar.a(arrayList2, arrayList3);
                    if (k.a(arrayList)) {
                        new com.freshchat.consumer.sdk.c.h(context).g(arrayList);
                    }
                    b(context, aVar);
                    z = k.a(arrayList2);
                } catch (JSONException unused3) {
                    ai.e("FRESHCHAT_WARNING", "Error processing channels");
                    z = false;
                    com.freshchat.consumer.sdk.b.a.g(context);
                    return z;
                }
                com.freshchat.consumer.sdk.b.a.g(context);
                return z;
            }
        }
        z = false;
        com.freshchat.consumer.sdk.b.a.g(context);
        return z;
    }

    private static Map<String, String> b(com.freshchat.consumer.sdk.b.e eVar) {
        String bB = eVar.bB();
        HashMap hashMap = new HashMap();
        if (as.a(bB)) {
            hashMap.put(HttpHeaders.IF_MODIFIED_SINCE, bB);
        }
        return hashMap;
    }

    private static void b(Context context, com.freshchat.consumer.sdk.b.a.a aVar) {
        com.freshchat.consumer.sdk.b.e w = w(context);
        w.bH();
        w.bD();
        JSONObject cm = aVar.cm();
        if (cm.has("contentLocale")) {
            try {
                String string = cm.getString("contentLocale");
                if (as.a(string)) {
                    w.C(string);
                }
            } catch (JSONException e) {
                ai.e("FRESHCHAT_WARNING", "Channels content locale exception - " + e.toString());
            }
        }
        if (aVar.cm().has("lastModifiedAt")) {
            try {
                w.B(cm.getString("lastModifiedAt"));
            } catch (JSONException e2) {
                ai.e("FRESHCHAT_WARNING", e2.toString());
            }
        }
        w.D(ah.bc(context));
    }

    public static boolean v(Context context) {
        aa.fF();
        boolean z = false;
        try {
            com.freshchat.consumer.sdk.e.d a = new com.freshchat.consumer.sdk.e.c(context).a(com.freshchat.consumer.sdk.j.a.A(context), b(com.freshchat.consumer.sdk.b.e.i(context)));
            if (a.getStatusCode() == 410) {
                com.freshchat.consumer.sdk.e.f.o(context, com.freshchat.consumer.sdk.e.c.a(a));
            } else if (a.getStatusCode() == 200) {
                z = a(context, new com.freshchat.consumer.sdk.b.a.a(a.getInputStream()));
            } else if (a.getStatusCode() == 304) {
                com.freshchat.consumer.sdk.b.e.i(context).bH();
                com.freshchat.consumer.sdk.b.e.i(context).D(ah.bc(context));
            }
        } catch (DeletedException | Exception e) {
            q.a(e);
        }
        return z;
    }

    private static com.freshchat.consumer.sdk.b.e w(Context context) {
        return com.freshchat.consumer.sdk.b.e.i(context);
    }
}
