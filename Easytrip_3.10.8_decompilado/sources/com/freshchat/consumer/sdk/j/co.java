package com.freshchat.consumer.sdk.j;

import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public class co {
    public static Calendar a(TimeZone timeZone, long j) {
        Calendar calendar = Calendar.getInstance();
        if (timeZone != null) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setTimeInMillis(j);
        return calendar;
    }

    public static void a(Calendar calendar, int i) {
        if (calendar == null) {
            return;
        }
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (i * 1000));
    }
}
