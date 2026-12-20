package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateZoomBy;", "", "amount", "", "focus", "Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "<init>", "(DLio/flutter/plugins/googlemaps/PlatformDoublePair;)V", "getAmount", "()D", "getFocus", "()Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCameraUpdateZoomBy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double amount;

    @Nullable
    private final PlatformDoublePair focus;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateZoomBy$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCameraUpdateZoomBy;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCameraUpdateZoomBy fromList(@NotNull List<? extends Object> pigeonVar_list) {
            return new PlatformCameraUpdateZoomBy(((Double) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue(), (PlatformDoublePair) pigeonVar_list.get(1));
        }
    }

    public PlatformCameraUpdateZoomBy(double d10, @Nullable PlatformDoublePair platformDoublePair) {
        this.amount = d10;
        this.focus = platformDoublePair;
    }

    public /* synthetic */ PlatformCameraUpdateZoomBy(double d10, PlatformDoublePair platformDoublePair, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, (i10 & 2) != 0 ? null : platformDoublePair);
    }

    public static /* synthetic */ PlatformCameraUpdateZoomBy copy$default(PlatformCameraUpdateZoomBy platformCameraUpdateZoomBy, double d10, PlatformDoublePair platformDoublePair, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = platformCameraUpdateZoomBy.amount;
        }
        if ((i10 & 2) != 0) {
            platformDoublePair = platformCameraUpdateZoomBy.focus;
        }
        return platformCameraUpdateZoomBy.copy(d10, platformDoublePair);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformDoublePair getFocus() {
        return this.focus;
    }

    @NotNull
    public final PlatformCameraUpdateZoomBy copy(double amount, @Nullable PlatformDoublePair focus) {
        return new PlatformCameraUpdateZoomBy(amount, focus);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCameraUpdateZoomBy.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformCameraUpdateZoomBy platformCameraUpdateZoomBy = (PlatformCameraUpdateZoomBy) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Double.valueOf(this.amount), Double.valueOf(platformCameraUpdateZoomBy.amount)) && messagesPigeonUtils.deepEquals(this.focus, platformCameraUpdateZoomBy.focus);
    }

    public final double getAmount() {
        return this.amount;
    }

    @Nullable
    public final PlatformDoublePair getFocus() {
        return this.focus;
    }

    public int hashCode() {
        int iHashCode = PlatformCameraUpdateZoomBy.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.amount))) * 31) + messagesPigeonUtils.deepHash(this.focus);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Double.valueOf(this.amount), this.focus);
    }

    @NotNull
    public String toString() {
        return "PlatformCameraUpdateZoomBy(amount=" + this.amount + ", focus=" + this.focus + ")";
    }
}
