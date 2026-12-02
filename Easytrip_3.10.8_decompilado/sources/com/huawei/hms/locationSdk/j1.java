package com.huawei.hms.locationSdk;

import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.location.HWLocation;
import com.huawei.hms.location.LocationAvailability;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.location.LocationResult;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.location.common.HMSLocationLog;
import com.huawei.hms.support.api.location.common.LocationJsonUtil;
import com.huawei.hms.support.api.location.common.LocationRequestHelper;
import com.huawei.hms.support.api.location.common.exception.LocationStatusCode;
import com.huawei.hms.support.api.location.common.exception.ServiceErrorCodeAdaptor;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.log.logwrite.LogWriteApi;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import com.huawei.location.lite.common.util.ExecutorUtil;
import com.huawei.location.lite.common.util.coordinateconverter.CoordinateUtil;
import com.huawei.location.lite.common.util.coordinateconverter.LatLon;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class j1 extends n0<s, Void> {
    protected k0 b;
    private Location c;
    protected Handler d;

    /* loaded from: classes3.dex */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            j1.this.a(message);
        }
    }

    public j1(String str, String str2, String str3, k0 k0Var, Looper looper, String str4) throws ApiException {
        super(str, str2, str3, str4);
        this.b = k0Var;
        if (looper == null) {
            throw new ApiException(new Status(LocationStatusCode.PARAM_ERROR_EMPTY, LocationStatusCode.getStatusCodeString(LocationStatusCode.PARAM_ERROR_EMPTY)));
        }
        a aVar = new a(looper);
        this.d = aVar;
        aVar.sendEmptyMessageDelayed(3, 10000L);
    }

    private void a(s sVar, JSONObject jSONObject) throws JSONException, ApiException {
        HMSLocationLog.i(a(), ((n0) this).a, "doExecute onLocationResult");
        LocationResult parseLocationResultFromJsonObject = LocationJsonUtil.parseLocationResultFromJsonObject(jSONObject);
        int g = this.b.g();
        int size = parseLocationResultFromJsonObject.getLocations().size();
        HMSLocationLog.i(a(), ((n0) this).a, "modify numUpdates with callback, numUpdates:" + g + " , locationSize:" + size);
        d(parseLocationResultFromJsonObject);
        if (g <= 0 || g < size) {
            b.b(sVar.getContext(), (w) null).a(this.b.c());
            return;
        }
        if (g == size) {
            b.b(sVar.getContext(), (w) null).a(this.b.c());
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = parseLocationResultFromJsonObject;
        this.d.sendMessage(obtain);
        if (l0.b()) {
            LogWriteApi.printLocationInfo(l0.a(((n0) this).a, parseLocationResultFromJsonObject), l0.b());
        }
        int i = g - size;
        this.b.a(i);
        j0.b().a(this.b, i);
    }

    private void a(String str) throws JSONException {
        LocationAvailability parseLocationAvailabilityFromString = LocationJsonUtil.parseLocationAvailabilityFromString(str);
        HMSLocationLog.i(a(), ((n0) this).a, "doExecute onLocationAvailability");
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = parseLocationAvailabilityFromString;
        this.d.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(LocationResult locationResult) {
        x.b().b(locationResult.getLastHWLocation());
    }

    private void d(LocationResult locationResult) {
        HWLocation lastHWLocation;
        Location lastLocation;
        Map<String, Object> extraInfo;
        if (locationResult == null || (lastHWLocation = locationResult.getLastHWLocation()) == null || (lastLocation = locationResult.getLastLocation()) == null || (extraInfo = lastHWLocation.getExtraInfo()) == null) {
            return;
        }
        Location location = this.c;
        float distanceTo = location != null ? lastLocation.distanceTo(location) : -1.0f;
        String a2 = a();
        String str = ((n0) this).a;
        StringBuilder sb = new StringBuilder("log location info, SourceType: ");
        sb.append(extraInfo.containsKey("SourceType") ? extraInfo.get("SourceType") : -1);
        sb.append(", provider: ");
        sb.append(lastHWLocation.getProvider());
        sb.append(", acc: ");
        sb.append(lastHWLocation.getAccuracy());
        sb.append(", bearing: ");
        sb.append(lastHWLocation.getBearing());
        sb.append(", speed: ");
        sb.append(lastHWLocation.getSpeed());
        sb.append(", positionType: ");
        sb.append(extraInfo.containsKey("positionType") ? extraInfo.get("positionType") : -1);
        sb.append(", tripId: ");
        sb.append(extraInfo.containsKey("tripId") ? extraInfo.get("tripId") : "");
        sb.append(", requestId: ");
        sb.append(extraInfo.containsKey(SDKAnalyticsEvents.PARAMETER_SESSION_ID) ? extraInfo.get(SDKAnalyticsEvents.PARAMETER_SESSION_ID) : "");
        sb.append(", vendorType: ");
        sb.append(extraInfo.containsKey(LogWriteConstants.VENDOR_TYPE) ? extraInfo.get(LogWriteConstants.VENDOR_TYPE) : "");
        sb.append(",distanceToPrev:");
        sb.append(distanceTo);
        HMSLocationLog.i(a2, str, sb.toString());
        this.c = lastLocation;
    }

    protected String a() {
        return "RequestLocationUpdatesTaskApiCall";
    }

    protected void a(Message message) {
        HMSLocationLog.i(a(), ((n0) this).a, "handleOnResultMessage code:" + message.what);
        try {
            int i = message.what;
            if (i == 1) {
                Object obj = message.obj;
                if (obj instanceof LocationResult) {
                    b((LocationResult) obj);
                }
            } else if (i == 2) {
                Object obj2 = message.obj;
                if (obj2 instanceof LocationAvailability) {
                    LocationAvailability locationAvailability = (LocationAvailability) obj2;
                    HMSLocationLog.i(a(), ((n0) this).a, "getLocationStatus:" + locationAvailability.getLocationStatus());
                    this.b.c().onLocationAvailability(locationAvailability);
                }
            } else if (i == 3) {
                LocationRequestHelper.reportRequest(((n0) this).a, 10811, "REQUEST_GET_RESULT_TIME_OUT", LocationRequestHelper.getCpTid(this.b.d()));
            }
        } catch (Exception e) {
            HMSLocationLog.e(a(), ((n0) this).a, "handleOnResultMessage exception:" + e.getCause());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(LocationResult locationResult) {
        String a2;
        String str;
        String str2;
        String a3;
        String str3;
        String str4;
        if (locationResult == null) {
            a3 = a();
            str3 = ((n0) this).a;
            str4 = "locationResult is null";
        } else {
            LocationRequest d = this.b.d();
            if (d == null) {
                a3 = a();
                str3 = ((n0) this).a;
                str4 = "locationRequest is null";
            } else {
                List<HWLocation> hWLocationList = locationResult.getHWLocationList();
                if (!hWLocationList.isEmpty()) {
                    if (1 != d.getCoordinateType()) {
                        if (d.getCoordinateType() == 0) {
                            LogLocation.d(a(), "ConvertCoord-- current coordinateType is 0 --no conversion");
                            return;
                        } else {
                            HMSLocationLog.i(a(), ((n0) this).a, "ConvertCoord-- current coordinateType is unKnown --return 84");
                            return;
                        }
                    }
                    try {
                        for (HWLocation hWLocation : hWLocationList) {
                            Map<String, Object> extraInfo = hWLocation.getExtraInfo();
                            if (extraInfo != null && extraInfo.containsKey("SourceType") && a(((Integer) extraInfo.get("SourceType")).intValue())) {
                                HMSLocationLog.i(a(), ((n0) this).a, "RTK position, no conversion required");
                            } else {
                                LatLon convertCoord = CoordinateUtil.convertCoord(hWLocation.getLatitude(), hWLocation.getLongitude(), 1);
                                if (convertCoord != null) {
                                    hWLocation.setCoordinateType(1);
                                    hWLocation.setLatitude(convertCoord.getLatitude());
                                    hWLocation.setLongitude(convertCoord.getLongitude());
                                } else {
                                    hWLocation.setCoordinateType(0);
                                    HMSLocationLog.e(a(), ((n0) this).a, "ConvertCoord-- result is null,reset the coordinateType to 0");
                                }
                            }
                        }
                        return;
                    } catch (ClassCastException unused) {
                        a2 = a();
                        str = ((n0) this).a;
                        str2 = "convertCoord ClassCastException:";
                        HMSLocationLog.e(a2, str, str2);
                        return;
                    } catch (Exception unused2) {
                        a2 = a();
                        str = ((n0) this).a;
                        str2 = "convertCoord Exception";
                        HMSLocationLog.e(a2, str, str2);
                        return;
                    }
                }
                a3 = a();
                str3 = ((n0) this).a;
                str4 = "hwLocationList is empty";
            }
        }
        HMSLocationLog.e(a3, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.huawei.hms.common.internal.TaskApiCall
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void doExecute(s sVar, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<Void> taskCompletionSource) {
        ApiException e;
        HMSLocationLog.i(a(), ((n0) this).a, "doExecute");
        try {
            a(true);
            if (responseErrorCode == null) {
                j0.b().c(this.b);
                LocationRequestHelper.reportRequest(((n0) this).a, 10000, LocationStatusCode.getStatusCodeString(10000), LocationRequestHelper.getCpTid(this.b.d()));
                throw new ApiException(new Status(10000, LocationStatusCode.getStatusCodeString(10000)));
            }
            if (responseErrorCode.getStatusCode() == 0 && responseErrorCode.getErrorCode() == 0) {
                JSONObject jSONObject = new JSONObject(str);
                k0 k0Var = this.b;
                if (k0Var != null && k0Var.d() != null && this.b.c() != null) {
                    if (jSONObject.has("locationResult")) {
                        a(sVar, jSONObject);
                        return;
                    } else if (jSONObject.has("locationAvailability")) {
                        a(str);
                        return;
                    } else {
                        j0.b().d(this.b);
                        LocationRequestHelper.reportRequest(((n0) this).a, responseErrorCode.getErrorCode(), responseErrorCode.getErrorReason(), LocationRequestHelper.getCpTid(this.b.d()));
                        b(true);
                    }
                }
                LocationRequestHelper.reportRequest(((n0) this).a, 10000, LocationStatusCode.getStatusCodeString(10000), LocationRequestHelper.getCpTid(this.b.d()));
                HMSLocationLog.e(a(), ((n0) this).a, "INTERNAL_ERROR : doExecute requestLocationUpdatesCache is null");
                return;
            }
            j0.b().c(this.b);
            LocationRequestHelper.reportRequest(((n0) this).a, responseErrorCode.getErrorCode(), responseErrorCode.getErrorReason(), LocationRequestHelper.getCpTid(this.b.d()));
            ServiceErrorCodeAdaptor.getInstance().setTaskByServiceErrorCode(taskCompletionSource, responseErrorCode, null);
        } catch (ApiException e2) {
            e = e2;
            j0.b().c(this.b);
            LocationRequestHelper.reportRequest(((n0) this).a, e.getStatusCode(), e.getStatusMessage(), LocationRequestHelper.getCpTid(this.b.d()));
            b(false);
            HMSLocationLog.e(a(), ((n0) this).a, "request location doExecute exception:" + e.getMessage());
            taskCompletionSource.setException(e);
        } catch (Exception unused) {
            j0.b().c(this.b);
            LocationRequestHelper.reportRequest(((n0) this).a, 10000, LocationStatusCode.getStatusCodeString(10000), LocationRequestHelper.getCpTid(this.b.d()));
            b(false);
            HMSLocationLog.e(a(), ((n0) this).a, "request location doExecute exception");
            e = new ApiException(new Status(10000, LocationStatusCode.getStatusCodeString(10000)));
            taskCompletionSource.setException(e);
        }
    }

    @Override // com.huawei.hms.locationSdk.n0
    public void a(boolean z) {
        super.a(z);
        this.d.removeMessages(3);
    }

    protected void b(final LocationResult locationResult) {
        if (locationResult == null || locationResult.getLastHWLocation() == null) {
            HMSLocationLog.e(a(), ((n0) this).a, "locationResult is null or locationResult.getLastHWLocation is null");
            return;
        }
        ExecutorUtil.getInstance().execute(new Runnable() { // from class: com.huawei.hms.locationSdk.j1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                j1.c(LocationResult.this);
            }
        });
        a(locationResult);
        this.b.c().onLocationResult(locationResult);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(boolean z) {
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return HuaweiApiAvailability.HMS_VERSION_CODE_KIT_UPDATE;
    }
}
