package O2;

import M1.C0150w;
import M1.EnumC0147t;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0196e1 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f2793a;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, O1.e] */
    public static final void a(Throwable th) {
        HashMap hashMap;
        EnumC0147t enumC0147t;
        if (f2793a) {
            HashSet hashSet = new HashSet();
            StackTraceElement[] stackTrace = th.getStackTrace();
            G5.i.e("e.stackTrace", stackTrace);
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                G5.i.e("it.className", className);
                synchronized (C0150w.f2094a) {
                    hashMap = C0150w.f2095b;
                    if (hashMap.isEmpty()) {
                        hashMap.put(EnumC0147t.AAM, new String[]{"com.facebook.appevents.aam."});
                        hashMap.put(EnumC0147t.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                        hashMap.put(EnumC0147t.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                        hashMap.put(EnumC0147t.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                        hashMap.put(EnumC0147t.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                        hashMap.put(EnumC0147t.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                        hashMap.put(EnumC0147t.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                        hashMap.put(EnumC0147t.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                        hashMap.put(EnumC0147t.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                        hashMap.put(EnumC0147t.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
                        hashMap.put(EnumC0147t.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
                        hashMap.put(EnumC0147t.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});
                        hashMap.put(EnumC0147t.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});
                        hashMap.put(EnumC0147t.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});
                        hashMap.put(EnumC0147t.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                        hashMap.put(EnumC0147t.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                        hashMap.put(EnumC0147t.IapLogging, new String[]{"com.facebook.appevents.iap."});
                        hashMap.put(EnumC0147t.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                        hashMap.put(EnumC0147t.GPSARATriggers, new String[]{"com.facebook.appevents.gps.ara.GpsARAManager"});
                        hashMap.put(EnumC0147t.GPSPACAProcessing, new String[]{"com.facebook.appevents.gps.pa.PACustomAudienceClient"});
                        hashMap.put(EnumC0147t.GPSTopicsObservation, new String[]{"com.facebook.appevents.gps.topics.GpsTopicsManager"});
                    }
                }
                Iterator it = hashMap.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        enumC0147t = (EnumC0147t) entry.getKey();
                        for (String str : (String[]) entry.getValue()) {
                            if (O5.p.g(className, str)) {
                                break;
                            }
                        }
                    } else {
                        enumC0147t = EnumC0147t.Unknown;
                        break;
                    }
                }
                if (enumC0147t != EnumC0147t.Unknown) {
                    G5.i.f("feature", enumC0147t);
                    t1.s.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString("FBSDKFeature" + enumC0147t, "18.1.3").apply();
                    hashSet.add(enumC0147t.toString());
                }
            }
            t1.s sVar = t1.s.f12996a;
            if (t1.J.c() && !hashSet.isEmpty()) {
                JSONArray jSONArray = new JSONArray((Collection) hashSet);
                ?? obj = new Object();
                obj.f2289b = O1.c.Analysis;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                obj.f2294g = valueOf;
                obj.f2290c = jSONArray;
                StringBuffer stringBuffer = new StringBuffer("analysis_log_");
                stringBuffer.append(String.valueOf(valueOf));
                stringBuffer.append(".json");
                String stringBuffer2 = stringBuffer.toString();
                G5.i.e("StringBuffer()\n         …)\n            .toString()", stringBuffer2);
                obj.f2288a = stringBuffer2;
                obj.b();
            }
        }
    }
}
