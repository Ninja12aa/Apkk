package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0017"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;", "", "northeast", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "southwest", "<init>", "(Lio/flutter/plugins/googlemaps/PlatformLatLng;Lio/flutter/plugins/googlemaps/PlatformLatLng;)V", "getNortheast", "()Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getSouthwest", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformLatLngBounds {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformLatLng northeast;

    @NotNull
    private final PlatformLatLng southwest;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformLatLngBounds$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformLatLngBounds fromList(@NotNull List<? extends Object> pigeonVar_list) {
            PlatformLatLng platformLatLng = (PlatformLatLng) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            return new PlatformLatLngBounds(platformLatLng, (PlatformLatLng) obj);
        }
    }

    public PlatformLatLngBounds(@NotNull PlatformLatLng northeast, @NotNull PlatformLatLng southwest) {
        Intrinsics.checkNotNullParameter(northeast, "northeast");
        Intrinsics.checkNotNullParameter(southwest, "southwest");
        this.northeast = northeast;
        this.southwest = southwest;
    }

    public static /* synthetic */ PlatformLatLngBounds copy$default(PlatformLatLngBounds platformLatLngBounds, PlatformLatLng platformLatLng, PlatformLatLng platformLatLng2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformLatLng = platformLatLngBounds.northeast;
        }
        if ((i10 & 2) != 0) {
            platformLatLng2 = platformLatLngBounds.southwest;
        }
        return platformLatLngBounds.copy(platformLatLng, platformLatLng2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformLatLng getNortheast() {
        return this.northeast;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformLatLng getSouthwest() {
        return this.southwest;
    }

    @NotNull
    public final PlatformLatLngBounds copy(@NotNull PlatformLatLng northeast, @NotNull PlatformLatLng southwest) {
        Intrinsics.checkNotNullParameter(northeast, "northeast");
        Intrinsics.checkNotNullParameter(southwest, "southwest");
        return new PlatformLatLngBounds(northeast, southwest);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformLatLngBounds.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformLatLngBounds platformLatLngBounds = (PlatformLatLngBounds) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.northeast, platformLatLngBounds.northeast) && messagesPigeonUtils.deepEquals(this.southwest, platformLatLngBounds.southwest);
    }

    @NotNull
    public final PlatformLatLng getNortheast() {
        return this.northeast;
    }

    @NotNull
    public final PlatformLatLng getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        int iHashCode = PlatformLatLngBounds.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(this.northeast)) * 31) + messagesPigeonUtils.deepHash(this.southwest);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.northeast, this.southwest);
    }

    @NotNull
    public String toString() {
        return "PlatformLatLngBounds(northeast=" + this.northeast + ", southwest=" + this.southwest + ")";
    }
}
