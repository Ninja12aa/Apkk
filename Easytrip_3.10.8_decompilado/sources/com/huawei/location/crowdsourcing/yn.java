package com.huawei.location.crowdsourcing;

import android.os.SystemClock;
import com.huawei.location.crowdsourcing.Config;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.PermissionUtil;
import com.onesignal.location.internal.common.LocationConstants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes5.dex */
final class yn implements com.huawei.location.crowdsourcing.common.yn {
    private List<com.huawei.location.crowdsourcing.common.entity.yn> Vw = new LinkedList();
    private long yn;

    private static void yn(List<com.huawei.location.crowdsourcing.common.entity.yn> list) {
        Config config;
        final long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        config = Config.FB.yn;
        final long d2 = config.d2();
        com.huawei.location.crowdsourcing.common.util.Vw vw = new com.huawei.location.crowdsourcing.common.util.Vw() { // from class: com.huawei.location.crowdsourcing.yn$$ExternalSyntheticLambda0
            @Override // com.huawei.location.crowdsourcing.common.util.Vw
            public final boolean yn(Object obj) {
                boolean yn;
                yn = yn.yn(elapsedRealtimeNanos, d2, (com.huawei.location.crowdsourcing.common.entity.yn) obj);
                return yn;
            }
        };
        Iterator<com.huawei.location.crowdsourcing.common.entity.yn> it = list.iterator();
        while (it.hasNext()) {
            if (vw.yn(it.next())) {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean yn(long j, long j2, com.huawei.location.crowdsourcing.common.entity.yn ynVar) {
        long abs = Math.abs(ynVar.yn() - j);
        if (abs <= j2) {
            return false;
        }
        LogLocation.d("CellCollector", "remove expired(ns). timeDiff:" + abs);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<com.huawei.location.crowdsourcing.common.entity.yn> Vw() {
        Config config;
        List<com.huawei.location.crowdsourcing.common.entity.yn> yn;
        config = Config.FB.yn;
        if (!config.t6()) {
            LogLocation.d("CellCollector", "no need get cell");
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - this.yn) < config.E5()) {
            LogLocation.d("CellCollector", "collect interval check failed");
            return null;
        }
        if (PermissionUtil.checkSelfPermission(Vw.Vw(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            yn = com.huawei.location.crowdsourcing.common.entity.yn.yn(com.huawei.location.crowdsourcing.common.util.dC.yn(Vw.Vw()));
        } else {
            LogLocation.e("CellCollector", "check permission failed");
            yn = new LinkedList<>();
        }
        yn(yn);
        if (yn.isEmpty()) {
            LogLocation.d("CellCollector", "no available cell info");
            return null;
        }
        this.Vw = yn;
        LogLocation.d("CellCollector", "cell list size." + yn.size());
        this.yn = currentTimeMillis;
        config.Vw();
        return this.Vw;
    }

    @Override // com.huawei.location.crowdsourcing.common.yn
    public void yn() {
        LogLocation.w("CellCollector", "Stop");
    }
}
