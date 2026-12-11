package E1;

import android.location.GnssStatus;

/* loaded from: classes.dex */
public final class m extends GnssStatus.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f1299a;

    public m(n nVar) {
        this.f1299a = nVar;
    }

    @Override // android.location.GnssStatus.Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        double satelliteCount = gnssStatus.getSatelliteCount();
        n nVar = this.f1299a;
        nVar.f1306g = satelliteCount;
        nVar.f1307h = 0.0d;
        for (int i5 = 0; i5 < nVar.f1306g; i5++) {
            if (gnssStatus.usedInFix(i5)) {
                nVar.f1307h += 1.0d;
            }
        }
    }
}
