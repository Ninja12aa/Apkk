package com.facebook.appevents.gps.pa;

import D2.m;
import H1.w;
import S1.a;
import a5.o;
import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.gps.GpsDebugLogger;
import com.facebook.appevents.internal.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.Build;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PACustomAudienceClient {
    private static final String BUYER = "facebook.com";
    private static final String DELIMITER = "@";
    private static final String EVENT_NAME_CONFIG_VERSION = "1";
    private static final String GPS_PREFIX = "gps";
    private static final String REPLACEMENT_STRING = "_removed_";
    private static String baseUri;
    private static CustomAudienceManager customAudienceManager;
    private static boolean enabled;
    private static GpsDebugLogger gpsDebugLogger;
    private static boolean isInitialized;
    public static final PACustomAudienceClient INSTANCE = new PACustomAudienceClient();
    private static final String TAG = "Fledge: PACustomAudienceClient";

    private PACustomAudienceClient() {
    }

    public static final /* synthetic */ GpsDebugLogger access$getGpsDebugLogger$p() {
        if (a.b(PACustomAudienceClient.class)) {
            return null;
        }
        try {
            return gpsDebugLogger;
        } catch (Throwable th) {
            a.a(PACustomAudienceClient.class, th);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$p() {
        if (a.b(PACustomAudienceClient.class)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            a.a(PACustomAudienceClient.class, th);
            return null;
        }
    }

    @TargetApi(Build.API_LEVELS.API_34)
    public static final void enable() {
        String obj;
        CustomAudienceManager customAudienceManager2;
        if (a.b(PACustomAudienceClient.class)) {
            return;
        }
        try {
            isInitialized = true;
            Context a3 = w.a();
            gpsDebugLogger = new GpsDebugLogger(a3);
            baseUri = "https://www." + w.f2002q + "/privacy_sandbox/pa/logic";
            try {
                customAudienceManager2 = CustomAudienceManager.get(a3);
                customAudienceManager = customAudienceManager2;
                if (customAudienceManager2 != null) {
                    enabled = true;
                }
                obj = null;
            } catch (Error e6) {
                obj = e6.toString();
                Log.w(TAG, "Failed to get CustomAudienceManager: " + e6);
            } catch (Exception e7) {
                obj = e7.toString();
                Log.w(TAG, "Failed to get CustomAudienceManager: " + e7);
            }
            if (enabled) {
                return;
            }
            GpsDebugLogger gpsDebugLogger2 = gpsDebugLogger;
            if (gpsDebugLogger2 == null) {
                l.k("gpsDebugLogger");
                throw null;
            }
            Bundle bundle = new Bundle();
            bundle.putString(Constants.GPS_PA_FAILED_REASON, obj);
            gpsDebugLogger2.log(Constants.GPS_PA_FAILED, bundle);
        } catch (Throwable th) {
            a.a(PACustomAudienceClient.class, th);
        }
    }

    @TargetApi(Build.API_LEVELS.API_34)
    private final void joinCustomAudienceImpl(String str, String str2) {
        AdData.Builder renderUri;
        AdData.Builder metadata;
        AdData build;
        TrustedBiddingData.Builder trustedBiddingUri;
        TrustedBiddingData.Builder trustedBiddingKeys;
        TrustedBiddingData build2;
        CustomAudience.Builder name;
        AdTechIdentifier fromString;
        CustomAudience.Builder buyer;
        CustomAudience.Builder dailyUpdateUri;
        CustomAudience.Builder biddingLogicUri;
        CustomAudience.Builder trustedBiddingData;
        AdSelectionSignals fromString2;
        CustomAudience.Builder userBiddingSignals;
        CustomAudience.Builder ads;
        CustomAudience build3;
        JoinCustomAudienceRequest.Builder customAudience;
        JoinCustomAudienceRequest build4;
        if (a.b(this)) {
            return;
        }
        try {
            String validateAndCreateCAName = validateAndCreateCAName(str, str2);
            if (validateAndCreateCAName == null) {
                return;
            }
            try {
                OutcomeReceiver outcomeReceiver = new OutcomeReceiver() { // from class: com.facebook.appevents.gps.pa.PACustomAudienceClient$joinCustomAudienceImpl$callback$1
                    public void onResult(Object result) {
                        l.f(result, "result");
                        Log.i(PACustomAudienceClient.access$getTAG$p(), "Successfully joined custom audience");
                        GpsDebugLogger access$getGpsDebugLogger$p = PACustomAudienceClient.access$getGpsDebugLogger$p();
                        if (access$getGpsDebugLogger$p != null) {
                            access$getGpsDebugLogger$p.log(Constants.GPS_PA_SUCCEED, null);
                        } else {
                            l.k("gpsDebugLogger");
                            throw null;
                        }
                    }

                    public void onError(Exception error) {
                        l.f(error, "error");
                        Log.e(PACustomAudienceClient.access$getTAG$p(), error.toString());
                        GpsDebugLogger access$getGpsDebugLogger$p = PACustomAudienceClient.access$getGpsDebugLogger$p();
                        if (access$getGpsDebugLogger$p == null) {
                            l.k("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString(Constants.GPS_PA_FAILED_REASON, error.toString());
                        access$getGpsDebugLogger$p.log(Constants.GPS_PA_FAILED, bundle);
                    }
                };
                m.w();
                AdData.Builder c6 = m.c();
                String str3 = baseUri;
                if (str3 == null) {
                    l.k("baseUri");
                    throw null;
                }
                Uri parse = Uri.parse(str3.concat("/ad"));
                l.b(parse);
                renderUri = c6.setRenderUri(parse);
                metadata = renderUri.setMetadata("{'isRealAd': false}");
                build = metadata.build();
                l.e(build, "Builder()\n              …\n                .build()");
                m.A();
                TrustedBiddingData.Builder r6 = m.r();
                String str4 = baseUri;
                if (str4 == null) {
                    l.k("baseUri");
                    throw null;
                }
                Uri parse2 = Uri.parse(str4.concat("?trusted_bidding"));
                l.b(parse2);
                trustedBiddingUri = r6.setTrustedBiddingUri(parse2);
                trustedBiddingKeys = trustedBiddingUri.setTrustedBiddingKeys(G4.l.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING));
                build2 = trustedBiddingKeys.build();
                l.e(build2, "Builder()\n              …\n                .build()");
                m.C();
                name = m.i().setName(validateAndCreateCAName);
                fromString = AdTechIdentifier.fromString("facebook.com");
                buyer = name.setBuyer(fromString);
                StringBuilder sb = new StringBuilder();
                String str5 = baseUri;
                if (str5 == null) {
                    l.k("baseUri");
                    throw null;
                }
                sb.append(str5);
                sb.append("?daily&app_id=");
                sb.append(str);
                Uri parse3 = Uri.parse(sb.toString());
                l.b(parse3);
                dailyUpdateUri = buyer.setDailyUpdateUri(parse3);
                String str6 = baseUri;
                if (str6 == null) {
                    l.k("baseUri");
                    throw null;
                }
                Uri parse4 = Uri.parse(str6.concat("?bidding"));
                l.b(parse4);
                biddingLogicUri = dailyUpdateUri.setBiddingLogicUri(parse4);
                trustedBiddingData = biddingLogicUri.setTrustedBiddingData(build2);
                fromString2 = AdSelectionSignals.fromString("{}");
                userBiddingSignals = trustedBiddingData.setUserBiddingSignals(fromString2);
                ads = userBiddingSignals.setAds(G4.l.e(build));
                build3 = ads.build();
                l.e(build3, "Builder()\n              …(listOf(dummyAd)).build()");
                m.D();
                customAudience = m.q().setCustomAudience(build3);
                build4 = customAudience.build();
                l.e(build4, "Builder().setCustomAudience(ca).build()");
                CustomAudienceManager customAudienceManager2 = customAudienceManager;
                if (customAudienceManager2 != null) {
                    customAudienceManager2.joinCustomAudience(build4, Executors.newSingleThreadExecutor(), outcomeReceiver);
                }
            } catch (Error e6) {
                Log.w(TAG, "Failed to join Custom Audience: " + e6);
                GpsDebugLogger gpsDebugLogger2 = gpsDebugLogger;
                if (gpsDebugLogger2 == null) {
                    l.k("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle = new Bundle();
                bundle.putString(Constants.GPS_PA_FAILED_REASON, e6.toString());
                gpsDebugLogger2.log(Constants.GPS_PA_FAILED, bundle);
            } catch (Exception e7) {
                Log.w(TAG, "Failed to join Custom Audience: " + e7);
                GpsDebugLogger gpsDebugLogger3 = gpsDebugLogger;
                if (gpsDebugLogger3 == null) {
                    l.k("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString(Constants.GPS_PA_FAILED_REASON, e7.toString());
                gpsDebugLogger3.log(Constants.GPS_PA_FAILED, bundle2);
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    private final String validateAndCreateCAName(String str, String str2) {
        if (!a.b(this) && str != null && str2 != null) {
            try {
                if (!str2.equals(REPLACEMENT_STRING) && !o.c(str2, GPS_PREFIX)) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / 1000) + "@1";
                }
            } catch (Throwable th) {
                a.a(this, th);
            }
        }
        return null;
    }

    public final void joinCustomAudience(String str, String str2) {
        if (a.b(this)) {
            return;
        }
        try {
            if (!isInitialized) {
                enable();
            }
            if (enabled) {
                joinCustomAudienceImpl(str, str2);
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void joinCustomAudience(String str, AppEvent appEvent) {
        if (a.b(this)) {
            return;
        }
        try {
            if (!isInitialized) {
                enable();
            }
            if (enabled) {
                String str2 = null;
                if (appEvent != null) {
                    try {
                        JSONObject jSONObject = appEvent.getJSONObject();
                        if (jSONObject != null) {
                            str2 = jSONObject.getString(Constants.EVENT_NAME_EVENT_KEY);
                        }
                    } catch (JSONException unused) {
                        Log.w(TAG, "Failed to get event name from event.");
                    }
                }
                joinCustomAudienceImpl(str, str2);
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }
}
