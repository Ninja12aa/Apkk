package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformHeatmapGradient;", "", "colors", "", "Lio/flutter/plugins/googlemaps/PlatformColor;", "startPoints", "", "colorMapSize", "", "<init>", "(Ljava/util/List;Ljava/util/List;J)V", "getColors", "()Ljava/util/List;", "getStartPoints", "getColorMapSize", "()J", "toList", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformHeatmapGradient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final long colorMapSize;

    @NotNull
    private final List<PlatformColor> colors;

    @NotNull
    private final List<Double> startPoints;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformHeatmapGradient$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformHeatmapGradient;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformHeatmapGradient fromList(@NotNull List<? extends Object> pigeonVar_list) {
            List list = (List) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformColor>");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Double>");
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformHeatmapGradient(list, (List) obj, ((Long) obj2).longValue());
        }
    }

    public PlatformHeatmapGradient(@NotNull List<PlatformColor> colors, @NotNull List<Double> startPoints, long j10) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(startPoints, "startPoints");
        this.colors = colors;
        this.startPoints = startPoints;
        this.colorMapSize = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlatformHeatmapGradient copy$default(PlatformHeatmapGradient platformHeatmapGradient, List list, List list2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = platformHeatmapGradient.colors;
        }
        if ((i10 & 2) != 0) {
            list2 = platformHeatmapGradient.startPoints;
        }
        if ((i10 & 4) != 0) {
            j10 = platformHeatmapGradient.colorMapSize;
        }
        return platformHeatmapGradient.copy(list, list2, j10);
    }

    @NotNull
    public final List<PlatformColor> component1() {
        return this.colors;
    }

    @NotNull
    public final List<Double> component2() {
        return this.startPoints;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getColorMapSize() {
        return this.colorMapSize;
    }

    @NotNull
    public final PlatformHeatmapGradient copy(@NotNull List<PlatformColor> colors, @NotNull List<Double> startPoints, long colorMapSize) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(startPoints, "startPoints");
        return new PlatformHeatmapGradient(colors, startPoints, colorMapSize);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformHeatmapGradient.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformHeatmapGradient platformHeatmapGradient = (PlatformHeatmapGradient) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.colors, platformHeatmapGradient.colors) && messagesPigeonUtils.deepEquals(this.startPoints, platformHeatmapGradient.startPoints) && messagesPigeonUtils.deepEquals(Long.valueOf(this.colorMapSize), Long.valueOf(platformHeatmapGradient.colorMapSize));
    }

    public final long getColorMapSize() {
        return this.colorMapSize;
    }

    @NotNull
    public final List<PlatformColor> getColors() {
        return this.colors;
    }

    @NotNull
    public final List<Double> getStartPoints() {
        return this.startPoints;
    }

    public int hashCode() {
        int iHashCode = PlatformHeatmapGradient.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((iHashCode + messagesPigeonUtils.deepHash(this.colors)) * 31) + messagesPigeonUtils.deepHash(this.startPoints)) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.colorMapSize));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.colors, this.startPoints, Long.valueOf(this.colorMapSize));
    }

    @NotNull
    public String toString() {
        List<PlatformColor> list = this.colors;
        List<Double> list2 = this.startPoints;
        long j10 = this.colorMapSize;
        StringBuilder sb2 = new StringBuilder("PlatformHeatmapGradient(colors=");
        sb2.append(list);
        sb2.append(", startPoints=");
        sb2.append(list2);
        sb2.append(", colorMapSize=");
        return android.support.v4.media.session.c.l(sb2, j10, ")");
    }
}
