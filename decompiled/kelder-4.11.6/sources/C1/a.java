package C1;

import B.AbstractC0020i;
import E1.o;
import X2.AbstractC0258i;
import android.location.Location;
import com.baseflow.geolocator.GeolocatorLocationService;
import io.flutter.plugin.common.EventChannel;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements o, D1.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f765S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ EventChannel.EventSink f766T;

    public /* synthetic */ a(EventChannel.EventSink eventSink, int i5) {
        this.f765S = i5;
        this.f766T = eventSink;
    }

    @Override // E1.o
    public void a(Location location) {
        EventChannel.EventSink eventSink = this.f766T;
        switch (this.f765S) {
            case 0:
                int i5 = GeolocatorLocationService.f6654c0;
                eventSink.success(AbstractC0258i.a(location));
                break;
            default:
                eventSink.success(AbstractC0258i.a(location));
                break;
        }
    }

    @Override // D1.a
    public void b(int i5) {
        EventChannel.EventSink eventSink = this.f766T;
        switch (this.f765S) {
            case 1:
                int i6 = GeolocatorLocationService.f6654c0;
                eventSink.error(AbstractC0020i.b(i5), AbstractC0020i.a(i5), null);
                break;
            default:
                eventSink.error(AbstractC0020i.b(i5), AbstractC0020i.a(i5), null);
                break;
        }
    }
}
