package io.flutter.plugins.googlemaps;

import com.medallia.digital.mobilesdk.S0;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCap;", "", S0.f24292a, "Lio/flutter/plugins/googlemaps/PlatformCapType;", "bitmapDescriptor", "Lio/flutter/plugins/googlemaps/PlatformBitmap;", "refWidth", "", "<init>", "(Lio/flutter/plugins/googlemaps/PlatformCapType;Lio/flutter/plugins/googlemaps/PlatformBitmap;Ljava/lang/Double;)V", "getType", "()Lio/flutter/plugins/googlemaps/PlatformCapType;", "getBitmapDescriptor", "()Lio/flutter/plugins/googlemaps/PlatformBitmap;", "getRefWidth", "()Ljava/lang/Double;", "Ljava/lang/Double;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "(Lio/flutter/plugins/googlemaps/PlatformCapType;Lio/flutter/plugins/googlemaps/PlatformBitmap;Ljava/lang/Double;)Lio/flutter/plugins/googlemaps/PlatformCap;", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final PlatformBitmap bitmapDescriptor;

    @Nullable
    private final Double refWidth;

    @NotNull
    private final PlatformCapType type;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCap$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCap;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCap fromList(@NotNull List<? extends Object> pigeonVar_list) {
            return new PlatformCap((PlatformCapType) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCapType"), (PlatformBitmap) pigeonVar_list.get(1), (Double) pigeonVar_list.get(2));
        }
    }

    public PlatformCap(@NotNull PlatformCapType type, @Nullable PlatformBitmap platformBitmap, @Nullable Double d10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.bitmapDescriptor = platformBitmap;
        this.refWidth = d10;
    }

    public /* synthetic */ PlatformCap(PlatformCapType platformCapType, PlatformBitmap platformBitmap, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(platformCapType, (i10 & 2) != 0 ? null : platformBitmap, (i10 & 4) != 0 ? null : d10);
    }

    public static /* synthetic */ PlatformCap copy$default(PlatformCap platformCap, PlatformCapType platformCapType, PlatformBitmap platformBitmap, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformCapType = platformCap.type;
        }
        if ((i10 & 2) != 0) {
            platformBitmap = platformCap.bitmapDescriptor;
        }
        if ((i10 & 4) != 0) {
            d10 = platformCap.refWidth;
        }
        return platformCap.copy(platformCapType, platformBitmap, d10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformCapType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformBitmap getBitmapDescriptor() {
        return this.bitmapDescriptor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getRefWidth() {
        return this.refWidth;
    }

    @NotNull
    public final PlatformCap copy(@NotNull PlatformCapType type, @Nullable PlatformBitmap bitmapDescriptor, @Nullable Double refWidth) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PlatformCap(type, bitmapDescriptor, refWidth);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCap.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformCap platformCap = (PlatformCap) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.type, platformCap.type) && messagesPigeonUtils.deepEquals(this.bitmapDescriptor, platformCap.bitmapDescriptor) && messagesPigeonUtils.deepEquals(this.refWidth, platformCap.refWidth);
    }

    @Nullable
    public final PlatformBitmap getBitmapDescriptor() {
        return this.bitmapDescriptor;
    }

    @Nullable
    public final Double getRefWidth() {
        return this.refWidth;
    }

    @NotNull
    public final PlatformCapType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = PlatformCap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((iHashCode + messagesPigeonUtils.deepHash(this.type)) * 31) + messagesPigeonUtils.deepHash(this.bitmapDescriptor)) * 31) + messagesPigeonUtils.deepHash(this.refWidth);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.type, this.bitmapDescriptor, this.refWidth);
    }

    @NotNull
    public String toString() {
        return "PlatformCap(type=" + this.type + ", bitmapDescriptor=" + this.bitmapDescriptor + ", refWidth=" + this.refWidth + ")";
    }
}
