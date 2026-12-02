package com.huawei.location.ephemeris;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.freshchat.consumer.sdk.beans.config.DefaultRefreshIntervals;
import com.google.gson.JsonSyntaxException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.location.ephemeris.net.EphemerisResponse;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.grs.LocationNlpGrsHelper;
import com.huawei.location.lite.common.http.HttpClientEx;
import com.huawei.location.lite.common.http.exception.OnErrorException;
import com.huawei.location.lite.common.http.exception.OnFailureException;
import com.huawei.location.lite.common.http.request.BaseRequest;
import com.huawei.location.lite.common.http.request.HeadBuilder;
import com.huawei.location.lite.common.http.request.RequestJsonBody;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.security.LocationSecurityManager;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.location.lite.common.util.PreferencesHelper;
import com.huawei.location.utils.FB;
import com.huawei.riemann.location.bean.eph.BdsEphemeris;
import com.huawei.riemann.location.bean.eph.BdsIon;
import com.huawei.riemann.location.bean.eph.BdsNav;
import com.huawei.riemann.location.bean.eph.BdsTim;
import com.huawei.riemann.location.bean.eph.Ephemeris;
import com.huawei.riemann.location.bean.eph.GalileoEphemeris;
import com.huawei.riemann.location.bean.eph.GalileoNav;
import com.huawei.riemann.location.bean.eph.GalileoTim;
import com.huawei.riemann.location.bean.eph.GlonassEphemeris;
import com.huawei.riemann.location.bean.eph.GlonassNav;
import com.huawei.riemann.location.bean.eph.GlonassTim;
import com.huawei.riemann.location.bean.eph.GpsEphemeris;
import com.huawei.riemann.location.bean.eph.GpsIon;
import com.huawei.riemann.location.bean.eph.GpsNav;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class yn {
    private static long FB = 0;
    private static boolean Vw = false;
    private static long yn;
    private FB LW = new FB();

    private JSONArray E5(EphemerisResponse ephemerisResponse) {
        try {
            return new JSONObject(ephemerisResponse.getGalNav()).getJSONArray("ephList");
        } catch (JSONException e) {
            LogLocation.e("EphModule", "getGalNavs JSONException:" + e.getMessage());
            return new JSONArray();
        }
    }

    private GlonassEphemeris FB(EphemerisResponse ephemerisResponse) throws JSONException, JsonSyntaxException {
        FB fb = this.LW;
        JSONObject jSONObject = new JSONObject(ephemerisResponse.getGloTim());
        fb.getClass();
        GlonassTim build = GlonassTim.Builder.aGlonassTim().withA0(jSONObject.optDouble("a0", 0.0d) / 3.4359738368E10d).withA1(jSONObject.optDouble("a1", 0.0d) / 2.251799813685248E15d).withA2((jSONObject.optDouble("a2", 0.0d) / 1.152921504606847E18d) / 256.0d).withGnssToId(jSONObject.optInt("gnssToId", 0)).withWeekNumber(jSONObject.optInt("weekNumber", 0)).withWeekSecond(jSONObject.optInt("weekSecond", 0) * 16).build();
        JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getGloNav());
        GlonassNav[] FB2 = this.LW.FB(jSONObject2.getJSONArray("gloNavItemList"));
        LogLocation.i("EphModule", "GlonassNav size = " + FB2.length);
        return GlonassEphemeris.Builder.aGlonassEphemeris().withSatNumber(jSONObject2.optInt("satNumber", 0)).withNonBroadcastInd(jSONObject2.optInt("nonBroadcastInd", 0)).withGlonassNavs(FB2).withGlonassTim(build).build();
    }

    private GpsEphemeris LW(EphemerisResponse ephemerisResponse) throws JSONException, JsonSyntaxException {
        FB fb = this.LW;
        JSONObject jSONObject = new JSONObject(ephemerisResponse.getGpsIon());
        fb.getClass();
        GpsIon build = GpsIon.Builder.aGpsIon().withA0(jSONObject.optDouble("a0", 0.0d) / 1.073741824E9d).withA1(jSONObject.optDouble("a1", 0.0d) / 1.34217728E8d).withA2(jSONObject.optDouble("a2", 0.0d) / 1.6777216E7d).withA3(jSONObject.optDouble("a3", 0.0d) / 1.6777216E7d).withB0(jSONObject.optInt("b0", 0) * 2048).withB1(jSONObject.optInt("b1", 0) * 16384).withB2(jSONObject.optInt("b2", 0) * 65536).withB3(jSONObject.optInt("b3", 0) * 65536).withValid(jSONObject.optBoolean("valid")).build();
        JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getGpsNav());
        GpsNav[] LW = this.LW.LW(jSONObject2.getJSONArray("ephList"));
        LogLocation.i("EphModule", "GpsNav size = " + LW.length);
        return GpsEphemeris.Builder.aGpsEphemeris().withSatNumber(jSONObject2.optInt("satNumber", 0)).withGpsNavs(LW).withGpsIon(build).build();
    }

    private GalileoEphemeris Vw(EphemerisResponse ephemerisResponse) throws JSONException, JsonSyntaxException {
        FB fb = this.LW;
        JSONObject jSONObject = new JSONObject(ephemerisResponse.getGalTim());
        fb.getClass();
        GalileoTim build = GalileoTim.Builder.aGalileoTim().withA0(jSONObject.optDouble("a0", 0.0d) / 3.4359738368E10d).withA1(jSONObject.optDouble("a1", 0.0d) / 2.251799813685248E15d).withT0(jSONObject.optLong("t0", 0L)).build();
        JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getGalNav());
        GalileoNav[] Vw2 = this.LW.Vw(jSONObject2.getJSONArray("ephList"));
        LogLocation.i("EphModule", "galNavArray size = " + Vw2.length);
        return GalileoEphemeris.Builder.aGalileoEphemeris().withSatNumber(jSONObject2.optInt("satNumber", 0)).withNonBroadcastInd(jSONObject2.optInt("nonBroadcastInd", 0)).withGalileoNavs(Vw2).withGalileoTim(build).build();
    }

    private JSONArray d2(EphemerisResponse ephemerisResponse) {
        try {
            return new JSONObject(ephemerisResponse.getGloNav()).getJSONArray("gloNavItemList");
        } catch (JSONException e) {
            LogLocation.e("EphModule", "getGloNavs JSONException:" + e.getMessage());
            return new JSONArray();
        }
    }

    private JSONArray dC(EphemerisResponse ephemerisResponse) {
        try {
            return new JSONObject(ephemerisResponse.getBdsNav()).getJSONArray("ephList");
        } catch (JSONException e) {
            LogLocation.e("EphModule", "getBdsNavs JSONException:" + e.getMessage());
            return new JSONArray();
        }
    }

    private JSONArray zp(EphemerisResponse ephemerisResponse) {
        try {
            return new JSONObject(ephemerisResponse.getGpsNav()).getJSONArray("ephList");
        } catch (JSONException e) {
            LogLocation.e("EphModule", "getGpsNavs JSONException:" + e.getMessage());
            return new JSONArray();
        }
    }

    public long FB() {
        if (yn <= 0) {
            yn = new PreferencesHelper("ephemeris_expire_time").getLong("ephemeris_expire_time");
        }
        LogLocation.i("EphModule", "getExpireTime = " + yn);
        return yn;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean yn() {
        String str;
        boolean z;
        int i;
        String str2;
        EphemerisResponse ephemerisResponse;
        long j;
        String encrypt;
        int i2;
        int i3;
        String str3;
        String str4;
        String jSONObject;
        String str5;
        StringBuilder sb;
        String message;
        Vw vw = new Vw(System.currentTimeMillis());
        LogLocation.i("EphModule", "gpsTime = " + vw.Vw());
        long Vw2 = vw.Vw();
        if (Vw2 <= FB()) {
            LogLocation.i("EphModule", "local ephemeris is valid");
            return true;
        }
        if (Vw) {
            return false;
        }
        if (System.currentTimeMillis() - FB < DefaultRefreshIntervals.ACTIVE_CONV_MAX_FETCH_INTERVAL) {
            LogLocation.i("EphModule", "refreshEphemeris not ready");
            return false;
        }
        Vw = true;
        com.huawei.location.ephemeris.net.yn ynVar = new com.huawei.location.ephemeris.net.yn("AGNSS");
        LogLocation.i("OnlineEphService", "get online eph data");
        EphemerisResponse ephemerisResponse2 = new EphemerisResponse();
        try {
            try {
                RequestJsonBody build = new RequestJsonBody.Builder().build(new JSONObject(GsonUtil.getInstance().toJson(ynVar)));
                String grsHostAddress = LocationNlpGrsHelper.getGrsHostAddress("com.huawei.hms.location");
                if (TextUtils.isEmpty(grsHostAddress)) {
                    LogLocation.e("OnlineEphService", "grsHostAddress is null");
                } else {
                    EphemerisResponse ephemerisResponse3 = (EphemerisResponse) new HttpClientEx().newSubmit(new BaseRequest.Builder("/networklocation/v1/gnssData").setBaseUrl(grsHostAddress).setHeads(new HeadBuilder(UUID.randomUUID().toString()).setPackageName(ContextUtil.getContext().getPackageName())).setBody(build).build()).execute(EphemerisResponse.class);
                    try {
                        LogLocation.i("OnlineEphService", "doHttp, response code is " + ephemerisResponse3.getApiCode());
                        ephemerisResponse2 = ephemerisResponse3;
                    } catch (OnErrorException e) {
                        e = e;
                        ephemerisResponse2 = ephemerisResponse3;
                        sb = new StringBuilder("doHttp, OnErrorException: code is ");
                        sb.append(e.getApiCode());
                        sb.append(", msg is ");
                        message = e.getApiMsg();
                        sb.append(message);
                        str = sb.toString();
                        LogLocation.e("OnlineEphService", str);
                        if (ephemerisResponse2.isSuccess()) {
                        }
                        return z;
                    } catch (OnFailureException e2) {
                        e = e2;
                        ephemerisResponse2 = ephemerisResponse3;
                        sb = new StringBuilder("doHttp, OnFailureException: code is ");
                        sb.append(e.getErrorCode());
                        sb.append(", msg is ");
                        message = e.getMessage();
                        sb.append(message);
                        str = sb.toString();
                        LogLocation.e("OnlineEphService", str);
                        if (ephemerisResponse2.isSuccess()) {
                        }
                        return z;
                    } catch (Exception unused) {
                        ephemerisResponse2 = ephemerisResponse3;
                        str = "unknown exception";
                        LogLocation.e("OnlineEphService", str);
                        if (ephemerisResponse2.isSuccess()) {
                        }
                        return z;
                    }
                }
            } catch (OnErrorException e3) {
                e = e3;
            } catch (OnFailureException e4) {
                e = e4;
            } catch (Exception unused2) {
            }
        } catch (JSONException unused3) {
            str = "doHttp, transfer to JSONException failed";
        }
        if (ephemerisResponse2.isSuccess()) {
            LogLocation.i("EphModule", "get online ephemeris failed");
            FB = System.currentTimeMillis();
            Vw = false;
            z = false;
        } else if (ephemerisResponse2.getBdsNav() == null || ephemerisResponse2.getGpsNav() == null) {
            z = false;
            LogLocation.i("EphModule", "get online ephemeris contains illegal arguments");
            FB = System.currentTimeMillis();
            Vw = false;
        } else {
            JSONArray zp = zp(ephemerisResponse2);
            JSONArray dC = dC(ephemerisResponse2);
            JSONArray E5 = E5(ephemerisResponse2);
            JSONArray d2 = d2(ephemerisResponse2);
            int i4 = 7200;
            if (zp.length() == 0 || dC.length() == 0 || E5.length() == 0 || d2.length() == 0) {
                i = 1;
                str2 = "parse response failed";
            } else {
                EphemerisResponse ephemerisResponse4 = ephemerisResponse2;
                Vw vw2 = new Vw(System.currentTimeMillis());
                GpsNav[] LW = this.LW.LW(zp);
                int length = zp.length() - 1;
                while (length >= 0) {
                    GpsNav gpsNav = LW[length];
                    int FB2 = vw2.FB() - gpsNav.getWeekNumber();
                    if (FB2 > 512) {
                        LogLocation.i("EphModule", "weekNumberDiff > 512");
                        FB2 -= 1024;
                    } else if (FB2 < -512) {
                        FB2 += 1024;
                    } else {
                        LogLocation.i("EphModule", "between -512 and 512");
                    }
                    int dC2 = ((FB2 * 604800) + vw2.dC()) - gpsNav.getToe();
                    if (dC2 > 302400) {
                        dC2 -= 604800;
                    } else if (dC2 < -302400) {
                        dC2 += 604800;
                    } else {
                        LogLocation.i("EphModule", "between half day");
                    }
                    if (Math.abs(dC2) > i4) {
                        LogLocation.e("EphModule", "gpsTime diff =" + dC2);
                        zp.remove(length);
                    }
                    length--;
                    i4 = 7200;
                }
                LogLocation.i("EphModule", "gpsNavs size = " + LW.length + ", gpsNavArray size = " + zp.length());
                BdsNav[] yn2 = this.LW.yn(dC);
                int length2 = dC.length() - 1;
                while (true) {
                    str4 = "between one week";
                    if (length2 < 0) {
                        break;
                    }
                    long dC3 = vw2.dC() - yn2[length2].getToe();
                    if (dC3 > 302400) {
                        dC3 -= 604800;
                    } else if (dC3 < -302400) {
                        dC3 += 604800;
                    } else {
                        LogLocation.i("EphModule", "between one week");
                    }
                    if (Math.abs(dC3) > 4200) {
                        LogLocation.e("EphModule", "BdsTime diff =" + dC3);
                        dC.remove(length2);
                    }
                    length2--;
                }
                LogLocation.i("EphModule", "bdsNavs size = " + yn2.length + ", bdsNavArrays size = " + dC.length());
                GalileoNav[] Vw3 = this.LW.Vw(E5);
                int length3 = E5.length() - 1;
                while (length3 >= 0) {
                    long dC4 = vw2.dC() - Vw3[length3].getToe();
                    if (dC4 > 302400) {
                        dC4 -= 604800;
                    } else if (dC4 < -302400) {
                        dC4 += 604800;
                    } else {
                        LogLocation.i("EphModule", str4);
                    }
                    if (Math.abs(dC4) <= 1800) {
                        str5 = str4;
                    } else {
                        str5 = str4;
                        LogLocation.e("EphModule", "GalTime diff =" + dC4);
                        E5.remove(length3);
                    }
                    length3--;
                    str4 = str5;
                }
                LogLocation.i("EphModule", "galNavs size = " + Vw3.length + ", galJSONArrays size = " + E5.length());
                GlonassNav[] FB3 = this.LW.FB(d2);
                i = 1;
                for (int length4 = d2.length() - 1; length4 >= 0; length4--) {
                    int iod = (((FB3[length4].getIod() * TypedValues.Custom.TYPE_INT) - 10800) % RemoteMessageConst.DEFAULT_TTL) - (vw2.dC() % RemoteMessageConst.DEFAULT_TTL);
                    if (iod > 43200) {
                        iod -= RemoteMessageConst.DEFAULT_TTL;
                    } else if (iod < -43200) {
                        iod += RemoteMessageConst.DEFAULT_TTL;
                    }
                    if (Math.abs(iod) > 1800) {
                        LogLocation.e("EphModule", "GloTime diff =" + iod);
                        d2.remove(length4);
                    }
                }
                LogLocation.i("EphModule", "gloNavs size = " + FB3.length + ", gloJSONArrays size = " + d2.length());
                if (zp.length() == 0 || dC.length() == 0 || E5.length() == 0 || d2.length() == 0) {
                    str2 = "ephemeris is not valid";
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject(ephemerisResponse4.getGpsNav());
                        jSONObject2.put("ephList", zp);
                        jSONObject = jSONObject2.toString();
                        ephemerisResponse = ephemerisResponse4;
                    } catch (JSONException unused4) {
                        ephemerisResponse = ephemerisResponse4;
                    }
                    try {
                        ephemerisResponse.setGpsNav(jSONObject);
                        JSONObject jSONObject3 = new JSONObject(ephemerisResponse.getBdsNav());
                        jSONObject3.put("ephList", dC);
                        ephemerisResponse.setBdsNav(jSONObject3.toString());
                        JSONObject jSONObject4 = new JSONObject(ephemerisResponse.getGalNav());
                        jSONObject4.put("ephList", E5);
                        ephemerisResponse.setGalNav(jSONObject4.toString());
                        JSONObject jSONObject5 = new JSONObject(ephemerisResponse.getGloNav());
                        jSONObject5.put("gloNavItemList", d2);
                        ephemerisResponse.setGloNav(jSONObject5.toString());
                    } catch (JSONException unused5) {
                        LogLocation.e("EphModule", "filteringResponse JSONException");
                        j = 0;
                        if (ephemerisResponse != null) {
                        }
                        if (j < yn) {
                        }
                        z = false;
                        FB = System.currentTimeMillis();
                        LogLocation.i("EphModule", "cloudtime is expired");
                        Vw = false;
                        return z;
                    }
                    j = 0;
                    if (ephemerisResponse != null) {
                        GpsNav[] LW2 = this.LW.LW(zp(ephemerisResponse));
                        BdsNav[] yn3 = this.LW.yn(dC(ephemerisResponse));
                        GalileoNav[] Vw4 = this.LW.Vw(E5(ephemerisResponse));
                        GlonassNav[] FB4 = this.LW.FB(d2(ephemerisResponse));
                        if (LW2.length == 0) {
                            str3 = "new eph data invalid no gps";
                        } else if (yn3.length == 0) {
                            str3 = "new eph data invalid no bds";
                        } else if (Vw4.length == 0) {
                            str3 = "new eph data invalid no gal";
                        } else if (FB4.length == 0) {
                            str3 = "new eph data invalid no glo";
                        } else {
                            int toe = LW2[0].getToe();
                            for (int i5 = i; i5 < LW2.length; i5++) {
                                toe = Math.min(LW2[i5].getToe(), toe);
                            }
                            int toe2 = yn3[0].getToe();
                            for (int i6 = i; i6 < yn3.length; i6++) {
                                toe2 = Math.min(toe2, yn3[i6].getToe());
                            }
                            int toe3 = Vw4[0].getToe();
                            for (int i7 = i; i7 < Vw4.length; i7++) {
                                toe3 = Math.min(toe3, Vw4[i7].getToe());
                            }
                            int iod2 = FB4[0].getIod();
                            for (GlonassNav glonassNav : FB4) {
                                iod2 = Math.min(iod2, glonassNav.getIod());
                            }
                            Vw vw3 = new Vw(System.currentTimeMillis());
                            long FB5 = ((vw3.FB() + (vw3.LW() * 1024)) * 604800) + toe + 7200;
                            long FB6 = ((vw3.FB() + (vw3.LW() * 1024)) * 604800) + toe2 + 4200;
                            long FB7 = ((vw3.FB() + (vw3.LW() * 1024)) * 604800) + vw3.yn() + ((iod2 * TypedValues.Custom.TYPE_INT) - 10818) + 1800;
                            if (Vw2 - FB7 > 43200) {
                                FB7 += 86400;
                            }
                            long FB8 = ((vw3.FB() + (vw3.LW() * 1024)) * 604800) + toe3 + 1800;
                            LogLocation.i("EphModule", "gpsExpireTime:" + FB5 + ", bdsExpireTime:" + FB6 + ", galExpireTime:" + FB8 + ", gloExpireTime:" + FB7);
                            j = Math.min(Math.min(Math.min(FB5, FB6), FB7), FB8);
                        }
                        LogLocation.e("EphModule", str3);
                    }
                    if (j < yn && j > Vw2) {
                        yn = j;
                        new PreferencesHelper("ephemeris_expire_time").saveLong("ephemeris_expire_time", yn);
                        LogLocation.i("EphModule", "get online ephemeris success");
                        LocationSecurityManager locationSecurityManager = new LocationSecurityManager(3);
                        String json = GsonUtil.getInstance().toJson(ephemerisResponse);
                        if (json.length() > 4096) {
                            double length5 = json.length();
                            Double.valueOf(length5).getClass();
                            Double.valueOf(4096.0d).getClass();
                            double ceil = Math.ceil(length5 / 4096.0d);
                            StringBuffer stringBuffer = new StringBuffer();
                            int i8 = 0;
                            while (true) {
                                double d = i8;
                                if (d >= ceil) {
                                    break;
                                }
                                if (d == ceil - 1.0d) {
                                    i2 = i8 * 4096;
                                    i3 = json.length();
                                } else {
                                    i2 = i8 * 4096;
                                    i3 = i2 + 4096;
                                }
                                stringBuffer.append(locationSecurityManager.encrypt(json.substring(i2, i3), "LOCATION_LITE_SDK") + "\n");
                                i8++;
                            }
                            encrypt = stringBuffer.toString();
                        } else {
                            encrypt = locationSecurityManager.encrypt(json, "LOCATION_LITE_SDK");
                        }
                        com.huawei.location.activity.model.Vw.LW(encrypt, "ephData");
                        Vw = false;
                        return true;
                    }
                    z = false;
                    FB = System.currentTimeMillis();
                    LogLocation.i("EphModule", "cloudtime is expired");
                    Vw = false;
                }
            }
            LogLocation.e("EphModule", str2);
            ephemerisResponse = null;
            j = 0;
            if (ephemerisResponse != null) {
            }
            if (j < yn) {
            }
            z = false;
            FB = System.currentTimeMillis();
            LogLocation.i("EphModule", "cloudtime is expired");
            Vw = false;
        }
        return z;
    }

    public Ephemeris Vw() {
        String str;
        String str2 = "json syntax error";
        try {
            FileInputStream openFileInput = ContextUtil.getContext().openFileInput("ephData");
            try {
                byte[] bArr = new byte[1024];
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = openFileInput.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, read, StandardCharsets.UTF_8));
                }
                str = sb.toString();
                openFileInput.close();
            } finally {
            }
        } catch (IOException unused) {
            LogLocation.e("FileUtil", "read from file failed");
            str = null;
        }
        if (str == null) {
            LogLocation.i("EphModule", "read Ephemeris From Json is null");
            return null;
        }
        LocationSecurityManager locationSecurityManager = new LocationSecurityManager(3);
        String[] split = str.split("\n");
        StringBuffer stringBuffer = new StringBuffer();
        if (split.length == 1) {
            stringBuffer.append(locationSecurityManager.decrypt(str, "LOCATION_LITE_SDK"));
        } else {
            for (String str3 : split) {
                stringBuffer.append(locationSecurityManager.decrypt(str3, "LOCATION_LITE_SDK"));
            }
        }
        try {
            EphemerisResponse ephemerisResponse = (EphemerisResponse) GsonUtil.getInstance().fromJson(stringBuffer.toString().trim(), EphemerisResponse.class);
            if (ephemerisResponse == null) {
                return null;
            }
            try {
                if (this.LW == null) {
                    this.LW = new FB();
                }
                GpsEphemeris LW = LW(ephemerisResponse);
                return Ephemeris.Builder.anEphemeris().withGpsEphemeris(LW).withBdsEphemeris(yn(ephemerisResponse)).withGalileoEphemeris(Vw(ephemerisResponse)).withGlonassEphemeris(FB(ephemerisResponse)).build();
            } catch (JsonSyntaxException unused2) {
                LogLocation.e("EphModule", str2);
                return null;
            } catch (JSONException e) {
                str2 = "jsonException:" + e.getMessage();
                LogLocation.e("EphModule", str2);
                return null;
            }
        } catch (JsonSyntaxException unused3) {
            LogLocation.e("EphModule", "json syntax error");
            return null;
        }
    }

    private BdsEphemeris yn(EphemerisResponse ephemerisResponse) throws JSONException {
        JSONObject jSONObject = new JSONObject(ephemerisResponse.getBdsNav());
        JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getBdsIon());
        JSONObject jSONObject3 = new JSONObject(ephemerisResponse.getBdsTim());
        BdsNav[] yn2 = this.LW.yn(jSONObject.getJSONArray("ephList"));
        FB fb = this.LW;
        JSONArray jSONArray = jSONObject2.getJSONArray("ionList");
        fb.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            arrayList.add(BdsIon.Builder.aBdsIon().withA0(optJSONObject.optDouble("a0", 0.0d) / 1.073741824E9d).withA1(optJSONObject.optDouble("a1", 0.0d) / 1.34217728E8d).withA2(optJSONObject.optDouble("a2", 0.0d) / 1.6777216E7d).withA3(optJSONObject.optDouble("a3", 0.0d) / 1.6777216E7d).withB0(optJSONObject.optInt("b0", 0) * 2048).withB1(optJSONObject.optInt("b1", 0) * 16384).withB2(optJSONObject.optInt("b2", 0) * 65536).withB3(optJSONObject.optInt("b3", 0) * 65536).withSvid(optJSONObject.optInt("svid", 0) + 1).withToe(optJSONObject.optInt("toe", 0) * 8).withSvid(optJSONObject.optInt("svid", 0) + 1).build());
        }
        BdsIon[] bdsIonArr = new BdsIon[arrayList.size()];
        arrayList.toArray(bdsIonArr);
        FB fb2 = this.LW;
        JSONArray jSONArray2 = jSONObject3.getJSONArray("timList");
        fb2.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            JSONObject optJSONObject2 = jSONArray2.optJSONObject(i2);
            arrayList2.add(BdsTim.Builder.aBdsTim().withA0(optJSONObject2.optDouble("a0", 0.0d) / 3.4359738368E10d).withA1(optJSONObject2.optDouble("a1", 0.0d) / 2.251799813685248E15d).withA2((optJSONObject2.optDouble("a2", 0.0d) / 1.152921504606847E18d) / 256.0d).withDeltaT(optJSONObject2.optInt("deltaT", 0)).withGnssToId(optJSONObject2.optInt("gnssToId", 0)).withWeekNumber(optJSONObject2.optInt("weekNumber", 0)).withWeekSecond(optJSONObject2.optInt("weekSecond", 0) * 16).build());
        }
        BdsTim[] bdsTimArr = new BdsTim[arrayList2.size()];
        arrayList2.toArray(bdsTimArr);
        LogLocation.i("EphModule", "BdsNav size = " + yn2.length);
        return BdsEphemeris.Builder.aBdsEphemeris().withSatNumber(jSONObject.optInt("satNumber", 0)).withNonBroadcastInd(jSONObject.optInt("nonBroadcastInd", 0)).withBdsNavs(yn2).withBdsIons(bdsIonArr).withBdsTims(bdsTimArr).build();
    }
}
