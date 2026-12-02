package j$.util;

import j$.time.Instant;
import java.util.Date;

/* loaded from: classes2.dex */
public final /* synthetic */ class DateRetargetClass {
    public static Instant toInstant(Date date) {
        long time = date.getTime();
        Instant instant = Instant.f12117c;
        long j6 = 1000;
        return Instant.B(j$.com.android.tools.r8.a.E(time, j6), ((int) j$.com.android.tools.r8.a.D(time, j6)) * 1000000);
    }
}
