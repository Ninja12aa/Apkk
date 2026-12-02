package l1;

import H.O;
import android.location.Location;
import com.baseflow.geolocator.GeolocatorLocationService;
import g5.C1013g;
import m1.EnumC1396b;
import m1.InterfaceC1395a;
import n1.q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1380a implements q, InterfaceC1395a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11471H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1013g f11472L;

    public /* synthetic */ C1380a(C1013g c1013g, int i6) {
        this.f11471H = i6;
        this.f11472L = c1013g;
    }

    @Override // n1.q
    public void a(Location location) {
        int i6 = this.f11471H;
        C1013g c1013g = this.f11472L;
        switch (i6) {
            case 0:
                int i7 = GeolocatorLocationService.f6447d0;
                c1013g.b(O.n(location));
                return;
            default:
                c1013g.b(O.n(location));
                return;
        }
    }

    @Override // m1.InterfaceC1395a
    public void b(EnumC1396b enumC1396b) {
        int i6 = this.f11471H;
        C1013g c1013g = this.f11472L;
        switch (i6) {
            case 1:
                int i7 = GeolocatorLocationService.f6447d0;
                c1013g.a(enumC1396b.toString(), enumC1396b.a());
                return;
            default:
                c1013g.a(enumC1396b.toString(), enumC1396b.a());
                return;
        }
    }
}
