package z2;

import E0.r;
import P7.h;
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
import kotlin.jvm.internal.k;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import q2.s;
import r2.AbstractC1198l;
import x2.C1438a;
import y2.C1536a;

/* renamed from: z2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1553b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1553b f18011a = new C1553b();

    /* renamed from: b, reason: collision with root package name */
    public static final String f18012b = "Fledge: ".concat(C1553b.class.getSimpleName());

    /* renamed from: c, reason: collision with root package name */
    public static boolean f18013c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f18014d;

    /* renamed from: e, reason: collision with root package name */
    public static CustomAudienceManager f18015e;

    /* renamed from: f, reason: collision with root package name */
    public static C1438a f18016f;

    /* renamed from: g, reason: collision with root package name */
    public static String f18017g;

    public static final void a() {
        String obj;
        CustomAudienceManager customAudienceManager;
        if (O2.a.b(C1553b.class)) {
            return;
        }
        try {
            f18014d = true;
            Context a2 = s.a();
            f18016f = new C1438a(a2);
            f18017g = "https://www." + s.f15579q + "/privacy_sandbox/pa/logic";
            try {
                customAudienceManager = CustomAudienceManager.get(a2);
                f18015e = customAudienceManager;
                if (customAudienceManager != null) {
                    f18013c = true;
                }
                obj = null;
            } catch (Error e9) {
                obj = e9.toString();
                Log.w(f18012b, "Failed to get CustomAudienceManager: " + e9);
            } catch (Exception e10) {
                obj = e10.toString();
                Log.w(f18012b, "Failed to get CustomAudienceManager: " + e10);
            }
            if (f18013c) {
                return;
            }
            C1438a c1438a = f18016f;
            if (c1438a == null) {
                k.k("gpsDebugLogger");
                throw null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", obj);
            c1438a.a("gps_pa_failed", bundle);
        } catch (Throwable th) {
            O2.a.a(th, C1553b.class);
        }
    }

    public final void b(String str, String str2) {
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
        String str3 = f18012b;
        if (O2.a.b(this)) {
            return;
        }
        try {
            String c3 = c(str, str2);
            if (c3 == null) {
                return;
            }
            try {
                try {
                    C1536a c1536a = new C1536a(1);
                    r.v();
                    AdData.Builder c9 = r.c();
                    String str4 = f18017g;
                    if (str4 == null) {
                        k.k("baseUri");
                        throw null;
                    }
                    Uri parse = Uri.parse(str4.concat("/ad"));
                    k.b(parse);
                    renderUri = c9.setRenderUri(parse);
                    metadata = renderUri.setMetadata("{'isRealAd': false}");
                    build = metadata.build();
                    k.e(build, "Builder()\n              …\n                .build()");
                    r.B();
                    TrustedBiddingData.Builder n2 = r.n();
                    String str5 = f18017g;
                    if (str5 == null) {
                        k.k("baseUri");
                        throw null;
                    }
                    Uri parse2 = Uri.parse(str5.concat("?trusted_bidding"));
                    k.b(parse2);
                    trustedBiddingUri = n2.setTrustedBiddingUri(parse2);
                    trustedBiddingKeys = trustedBiddingUri.setTrustedBiddingKeys(AbstractC1198l.m(StringUtils.EMPTY));
                    build2 = trustedBiddingKeys.build();
                    k.e(build2, "Builder()\n              …\n                .build()");
                    r.C();
                    name = r.h().setName(c3);
                    fromString = AdTechIdentifier.fromString("facebook.com");
                    buyer = name.setBuyer(fromString);
                    StringBuilder sb = new StringBuilder();
                    String str6 = f18017g;
                    if (str6 == null) {
                        k.k("baseUri");
                        throw null;
                    }
                    sb.append(str6);
                    sb.append("?daily&app_id=");
                    sb.append(str);
                    Uri parse3 = Uri.parse(sb.toString());
                    k.b(parse3);
                    dailyUpdateUri = buyer.setDailyUpdateUri(parse3);
                    String str7 = f18017g;
                    if (str7 == null) {
                        k.k("baseUri");
                        throw null;
                    }
                    Uri parse4 = Uri.parse(str7.concat("?bidding"));
                    k.b(parse4);
                    biddingLogicUri = dailyUpdateUri.setBiddingLogicUri(parse4);
                    trustedBiddingData = biddingLogicUri.setTrustedBiddingData(build2);
                    fromString2 = AdSelectionSignals.fromString("{}");
                    userBiddingSignals = trustedBiddingData.setUserBiddingSignals(fromString2);
                    ads = userBiddingSignals.setAds(AbstractC1198l.m(build));
                    build3 = ads.build();
                    k.e(build3, "Builder()\n              …(listOf(dummyAd)).build()");
                    r.D();
                    customAudience = r.m().setCustomAudience(build3);
                    build4 = customAudience.build();
                    k.e(build4, "Builder().setCustomAudience(ca).build()");
                    CustomAudienceManager customAudienceManager = f18015e;
                    if (customAudienceManager != null) {
                        customAudienceManager.joinCustomAudience(build4, Executors.newSingleThreadExecutor(), c1536a);
                    }
                } catch (Exception e9) {
                    Log.w(str3, "Failed to join Custom Audience: " + e9);
                    C1438a c1438a = f18016f;
                    if (c1438a == null) {
                        k.k("gpsDebugLogger");
                        throw null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("gps_pa_failed_reason", e9.toString());
                    c1438a.a("gps_pa_failed", bundle);
                }
            } catch (Error e10) {
                Log.w(str3, "Failed to join Custom Audience: " + e10);
                C1438a c1438a2 = f18016f;
                if (c1438a2 == null) {
                    k.k("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_pa_failed_reason", e10.toString());
                c1438a2.a("gps_pa_failed", bundle2);
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final String c(String str, String str2) {
        if (!O2.a.b(this) && str2 != null) {
            try {
                if (!str2.equals("_removed_") && !h.E(str2, "gps")) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE) + "@1";
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
