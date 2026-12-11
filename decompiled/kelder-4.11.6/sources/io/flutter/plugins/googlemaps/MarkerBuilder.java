package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.model.LatLng;
import e3.C1307b;
import e3.C1308c;
import e3.p;
import x3.InterfaceC1883b;

/* loaded from: classes.dex */
class MarkerBuilder implements MarkerOptionsSink, InterfaceC1883b {
    private final C1307b advancedMarkerOptions;
    private final String clusterManagerId;
    private boolean consumeTapEvents;
    private final String markerId;
    private final p markerOptions;

    /* renamed from: io.flutter.plugins.googlemaps.MarkerBuilder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType;

        static {
            int[] iArr = new int[PlatformMarkerType.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType = iArr;
            try {
                iArr[PlatformMarkerType.ADVANCED_MARKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType[PlatformMarkerType.MARKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MarkerBuilder(String str, String str2, PlatformMarkerType platformMarkerType) {
        if (AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType[platformMarkerType.ordinal()] != 1) {
            this.markerOptions = new p();
            this.advancedMarkerOptions = null;
        } else {
            C1307b c1307b = new C1307b();
            this.advancedMarkerOptions = c1307b;
            this.markerOptions = c1307b;
        }
        this.markerId = str;
        this.clusterManagerId = str2;
    }

    public p build() {
        return this.markerOptions;
    }

    public String clusterManagerId() {
        return this.clusterManagerId;
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    @Override // x3.InterfaceC1883b
    public LatLng getPosition() {
        return this.markerOptions.f8678S;
    }

    @Override // x3.InterfaceC1883b
    public String getSnippet() {
        return this.markerOptions.f8680U;
    }

    @Override // x3.InterfaceC1883b
    public String getTitle() {
        return this.markerOptions.f8679T;
    }

    @Override // x3.InterfaceC1883b
    public Float getZIndex() {
        return Float.valueOf(this.markerOptions.f8691f0);
    }

    public String markerId() {
        return this.markerId;
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAlpha(float f6) {
        this.markerOptions.a(f6);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAnchor(float f6, float f7) {
        this.markerOptions.b(f6, f7);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setCollisionBehavior(int i5) {
        C1307b c1307b = this.advancedMarkerOptions;
        if (c1307b != null) {
            c1307b.f8692g0 = i5;
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        this.consumeTapEvents = z2;
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setDraggable(boolean z2) {
        this.markerOptions.c(z2);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setFlat(boolean z2) {
        this.markerOptions.f(z2);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setIcon(C1308c c1308c) {
        this.markerOptions.i(c1308c);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowAnchor(float f6, float f7) {
        this.markerOptions.j(f6, f7);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowText(String str, String str2) {
        this.markerOptions.q(str);
        this.markerOptions.p(str2);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setPosition(LatLng latLng) {
        this.markerOptions.l(latLng);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setRotation(float f6) {
        this.markerOptions.o(f6);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setVisible(boolean z2) {
        this.markerOptions.r(z2);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setZIndex(float f6) {
        this.markerOptions.s(f6);
    }

    public void update(p pVar) {
        pVar.a(this.markerOptions.f8690e0);
        p pVar2 = this.markerOptions;
        pVar.b(pVar2.f8682W, pVar2.f8683X);
        pVar.c(this.markerOptions.f8684Y);
        pVar.f(this.markerOptions.f8686a0);
        pVar.i(this.markerOptions.f8681V);
        p pVar3 = this.markerOptions;
        pVar.j(pVar3.f8688c0, pVar3.f8689d0);
        pVar.q(this.markerOptions.f8679T);
        pVar.p(this.markerOptions.f8680U);
        pVar.l(this.markerOptions.f8678S);
        pVar.o(this.markerOptions.f8687b0);
        pVar.r(this.markerOptions.f8685Z);
        pVar.s(this.markerOptions.f8691f0);
    }
}
