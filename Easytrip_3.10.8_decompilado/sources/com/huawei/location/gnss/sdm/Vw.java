package com.huawei.location.gnss.sdm;

import android.location.Location;
import android.location.LocationListener;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.ReflectionUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes5.dex */
public class Vw {
    private FB yn;
    private final CopyOnWriteArrayList<yn> Vw = new CopyOnWriteArrayList<>();
    private boolean FB = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class yn {
        private final LocationListener FB;
        private final float Vw;
        private final long yn;
        private long LW = 0;
        private C0110yn dC = new C0110yn();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.huawei.location.gnss.sdm.Vw$yn$yn, reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static class C0110yn {
            private final double Vw;
            private final double yn;

            C0110yn() {
                this(0.0d, 0.0d);
            }

            C0110yn(double d, double d2) {
                this.yn = d;
                this.Vw = d2;
            }

            static float yn(C0110yn c0110yn, C0110yn c0110yn2) {
                float[] fArr = new float[1];
                double d = c0110yn.yn;
                double d2 = c0110yn2.Vw;
                Location.distanceBetween(d, d2, c0110yn2.yn, d2, fArr);
                return fArr[0];
            }
        }

        yn(long j, float f, LocationListener locationListener) {
            this.yn = j;
            this.Vw = f;
            this.FB = locationListener;
        }

        void yn(Location location) {
            long currentTimeMillis = System.currentTimeMillis();
            long abs = Math.abs(currentTimeMillis - this.LW);
            if (abs < this.yn) {
                LogLocation.d("SdmProvider", "not need, interval check failed. timeDiff:" + abs);
                return;
            }
            C0110yn c0110yn = new C0110yn(location.getLatitude(), location.getLongitude());
            float yn = C0110yn.yn(this.dC, c0110yn);
            if (yn < this.Vw) {
                LogLocation.d("SdmProvider", "not need, distance check failed. distanceDiff:" + yn);
            } else {
                this.LW = currentTimeMillis;
                this.dC = c0110yn;
                this.FB.onLocationChanged(location);
            }
        }
    }

    public Vw() {
        this.yn = null;
        if (yn()) {
            this.yn = new FB();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void yn(Vw vw, Location location) {
        Iterator<yn> it = vw.Vw.iterator();
        while (it.hasNext()) {
            it.next().yn(location);
        }
    }

    private static boolean yn() {
        if (ReflectionUtils.isSupportClass("com.huawei.location.sdm.Sdm")) {
            LogLocation.i("SdmProvider", "support sdm");
            return true;
        }
        LogLocation.w("SdmProvider", "not support sdm");
        return false;
    }

    private boolean yn(LocationListener locationListener) {
        Iterator<yn> it = this.Vw.iterator();
        yn ynVar = null;
        while (it.hasNext()) {
            yn next = it.next();
            if (next.FB == locationListener) {
                ynVar = next;
            }
        }
        if (ynVar == null) {
            return false;
        }
        return this.Vw.remove(ynVar);
    }

    public void Vw(LocationListener locationListener) {
        if (!yn(locationListener)) {
            LogLocation.d("SdmProvider", "not need remove");
            return;
        }
        if (this.FB && this.Vw.isEmpty()) {
            this.yn.yn();
            this.FB = false;
        }
        LogLocation.i("SdmProvider", "remove success");
    }

    public boolean yn(long j, float f, LocationListener locationListener) {
        boolean yn2;
        FB fb = this.yn;
        if (fb == null) {
            LogLocation.d("SdmProvider", "not support sdm");
            yn2 = false;
        } else {
            yn2 = fb.yn(j, f);
        }
        if (!yn2) {
            return false;
        }
        if (yn(locationListener)) {
            LogLocation.w("SdmProvider", "duplicate request");
        }
        this.Vw.add(new yn(j, f, locationListener));
        if (!this.FB && !this.Vw.isEmpty()) {
            this.yn.yn(new com.huawei.location.gnss.sdm.yn(this));
            this.FB = true;
        }
        LogLocation.i("SdmProvider", "request success");
        return true;
    }
}
