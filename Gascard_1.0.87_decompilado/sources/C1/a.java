package C1;

import B1.d;
import G5.i;
import O2.U7;
import O5.h;
import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f676a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final String f677b = "Fledge: ".concat(a.class.getSimpleName());

    /* renamed from: c, reason: collision with root package name */
    public static boolean f678c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f679d;

    /* renamed from: e, reason: collision with root package name */
    public static CustomAudienceManager f680e;

    /* renamed from: f, reason: collision with root package name */
    public static A1.a f681f;

    /* renamed from: g, reason: collision with root package name */
    public static String f682g;

    public static final void a() {
        String obj;
        if (!R1.a.b(a.class)) {
            try {
                f679d = true;
                Context a6 = s.a();
                f681f = new A1.a(a6);
                f682g = "https://www." + s.f13011q + "/privacy_sandbox/pa/logic";
                try {
                    CustomAudienceManager customAudienceManager = CustomAudienceManager.get(a6);
                    f680e = customAudienceManager;
                    if (customAudienceManager != null) {
                        f678c = true;
                    }
                    obj = null;
                } catch (Error e5) {
                    obj = e5.toString();
                    Log.w(f677b, "Failed to get CustomAudienceManager: " + e5);
                } catch (Exception e6) {
                    obj = e6.toString();
                    Log.w(f677b, "Failed to get CustomAudienceManager: " + e6);
                }
                if (!f678c) {
                    A1.a aVar = f681f;
                    if (aVar != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gps_pa_failed_reason", obj);
                        aVar.a("gps_pa_failed", bundle);
                        return;
                    }
                    i.i("gpsDebugLogger");
                    throw null;
                }
            } catch (Throwable th) {
                R1.a.a(th, a.class);
            }
        }
    }

    public final void b(String str, String str2) {
        String str3 = f677b;
        if (!R1.a.b(this)) {
            try {
                String c6 = c(str, str2);
                if (c6 != null) {
                    try {
                        d dVar = new d(1);
                        AdData.Builder builder = new AdData.Builder();
                        String str4 = f682g;
                        if (str4 != null) {
                            Uri parse = Uri.parse(str4.concat("/ad"));
                            i.b(parse);
                            AdData build = builder.setRenderUri(parse).setMetadata("{'isRealAd': false}").build();
                            i.e("Builder()\n              …\n                .build()", build);
                            TrustedBiddingData.Builder builder2 = new TrustedBiddingData.Builder();
                            String str5 = f682g;
                            if (str5 != null) {
                                Uri parse2 = Uri.parse(str5.concat("?trusted_bidding"));
                                i.b(parse2);
                                TrustedBiddingData build2 = builder2.setTrustedBiddingUri(parse2).setTrustedBiddingKeys(U7.a("")).build();
                                i.e("Builder()\n              …\n                .build()", build2);
                                CustomAudience.Builder buyer = new CustomAudience.Builder().setName(c6).setBuyer(AdTechIdentifier.fromString("facebook.com"));
                                StringBuilder sb = new StringBuilder();
                                String str6 = f682g;
                                if (str6 != null) {
                                    sb.append(str6);
                                    sb.append("?daily&app_id=");
                                    sb.append(str);
                                    Uri parse3 = Uri.parse(sb.toString());
                                    i.b(parse3);
                                    CustomAudience.Builder dailyUpdateUri = buyer.setDailyUpdateUri(parse3);
                                    String str7 = f682g;
                                    if (str7 != null) {
                                        Uri parse4 = Uri.parse(str7.concat("?bidding"));
                                        i.b(parse4);
                                        CustomAudience build3 = dailyUpdateUri.setBiddingLogicUri(parse4).setTrustedBiddingData(build2).setUserBiddingSignals(AdSelectionSignals.fromString("{}")).setAds(U7.a(build)).build();
                                        i.e("Builder()\n              …(listOf(dummyAd)).build()", build3);
                                        JoinCustomAudienceRequest build4 = new JoinCustomAudienceRequest.Builder().setCustomAudience(build3).build();
                                        i.e("Builder().setCustomAudience(ca).build()", build4);
                                        CustomAudienceManager customAudienceManager = f680e;
                                        if (customAudienceManager != null) {
                                            customAudienceManager.joinCustomAudience(build4, Executors.newSingleThreadExecutor(), dVar);
                                            return;
                                        }
                                        return;
                                    }
                                    i.i("baseUri");
                                    throw null;
                                }
                                i.i("baseUri");
                                throw null;
                            }
                            i.i("baseUri");
                            throw null;
                        }
                        i.i("baseUri");
                        throw null;
                    } catch (Error e5) {
                        Log.w(str3, "Failed to join Custom Audience: " + e5);
                        A1.a aVar = f681f;
                        if (aVar != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("gps_pa_failed_reason", e5.toString());
                            aVar.a("gps_pa_failed", bundle);
                            return;
                        }
                        i.i("gpsDebugLogger");
                        throw null;
                    } catch (Exception e6) {
                        Log.w(str3, "Failed to join Custom Audience: " + e6);
                        A1.a aVar2 = f681f;
                        if (aVar2 != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("gps_pa_failed_reason", e6.toString());
                            aVar2.a("gps_pa_failed", bundle2);
                            return;
                        }
                        i.i("gpsDebugLogger");
                        throw null;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final String c(String str, String str2) {
        if (!R1.a.b(this) && str2 != null) {
            try {
                if (!str2.equals("_removed_") && !h.h(str2, "gps", false)) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / 1000) + "@1";
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
