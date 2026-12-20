package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 42\u00020\u0001:\u00014Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\n\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nJ\u0014\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010&\u001a\u00020'H\u0096\u0080\u0004J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\nHÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003J\u007f\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\n2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00065"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformPolygon;", "", "polygonId", "", "consumesTapEvents", "", "fillColor", "Lio/flutter/plugins/googlemaps/PlatformColor;", "geodesic", "points", "", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "holes", "visible", "strokeColor", "strokeWidth", "", "zIndex", "<init>", "(Ljava/lang/String;ZLio/flutter/plugins/googlemaps/PlatformColor;ZLjava/util/List;Ljava/util/List;ZLio/flutter/plugins/googlemaps/PlatformColor;JJ)V", "getPolygonId", "()Ljava/lang/String;", "getConsumesTapEvents", "()Z", "getFillColor", "()Lio/flutter/plugins/googlemaps/PlatformColor;", "getGeodesic", "getPoints", "()Ljava/util/List;", "getHoles", "getVisible", "getStrokeColor", "getStrokeWidth", "()J", "getZIndex", "toList", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformPolygon {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean consumesTapEvents;

    @NotNull
    private final PlatformColor fillColor;
    private final boolean geodesic;

    @NotNull
    private final List<List<PlatformLatLng>> holes;

    @NotNull
    private final List<PlatformLatLng> points;

    @NotNull
    private final String polygonId;

    @NotNull
    private final PlatformColor strokeColor;
    private final long strokeWidth;
    private final boolean visible;
    private final long zIndex;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformPolygon$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformPolygon;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformPolygon fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = pigeonVar_list.get(4);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>");
            Object obj5 = pigeonVar_list.get(5);
            Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>>");
            Object obj6 = pigeonVar_list.get(6);
            Intrinsics.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue3 = ((Boolean) obj6).booleanValue();
            Object obj7 = pigeonVar_list.get(7);
            Intrinsics.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor = (PlatformColor) obj7;
            Object obj8 = pigeonVar_list.get(8);
            Intrinsics.d(obj8, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj8).longValue();
            Object obj9 = pigeonVar_list.get(9);
            Intrinsics.d(obj9, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformPolygon(str, zBooleanValue, (PlatformColor) obj2, zBooleanValue2, (List) obj4, (List) obj5, zBooleanValue3, platformColor, jLongValue, ((Long) obj9).longValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformPolygon(@NotNull String polygonId, boolean z10, @NotNull PlatformColor fillColor, boolean z11, @NotNull List<PlatformLatLng> points, @NotNull List<? extends List<PlatformLatLng>> holes, boolean z12, @NotNull PlatformColor strokeColor, long j10, long j11) {
        Intrinsics.checkNotNullParameter(polygonId, "polygonId");
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(holes, "holes");
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        this.polygonId = polygonId;
        this.consumesTapEvents = z10;
        this.fillColor = fillColor;
        this.geodesic = z11;
        this.points = points;
        this.holes = holes;
        this.visible = z12;
        this.strokeColor = strokeColor;
        this.strokeWidth = j10;
        this.zIndex = j11;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPolygonId() {
        return this.polygonId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getConsumesTapEvents() {
        return this.consumesTapEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformColor getFillColor() {
        return this.fillColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    public final List<PlatformLatLng> component5() {
        return this.points;
    }

    @NotNull
    public final List<List<PlatformLatLng>> component6() {
        return this.holes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PlatformColor getStrokeColor() {
        return this.strokeColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getStrokeWidth() {
        return this.strokeWidth;
    }

    @NotNull
    public final PlatformPolygon copy(@NotNull String polygonId, boolean consumesTapEvents, @NotNull PlatformColor fillColor, boolean geodesic, @NotNull List<PlatformLatLng> points, @NotNull List<? extends List<PlatformLatLng>> holes, boolean visible, @NotNull PlatformColor strokeColor, long strokeWidth, long zIndex) {
        Intrinsics.checkNotNullParameter(polygonId, "polygonId");
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(holes, "holes");
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        return new PlatformPolygon(polygonId, consumesTapEvents, fillColor, geodesic, points, holes, visible, strokeColor, strokeWidth, zIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformPolygon.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformPolygon platformPolygon = (PlatformPolygon) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.polygonId, platformPolygon.polygonId) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumesTapEvents), Boolean.valueOf(platformPolygon.consumesTapEvents)) && messagesPigeonUtils.deepEquals(this.fillColor, platformPolygon.fillColor) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.geodesic), Boolean.valueOf(platformPolygon.geodesic)) && messagesPigeonUtils.deepEquals(this.points, platformPolygon.points) && messagesPigeonUtils.deepEquals(this.holes, platformPolygon.holes) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformPolygon.visible)) && messagesPigeonUtils.deepEquals(this.strokeColor, platformPolygon.strokeColor) && messagesPigeonUtils.deepEquals(Long.valueOf(this.strokeWidth), Long.valueOf(platformPolygon.strokeWidth)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformPolygon.zIndex));
    }

    public final boolean getConsumesTapEvents() {
        return this.consumesTapEvents;
    }

    @NotNull
    public final PlatformColor getFillColor() {
        return this.fillColor;
    }

    public final boolean getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    public final List<List<PlatformLatLng>> getHoles() {
        return this.holes;
    }

    @NotNull
    public final List<PlatformLatLng> getPoints() {
        return this.points;
    }

    @NotNull
    public final String getPolygonId() {
        return this.polygonId;
    }

    @NotNull
    public final PlatformColor getStrokeColor() {
        return this.strokeColor;
    }

    public final long getStrokeWidth() {
        return this.strokeWidth;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final long getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = PlatformPolygon.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(this.polygonId)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumesTapEvents))) * 31) + messagesPigeonUtils.deepHash(this.fillColor)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.geodesic))) * 31) + messagesPigeonUtils.deepHash(this.points)) * 31) + messagesPigeonUtils.deepHash(this.holes)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(this.strokeColor)) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.strokeWidth))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.polygonId, Boolean.valueOf(this.consumesTapEvents), this.fillColor, Boolean.valueOf(this.geodesic), this.points, this.holes, Boolean.valueOf(this.visible), this.strokeColor, Long.valueOf(this.strokeWidth), Long.valueOf(this.zIndex));
    }

    @NotNull
    public String toString() {
        return "PlatformPolygon(polygonId=" + this.polygonId + ", consumesTapEvents=" + this.consumesTapEvents + ", fillColor=" + this.fillColor + ", geodesic=" + this.geodesic + ", points=" + this.points + ", holes=" + this.holes + ", visible=" + this.visible + ", strokeColor=" + this.strokeColor + ", strokeWidth=" + this.strokeWidth + ", zIndex=" + this.zIndex + ")";
    }
}
