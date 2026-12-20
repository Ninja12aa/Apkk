package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateNewCameraPosition;", "", "cameraPosition", "Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "<init>", "(Lio/flutter/plugins/googlemaps/PlatformCameraPosition;)V", "getCameraPosition", "()Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCameraUpdateNewCameraPosition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformCameraPosition cameraPosition;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateNewCameraPosition$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCameraUpdateNewCameraPosition;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCameraUpdateNewCameraPosition fromList(@NotNull List<? extends Object> pigeonVar_list) {
            return new PlatformCameraUpdateNewCameraPosition((PlatformCameraPosition) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraPosition"));
        }
    }

    public PlatformCameraUpdateNewCameraPosition(@NotNull PlatformCameraPosition cameraPosition) {
        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
        this.cameraPosition = cameraPosition;
    }

    public static /* synthetic */ PlatformCameraUpdateNewCameraPosition copy$default(PlatformCameraUpdateNewCameraPosition platformCameraUpdateNewCameraPosition, PlatformCameraPosition platformCameraPosition, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformCameraPosition = platformCameraUpdateNewCameraPosition.cameraPosition;
        }
        return platformCameraUpdateNewCameraPosition.copy(platformCameraPosition);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformCameraPosition getCameraPosition() {
        return this.cameraPosition;
    }

    @NotNull
    public final PlatformCameraUpdateNewCameraPosition copy(@NotNull PlatformCameraPosition cameraPosition) {
        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
        return new PlatformCameraUpdateNewCameraPosition(cameraPosition);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCameraUpdateNewCameraPosition.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.cameraPosition, ((PlatformCameraUpdateNewCameraPosition) other).cameraPosition);
    }

    @NotNull
    public final PlatformCameraPosition getCameraPosition() {
        return this.cameraPosition;
    }

    public int hashCode() {
        return (PlatformCameraUpdateNewCameraPosition.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.cameraPosition);
    }

    @NotNull
    public final List<Object> toList() {
        return C2979o.c(this.cameraPosition);
    }

    @NotNull
    public String toString() {
        return "PlatformCameraUpdateNewCameraPosition(cameraPosition=" + this.cameraPosition + ")";
    }
}
