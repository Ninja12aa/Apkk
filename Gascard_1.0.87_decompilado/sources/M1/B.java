package M1;

import o0.C1492b;
import u1.C1777l;
import u1.C1778m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1988H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1778m f1989L;

    public /* synthetic */ B(C1778m c1778m) {
        this.f1989L = c1778m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1988H) {
            case 0:
                this.f1989L.getClass();
                return;
            default:
                this.f1989L.getClass();
                C0150w.a(new C1492b(25), EnumC0147t.AAM);
                C0150w.a(new C1777l(8), EnumC0147t.RestrictiveDataFiltering);
                C0150w.a(new C1777l(9), EnumC0147t.PrivacyProtection);
                C0150w.a(new C1777l(10), EnumC0147t.EventDeactivation);
                C0150w.a(new C1492b(26), EnumC0147t.BannedParamFiltering);
                C0150w.a(new C1492b(27), EnumC0147t.IapLogging);
                C0150w.a(new C1492b(28), EnumC0147t.StdParamEnforcement);
                C0150w.a(new C1492b(29), EnumC0147t.ProtectedMode);
                C0150w.a(new C1777l(0), EnumC0147t.MACARuleMatching);
                C0150w.a(new C1777l(1), EnumC0147t.BlocklistEvents);
                C0150w.a(new C1777l(2), EnumC0147t.FilterRedactedEvents);
                C0150w.a(new C1777l(3), EnumC0147t.FilterSensitiveParams);
                C0150w.a(new C1777l(4), EnumC0147t.CloudBridge);
                C0150w.a(new C1777l(5), EnumC0147t.GPSARATriggers);
                C0150w.a(new C1777l(6), EnumC0147t.GPSPACAProcessing);
                C0150w.a(new C1777l(7), EnumC0147t.GPSTopicsObservation);
                return;
        }
    }

    public /* synthetic */ B(C1778m c1778m, A a6) {
        this.f1989L = c1778m;
    }
}
