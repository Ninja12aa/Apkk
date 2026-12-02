package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class BaggageHeader {

    /* renamed from: a, reason: collision with root package name */
    public final String f8476a;

    public BaggageHeader(String str) {
        this.f8476a = str;
    }

    public static BaggageHeader a(C1141b c1141b) {
        String str;
        String str2;
        String str3;
        C1141b c1141b2 = c1141b;
        String str4 = "%20";
        BaggageHeader baggageHeader = null;
        String str5 = C1141b.a(c1141b2.f9791h, null, true).f9788e;
        ConcurrentHashMap concurrentHashMap = c1141b2.f9784a;
        ILogger iLogger = c1141b2.f9791h;
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        if (str5 != null && !str5.isEmpty()) {
            sb.append(str5);
            Charset charset = io.sentry.util.p.f10414a;
            int i7 = 0;
            while (i6 < str5.length()) {
                if (str5.charAt(i6) == ',') {
                    i7++;
                }
                i6++;
            }
            i6 = i7 + 1;
            str = ",";
        } else {
            str = "";
        }
        AutoClosableReentrantLock autoClosableReentrantLock = c1141b2.f9785b;
        autoClosableReentrantLock.a();
        try {
            TreeSet treeSet = new TreeSet(Collections.list(concurrentHashMap.keys()));
            autoClosableReentrantLock.close();
            treeSet.add("sentry-sample_rate");
            treeSet.add("sentry-sample_rand");
            Iterator it = treeSet.iterator();
            int i8 = i6;
            String str6 = str;
            while (it.hasNext()) {
                String str7 = (String) it.next();
                if ("sentry-sample_rate".equals(str7)) {
                    str2 = C1141b.c(c1141b2.f9786c);
                } else if ("sentry-sample_rand".equals(str7)) {
                    str2 = C1141b.c(c1141b2.f9787d);
                } else {
                    str2 = (String) concurrentHashMap.get(str7);
                }
                BaggageHeader baggageHeader2 = baggageHeader;
                String str8 = str2;
                if (str8 != null) {
                    if (i8 >= 64) {
                        iLogger.r(SentryLevel.ERROR, "Not adding baggage value %s as the total number of list members would exceed the maximum of %s.", str7, 64);
                    } else {
                        try {
                            str3 = str4;
                        } catch (Throwable th) {
                            th = th;
                            str3 = str4;
                        }
                        try {
                            String str9 = str6 + URLEncoder.encode(str7, "UTF-8").replaceAll("\\+", str4) + "=" + URLEncoder.encode(str8, "UTF-8").replaceAll("\\+", str4);
                            if (sb.length() + str9.length() > 8192) {
                                iLogger.r(SentryLevel.ERROR, "Not adding baggage value %s as the total header value length would exceed the maximum of %s.", str7, 8192);
                            } else {
                                i8++;
                                sb.append(str9);
                                str6 = ",";
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            iLogger.C(SentryLevel.ERROR, th, "Unable to encode baggage key value pair (key=%s,value=%s).", str7, str8);
                            c1141b2 = c1141b;
                            baggageHeader = baggageHeader2;
                            str4 = str3;
                        }
                        c1141b2 = c1141b;
                        baggageHeader = baggageHeader2;
                        str4 = str3;
                    }
                }
                str3 = str4;
                c1141b2 = c1141b;
                baggageHeader = baggageHeader2;
                str4 = str3;
            }
            BaggageHeader baggageHeader3 = baggageHeader;
            String sb2 = sb.toString();
            if (sb2.isEmpty()) {
                return baggageHeader3;
            }
            return new BaggageHeader(sb2);
        } finally {
        }
    }
}
