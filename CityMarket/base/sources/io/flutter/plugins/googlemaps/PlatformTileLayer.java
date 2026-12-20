package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001e"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformTileLayer;", "", "visible", "", "fadeIn", "transparency", "", "zIndex", "<init>", "(ZZDD)V", "getVisible", "()Z", "getFadeIn", "getTransparency", "()D", "getZIndex", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformTileLayer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean fadeIn;
    private final double transparency;
    private final boolean visible;
    private final double zIndex;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformTileLayer$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformTileLayer;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformTileLayer fromList(@NotNull List<? extends Object> pigeonVar_list) {
            boolean zBooleanValue = ((Boolean) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue();
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformTileLayer(zBooleanValue, zBooleanValue2, dDoubleValue, ((Double) obj3).doubleValue());
        }
    }

    public PlatformTileLayer(boolean z10, boolean z11, double d10, double d11) {
        this.visible = z10;
        this.fadeIn = z11;
        this.transparency = d10;
        this.zIndex = d11;
    }

    public static /* synthetic */ PlatformTileLayer copy$default(PlatformTileLayer platformTileLayer, boolean z10, boolean z11, double d10, double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = platformTileLayer.visible;
        }
        if ((i10 & 2) != 0) {
            z11 = platformTileLayer.fadeIn;
        }
        boolean z12 = z11;
        if ((i10 & 4) != 0) {
            d10 = platformTileLayer.transparency;
        }
        double d12 = d10;
        if ((i10 & 8) != 0) {
            d11 = platformTileLayer.zIndex;
        }
        return platformTileLayer.copy(z10, z12, d12, d11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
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
    public final double getZIndex() {
        return this.zIndex;
    }

    @NotNull
    public final PlatformTileLayer copy(boolean visible, boolean fadeIn, double transparency, double zIndex) {
        return new PlatformTileLayer(visible, fadeIn, transparency, zIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformTileLayer.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformTileLayer platformTileLayer = (PlatformTileLayer) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformTileLayer.visible)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.fadeIn), Boolean.valueOf(platformTileLayer.fadeIn)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.transparency), Double.valueOf(platformTileLayer.transparency)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zIndex), Double.valueOf(platformTileLayer.zIndex));
    }

    public final boolean getFadeIn() {
        return this.fadeIn;
    }

    public final double getTransparency() {
        return this.transparency;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final double getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = PlatformTileLayer.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((iHashCode + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.fadeIn))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.transparency))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zIndex));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Boolean.valueOf(this.visible), Boolean.valueOf(this.fadeIn), Double.valueOf(this.transparency), Double.valueOf(this.zIndex));
    }

    @NotNull
    public String toString() {
        return "PlatformTileLayer(visible=" + this.visible + ", fadeIn=" + this.fadeIn + ", transparency=" + this.transparency + ", zIndex=" + this.zIndex + ")";
    }
}
