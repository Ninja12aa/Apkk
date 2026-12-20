package Z3;

import com.emarsys.mobileengage.api.geofence.TriggerType;
import com.medallia.digital.mobilesdk.S0;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceResponseMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0012J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u000f\u001a\u00020\fH\u0012J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u0012\u001a\u00020\fH\u0016¨\u0006\u0013"}, d2 = {"Lcom/emarsys/mobileengage/geofence/GeofenceResponseMapper;", "Lcom/emarsys/core/Mapper;", "Lcom/emarsys/core/response/ResponseModel;", "Lcom/emarsys/mobileengage/geofence/model/GeofenceResponse;", "<init>", "()V", "map", "responseModel", "extractGroupsFromJsonArray", "", "Lcom/emarsys/mobileengage/geofence/model/GeofenceGroup;", "groupJsonArray", "Lorg/json/JSONArray;", "extractGeofencesFromJsonArray", "Lcom/emarsys/mobileengage/api/geofence/Geofence;", "geofenceJsonArray", "extractTriggersFromJson", "Lcom/emarsys/mobileengage/api/geofence/Trigger;", "triggerJsonArray", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h implements p224o2.c<Z2.c, p004a4.b> {
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0 A[SYNTHETIC] */
    public static ArrayList b(JSONArray jSONArray) throws Exception {
        String str;
        int i10;
        int i11;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        int i12 = 0;
        while (i12 < length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i12);
            String str2 = "id";
            String string = jSONObject.getString("id");
            String str3 = "waitInterval";
            double d10 = jSONObject.getDouble("waitInterval");
            JSONArray jSONArray2 = jSONObject.getJSONArray("geofences");
            Intrinsics.c(jSONArray2);
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArray2.length();
            int i13 = 0;
            while (i13 < length2) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i13);
                String string2 = jSONObject2.getString(str2);
                double d11 = jSONObject2.getDouble("lat");
                double d12 = jSONObject2.getDouble("lon");
                double d13 = jSONObject2.getDouble("r");
                int i14 = i12;
                double dOptDouble = jSONObject2.optDouble(str3, 0.0d);
                JSONArray triggerJsonArray = jSONObject2.getJSONArray("triggers");
                Intrinsics.c(triggerJsonArray);
                int i15 = length;
                String str4 = "loiteringDelay";
                Intrinsics.checkNotNullParameter(triggerJsonArray, "triggerJsonArray");
                ArrayList arrayList3 = new ArrayList();
                String str5 = str3;
                int length3 = triggerJsonArray.length();
                JSONArray jSONArray3 = jSONArray2;
                int i16 = 0;
                while (i16 < length3) {
                    try {
                        JSONObject jSONObject3 = triggerJsonArray.getJSONObject(i16);
                        i10 = length3;
                        try {
                            String string3 = jSONObject3.getString(str2);
                            str = str2;
                            try {
                                String string4 = jSONObject3.getString(S0.f24292a);
                                i11 = length2;
                                try {
                                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                    TriggerType triggerTypeValueOf = TriggerType.valueOf(string4);
                                    int iOptInt = jSONObject3.optInt(str4);
                                    if (jSONObject3.has(str4)) {
                                        str4 = str4;
                                    } else {
                                        str4 = str4;
                                        try {
                                            if (triggerTypeValueOf == TriggerType.DWELLING) {
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            if (!(e instanceof IllegalArgumentException)) {
                                                continue;
                                            } else if (e instanceof JSONException) {
                                                throw e;
                                            }
                                        }
                                        i16++;
                                        length3 = i10;
                                        str4 = str4;
                                        str2 = str;
                                        length2 = i11;
                                    }
                                    JSONObject jSONObject4 = jSONObject3.getJSONObject("action");
                                    Intrinsics.c(string3);
                                    Intrinsics.c(jSONObject4);
                                    arrayList3.add(new Q3.b(string3, triggerTypeValueOf, iOptInt, jSONObject4));
                                } catch (Exception e11) {
                                    e = e11;
                                    str4 = str4;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                i11 = length2;
                                if (!(e instanceof IllegalArgumentException)) {
                                    continue;
                                } else if (e instanceof JSONException) {
                                    throw e;
                                }
                                i16++;
                                length3 = i10;
                                str4 = str4;
                                str2 = str;
                                length2 = i11;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            str = str2;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        str = str2;
                        i10 = length3;
                    }
                    i16++;
                    length3 = i10;
                    str4 = str4;
                    str2 = str;
                    length2 = i11;
                }
                Intrinsics.c(string2);
                arrayList2.add(new Q3.a(string2, d11, d12, d13, Double.valueOf(dOptDouble), arrayList3));
                i13++;
                i12 = i14;
                length = i15;
                str3 = str5;
                jSONArray2 = jSONArray3;
            }
            int i17 = length;
            int i18 = i12;
            if (!arrayList2.isEmpty()) {
                Intrinsics.c(string);
                arrayList.add(new p004a4.a(string, Double.valueOf(d10), arrayList2));
            }
            i12 = i18 + 1;
            length = i17;
        }
        return arrayList;
    }

    @NotNull
    public static p004a4.b c(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        ArrayList arrayList = new ArrayList();
        double dOptDouble = 0.5d;
        try {
            String str = responseModel.f10167e;
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                dOptDouble = jSONObject.optDouble("refreshRadiusRatio", 0.5d);
                JSONArray jSONArray = jSONObject.getJSONArray("groups");
                Intrinsics.c(jSONArray);
                arrayList.addAll(b(jSONArray));
            }
        } catch (Exception e10) {
            if (!(e10 instanceof JSONException)) {
                f3.d.a aVar = p083f3.d.f27256h;
                p098g3.b bVar = new p098g3.b(e10, null, 2, null);
                aVar.getClass();
                f3.d.a.b(bVar);
            }
        }
        return new p004a4.b(arrayList, dOptDouble);
    }

    @Override // p224o2.c
    public final /* bridge */ /* synthetic */ p004a4.b a(Z2.c cVar) {
        return c(cVar);
    }
}
