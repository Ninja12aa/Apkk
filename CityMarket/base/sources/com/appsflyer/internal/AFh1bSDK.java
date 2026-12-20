package com.appsflyer.internal;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFh1bSDK {

    @Nullable
    public final AFh1aSDK AFAdRevenueData;

    @Nullable
    public AFh1dSDK getCurrencyIso4217Code;

    @Nullable
    public final AFh1cSDK getMonetizationNetwork;

    public AFh1bSDK(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        this.getCurrencyIso4217Code = getMediationNetwork(jSONObject);
        this.AFAdRevenueData = getCurrencyIso4217Code(jSONObject);
        this.getMonetizationNetwork = getRevenue(jSONObject);
    }

    private static JSONObject AFAdRevenueData(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject("data")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("v1");
    }

    private static AFh1aSDK getCurrencyIso4217Code(JSONObject jSONObject) {
        Object objA;
        try {
            Result.a aVar = Result.f10350b;
            JSONObject jSONObjectAFAdRevenueData = AFAdRevenueData(jSONObject, "exc_mngr");
            objA = jSONObjectAFAdRevenueData != null ? new AFh1aSDK(jSONObjectAFAdRevenueData.getString(HiAnalyticsConstant.BI_KEY_SDK_VER), jSONObjectAFAdRevenueData.optInt("min", -1), jSONObjectAFAdRevenueData.optInt("expire", -1), jSONObjectAFAdRevenueData.optLong("ttl", -1L)) : null;
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        return (AFh1aSDK) (objA instanceof Result.b ? null : objA);
    }

    private static AFh1dSDK getMediationNetwork(JSONObject jSONObject) {
        Object objA;
        List list;
        try {
            Result.a aVar = Result.f10350b;
            JSONObject jSONObjectAFAdRevenueData = AFAdRevenueData(jSONObject, "r_debugger");
            if (jSONObjectAFAdRevenueData != null) {
                long j10 = jSONObjectAFAdRevenueData.getLong("ttl");
                int i10 = jSONObjectAFAdRevenueData.getInt("counter");
                String strOptString = jSONObjectAFAdRevenueData.optString("app_ver", "");
                String strOptString2 = jSONObjectAFAdRevenueData.optString(HiAnalyticsConstant.BI_KEY_SDK_VER, "");
                float fOptDouble = (float) jSONObjectAFAdRevenueData.optDouble("ratio", 1.0d);
                JSONArray jSONArrayOptJSONArray = jSONObjectAFAdRevenueData.optJSONArray("tags");
                if (jSONArrayOptJSONArray != null) {
                    Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "");
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        String string = jSONArrayOptJSONArray.getString(i11);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        arrayList.add(string);
                    }
                    list = arrayList;
                } else {
                    list = EmptyList.f31207a;
                }
                Intrinsics.checkNotNullExpressionValue(strOptString, "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "");
                objA = new AFh1dSDK(j10, fOptDouble, list, i10, strOptString, strOptString2);
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        Result.a aVar3 = Result.f10350b;
        return (AFh1dSDK) (objA instanceof Result.b ? null : objA);
    }

    private static AFh1cSDK getRevenue(JSONObject jSONObject) {
        Object objA;
        try {
            Result.a aVar = Result.f10350b;
            JSONObject jSONObjectAFAdRevenueData = AFAdRevenueData(jSONObject, "meta_data");
            objA = jSONObjectAFAdRevenueData != null ? new AFh1cSDK(jSONObjectAFAdRevenueData.optDouble("send_rate", 1.0d)) : null;
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        return (AFh1cSDK) (objA instanceof Result.b ? null : objA);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AFh1bSDK.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "");
        AFh1bSDK aFh1bSDK = (AFh1bSDK) obj;
        return Intrinsics.a(this.AFAdRevenueData, aFh1bSDK.AFAdRevenueData) && Intrinsics.a(this.getMonetizationNetwork, aFh1bSDK.getMonetizationNetwork) && Intrinsics.a(this.getCurrencyIso4217Code, aFh1bSDK.getCurrencyIso4217Code);
    }

    public final int hashCode() {
        AFh1aSDK aFh1aSDK = this.AFAdRevenueData;
        int iHashCode = (aFh1aSDK != null ? aFh1aSDK.hashCode() : 0) * 31;
        AFh1cSDK aFh1cSDK = this.getMonetizationNetwork;
        int iHashCode2 = (iHashCode + (aFh1cSDK != null ? aFh1cSDK.hashCode() : 0)) * 31;
        AFh1dSDK aFh1dSDK = this.getCurrencyIso4217Code;
        return iHashCode2 + (aFh1dSDK != null ? aFh1dSDK.hashCode() : 0);
    }
}
