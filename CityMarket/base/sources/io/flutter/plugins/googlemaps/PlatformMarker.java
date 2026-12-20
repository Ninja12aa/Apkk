package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 F2\u00020\u0001:\u0001FB{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000101J\u0014\u00102\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u00104\u001a\u000205H\u0096\u0080\u0004J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\t\u0010;\u001a\u00020\u000bHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\u000fHÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0014HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010C\u001a\u00020\u0017HÆ\u0003J\u0097\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\n\u0010E\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006G"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMarker;", "", "alpha", "", "anchor", "Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "consumeTapEvents", "", "draggable", "flat", "icon", "Lio/flutter/plugins/googlemaps/PlatformBitmap;", "infoWindow", "Lio/flutter/plugins/googlemaps/PlatformInfoWindow;", "position", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "rotation", "visible", "zIndex", "markerId", "", "clusterManagerId", "collisionBehavior", "Lio/flutter/plugins/googlemaps/PlatformMarkerCollisionBehavior;", "<init>", "(DLio/flutter/plugins/googlemaps/PlatformDoublePair;ZZZLio/flutter/plugins/googlemaps/PlatformBitmap;Lio/flutter/plugins/googlemaps/PlatformInfoWindow;Lio/flutter/plugins/googlemaps/PlatformLatLng;DZDLjava/lang/String;Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformMarkerCollisionBehavior;)V", "getAlpha", "()D", "getAnchor", "()Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "getConsumeTapEvents", "()Z", "getDraggable", "getFlat", "getIcon", "()Lio/flutter/plugins/googlemaps/PlatformBitmap;", "getInfoWindow", "()Lio/flutter/plugins/googlemaps/PlatformInfoWindow;", "getPosition", "()Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getRotation", "getVisible", "getZIndex", "getMarkerId", "()Ljava/lang/String;", "getClusterManagerId", "getCollisionBehavior", "()Lio/flutter/plugins/googlemaps/PlatformMarkerCollisionBehavior;", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformMarker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double alpha;

    @NotNull
    private final PlatformDoublePair anchor;

    @Nullable
    private final String clusterManagerId;

    @NotNull
    private final PlatformMarkerCollisionBehavior collisionBehavior;
    private final boolean consumeTapEvents;
    private final boolean draggable;
    private final boolean flat;

    @NotNull
    private final PlatformBitmap icon;

    @NotNull
    private final PlatformInfoWindow infoWindow;

    @NotNull
    private final String markerId;

    @NotNull
    private final PlatformLatLng position;
    private final double rotation;
    private final boolean visible;
    private final double zIndex;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMarker$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformMarker;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformMarker fromList(@NotNull List<? extends Object> pigeonVar_list) {
            double dDoubleValue = ((Double) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformDoublePair");
            PlatformDoublePair platformDoublePair = (PlatformDoublePair) obj;
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = pigeonVar_list.get(4);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
            Object obj5 = pigeonVar_list.get(5);
            Intrinsics.d(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformBitmap");
            PlatformBitmap platformBitmap = (PlatformBitmap) obj5;
            Object obj6 = pigeonVar_list.get(6);
            Intrinsics.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformInfoWindow");
            PlatformInfoWindow platformInfoWindow = (PlatformInfoWindow) obj6;
            Object obj7 = pigeonVar_list.get(7);
            Intrinsics.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            PlatformLatLng platformLatLng = (PlatformLatLng) obj7;
            Object obj8 = pigeonVar_list.get(8);
            Intrinsics.d(obj8, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj8).doubleValue();
            Object obj9 = pigeonVar_list.get(9);
            Intrinsics.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue4 = ((Boolean) obj9).booleanValue();
            Object obj10 = pigeonVar_list.get(10);
            Intrinsics.d(obj10, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue3 = ((Double) obj10).doubleValue();
            Object obj11 = pigeonVar_list.get(11);
            Intrinsics.d(obj11, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj11;
            String str2 = (String) pigeonVar_list.get(12);
            Object obj12 = pigeonVar_list.get(13);
            Intrinsics.d(obj12, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMarkerCollisionBehavior");
            return new PlatformMarker(dDoubleValue, platformDoublePair, zBooleanValue, zBooleanValue2, zBooleanValue3, platformBitmap, platformInfoWindow, platformLatLng, dDoubleValue2, zBooleanValue4, dDoubleValue3, str, str2, (PlatformMarkerCollisionBehavior) obj12);
        }
    }

    public PlatformMarker(double d10, @NotNull PlatformDoublePair anchor, boolean z10, boolean z11, boolean z12, @NotNull PlatformBitmap icon, @NotNull PlatformInfoWindow infoWindow, @NotNull PlatformLatLng position, double d11, boolean z13, double d12, @NotNull String markerId, @Nullable String str, @NotNull PlatformMarkerCollisionBehavior collisionBehavior) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(infoWindow, "infoWindow");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(markerId, "markerId");
        Intrinsics.checkNotNullParameter(collisionBehavior, "collisionBehavior");
        this.alpha = d10;
        this.anchor = anchor;
        this.consumeTapEvents = z10;
        this.draggable = z11;
        this.flat = z12;
        this.icon = icon;
        this.infoWindow = infoWindow;
        this.position = position;
        this.rotation = d11;
        this.visible = z13;
        this.zIndex = d12;
        this.markerId = markerId;
        this.clusterManagerId = str;
        this.collisionBehavior = collisionBehavior;
    }

    public /* synthetic */ PlatformMarker(double d10, PlatformDoublePair platformDoublePair, boolean z10, boolean z11, boolean z12, PlatformBitmap platformBitmap, PlatformInfoWindow platformInfoWindow, PlatformLatLng platformLatLng, double d11, boolean z13, double d12, String str, String str2, PlatformMarkerCollisionBehavior platformMarkerCollisionBehavior, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, platformDoublePair, z10, z11, z12, platformBitmap, platformInfoWindow, platformLatLng, d11, z13, d12, str, (i10 & 4096) != 0 ? null : str2, platformMarkerCollisionBehavior);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getZIndex() {
        return this.zIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMarkerId() {
        return this.markerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getClusterManagerId() {
        return this.clusterManagerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final PlatformMarkerCollisionBehavior getCollisionBehavior() {
        return this.collisionBehavior;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getConsumeTapEvents() {
        return this.consumeTapEvents;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDraggable() {
        return this.draggable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getFlat() {
        return this.flat;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PlatformBitmap getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PlatformInfoWindow getInfoWindow() {
        return this.infoWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PlatformLatLng getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getRotation() {
        return this.rotation;
    }

    @NotNull
    public final PlatformMarker copy(double alpha, @NotNull PlatformDoublePair anchor, boolean consumeTapEvents, boolean draggable, boolean flat, @NotNull PlatformBitmap icon, @NotNull PlatformInfoWindow infoWindow, @NotNull PlatformLatLng position, double rotation, boolean visible, double zIndex, @NotNull String markerId, @Nullable String clusterManagerId, @NotNull PlatformMarkerCollisionBehavior collisionBehavior) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(infoWindow, "infoWindow");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(markerId, "markerId");
        Intrinsics.checkNotNullParameter(collisionBehavior, "collisionBehavior");
        return new PlatformMarker(alpha, anchor, consumeTapEvents, draggable, flat, icon, infoWindow, position, rotation, visible, zIndex, markerId, clusterManagerId, collisionBehavior);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformMarker.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformMarker platformMarker = (PlatformMarker) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Double.valueOf(this.alpha), Double.valueOf(platformMarker.alpha)) && messagesPigeonUtils.deepEquals(this.anchor, platformMarker.anchor) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumeTapEvents), Boolean.valueOf(platformMarker.consumeTapEvents)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.draggable), Boolean.valueOf(platformMarker.draggable)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.flat), Boolean.valueOf(platformMarker.flat)) && messagesPigeonUtils.deepEquals(this.icon, platformMarker.icon) && messagesPigeonUtils.deepEquals(this.infoWindow, platformMarker.infoWindow) && messagesPigeonUtils.deepEquals(this.position, platformMarker.position) && messagesPigeonUtils.deepEquals(Double.valueOf(this.rotation), Double.valueOf(platformMarker.rotation)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformMarker.visible)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zIndex), Double.valueOf(platformMarker.zIndex)) && messagesPigeonUtils.deepEquals(this.markerId, platformMarker.markerId) && messagesPigeonUtils.deepEquals(this.clusterManagerId, platformMarker.clusterManagerId) && messagesPigeonUtils.deepEquals(this.collisionBehavior, platformMarker.collisionBehavior);
    }

    public final double getAlpha() {
        return this.alpha;
    }

    @NotNull
    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    @Nullable
    public final String getClusterManagerId() {
        return this.clusterManagerId;
    }

    @NotNull
    public final PlatformMarkerCollisionBehavior getCollisionBehavior() {
        return this.collisionBehavior;
    }

    public final boolean getConsumeTapEvents() {
        return this.consumeTapEvents;
    }

    public final boolean getDraggable() {
        return this.draggable;
    }

    public final boolean getFlat() {
        return this.flat;
    }

    @NotNull
    public final PlatformBitmap getIcon() {
        return this.icon;
    }

    @NotNull
    public final PlatformInfoWindow getInfoWindow() {
        return this.infoWindow;
    }

    @NotNull
    public final String getMarkerId() {
        return this.markerId;
    }

    @NotNull
    public final PlatformLatLng getPosition() {
        return this.position;
    }

    public final double getRotation() {
        return this.rotation;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final double getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = PlatformMarker.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.alpha))) * 31) + messagesPigeonUtils.deepHash(this.anchor)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumeTapEvents))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.draggable))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.flat))) * 31) + messagesPigeonUtils.deepHash(this.icon)) * 31) + messagesPigeonUtils.deepHash(this.infoWindow)) * 31) + messagesPigeonUtils.deepHash(this.position)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.rotation))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(this.markerId)) * 31) + messagesPigeonUtils.deepHash(this.clusterManagerId)) * 31) + messagesPigeonUtils.deepHash(this.collisionBehavior);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Double.valueOf(this.alpha), this.anchor, Boolean.valueOf(this.consumeTapEvents), Boolean.valueOf(this.draggable), Boolean.valueOf(this.flat), this.icon, this.infoWindow, this.position, Double.valueOf(this.rotation), Boolean.valueOf(this.visible), Double.valueOf(this.zIndex), this.markerId, this.clusterManagerId, this.collisionBehavior);
    }

    @NotNull
    public String toString() {
        double d10 = this.alpha;
        PlatformDoublePair platformDoublePair = this.anchor;
        boolean z10 = this.consumeTapEvents;
        boolean z11 = this.draggable;
        boolean z12 = this.flat;
        PlatformBitmap platformBitmap = this.icon;
        PlatformInfoWindow platformInfoWindow = this.infoWindow;
        PlatformLatLng platformLatLng = this.position;
        double d11 = this.rotation;
        boolean z13 = this.visible;
        double d12 = this.zIndex;
        String str = this.markerId;
        String str2 = this.clusterManagerId;
        PlatformMarkerCollisionBehavior platformMarkerCollisionBehavior = this.collisionBehavior;
        StringBuilder sb2 = new StringBuilder("PlatformMarker(alpha=");
        sb2.append(d10);
        sb2.append(", anchor=");
        sb2.append(platformDoublePair);
        sb2.append(", consumeTapEvents=");
        sb2.append(z10);
        sb2.append(", draggable=");
        sb2.append(z11);
        sb2.append(", flat=");
        sb2.append(z12);
        sb2.append(", icon=");
        sb2.append(platformBitmap);
        sb2.append(", infoWindow=");
        sb2.append(platformInfoWindow);
        sb2.append(", position=");
        sb2.append(platformLatLng);
        sb2.append(", rotation=");
        sb2.append(d11);
        sb2.append(", visible=");
        sb2.append(z13);
        sb2.append(", zIndex=");
        sb2.append(d12);
        Dc.a.q(sb2, ", markerId=", str, ", clusterManagerId=", str2);
        sb2.append(", collisionBehavior=");
        sb2.append(platformMarkerCollisionBehavior);
        sb2.append(")");
        return sb2.toString();
    }
}
