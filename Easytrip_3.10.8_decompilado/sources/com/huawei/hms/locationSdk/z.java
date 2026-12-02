package com.huawei.hms.locationSdk;

import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class z {
    private final int a;
    private final long b;
    private final List<a0> c;

    public z(int i, long j, List<a0> list) {
        this.a = i;
        this.b = j;
        this.c = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("svCnt:");
        sb.append(this.a);
        sb.append(",receiverTime:");
        sb.append(this.b);
        sb.append(",gnssStatus:[");
        List<a0> list = this.c;
        if (list != null && list.size() != 0) {
            Iterator<a0> it = this.c.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
                sb.append(LogWriteConstants.SPLIT);
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        return sb.toString();
    }
}
