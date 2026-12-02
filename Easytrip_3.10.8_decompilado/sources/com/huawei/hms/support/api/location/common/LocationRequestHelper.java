package com.huawei.hms.support.api.location.common;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.location.LocationCallback;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.locationSdk.e1;
import com.huawei.hms.locationSdk.h1;
import com.huawei.hms.locationSdk.i1;
import com.huawei.hms.locationSdk.j0;
import com.huawei.hms.locationSdk.j1;
import com.huawei.hms.locationSdk.k0;
import com.huawei.hms.locationSdk.k1;
import com.huawei.hms.locationSdk.n0;
import com.huawei.hms.locationSdk.v1;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.location.binder.InnerBinder;
import com.huawei.hms.support.api.entity.location.updates.RemoveLocationUpdatesRequest;
import com.huawei.hms.support.api.entity.location.updates.RequestLocationUpdatesRequest;
import com.huawei.hms.support.api.location.common.exception.LocationStatusCode;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.report.ReportBuilder;
import com.huawei.location.lite.common.report.Tracker;
import com.huawei.location.lite.common.util.APKUtil;
import com.huawei.location.lite.common.util.LocationUtil;
import com.huawei.location.lite.common.util.NetworkUtil;
import com.huawei.location.lite.common.util.ReflectionUtils;
import com.huawei.location.lite.common.util.TelephonyUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class LocationRequestHelper {
    public static final String CP_TRANS_ID = "cpTransId";
    private static final String LOCATION_REQUEST_API_NAME = "Location_requestLocationUpdates_SDK";
    private static final String TAG = "LocationRequestHelper";
    private static final String VDR_ENABLE = "1";
    private static final String VDR_GNSS_OPTION = "vdrEnable";

    public static void assertNoNull(Object obj) throws ApiException {
        if (obj == null) {
            throw new ApiException(new Status(LocationStatusCode.PARAM_ERROR_EMPTY, LocationStatusCode.getStatusCodeString(LocationStatusCode.PARAM_ERROR_EMPTY)));
        }
    }

    private static void buildRequestEntity(String str, LocationRequest locationRequest, LocationCallback locationCallback, RequestLocationUpdatesRequest requestLocationUpdatesRequest) {
        requestLocationUpdatesRequest.setLocationRequest(locationRequest);
        if (!TextUtils.equals(str, "Intent")) {
            requestLocationUpdatesRequest.setUuid(locationCallback.getUuid());
        }
        if (TextUtils.equals(str, "ExCallback")) {
            locationRequest.putExtras("productId", getProductId());
        }
    }

    private static n0 buildTaskApiCall(String str, LocationCallback locationCallback, Looper looper, PendingIntent pendingIntent, RequestLocationUpdatesRequest requestLocationUpdatesRequest, k0 k0Var, String str2) throws ApiException {
        char c;
        n0 i1Var;
        StringBuilder sb;
        String tid = requestLocationUpdatesRequest.getTid();
        int hashCode = str.hashCode();
        if (hashCode == -2099895620) {
            if (str.equals("Intent")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != -1598699650) {
            if (hashCode == 1366690360 && str.equals("ExCallback")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("NORMAL Callback")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            i1Var = isVdrEnable(requestLocationUpdatesRequest) ? new i1("location.requestLocationUpdatesEx", str2, tid, k0Var, looper, "", requestLocationUpdatesRequest.getPackageName()) : new h1("location.requestLocationUpdatesEx", str2, tid, k0Var, looper, "");
            i1Var.setParcelable(InnerBinder.getInnerBinder());
            sb = new StringBuilder("requestLocationUpdates with callback uuid=");
        } else {
            if (c == 1) {
                i1Var = new k1("location.requestLocationUpdates", str2, tid, k0Var, "");
                i1Var.setParcelable(pendingIntent);
                sb = new StringBuilder("requestLocationUpdates with intent tid = ");
                sb.append(requestLocationUpdatesRequest.getTid());
                sb.append(" Version Code = 61200300");
                HMSLocationLog.i(TAG, tid, sb.toString());
                logCurrentStatus(requestLocationUpdatesRequest.getLocationRequest(), tid, ContextUtil.getContext());
                return i1Var;
            }
            i1Var = new j1("location.requestLocationUpdates", str2, tid, k0Var, looper, "");
            i1Var.setParcelable(InnerBinder.getInnerBinder());
            sb = new StringBuilder("requestLocationUpdates with callback uuid=");
        }
        sb.append(locationCallback.getUuid());
        sb.append(", tid=");
        sb.append(requestLocationUpdatesRequest.getTid());
        sb.append(", Version Code = 61200300");
        HMSLocationLog.i(TAG, tid, sb.toString());
        logCurrentStatus(requestLocationUpdatesRequest.getLocationRequest(), tid, ContextUtil.getContext());
        return i1Var;
    }

    private static void checkLocationPermission() throws ApiException {
        if (!PermissionUtil.isLocationPermissionAvailable(ContextUtil.getContext())) {
            throw new ApiException(new Status(10803, LocationStatusCode.getStatusCodeString(10803)));
        }
    }

    private static void checkMethodSupport(String str) throws ApiException {
        if (TextUtils.equals(str, "Intent") && !v1.a(ContextUtil.getContext())) {
            throw new ApiException(new Status(10806, LocationStatusCode.getStatusCodeString(10806)));
        }
    }

    private static void checkPriority(String str, LocationRequest locationRequest) throws ApiException {
        str.hashCode();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2099895620:
                if (str.equals("Intent")) {
                    c = 0;
                    break;
                }
                break;
            case -1598699650:
                if (str.equals("NORMAL Callback")) {
                    c = 1;
                    break;
                }
                break;
            case 1366690360:
                if (str.equals("ExCallback")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                if (locationRequest.getPriority() == 200 || locationRequest.getPriority() == 300 || locationRequest.getPriority() == 400) {
                    throw new ApiException(new Status(LocationStatusCode.METHOD_INVOKE_ERROR, LocationStatusCode.getStatusCodeString(LocationStatusCode.METHOD_INVOKE_ERROR)));
                }
                return;
            case 2:
                if (locationRequest.getPriority() == 200) {
                    locationRequest.setNeedAddress(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private static void checkRemoveRequestParam(LocationCallback locationCallback, PendingIntent pendingIntent, String str) throws ApiException {
        int hashCode = str.hashCode();
        if (hashCode != -2099895620) {
            if (hashCode == -1598699650) {
                str.equals("NORMAL Callback");
            }
        } else if (str.equals("Intent")) {
            assertNoNull(pendingIntent);
            return;
        }
        assertNoNull(locationCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void checkRequestParam(String str, LocationRequest locationRequest, LocationCallback locationCallback, Looper looper, PendingIntent pendingIntent) throws ApiException {
        String str2;
        assertNoNull(locationRequest);
        int hashCode = str.hashCode();
        if (hashCode != -2099895620) {
            if (hashCode != -1598699650) {
                str2 = hashCode == 1366690360 ? "ExCallback" : "NORMAL Callback";
            }
            str.equals(str2);
        } else if (str.equals("Intent")) {
            assertNoNull(pendingIntent);
            if (locationRequest.getNumUpdates() > 0) {
                throw new ApiException(new Status(10802, LocationStatusCode.getStatusCodeString(10802)));
            }
            if (locationRequest.getCoordinateType() != 0 && locationRequest.getCoordinateType() != 1) {
                throw new ApiException(new Status(10802, LocationStatusCode.getStatusCodeString(10802)));
            }
            return;
        }
        assertNoNull(locationCallback);
        assertNoNull(looper);
        if (locationRequest.getNumUpdates() > 0) {
        }
    }

    private static k0 createRemoveLocationUpdatesCache(LocationCallback locationCallback, PendingIntent pendingIntent, String str, String str2) throws ApiException {
        checkRemoveRequestParam(locationCallback, pendingIntent, str);
        k0 k0Var = (k0) j0.b().b(new k0(null, pendingIntent, locationCallback, null, str2, str));
        if (k0Var != null) {
            return k0Var;
        }
        int hashCode = str.hashCode();
        if (hashCode != -2099895620) {
            if (hashCode == -1598699650) {
                str.equals("NORMAL Callback");
            }
        } else if (str.equals("Intent")) {
            HMSLocationLog.e(TAG, str2, "remove location updates with intent cannot find intent");
            throw new ApiException(new Status(LocationStatusCode.NO_MATCHED_INTENT, LocationStatusCode.getStatusCodeString(LocationStatusCode.NO_MATCHED_INTENT)));
        }
        HMSLocationLog.e(TAG, str2, "remove location updates with callback cannot find callback");
        throw new ApiException(new Status(LocationStatusCode.NO_MATCHED_CALLBACK, LocationStatusCode.getStatusCodeString(LocationStatusCode.NO_MATCHED_CALLBACK)));
    }

    public static n0 createRemoveTaskApiCall(LocationCallback locationCallback, PendingIntent pendingIntent, String str, String str2, RemoveLocationUpdatesRequest removeLocationUpdatesRequest) throws ApiException {
        k0 createRemoveLocationUpdatesCache = createRemoveLocationUpdatesCache(locationCallback, pendingIntent, str, str2);
        String a = createRemoveLocationUpdatesCache.a();
        removeLocationUpdatesRequest.setTid(a);
        if (TextUtils.equals(str, "NORMAL Callback")) {
            removeLocationUpdatesRequest.setUuid(locationCallback.getUuid());
        }
        e1 e1Var = new e1("location.removeLocationUpdates", JsonUtil.createJsonString(removeLocationUpdatesRequest), a, createRemoveLocationUpdatesCache, "");
        if (TextUtils.equals(str, "Intent")) {
            e1Var.setParcelable(pendingIntent);
        }
        HMSLocationLog.i(TAG, a, str + " removeLocationUpdates tid =" + a + " Version Code = 61200300");
        return e1Var;
    }

    public static n0 createRequestApiCall(String str, LocationRequest locationRequest, LocationCallback locationCallback, Looper looper, PendingIntent pendingIntent, RequestLocationUpdatesRequest requestLocationUpdatesRequest) throws ApiException {
        checkMethodSupport(str);
        checkRequestParam(str, locationRequest, locationCallback, looper, pendingIntent);
        checkLocationPermission();
        checkPriority(str, locationRequest);
        buildRequestEntity(str, locationRequest, locationCallback, requestLocationUpdatesRequest);
        return buildTaskApiCall(str, locationCallback, looper, pendingIntent, requestLocationUpdatesRequest, new k0(locationRequest, pendingIntent, locationCallback, looper, requestLocationUpdatesRequest.getTid(), str), JsonUtil.createJsonString(requestLocationUpdatesRequest));
    }

    public static String getCpTid(LocationRequest locationRequest) {
        Map<String, String> extras;
        return (locationRequest == null || (extras = locationRequest.getExtras()) == null || extras.isEmpty()) ? "" : extras.get(CP_TRANS_ID);
    }

    private static String getOption(RequestLocationUpdatesRequest requestLocationUpdatesRequest) {
        Map<String, String> extras = requestLocationUpdatesRequest.getLocationRequest().getExtras();
        String str = extras != null ? extras.get("vdrEnable") : "";
        LogLocation.i(TAG, "vdrEnable is: " + str);
        return str;
    }

    private static String getProductId() {
        try {
            return AGConnectServicesConfig.fromContext(ContextUtil.getContext()).getString("client/product_id");
        } catch (Exception unused) {
            HMSLog.e(TAG, "get agc productId by exception");
            return "";
        }
    }

    private static boolean isVdrEnable(RequestLocationUpdatesRequest requestLocationUpdatesRequest) {
        String str;
        if (requestLocationUpdatesRequest.getLocationRequest().getPriority() != 200) {
            str = "do not support vdr, priority is: " + requestLocationUpdatesRequest.getLocationRequest().getPriority();
        } else if (!ReflectionUtils.isSupportClass("com.huawei.location.vdr.VdrManager")) {
            str = "no vdr module, do not support vdr";
        } else {
            if (Build.VERSION.SDK_INT >= 24) {
                return TextUtils.equals(getOption(requestLocationUpdatesRequest), "1");
            }
            str = "SDK_INT less than N, do not support vdr";
        }
        LogLocation.i(TAG, str);
        return false;
    }

    private static void logCurrentStatus(LocationRequest locationRequest, String str, Context context) {
        if (context == null || locationRequest == null) {
            HMSLocationLog.e(TAG, str, (context == null ? "context is null, " : "context is not null, ").concat(locationRequest == null ? "request is null, " : "request is not null, "));
            return;
        }
        HMSLocationLog.i(TAG, str, "priority: " + locationRequest.getPriority() + ", locationMode: " + LocationUtil.isLocationEnabled(context) + ", netWork available: " + NetworkUtil.isNetworkAvailable(context) + ", model is: " + Build.MODEL + ",WLANScan:" + TelephonyUtil.checkWLANScan(ContextUtil.getContext()));
    }

    public static void reportRequest(String str, int i, String str2, String str3) {
        ReportBuilder reportBuilder = new ReportBuilder();
        reportBuilder.setApiName(LOCATION_REQUEST_API_NAME);
        reportBuilder.setWLANScan();
        reportBuilder.setLocationEnable(LocationUtil.isLocationEnabled(ContextUtil.getContext()));
        reportBuilder.setTransactionID(str);
        reportBuilder.setPackage(ContextUtil.getContext().getPackageName());
        reportBuilder.setCpAppVersion(APKUtil.getPackageVersionName(ContextUtil.getContext().getPackageName()));
        reportBuilder.setErrorCode(i + "");
        reportBuilder.setErrorMessage(str2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CP_TRANS_ID, str3);
            reportBuilder.setExt(jSONObject.toString());
        } catch (JSONException unused) {
            HMSLocationLog.i(TAG, str, "reportRequest put ext failed");
        }
        Tracker.getInstance().onMaintEvent(reportBuilder);
        Tracker.getInstance().onReport();
    }
}
