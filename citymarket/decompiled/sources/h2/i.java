package h2;

import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static TimeZone f28507a;

    /* renamed from: b, reason: collision with root package name */
    private static long f28508b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f28509c;

    static {
        try {
            f28507a = v6.r.a();
            f28508b = r0.getRawOffset();
            f28509c = f28507a.useDaylightTime();
        } catch (Exception e10) {
            System.err.println("PrivateUtilities static constructor error:" + e10.getMessage());
            throw new ExceptionInInitializerError("PrivateUtilities static constructor error:" + e10.getMessage());
        }
    }

    public static Date a(long j10) {
        long j11 = j10 - f28508b;
        if (f28509c && f28507a.inDaylightTime(new Date(j11))) {
            j11 -= 3600000;
        }
        return new Date(j11);
    }
}
