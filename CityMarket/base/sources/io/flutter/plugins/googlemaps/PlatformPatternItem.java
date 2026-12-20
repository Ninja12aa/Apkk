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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformPatternItem;", "", S0.f24292a, "Lio/flutter/plugins/googlemaps/PlatformPatternItemType;", "length", "", "<init>", "(Lio/flutter/plugins/googlemaps/PlatformPatternItemType;Ljava/lang/Double;)V", "getType", "()Lio/flutter/plugins/googlemaps/PlatformPatternItemType;", "getLength", "()Ljava/lang/Double;", "Ljava/lang/Double;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "(Lio/flutter/plugins/googlemaps/PlatformPatternItemType;Ljava/lang/Double;)Lio/flutter/plugins/googlemaps/PlatformPatternItem;", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformPatternItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Double length;

    @NotNull
    private final PlatformPatternItemType type;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformPatternItem$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformPatternItem;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformPatternItem fromList(@NotNull List<? extends Object> pigeonVar_list) {
            return new PlatformPatternItem((PlatformPatternItemType) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPatternItemType"), (Double) pigeonVar_list.get(1));
        }
    }

    public PlatformPatternItem(@NotNull PlatformPatternItemType type, @Nullable Double d10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.length = d10;
    }

    public /* synthetic */ PlatformPatternItem(PlatformPatternItemType platformPatternItemType, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(platformPatternItemType, (i10 & 2) != 0 ? null : d10);
    }

    public static /* synthetic */ PlatformPatternItem copy$default(PlatformPatternItem platformPatternItem, PlatformPatternItemType platformPatternItemType, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformPatternItemType = platformPatternItem.type;
        }
        if ((i10 & 2) != 0) {
            d10 = platformPatternItem.length;
        }
        return platformPatternItem.copy(platformPatternItemType, d10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformPatternItemType getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getLength() {
        return this.length;
    }

    @NotNull
    public final PlatformPatternItem copy(@NotNull PlatformPatternItemType type, @Nullable Double length) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PlatformPatternItem(type, length);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformPatternItem.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformPatternItem platformPatternItem = (PlatformPatternItem) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.type, platformPatternItem.type) && messagesPigeonUtils.deepEquals(this.length, platformPatternItem.length);
    }

    @Nullable
    public final Double getLength() {
        return this.length;
    }

    @NotNull
    public final PlatformPatternItemType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = PlatformPatternItem.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(this.type)) * 31) + messagesPigeonUtils.deepHash(this.length);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.type, this.length);
    }

    @NotNull
    public String toString() {
        return "PlatformPatternItem(type=" + this.type + ", length=" + this.length + ")";
    }
}
