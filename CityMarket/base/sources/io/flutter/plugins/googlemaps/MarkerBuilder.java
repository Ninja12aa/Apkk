package io.flutter.plugins.googlemaps;

import Q5.C1014b;
import Q5.C1015c;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
class MarkerBuilder implements MarkerOptionsSink, p056d8.b {
    private final C1014b advancedMarkerOptions;
    private final String clusterManagerId;
    private boolean consumeTapEvents;
    private final String markerId;

    @NonNull
    private final Q5.r markerOptions;

    /* JADX INFO: renamed from: io.flutter.plugins.googlemaps.MarkerBuilder$1, reason: invalid class name */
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

    public MarkerBuilder(String str, String str2, @NonNull PlatformMarkerType platformMarkerType) {
        if (AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType[platformMarkerType.ordinal()] != 1) {
            this.markerOptions = new Q5.r();
            this.advancedMarkerOptions = null;
        } else {
            C1014b c1014b = new C1014b();
            this.advancedMarkerOptions = c1014b;
            this.markerOptions = c1014b;
        }
        this.markerId = str;
        this.clusterManagerId = str2;
    }

    public Q5.r build() {
        return this.markerOptions;
    }

    public String clusterManagerId() {
        return this.clusterManagerId;
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    @Override // p056d8.b
    @NonNull
    public LatLng getPosition() {
        return this.markerOptions.f6262a;
    }

    @Override // p056d8.b
    public String getSnippet() {
        return this.markerOptions.f6264c;
    }

    @Override // p056d8.b
    public String getTitle() {
        return this.markerOptions.f6263b;
    }

    @Override // p056d8.b
    public Float getZIndex() {
        return Float.valueOf(this.markerOptions.f6275n);
    }

    public String markerId() {
        return this.markerId;
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAlpha(float f10) {
        this.markerOptions.t(f10);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAnchor(float f10, float f11) {
        this.markerOptions.v(f10, f11);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setCollisionBehavior(int i10) {
        C1014b c1014b = this.advancedMarkerOptions;
        if (c1014b != null) {
            c1014b.f6276o = i10;
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setConsumeTapEvents(boolean z10) {
        this.consumeTapEvents = z10;
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setDraggable(boolean z10) {
        this.markerOptions.x(z10);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setFlat(boolean z10) {
        this.markerOptions.y(z10);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setIcon(C1015c c1015c) {
        this.markerOptions.z(c1015c);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowAnchor(float f10, float f11) {
        this.markerOptions.A(f10, f11);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowText(String str, String str2) {
        this.markerOptions.G(str);
        this.markerOptions.F(str2);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setPosition(LatLng latLng) {
        this.markerOptions.B(latLng);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setRotation(float f10) {
        this.markerOptions.C(f10);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setVisible(boolean z10) {
        this.markerOptions.H(z10);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setZIndex(float f10) {
        this.markerOptions.I(f10);
    }

    public void update(Q5.r rVar) {
        rVar.t(this.markerOptions.f6274m);
        Q5.r rVar2 = this.markerOptions;
        rVar.v(rVar2.f6266e, rVar2.f6267f);
        rVar.x(this.markerOptions.f6268g);
        rVar.y(this.markerOptions.f6270i);
        rVar.z(this.markerOptions.f6265d);
        Q5.r rVar3 = this.markerOptions;
        rVar.A(rVar3.f6272k, rVar3.f6273l);
        rVar.G(this.markerOptions.f6263b);
        rVar.F(this.markerOptions.f6264c);
        rVar.B(this.markerOptions.f6262a);
        rVar.C(this.markerOptions.f6271j);
        rVar.H(this.markerOptions.f6269h);
        rVar.I(this.markerOptions.f6275n);
    }
}
