package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class p {

    /* renamed from: c, reason: collision with root package name */
    private static final p f9501c = new p(null, null);

    /* renamed from: a, reason: collision with root package name */
    private final Long f9502a;

    /* renamed from: b, reason: collision with root package name */
    private final TimeZone f9503b;

    private p(Long l6, TimeZone timeZone) {
        this.f9502a = l6;
        this.f9503b = timeZone;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p c() {
        return f9501c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Calendar a() {
        return b(this.f9503b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar;
        if (timeZone == null) {
            calendar = Calendar.getInstance();
        } else {
            calendar = Calendar.getInstance(timeZone);
        }
        Long l6 = this.f9502a;
        if (l6 != null) {
            calendar.setTimeInMillis(l6.longValue());
        }
        return calendar;
    }
}
