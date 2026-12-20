package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00013BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010#J\u0014\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010&\u001a\u00020'H\u0096\u0080\u0004J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003Jc\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\n\u00102\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCircle;", "", "consumeTapEvents", "", "fillColor", "Lio/flutter/plugins/googlemaps/PlatformColor;", "strokeColor", "visible", "strokeWidth", "", "zIndex", "", "center", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "radius", "circleId", "", "<init>", "(ZLio/flutter/plugins/googlemaps/PlatformColor;Lio/flutter/plugins/googlemaps/PlatformColor;ZJDLio/flutter/plugins/googlemaps/PlatformLatLng;DLjava/lang/String;)V", "getConsumeTapEvents", "()Z", "getFillColor", "()Lio/flutter/plugins/googlemaps/PlatformColor;", "getStrokeColor", "getVisible", "getStrokeWidth", "()J", "getZIndex", "()D", "getCenter", "()Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getRadius", "getCircleId", "()Ljava/lang/String;", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCircle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformLatLng center;

    @NotNull
    private final String circleId;
    private final boolean consumeTapEvents;

    @NotNull
    private final PlatformColor fillColor;
    private final double radius;

    @NotNull
    private final PlatformColor strokeColor;
    private final long strokeWidth;
    private final boolean visible;
    private final double zIndex;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCircle$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCircle;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCircle fromList(@NotNull List<? extends Object> pigeonVar_list) {
            boolean zBooleanValue = ((Boolean) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue();
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor = (PlatformColor) obj;
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor2 = (PlatformColor) obj2;
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = pigeonVar_list.get(4);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj4).longValue();
            Object obj5 = pigeonVar_list.get(5);
            Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj5).doubleValue();
            Object obj6 = pigeonVar_list.get(6);
            Intrinsics.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            PlatformLatLng platformLatLng = (PlatformLatLng) obj6;
            Object obj7 = pigeonVar_list.get(7);
            Intrinsics.d(obj7, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj7).doubleValue();
            Object obj8 = pigeonVar_list.get(8);
            Intrinsics.d(obj8, "null cannot be cast to non-null type kotlin.String");
            return new PlatformCircle(zBooleanValue, platformColor, platformColor2, zBooleanValue2, jLongValue, dDoubleValue, platformLatLng, dDoubleValue2, (String) obj8);
        }
    }

    public PlatformCircle(boolean z10, @NotNull PlatformColor fillColor, @NotNull PlatformColor strokeColor, boolean z11, long j10, double d10, @NotNull PlatformLatLng center, double d11, @NotNull String circleId) {
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(circleId, "circleId");
        this.consumeTapEvents = z10;
        this.fillColor = fillColor;
        this.strokeColor = strokeColor;
        this.visible = z11;
        this.strokeWidth = j10;
        this.zIndex = d10;
        this.center = center;
        this.radius = d11;
        this.circleId = circleId;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getConsumeTapEvents() {
        return this.consumeTapEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformColor getFillColor() {
        return this.fillColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformColor getStrokeColor() {
        return this.strokeColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getStrokeWidth() {
        return this.strokeWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getZIndex() {
        return this.zIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PlatformLatLng getCenter() {
        return this.center;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getRadius() {
        return this.radius;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCircleId() {
        return this.circleId;
    }

    @NotNull
    public final PlatformCircle copy(boolean consumeTapEvents, @NotNull PlatformColor fillColor, @NotNull PlatformColor strokeColor, boolean visible, long strokeWidth, double zIndex, @NotNull PlatformLatLng center, double radius, @NotNull String circleId) {
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(circleId, "circleId");
        return new PlatformCircle(consumeTapEvents, fillColor, strokeColor, visible, strokeWidth, zIndex, center, radius, circleId);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCircle.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformCircle platformCircle = (PlatformCircle) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumeTapEvents), Boolean.valueOf(platformCircle.consumeTapEvents)) && messagesPigeonUtils.deepEquals(this.fillColor, platformCircle.fillColor) && messagesPigeonUtils.deepEquals(this.strokeColor, platformCircle.strokeColor) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformCircle.visible)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.strokeWidth), Long.valueOf(platformCircle.strokeWidth)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zIndex), Double.valueOf(platformCircle.zIndex)) && messagesPigeonUtils.deepEquals(this.center, platformCircle.center) && messagesPigeonUtils.deepEquals(Double.valueOf(this.radius), Double.valueOf(platformCircle.radius)) && messagesPigeonUtils.deepEquals(this.circleId, platformCircle.circleId);
    }

    @NotNull
    public final PlatformLatLng getCenter() {
        return this.center;
    }

    @NotNull
    public final String getCircleId() {
        return this.circleId;
    }

    public final boolean getConsumeTapEvents() {
        return this.consumeTapEvents;
    }

    @NotNull
    public final PlatformColor getFillColor() {
        return this.fillColor;
    }

    public final double getRadius() {
        return this.radius;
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

    public final double getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = PlatformCircle.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumeTapEvents))) * 31) + messagesPigeonUtils.deepHash(this.fillColor)) * 31) + messagesPigeonUtils.deepHash(this.strokeColor)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.strokeWidth))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(this.center)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.radius))) * 31) + messagesPigeonUtils.deepHash(this.circleId);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Boolean.valueOf(this.consumeTapEvents), this.fillColor, this.strokeColor, Boolean.valueOf(this.visible), Long.valueOf(this.strokeWidth), Double.valueOf(this.zIndex), this.center, Double.valueOf(this.radius), this.circleId);
    }

    @NotNull
    public String toString() {
        boolean z10 = this.consumeTapEvents;
        PlatformColor platformColor = this.fillColor;
        PlatformColor platformColor2 = this.strokeColor;
        boolean z11 = this.visible;
        long j10 = this.strokeWidth;
        double d10 = this.zIndex;
        PlatformLatLng platformLatLng = this.center;
        double d11 = this.radius;
        String str = this.circleId;
        StringBuilder sb2 = new StringBuilder("PlatformCircle(consumeTapEvents=");
        sb2.append(z10);
        sb2.append(", fillColor=");
        sb2.append(platformColor);
        sb2.append(", strokeColor=");
        sb2.append(platformColor2);
        sb2.append(", visible=");
        sb2.append(z11);
        sb2.append(", strokeWidth=");
        sb2.append(j10);
        sb2.append(", zIndex=");
        sb2.append(d10);
        sb2.append(", center=");
        sb2.append(platformLatLng);
        sb2.append(", radius=");
        sb2.append(d11);
        return Dc.a.m(sb2, ", circleId=", str, ")");
    }
}
