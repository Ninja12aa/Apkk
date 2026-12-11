package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import com.google.firebase.c;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.common.OnDemandCounter;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import j2.C1467c;
import j2.InterfaceC1469e;
import java.nio.charset.Charset;
import k2.C1487a;
import k3.AbstractC1497j;
import m2.o;
import m2.q;

/* loaded from: classes.dex */
public class DataTransportCrashlyticsReportSender {
    private static final String CRASHLYTICS_TRANSPORT_NAME = "FIREBASE_CRASHLYTICS_REPORT";
    private final ReportQueue reportQueue;
    private final InterfaceC1469e transportTransform;
    private static final CrashlyticsReportJsonTransform TRANSFORM = new CrashlyticsReportJsonTransform();
    private static final String CRASHLYTICS_ENDPOINT = mergeStrings("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    private static final String CRASHLYTICS_API_KEY = mergeStrings("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    private static final InterfaceC1469e DEFAULT_TRANSFORM = new c(5);

    public DataTransportCrashlyticsReportSender(ReportQueue reportQueue, InterfaceC1469e interfaceC1469e) {
        this.reportQueue = reportQueue;
        this.transportTransform = interfaceC1469e;
    }

    public static DataTransportCrashlyticsReportSender create(Context context, SettingsProvider settingsProvider, OnDemandCounter onDemandCounter) {
        q.b(context);
        o c6 = q.a().c(new C1487a(CRASHLYTICS_ENDPOINT, CRASHLYTICS_API_KEY));
        C1467c c1467c = new C1467c("json");
        InterfaceC1469e interfaceC1469e = DEFAULT_TRANSFORM;
        return new DataTransportCrashlyticsReportSender(new ReportQueue(c6.a(CRASHLYTICS_TRANSPORT_NAME, c1467c, interfaceC1469e), settingsProvider.getSettingsSync(), onDemandCounter), interfaceC1469e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$static$0(CrashlyticsReport crashlyticsReport) {
        return TRANSFORM.reportToJson(crashlyticsReport).getBytes(Charset.forName("UTF-8"));
    }

    private static String mergeStrings(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i5 = 0; i5 < str.length(); i5++) {
            sb.append(str.charAt(i5));
            if (str2.length() > i5) {
                sb.append(str2.charAt(i5));
            }
        }
        return sb.toString();
    }

    public AbstractC1497j enqueueReport(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, boolean z2) {
        return this.reportQueue.enqueueReport(crashlyticsReportWithSessionId, z2).f10495a;
    }
}
