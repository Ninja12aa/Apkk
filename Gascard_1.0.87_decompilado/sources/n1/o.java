package n1;

import android.location.GnssStatus;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends GnssStatus.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f12142a;

    public o(p pVar) {
        this.f12142a = pVar;
    }

    @Override // android.location.GnssStatus.Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        double satelliteCount = gnssStatus.getSatelliteCount();
        p pVar = this.f12142a;
        pVar.f12149g = satelliteCount;
        pVar.f12150h = 0.0d;
        for (int i6 = 0; i6 < pVar.f12149g; i6++) {
            if (gnssStatus.usedInFix(i6)) {
                pVar.f12150h += 1.0d;
            }
        }
    }
}
