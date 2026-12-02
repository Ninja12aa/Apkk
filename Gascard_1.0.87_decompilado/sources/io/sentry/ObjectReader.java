package io.sentry;

import B.AbstractC0025m0;
import O2.R6;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ObjectReader extends Closeable {
    static Date G(String str, ILogger iLogger) {
        try {
            if (str == null) {
                return null;
            }
            try {
                try {
                    return R6.b(str);
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException(AbstractC0025m0.C("timestamp is not millis format ", str));
                }
            } catch (Exception unused2) {
                return new Date(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
            }
        } catch (Exception e5) {
            iLogger.E(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", e5);
            return null;
        }
    }

    HashMap D(ILogger iLogger, I i6);

    void F();

    ArrayList I(ILogger iLogger, I i6);

    void J();

    Double K();

    String M();

    Date O(ILogger iLogger);

    void d();

    void e(boolean z3);

    void f();

    Boolean h();

    boolean hasNext();

    String j();

    void m();

    Integer n();

    double nextDouble();

    float nextFloat();

    int nextInt();

    long nextLong();

    io.sentry.vendor.gson.stream.b peek();

    Float r();

    void s(ILogger iLogger, AbstractMap abstractMap, String str);

    Long u();

    Object v(ILogger iLogger, I i6);

    TimeZone x(ILogger iLogger);

    Object y();

    String z();
}
