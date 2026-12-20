package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0001CB{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010/J\u0014\u00100\u001a\u00020\u00142\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u00102\u001a\u000203H\u0096\u0080\u0004J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010:\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010;\u001a\u00020\u000bHÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\t\u0010=\u001a\u00020\u0012HÆ\u0003J\t\u0010>\u001a\u00020\u0014HÆ\u0003J\t\u0010?\u001a\u00020\u0014HÆ\u0003J\u0090\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u0010AJ\n\u0010B\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,¨\u0006D"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformGroundOverlay;", "", "groundOverlayId", "", "image", "Lio/flutter/plugins/googlemaps/PlatformBitmap;", "position", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "bounds", "Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;", "width", "", "height", "anchor", "Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "transparency", "bearing", "zIndex", "", "visible", "", "clickable", "<init>", "(Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformBitmap;Lio/flutter/plugins/googlemaps/PlatformLatLng;Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;Ljava/lang/Double;Ljava/lang/Double;Lio/flutter/plugins/googlemaps/PlatformDoublePair;DDJZZ)V", "getGroundOverlayId", "()Ljava/lang/String;", "getImage", "()Lio/flutter/plugins/googlemaps/PlatformBitmap;", "getPosition", "()Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getBounds", "()Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;", "getWidth", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getHeight", "getAnchor", "()Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "getTransparency", "()D", "getBearing", "getZIndex", "()J", "getVisible", "()Z", "getClickable", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformBitmap;Lio/flutter/plugins/googlemaps/PlatformLatLng;Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;Ljava/lang/Double;Ljava/lang/Double;Lio/flutter/plugins/googlemaps/PlatformDoublePair;DDJZZ)Lio/flutter/plugins/googlemaps/PlatformGroundOverlay;", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformGroundOverlay {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final PlatformDoublePair anchor;
    private final double bearing;

    @Nullable
    private final PlatformLatLngBounds bounds;
    private final boolean clickable;

    @NotNull
    private final String groundOverlayId;

    @Nullable
    private final Double height;

    @NotNull
    private final PlatformBitmap image;

    @Nullable
    private final PlatformLatLng position;
    private final double transparency;
    private final boolean visible;

    @Nullable
    private final Double width;
    private final long zIndex;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformGroundOverlay$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformGroundOverlay;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformGroundOverlay fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformBitmap");
            PlatformBitmap platformBitmap = (PlatformBitmap) obj;
            PlatformLatLng platformLatLng = (PlatformLatLng) pigeonVar_list.get(2);
            PlatformLatLngBounds platformLatLngBounds = (PlatformLatLngBounds) pigeonVar_list.get(3);
            Double d10 = (Double) pigeonVar_list.get(4);
            Double d11 = (Double) pigeonVar_list.get(5);
            PlatformDoublePair platformDoublePair = (PlatformDoublePair) pigeonVar_list.get(6);
            Object obj2 = pigeonVar_list.get(7);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(8);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj3).doubleValue();
            Object obj4 = pigeonVar_list.get(9);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj4).longValue();
            Object obj5 = pigeonVar_list.get(10);
            Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            Object obj6 = pigeonVar_list.get(11);
            Intrinsics.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
            return new PlatformGroundOverlay(str, platformBitmap, platformLatLng, platformLatLngBounds, d10, d11, platformDoublePair, dDoubleValue, dDoubleValue2, jLongValue, zBooleanValue, ((Boolean) obj6).booleanValue());
        }
    }

    public PlatformGroundOverlay(@NotNull String groundOverlayId, @NotNull PlatformBitmap image, @Nullable PlatformLatLng platformLatLng, @Nullable PlatformLatLngBounds platformLatLngBounds, @Nullable Double d10, @Nullable Double d11, @Nullable PlatformDoublePair platformDoublePair, double d12, double d13, long j10, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(groundOverlayId, "groundOverlayId");
        Intrinsics.checkNotNullParameter(image, "image");
        this.groundOverlayId = groundOverlayId;
        this.image = image;
        this.position = platformLatLng;
        this.bounds = platformLatLngBounds;
        this.width = d10;
        this.height = d11;
        this.anchor = platformDoublePair;
        this.transparency = d12;
        this.bearing = d13;
        this.zIndex = j10;
        this.visible = z10;
        this.clickable = z11;
    }

    public /* synthetic */ PlatformGroundOverlay(String str, PlatformBitmap platformBitmap, PlatformLatLng platformLatLng, PlatformLatLngBounds platformLatLngBounds, Double d10, Double d11, PlatformDoublePair platformDoublePair, double d12, double d13, long j10, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, platformBitmap, (i10 & 4) != 0 ? null : platformLatLng, (i10 & 8) != 0 ? null : platformLatLngBounds, (i10 & 16) != 0 ? null : d10, (i10 & 32) != 0 ? null : d11, (i10 & 64) != 0 ? null : platformDoublePair, d12, d13, j10, z10, z11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroundOverlayId() {
        return this.groundOverlayId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformBitmap getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformLatLng getPosition() {
        return this.position;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getWidth() {
        return this.width;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getTransparency() {
        return this.transparency;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getBearing() {
        return this.bearing;
    }

    @NotNull
    public final PlatformGroundOverlay copy(@NotNull String groundOverlayId, @NotNull PlatformBitmap image, @Nullable PlatformLatLng position, @Nullable PlatformLatLngBounds bounds, @Nullable Double width, @Nullable Double height, @Nullable PlatformDoublePair anchor, double transparency, double bearing, long zIndex, boolean visible, boolean clickable) {
        Intrinsics.checkNotNullParameter(groundOverlayId, "groundOverlayId");
        Intrinsics.checkNotNullParameter(image, "image");
        return new PlatformGroundOverlay(groundOverlayId, image, position, bounds, width, height, anchor, transparency, bearing, zIndex, visible, clickable);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformGroundOverlay.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformGroundOverlay platformGroundOverlay = (PlatformGroundOverlay) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.groundOverlayId, platformGroundOverlay.groundOverlayId) && messagesPigeonUtils.deepEquals(this.image, platformGroundOverlay.image) && messagesPigeonUtils.deepEquals(this.position, platformGroundOverlay.position) && messagesPigeonUtils.deepEquals(this.bounds, platformGroundOverlay.bounds) && messagesPigeonUtils.deepEquals(this.width, platformGroundOverlay.width) && messagesPigeonUtils.deepEquals(this.height, platformGroundOverlay.height) && messagesPigeonUtils.deepEquals(this.anchor, platformGroundOverlay.anchor) && messagesPigeonUtils.deepEquals(Double.valueOf(this.transparency), Double.valueOf(platformGroundOverlay.transparency)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.bearing), Double.valueOf(platformGroundOverlay.bearing)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformGroundOverlay.zIndex)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformGroundOverlay.visible)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.clickable), Boolean.valueOf(platformGroundOverlay.clickable));
    }

    @Nullable
    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    public final double getBearing() {
        return this.bearing;
    }

    @Nullable
    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    @NotNull
    public final String getGroundOverlayId() {
        return this.groundOverlayId;
    }

    @Nullable
    public final Double getHeight() {
        return this.height;
    }

    @NotNull
    public final PlatformBitmap getImage() {
        return this.image;
    }

    @Nullable
    public final PlatformLatLng getPosition() {
        return this.position;
    }

    public final double getTransparency() {
        return this.transparency;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    @Nullable
    public final Double getWidth() {
        return this.width;
    }

    public final long getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = PlatformGroundOverlay.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(this.groundOverlayId)) * 31) + messagesPigeonUtils.deepHash(this.image)) * 31) + messagesPigeonUtils.deepHash(this.position)) * 31) + messagesPigeonUtils.deepHash(this.bounds)) * 31) + messagesPigeonUtils.deepHash(this.width)) * 31) + messagesPigeonUtils.deepHash(this.height)) * 31) + messagesPigeonUtils.deepHash(this.anchor)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.transparency))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.bearing))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.clickable));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.groundOverlayId, this.image, this.position, this.bounds, this.width, this.height, this.anchor, Double.valueOf(this.transparency), Double.valueOf(this.bearing), Long.valueOf(this.zIndex), Boolean.valueOf(this.visible), Boolean.valueOf(this.clickable));
    }

    @NotNull
    public String toString() {
        return "PlatformGroundOverlay(groundOverlayId=" + this.groundOverlayId + ", image=" + this.image + ", position=" + this.position + ", bounds=" + this.bounds + ", width=" + this.width + ", height=" + this.height + ", anchor=" + this.anchor + ", transparency=" + this.transparency + ", bearing=" + this.bearing + ", zIndex=" + this.zIndex + ", visible=" + this.visible + ", clickable=" + this.clickable + ")";
    }
}
