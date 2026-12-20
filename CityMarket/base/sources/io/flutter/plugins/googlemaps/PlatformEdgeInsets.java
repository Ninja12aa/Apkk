package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformEdgeInsets;", "", "top", "", "bottom", "left", "right", "<init>", "(DDDD)V", "getTop", "()D", "getBottom", "getLeft", "getRight", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformEdgeInsets {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double bottom;
    private final double left;
    private final double right;
    private final double top;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformEdgeInsets$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformEdgeInsets;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformEdgeInsets fromList(@NotNull List<? extends Object> pigeonVar_list) {
            double dDoubleValue = ((Double) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj).doubleValue();
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue3 = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformEdgeInsets(dDoubleValue, dDoubleValue2, dDoubleValue3, ((Double) obj3).doubleValue());
        }
    }

    public PlatformEdgeInsets(double d10, double d11, double d12, double d13) {
        this.top = d10;
        this.bottom = d11;
        this.left = d12;
        this.right = d13;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getRight() {
        return this.right;
    }

    @NotNull
    public final PlatformEdgeInsets copy(double top, double bottom, double left, double right) {
        return new PlatformEdgeInsets(top, bottom, left, right);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformEdgeInsets.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformEdgeInsets platformEdgeInsets = (PlatformEdgeInsets) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Double.valueOf(this.top), Double.valueOf(platformEdgeInsets.top)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.bottom), Double.valueOf(platformEdgeInsets.bottom)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.left), Double.valueOf(platformEdgeInsets.left)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.right), Double.valueOf(platformEdgeInsets.right));
    }

    public final double getBottom() {
        return this.bottom;
    }

    public final double getLeft() {
        return this.left;
    }

    public final double getRight() {
        return this.right;
    }

    public final double getTop() {
        return this.top;
    }

    public int hashCode() {
        int iHashCode = PlatformEdgeInsets.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((iHashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.top))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.bottom))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.left))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.right));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Double.valueOf(this.top), Double.valueOf(this.bottom), Double.valueOf(this.left), Double.valueOf(this.right));
    }

    @NotNull
    public String toString() {
        return "PlatformEdgeInsets(top=" + this.top + ", bottom=" + this.bottom + ", left=" + this.left + ", right=" + this.right + ")";
    }
}
