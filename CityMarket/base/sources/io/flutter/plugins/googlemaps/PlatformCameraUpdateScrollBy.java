package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0017"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateScrollBy;", "", "dx", "", "dy", "<init>", "(DD)V", "getDx", "()D", "getDy", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCameraUpdateScrollBy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double dx;
    private final double dy;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateScrollBy$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCameraUpdateScrollBy;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCameraUpdateScrollBy fromList(@NotNull List<? extends Object> pigeonVar_list) {
            double dDoubleValue = ((Double) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformCameraUpdateScrollBy(dDoubleValue, ((Double) obj).doubleValue());
        }
    }

    public PlatformCameraUpdateScrollBy(double d10, double d11) {
        this.dx = d10;
        this.dy = d11;
    }

    public static /* synthetic */ PlatformCameraUpdateScrollBy copy$default(PlatformCameraUpdateScrollBy platformCameraUpdateScrollBy, double d10, double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = platformCameraUpdateScrollBy.dx;
        }
        if ((i10 & 2) != 0) {
            d11 = platformCameraUpdateScrollBy.dy;
        }
        return platformCameraUpdateScrollBy.copy(d10, d11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getDx() {
        return this.dx;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDy() {
        return this.dy;
    }

    @NotNull
    public final PlatformCameraUpdateScrollBy copy(double dx, double dy) {
        return new PlatformCameraUpdateScrollBy(dx, dy);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCameraUpdateScrollBy.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformCameraUpdateScrollBy platformCameraUpdateScrollBy = (PlatformCameraUpdateScrollBy) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Double.valueOf(this.dx), Double.valueOf(platformCameraUpdateScrollBy.dx)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.dy), Double.valueOf(platformCameraUpdateScrollBy.dy));
    }

    public final double getDx() {
        return this.dx;
    }

    public final double getDy() {
        return this.dy;
    }

    public int hashCode() {
        int iHashCode = PlatformCameraUpdateScrollBy.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.dx))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.dy));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Double.valueOf(this.dx), Double.valueOf(this.dy));
    }

    @NotNull
    public String toString() {
        return "PlatformCameraUpdateScrollBy(dx=" + this.dx + ", dy=" + this.dy + ")";
    }
}
