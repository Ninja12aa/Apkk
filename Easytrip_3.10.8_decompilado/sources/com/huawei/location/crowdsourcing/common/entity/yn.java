package com.huawei.location.crowdsourcing.common.entity;

import android.os.SystemClock;
import android.telephony.CellInfo;
import com.huawei.location.lite.common.log.LogLocation;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes5.dex */
public class yn {
    private static boolean yn;
    private final CellInfo FB;
    private final long Vw;

    static {
        LogLocation.i("CellWrapper", "nano time delay:" + (SystemClock.elapsedRealtimeNanos() - System.nanoTime()));
        yn = true;
    }

    yn(CellInfo cellInfo, long j) {
        this.FB = cellInfo;
        this.Vw = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[LOOP:1: B:18:0x0075->B:20:0x007b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<yn> yn(List<CellInfo> list) {
        long j;
        Iterator<CellInfo> it;
        if (yn && !list.isEmpty()) {
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long nanoTime = System.nanoTime();
            j = elapsedRealtimeNanos - nanoTime;
            if (j > 100000000000L) {
                LogLocation.d("CellWrapper", "detect nano");
                Iterator<CellInfo> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (it2.next().getTimeStamp() > nanoTime) {
                        LogLocation.i("CellWrapper", "close nano detect");
                        yn = false;
                        break;
                    }
                }
                if (yn) {
                    LogLocation.d("CellWrapper", "use nano. diff:" + j);
                    LinkedList linkedList = new LinkedList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        linkedList.add(new yn(it.next(), j));
                    }
                    return linkedList;
                }
            } else {
                LogLocation.d("CellWrapper", "not detect nano. diff:" + j);
            }
        }
        j = 0;
        LinkedList linkedList2 = new LinkedList();
        it = list.iterator();
        while (it.hasNext()) {
        }
        return linkedList2;
    }

    public CellInfo Vw() {
        return this.FB;
    }

    public long yn() {
        return this.FB.getTimeStamp() + this.Vw;
    }
}
