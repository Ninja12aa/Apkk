package com.maxkeppeler.sheets.core.utils;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* compiled from: TimeExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0007¨\u0006\u0007"}, d2 = {"isAmTime", "", "time", "", "splitTime", "Lcom/maxkeppeler/sheets/core/utils/TimeInfo;", "timeInSeconds", "core"}, k = 2, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class TimeExtKt {
    public static final boolean isAmTime(long j) {
        return StringsKt.equals(new SimpleDateFormat("a", Locale.US).format(Long.valueOf(j)), "am", true);
    }

    public static final TimeInfo splitTime(long j) {
        long j2 = 60;
        return new TimeInfo(j / RemoteMessageConst.DEFAULT_TTL, (j / 3600) % 24, (j / j2) % j2, j % j2);
    }
}
