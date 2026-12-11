package X2;

import N1.C0176q;
import N1.EnumC0174o;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes.dex */
public abstract class K2 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f3678a;

    public static final void a(Throwable th) {
        HashMap hashMap;
        EnumC0174o feature;
        if (f3678a) {
            HashSet hashSet = new HashSet();
            StackTraceElement[] stackTrace = th.getStackTrace();
            kotlin.jvm.internal.l.e(stackTrace, "e.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                kotlin.jvm.internal.l.e(className, "it.className");
                synchronized (C0176q.f2699a) {
                    hashMap = C0176q.f2700b;
                    if (hashMap.isEmpty()) {
                        hashMap.put(EnumC0174o.AAM, new String[]{"com.facebook.appevents.aam."});
                        hashMap.put(EnumC0174o.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                        hashMap.put(EnumC0174o.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                        hashMap.put(EnumC0174o.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                        hashMap.put(EnumC0174o.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                        hashMap.put(EnumC0174o.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                        hashMap.put(EnumC0174o.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                        hashMap.put(EnumC0174o.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                        hashMap.put(EnumC0174o.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                        hashMap.put(EnumC0174o.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
                        hashMap.put(EnumC0174o.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
                        hashMap.put(EnumC0174o.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});
                        hashMap.put(EnumC0174o.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});
                        hashMap.put(EnumC0174o.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});
                        hashMap.put(EnumC0174o.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                        hashMap.put(EnumC0174o.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                        hashMap.put(EnumC0174o.IapLogging, new String[]{"com.facebook.appevents.iap."});
                        hashMap.put(EnumC0174o.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                        hashMap.put(EnumC0174o.GPSARATriggers, new String[]{"com.facebook.appevents.gps.ara.GpsARAManager"});
                        hashMap.put(EnumC0174o.GPSPACAProcessing, new String[]{"com.facebook.appevents.gps.pa.PACustomAudienceClient"});
                        hashMap.put(EnumC0174o.GPSTopicsObservation, new String[]{"com.facebook.appevents.gps.topics.GpsTopicsManager"});
                        hashMap.put(EnumC0174o.VVP, new String[]{"com.facebook.appevents.integrity.VVPManager"});
                    }
                }
                Iterator it = hashMap.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        feature = EnumC0174o.Unknown;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    feature = (EnumC0174o) entry.getKey();
                    for (String str : (String[]) entry.getValue()) {
                        if (a5.o.o(className, str)) {
                            break;
                        }
                    }
                }
                if (feature != EnumC0174o.Unknown) {
                    kotlin.jvm.internal.l.f(feature, "feature");
                    H1.w.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString("FBSDKFeature" + feature, "18.3.0").apply();
                    hashSet.add(feature.toString());
                }
            }
            H1.w wVar = H1.w.f1987a;
            if (!H1.P.c() || hashSet.isEmpty()) {
                return;
            }
            JSONArray jSONArray = new JSONArray((Collection) hashSet);
            P1.c cVar = new P1.c();
            cVar.f2849b = P1.a.f2841T;
            Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            cVar.f2854g = valueOf;
            cVar.f2850c = jSONArray;
            StringBuffer stringBuffer = new StringBuffer("analysis_log_");
            stringBuffer.append(String.valueOf(valueOf));
            stringBuffer.append(".json");
            String stringBuffer2 = stringBuffer.toString();
            kotlin.jvm.internal.l.e(stringBuffer2, "StringBuffer()\n         …)\n            .toString()");
            cVar.f2848a = stringBuffer2;
            cVar.b();
        }
    }
}
