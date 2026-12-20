package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\u0014\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0080\u0004J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006'"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformTileOverlay;", "", "tileOverlayId", "", "fadeIn", "", "transparency", "", "zIndex", "", "visible", "tileSize", "<init>", "(Ljava/lang/String;ZDJZJ)V", "getTileOverlayId", "()Ljava/lang/String;", "getFadeIn", "()Z", "getTransparency", "()D", "getZIndex", "()J", "getVisible", "getTileSize", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformTileOverlay {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean fadeIn;

    @NotNull
    private final String tileOverlayId;
    private final long tileSize;
    private final double transparency;
    private final boolean visible;
    private final long zIndex;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformTileOverlay$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformTileOverlay;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformTileOverlay fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj3).longValue();
            Object obj4 = pigeonVar_list.get(4);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            Object obj5 = pigeonVar_list.get(5);
            Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformTileOverlay(str, zBooleanValue, dDoubleValue, jLongValue, zBooleanValue2, ((Long) obj5).longValue());
        }
    }

    public PlatformTileOverlay(@NotNull String tileOverlayId, boolean z10, double d10, long j10, boolean z11, long j11) {
        Intrinsics.checkNotNullParameter(tileOverlayId, "tileOverlayId");
        this.tileOverlayId = tileOverlayId;
        this.fadeIn = z10;
        this.transparency = d10;
        this.zIndex = j10;
        this.visible = z11;
        this.tileSize = j11;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTileOverlayId() {
        return this.tileOverlayId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFadeIn() {
        return this.fadeIn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTransparency() {
        return this.transparency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTileSize() {
        return this.tileSize;
    }

    @NotNull
    public final PlatformTileOverlay copy(@NotNull String tileOverlayId, boolean fadeIn, double transparency, long zIndex, boolean visible, long tileSize) {
        Intrinsics.checkNotNullParameter(tileOverlayId, "tileOverlayId");
        return new PlatformTileOverlay(tileOverlayId, fadeIn, transparency, zIndex, visible, tileSize);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformTileOverlay.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformTileOverlay platformTileOverlay = (PlatformTileOverlay) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.tileOverlayId, platformTileOverlay.tileOverlayId) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.fadeIn), Boolean.valueOf(platformTileOverlay.fadeIn)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.transparency), Double.valueOf(platformTileOverlay.transparency)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformTileOverlay.zIndex)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformTileOverlay.visible)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.tileSize), Long.valueOf(platformTileOverlay.tileSize));
    }

    public final boolean getFadeIn() {
        return this.fadeIn;
    }

    @NotNull
    public final String getTileOverlayId() {
        return this.tileOverlayId;
    }

    public final long getTileSize() {
        return this.tileSize;
    }

    public final double getTransparency() {
        return this.transparency;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final long getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = PlatformTileOverlay.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((iHashCode + messagesPigeonUtils.deepHash(this.tileOverlayId)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.fadeIn))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.transparency))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.tileSize));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.tileOverlayId, Boolean.valueOf(this.fadeIn), Double.valueOf(this.transparency), Long.valueOf(this.zIndex), Boolean.valueOf(this.visible), Long.valueOf(this.tileSize));
    }

    @NotNull
    public String toString() {
        return "PlatformTileOverlay(tileOverlayId=" + this.tileOverlayId + ", fadeIn=" + this.fadeIn + ", transparency=" + this.transparency + ", zIndex=" + this.zIndex + ", visible=" + this.visible + ", tileSize=" + this.tileSize + ")";
    }
}
