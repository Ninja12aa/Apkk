package com.huawei.hms.locationSdk;

import android.location.GnssStatus;
import android.location.GnssStatus$Callback;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.support.api.location.common.HMSLocationLog;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class b0 {
    private LinkedBlockingQueue<z> a;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private int c;
    private Handler d;
    private GnssStatus$Callback e;
    private int f;
    private boolean g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a extends GnssStatus$Callback {
        a() {
        }

        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            b0.this.a(gnssStatus);
        }
    }

    public b0(y yVar) {
        this.f = yVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(a0 a0Var, a0 a0Var2) {
        return Double.compare(a0Var2.a(), a0Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(GnssStatus gnssStatus) {
        int satelliteCount;
        int svid;
        float cn0DbHz;
        boolean usedInFix;
        float elevationDegrees;
        float azimuthDegrees;
        satelliteCount = gnssStatus.getSatelliteCount();
        long currentTimeMillis = System.currentTimeMillis();
        b0$$ExternalSyntheticApiModelOutline0.m4443m$1();
        PriorityQueue m = b0$$ExternalSyntheticApiModelOutline0.m(new Comparator() { // from class: com.huawei.hms.locationSdk.b0$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a2;
                a2 = b0.a((a0) obj, (a0) obj2);
                return a2;
            }
        });
        for (int i = 0; i < satelliteCount; i++) {
            a0 a0Var = new a0();
            svid = gnssStatus.getSvid(i);
            a0 a2 = a0Var.a(svid);
            cn0DbHz = gnssStatus.getCn0DbHz(i);
            a0 b = a2.b(cn0DbHz);
            usedInFix = gnssStatus.usedInFix(i);
            a0 a3 = b.a(usedInFix);
            elevationDegrees = gnssStatus.getElevationDegrees(i);
            a0 c = a3.c(elevationDegrees);
            azimuthDegrees = gnssStatus.getAzimuthDegrees(i);
            m.add(c.a(azimuthDegrees));
        }
        z zVar = new z(satelliteCount, currentTimeMillis, (List) Collection.EL.stream(m).sorted(new Comparator() { // from class: com.huawei.hms.locationSdk.b0$$ExternalSyntheticLambda3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int b2;
                b2 = b0.b((a0) obj, (a0) obj2);
                return b2;
            }
        }).limit(this.f).collect(Collectors.toList()));
        if (this.a.size() == this.c) {
            this.a.poll();
        }
        this.a.offer(zVar);
        if (this.g) {
            HMSLocationLog.i("GnssStatusCollector", "", "gnssStatusChanged:" + zVar);
        } else {
            HMSLocationLog.i("GnssStatusCollector", "", "gnssStatusChanged");
        }
    }

    private boolean a(Looper looper) {
        boolean registerGnssStatusCallback;
        LocationManager b = b();
        if (b == null) {
            return false;
        }
        if (this.d == null) {
            this.d = new Handler(looper);
        }
        if (this.e == null) {
            this.e = new a();
        }
        registerGnssStatusCallback = b.registerGnssStatusCallback(this.e, this.d);
        return registerGnssStatusCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(a0 a0Var, a0 a0Var2) {
        return Float.compare(a0Var2.a(), a0Var.a());
    }

    private LocationManager b() {
        Object systemService = ContextUtil.getContext().getSystemService("location");
        if (systemService instanceof LocationManager) {
            return (LocationManager) systemService;
        }
        return null;
    }

    public String a() {
        if (!this.b.get() || this.a.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<z> it = this.a.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append(LogWriteConstants.SPLIT);
        }
        sb.deleteCharAt(sb.length() - 1);
        this.a.clear();
        return sb.toString();
    }

    public boolean a(int i, Looper looper, boolean z) {
        if (this.b.get()) {
            return true;
        }
        this.g = z;
        this.b.set(true);
        if (this.a == null) {
            this.a = new LinkedBlockingQueue<>(i);
        }
        this.c = i;
        HMSLocationLog.i("GnssStatusCollector", "", "start gnss");
        return a(looper);
    }

    public void c() {
        HMSLocationLog.d("GnssStatusCollector", "", "stop");
        this.b.set(false);
        this.a.clear();
        LocationManager b = b();
        if (b == null) {
            return;
        }
        b.unregisterGnssStatusCallback(this.e);
    }
}
