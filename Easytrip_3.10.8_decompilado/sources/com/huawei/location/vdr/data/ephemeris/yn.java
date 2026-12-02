package com.huawei.location.vdr.data.ephemeris;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.freshchat.consumer.sdk.beans.config.DefaultRefreshIntervals;
import com.google.gson.JsonSyntaxException;
import com.huawei.hms.push.constant.RemoteMessageConst;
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
import com.huawei.location.vdr.data.ephemeris.net.EphemerisResponse;
import com.huawei.riemann.gnsslocation.core.bean.eph.BdsEphemeris;
import com.huawei.riemann.gnsslocation.core.bean.eph.BdsIon;
import com.huawei.riemann.gnsslocation.core.bean.eph.BdsNav;
import com.huawei.riemann.gnsslocation.core.bean.eph.BdsTim;
import com.huawei.riemann.gnsslocation.core.bean.eph.Ephemeris;
import com.huawei.riemann.gnsslocation.core.bean.eph.GalileoEphemeris;
import com.huawei.riemann.gnsslocation.core.bean.eph.GalileoNav;
import com.huawei.riemann.gnsslocation.core.bean.eph.GalileoTim;
import com.huawei.riemann.gnsslocation.core.bean.eph.GlonassEphemeris;
import com.huawei.riemann.gnsslocation.core.bean.eph.GlonassNav;
import com.huawei.riemann.gnsslocation.core.bean.eph.GlonassTim;
import com.huawei.riemann.gnsslocation.core.bean.eph.GpsEphemeris;
import com.huawei.riemann.gnsslocation.core.bean.eph.GpsIon;
import com.huawei.riemann.gnsslocation.core.bean.eph.GpsNav;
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
            return new JSONObject(ephemerisResponse.getBdsNav()).getJSONArray("ephList");
        } catch (JSONException e) {
            LogLocation.e("EphProvider", "getBdsNavs JSONException:" + e.getMessage());
            return new JSONArray();
        }
    }

    private GalileoEphemeris FB(EphemerisResponse ephemerisResponse) throws JSONException, JsonSyntaxException {
        FB fb = this.LW;
        JSONObject jSONObject = new JSONObject(ephemerisResponse.getGalTim());
        fb.getClass();
        GalileoTim build = GalileoTim.Builder.aGalileoTim().withA0(jSONObject.optDouble("a0", 0.0d) / 3.4359738368E10d).withA1(jSONObject.optDouble("a1", 0.0d) / 2.251799813685248E15d).withT0(jSONObject.optLong("t0", 0L)).build();
        JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getGalNav());
        GalileoNav[] Vw2 = this.LW.Vw(jSONObject2.getJSONArray("ephList"));
        LogLocation.i("EphProvider", "galNavArray size = " + Vw2.length);
        return GalileoEphemeris.Builder.aGalileoEphemeris().withSatNumber(jSONObject2.optInt("satNumber", 0)).withNonBroadcastInd(jSONObject2.optInt("nonBroadcastInd", 0)).withGalileoNavs(Vw2).withGalileoTim(build).build();
    }

    private GlonassEphemeris LW(EphemerisResponse ephemerisResponse) throws JSONException, JsonSyntaxException {
        FB fb = this.LW;
        JSONObject jSONObject = new JSONObject(ephemerisResponse.getGloTim());
        fb.getClass();
        GlonassTim build = GlonassTim.Builder.aGlonassTim().withA0(jSONObject.optDouble("a0", 0.0d) / 3.4359738368E10d).withA1(jSONObject.optDouble("a1", 0.0d) / 2.251799813685248E15d).withA2((jSONObject.optDouble("a2", 0.0d) / 1.152921504606847E18d) / 256.0d).withGnssToId(jSONObject.optInt("gnssToId", 0)).withWeekNumber(jSONObject.optInt("weekNumber", 0)).withWeekSecond(jSONObject.optInt("weekSecond", 0) * 16).build();
        JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getGloNav());
        GlonassNav[] FB2 = this.LW.FB(jSONObject2.getJSONArray("gloNavItemList"));
        LogLocation.i("EphProvider", "GlonassNav size = " + FB2.length);
        return GlonassEphemeris.Builder.aGlonassEphemeris().withSatNumber(jSONObject2.optInt("satNumber", 0)).withNonBroadcastInd(jSONObject2.optInt("nonBroadcastInd", 0)).withGlonassNavs(FB2).withGlonassTim(build).build();
    }

    private Ephemeris Vw(EphemerisResponse ephemerisResponse) {
        String str;
        if (ephemerisResponse == null) {
            return null;
        }
        try {
            if (this.LW == null) {
                this.LW = new FB();
            }
            GpsEphemeris dC = dC(ephemerisResponse);
            BdsEphemeris yn2 = yn(ephemerisResponse);
            return Ephemeris.Builder.anEphemeris().withGpsEphemeris(dC).withBdsEphemeris(yn2).withGalileoEphemeris(FB(ephemerisResponse)).withGlonassEphemeris(LW(ephemerisResponse)).build();
        } catch (JsonSyntaxException unused) {
            str = "json syntax error";
            LogLocation.e("EphProvider", str);
            return null;
        } catch (JSONException e) {
            str = "jsonException:" + e.getMessage();
            LogLocation.e("EphProvider", str);
            return null;
        }
    }

    private JSONArray d2(EphemerisResponse ephemerisResponse) {
        try {
            return new JSONObject(ephemerisResponse.getGalNav()).getJSONArray("ephList");
        } catch (JSONException e) {
            LogLocation.e("EphProvider", "getGalNavs JSONException:" + e.getMessage());
            return new JSONArray();
        }
    }

    private GpsEphemeris dC(EphemerisResponse ephemerisResponse) throws JSONException, JsonSyntaxException {
        FB fb = this.LW;
        JSONObject jSONObject = new JSONObject(ephemerisResponse.getGpsIon());
        fb.getClass();
        GpsIon build = GpsIon.Builder.aGpsIon().withA0(jSONObject.optDouble("a0", 0.0d) / 1.073741824E9d).withA1(jSONObject.optDouble("a1", 0.0d) / 1.34217728E8d).withA2(jSONObject.optDouble("a2", 0.0d) / 1.6777216E7d).withA3(jSONObject.optDouble("a3", 0.0d) / 1.6777216E7d).withB0(jSONObject.optInt("b0", 0) * 2048).withB1(jSONObject.optInt("b1", 0) * 16384).withB2(jSONObject.optInt("b2", 0) * 65536).withB3(jSONObject.optInt("b3", 0) * 65536).withValid(jSONObject.optBoolean("valid")).build();
        JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getGpsNav());
        GpsNav[] LW = this.LW.LW(jSONObject2.getJSONArray("ephList"));
        LogLocation.i("EphProvider", "GpsNav size = " + LW.length);
        return GpsEphemeris.Builder.aGpsEphemeris().withSatNumber(jSONObject2.optInt("satNumber", 0)).withGpsNavs(LW).withGpsIon(build).build();
    }

    private JSONArray ut(EphemerisResponse ephemerisResponse) {
        try {
            return new JSONObject(ephemerisResponse.getGpsNav()).getJSONArray("ephList");
        } catch (JSONException e) {
            LogLocation.e("EphProvider", "getGpsNavs JSONException:" + e.getMessage());
            return new JSONArray();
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
        LogLocation.i("EphProvider", "BdsNav size = " + yn2.length);
        return BdsEphemeris.Builder.aBdsEphemeris().withSatNumber(jSONObject.optInt("satNumber", 0)).withNonBroadcastInd(jSONObject.optInt("nonBroadcastInd", 0)).withBdsNavs(yn2).withBdsIons(bdsIonArr).withBdsTims(bdsTimArr).build();
    }

    private JSONArray zp(EphemerisResponse ephemerisResponse) {
        try {
            return new JSONObject(ephemerisResponse.getGloNav()).getJSONArray("gloNavItemList");
        } catch (JSONException e) {
            LogLocation.e("EphProvider", "getGloNavs JSONException:" + e.getMessage());
            return new JSONArray();
        }
    }

    public long FB() {
        if (yn <= 0) {
            yn = new PreferencesHelper("ephemeris_expire_time").getLong("ephemeris_expire_time");
        }
        LogLocation.i("EphProvider", "getExpireTime = " + yn);
        return yn;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Ephemeris Vw() {
        String str;
        boolean z;
        int i;
        long j;
        String str2;
        long j2;
        String encrypt;
        int i2;
        int i3;
        StringBuilder sb;
        String message;
        String str3;
        LogLocation.i("EphProvider", "try to downloadEphemeris here");
        if (Vw) {
            str3 = "download task running, return empty ephemeris here";
        } else {
            long Vw2 = new Vw(System.currentTimeMillis()).Vw();
            if (System.currentTimeMillis() - FB >= DefaultRefreshIntervals.ACTIVE_CONV_MAX_FETCH_INTERVAL) {
                Vw = true;
                com.huawei.location.vdr.data.ephemeris.net.yn ynVar = new com.huawei.location.vdr.data.ephemeris.net.yn("AGNSS");
                LogLocation.i("OnlineEphService", "get online eph data");
                EphemerisResponse ephemerisResponse = new EphemerisResponse();
                try {
                    try {
                        RequestJsonBody build = new RequestJsonBody.Builder().build(new JSONObject(GsonUtil.getInstance().toJson(ynVar)));
                        String uuid = UUID.randomUUID().toString();
                        String grsHostAddress = LocationNlpGrsHelper.getGrsHostAddress("com.huawei.hms.location");
                        if (TextUtils.isEmpty(grsHostAddress)) {
                            LogLocation.e("OnlineEphService", "grsHostAddress is null");
                        } else {
                            EphemerisResponse ephemerisResponse2 = (EphemerisResponse) new HttpClientEx().newSubmit(new BaseRequest.Builder("/networklocation/v1/gnssData").setBaseUrl(grsHostAddress).setHeads(new HeadBuilder(uuid).setPackageName(ContextUtil.getContext().getPackageName())).setBody(build).build()).execute(EphemerisResponse.class);
                            try {
                                LogLocation.i("OnlineEphService", "doHttp, response code is " + ephemerisResponse2.getApiCode());
                                ephemerisResponse = ephemerisResponse2;
                            } catch (OnErrorException e) {
                                e = e;
                                ephemerisResponse = ephemerisResponse2;
                                sb = new StringBuilder("doHttp, OnErrorException: code is ");
                                sb.append(e.getApiCode());
                                sb.append(", msg is ");
                                message = e.getApiMsg();
                                sb.append(message);
                                str = sb.toString();
                                LogLocation.e("OnlineEphService", str);
                                if (ephemerisResponse.isSuccess()) {
                                }
                                Vw = z;
                                LogLocation.i("EphProvider", "ephemeris in cloud is invalid, return empty ephemeris here");
                                return null;
                            } catch (OnFailureException e2) {
                                e = e2;
                                ephemerisResponse = ephemerisResponse2;
                                sb = new StringBuilder("doHttp, OnFailureException: code is ");
                                sb.append(e.getErrorCode());
                                sb.append(", msg is ");
                                message = e.getMessage();
                                sb.append(message);
                                str = sb.toString();
                                LogLocation.e("OnlineEphService", str);
                                if (ephemerisResponse.isSuccess()) {
                                }
                                Vw = z;
                                LogLocation.i("EphProvider", "ephemeris in cloud is invalid, return empty ephemeris here");
                                return null;
                            } catch (Exception unused) {
                                ephemerisResponse = ephemerisResponse2;
                                str = "unknown exception";
                                LogLocation.e("OnlineEphService", str);
                                if (ephemerisResponse.isSuccess()) {
                                }
                                Vw = z;
                                LogLocation.i("EphProvider", "ephemeris in cloud is invalid, return empty ephemeris here");
                                return null;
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
                if (ephemerisResponse.isSuccess()) {
                    LogLocation.i("EphProvider", "get online ephemeris failed");
                    FB = System.currentTimeMillis();
                    Vw = false;
                    z = false;
                } else if (ephemerisResponse.getBdsNav() == null || ephemerisResponse.getGpsNav() == null) {
                    z = false;
                    LogLocation.i("EphProvider", "get online ephemeris contains illegal arguments");
                    FB = System.currentTimeMillis();
                    Vw = false;
                } else {
                    JSONArray ut = ut(ephemerisResponse);
                    JSONArray E5 = E5(ephemerisResponse);
                    JSONArray d2 = d2(ephemerisResponse);
                    JSONArray zp = zp(ephemerisResponse);
                    if (ut.length() == 0 || E5.length() == 0 || d2.length() == 0 || zp.length() == 0) {
                        i = 1;
                        j = Vw2;
                        str2 = "parse response failed";
                    } else {
                        j = Vw2;
                        Vw vw = new Vw(System.currentTimeMillis());
                        GpsNav[] LW = this.LW.LW(ut);
                        for (int length = ut.length() - 1; length >= 0; length--) {
                            GpsNav gpsNav = LW[length];
                            int FB2 = vw.FB() - gpsNav.getWeekNumber();
                            if (FB2 > 512) {
                                LogLocation.i("EphProvider", "weekNumberDiff > 512");
                                FB2 -= 1024;
                            } else if (FB2 < -512) {
                                FB2 += 1024;
                            } else {
                                LogLocation.i("EphProvider", "between -512 and 512");
                            }
                            int dC = ((FB2 * 604800) + vw.dC()) - gpsNav.getToe();
                            if (dC > 302400) {
                                dC -= 604800;
                            } else if (dC < -302400) {
                                dC += 604800;
                            } else {
                                LogLocation.i("EphProvider", "between half day");
                            }
                            if (Math.abs(dC) > 7200) {
                                LogLocation.e("EphProvider", "gpsTime diff =" + dC);
                                ut.remove(length);
                            }
                        }
                        LogLocation.i("EphProvider", "gpsNavs size = " + LW.length + ", gpsNavArray size = " + ut.length());
                        BdsNav[] yn2 = this.LW.yn(E5);
                        for (int length2 = E5.length() - 1; length2 >= 0; length2--) {
                            long dC2 = vw.dC() - yn2[length2].getToe();
                            if (dC2 > 302400) {
                                dC2 -= 604800;
                            } else if (dC2 < -302400) {
                                dC2 += 604800;
                            } else {
                                LogLocation.i("EphProvider", "between one week");
                            }
                            if (Math.abs(dC2) > 4200) {
                                LogLocation.e("EphProvider", "BdsTime diff =" + dC2);
                                E5.remove(length2);
                            }
                        }
                        LogLocation.i("EphProvider", "bdsNavs size = " + yn2.length + ", bdsNavArrays size = " + E5.length());
                        GalileoNav[] Vw3 = this.LW.Vw(d2);
                        for (int length3 = d2.length() - 1; length3 >= 0; length3--) {
                            long dC3 = vw.dC() - Vw3[length3].getToe();
                            if (dC3 > 302400) {
                                dC3 -= 604800;
                            } else if (dC3 < -302400) {
                                dC3 += 604800;
                            } else {
                                LogLocation.i("EphProvider", "between one week");
                            }
                            if (Math.abs(dC3) > 1800) {
                                LogLocation.e("EphProvider", "GalTime diff =" + dC3);
                                d2.remove(length3);
                            }
                        }
                        LogLocation.i("EphProvider", "galNavs size = " + Vw3.length + ", galJSONArrays size = " + d2.length());
                        GlonassNav[] FB3 = this.LW.FB(zp);
                        i = 1;
                        for (int length4 = zp.length() - 1; length4 >= 0; length4--) {
                            int iod = (((FB3[length4].getIod() * TypedValues.Custom.TYPE_INT) - 10800) % RemoteMessageConst.DEFAULT_TTL) - (vw.dC() % RemoteMessageConst.DEFAULT_TTL);
                            if (iod > 43200) {
                                iod -= RemoteMessageConst.DEFAULT_TTL;
                            } else if (iod < -43200) {
                                iod += RemoteMessageConst.DEFAULT_TTL;
                            }
                            if (Math.abs(iod) > 1800) {
                                LogLocation.e("EphProvider", "GloTime diff =" + iod);
                                zp.remove(length4);
                            }
                        }
                        LogLocation.i("EphProvider", "gloNavs size = " + FB3.length + ", gloJSONArrays size = " + zp.length());
                        if (ut.length() != 0 && E5.length() != 0 && d2.length() != 0 && zp.length() != 0) {
                            try {
                                JSONObject jSONObject = new JSONObject(ephemerisResponse.getGpsNav());
                                jSONObject.put("ephList", ut);
                                ephemerisResponse.setGpsNav(jSONObject.toString());
                                JSONObject jSONObject2 = new JSONObject(ephemerisResponse.getBdsNav());
                                jSONObject2.put("ephList", E5);
                                ephemerisResponse.setBdsNav(jSONObject2.toString());
                                JSONObject jSONObject3 = new JSONObject(ephemerisResponse.getGalNav());
                                jSONObject3.put("ephList", d2);
                                ephemerisResponse.setGalNav(jSONObject3.toString());
                                JSONObject jSONObject4 = new JSONObject(ephemerisResponse.getGloNav());
                                jSONObject4.put("gloNavItemList", zp);
                                ephemerisResponse.setGloNav(jSONObject4.toString());
                            } catch (JSONException unused4) {
                                LogLocation.e("EphProvider", "filteringResponse JSONException");
                            }
                            j2 = 0;
                            if (ephemerisResponse != null) {
                                GpsNav[] LW2 = this.LW.LW(ut(ephemerisResponse));
                                BdsNav[] yn3 = this.LW.yn(E5(ephemerisResponse));
                                GalileoNav[] Vw4 = this.LW.Vw(d2(ephemerisResponse));
                                GlonassNav[] FB4 = this.LW.FB(zp(ephemerisResponse));
                                if (LW2.length == 0 || yn3.length == 0 || Vw4.length == 0 || FB4.length == 0) {
                                    LogLocation.e("EphProvider", "new eph data invalid");
                                } else {
                                    int toe = LW2[0].getToe();
                                    for (int i4 = i; i4 < LW2.length; i4++) {
                                        toe = Math.min(LW2[i4].getToe(), toe);
                                    }
                                    int toe2 = yn3[0].getToe();
                                    for (int i5 = i; i5 < yn3.length; i5++) {
                                        toe2 = Math.min(toe2, yn3[i5].getToe());
                                    }
                                    int toe3 = Vw4[0].getToe();
                                    for (int i6 = i; i6 < Vw4.length; i6++) {
                                        toe3 = Math.min(toe3, Vw4[i6].getToe());
                                    }
                                    int iod2 = FB4[0].getIod();
                                    for (GlonassNav glonassNav : FB4) {
                                        iod2 = Math.min(iod2, glonassNav.getIod());
                                    }
                                    Vw vw2 = new Vw(System.currentTimeMillis());
                                    long FB5 = ((vw2.FB() + (vw2.LW() * 1024)) * 604800) + toe + 7200;
                                    long FB6 = ((vw2.FB() + (vw2.LW() * 1024)) * 604800) + toe2 + 4200;
                                    long FB7 = ((vw2.FB() + (vw2.LW() * 1024)) * 604800) + vw2.yn() + ((iod2 * TypedValues.Custom.TYPE_INT) - 10818) + 1800;
                                    if (j - FB7 > 43200) {
                                        FB7 += 86400;
                                    }
                                    long FB8 = ((vw2.FB() + (vw2.LW() * 1024)) * 604800) + toe3 + 1800;
                                    long min = Math.min(FB5, FB6);
                                    LogLocation.i("EphProvider", "gpsExpireTime:" + FB5 + ", bdsExpireTime:" + FB6 + ", galExpireTime:" + FB8 + ", gloExpireTime:" + FB7 + ", expireTimeVdr:" + min);
                                    j2 = min;
                                }
                            }
                            if (j2 >= yn || j2 <= j) {
                                FB = System.currentTimeMillis();
                                Vw = false;
                                LogLocation.i("EphProvider", "ephemeris in cloud is expired, return empty ephemeris here");
                                return null;
                            }
                            yn = j2;
                            new PreferencesHelper("ephemeris_expire_time").saveLong("ephemeris_expire_time", yn);
                            LogLocation.i("EphProvider", "get online ephemeris success");
                            LocationSecurityManager locationSecurityManager = new LocationSecurityManager(3);
                            String json = GsonUtil.getInstance().toJson(ephemerisResponse);
                            if (json.length() > 4096) {
                                double length5 = json.length();
                                Double.valueOf(length5).getClass();
                                Double.valueOf(4096.0d).getClass();
                                double ceil = Math.ceil(length5 / 4096.0d);
                                StringBuffer stringBuffer = new StringBuffer();
                                int i7 = 0;
                                while (true) {
                                    double d = i7;
                                    if (d >= ceil) {
                                        break;
                                    }
                                    if (d == ceil - 1.0d) {
                                        i2 = i7 * 4096;
                                        i3 = json.length();
                                    } else {
                                        i2 = i7 * 4096;
                                        i3 = i2 + 4096;
                                    }
                                    stringBuffer.append(locationSecurityManager.encrypt(json.substring(i2, i3), "LOCATION_LITE_SDK") + "\n");
                                    i7++;
                                }
                                encrypt = stringBuffer.toString();
                            } else {
                                encrypt = locationSecurityManager.encrypt(json, "LOCATION_LITE_SDK");
                            }
                            com.huawei.location.activity.model.Vw.dC(encrypt, "ephData");
                            Vw = false;
                            return Vw(ephemerisResponse);
                        }
                        str2 = "ephemeris is not valid";
                    }
                    LogLocation.e("EphProvider", str2);
                    ephemerisResponse = null;
                    j2 = 0;
                    if (ephemerisResponse != null) {
                    }
                    if (j2 >= yn) {
                    }
                    FB = System.currentTimeMillis();
                    Vw = false;
                    LogLocation.i("EphProvider", "ephemeris in cloud is expired, return empty ephemeris here");
                    return null;
                }
                Vw = z;
                LogLocation.i("EphProvider", "ephemeris in cloud is invalid, return empty ephemeris here");
                return null;
            }
            str3 = "request too frequent, return empty ephemeris here";
        }
        LogLocation.i("EphProvider", str3);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Ephemeris yn() {
        String str;
        FileInputStream openFileInput;
        Vw vw = new Vw(System.currentTimeMillis());
        long Vw2 = vw.Vw();
        LogLocation.i("EphProvider", "gpsTime = " + vw.Vw());
        if (Vw2 <= FB()) {
            LogLocation.i("EphProvider", "try to get local Ephemeris here");
            try {
                openFileInput = ContextUtil.getContext().openFileInput("ephData");
                try {
                } finally {
                }
            } catch (IOException unused) {
                LogLocation.e("FileUtil", "read from file failed");
                str = null;
            }
            if (openFileInput.available() >= 0 && openFileInput.available() <= 20971520) {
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
                if (str != null) {
                    LogLocation.i("EphProvider", "read Ephemeris From Json is null");
                    return null;
                }
                LocationSecurityManager locationSecurityManager = new LocationSecurityManager(3);
                String[] split = str.split("\n");
                StringBuffer stringBuffer = new StringBuffer();
                if (split.length == 1) {
                    stringBuffer.append(locationSecurityManager.decrypt(str, "LOCATION_LITE_SDK"));
                } else {
                    for (String str2 : split) {
                        stringBuffer.append(locationSecurityManager.decrypt(str2, "LOCATION_LITE_SDK"));
                    }
                }
                try {
                    return Vw((EphemerisResponse) GsonUtil.getInstance().fromJson(stringBuffer.toString().trim(), EphemerisResponse.class));
                } catch (JsonSyntaxException unused2) {
                    LogLocation.e("EphProvider", "json syntax error");
                    return null;
                }
            }
            LogLocation.e("FileUtil", "FileInputStream length is illegal");
            str = null;
            openFileInput.close();
            if (str != null) {
            }
        } else {
            return Vw();
        }
    }
}
