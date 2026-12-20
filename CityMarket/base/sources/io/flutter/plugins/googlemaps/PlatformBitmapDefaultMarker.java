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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u0096\u0080\u0004J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapDefaultMarker;", "", "hue", "", "<init>", "(Ljava/lang/Double;)V", "getHue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "copy", "(Ljava/lang/Double;)Lio/flutter/plugins/googlemaps/PlatformBitmapDefaultMarker;", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformBitmapDefaultMarker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Double hue;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapDefaultMarker$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformBitmapDefaultMarker;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformBitmapDefaultMarker fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            return new PlatformBitmapDefaultMarker((Double) pigeonVar_list.get(0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformBitmapDefaultMarker() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PlatformBitmapDefaultMarker(@Nullable Double d10) {
        this.hue = d10;
    }

    public /* synthetic */ PlatformBitmapDefaultMarker(Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10);
    }

    public static /* synthetic */ PlatformBitmapDefaultMarker copy$default(PlatformBitmapDefaultMarker platformBitmapDefaultMarker, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = platformBitmapDefaultMarker.hue;
        }
        return platformBitmapDefaultMarker.copy(d10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getHue() {
        return this.hue;
    }

    @NotNull
    public final PlatformBitmapDefaultMarker copy(@Nullable Double hue) {
        return new PlatformBitmapDefaultMarker(hue);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformBitmapDefaultMarker.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.hue, ((PlatformBitmapDefaultMarker) other).hue);
    }

    @Nullable
    public final Double getHue() {
        return this.hue;
    }

    public int hashCode() {
        return (PlatformBitmapDefaultMarker.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.hue);
    }

    @NotNull
    public final List<Object> toList() {
        return C2979o.c(this.hue);
    }

    @NotNull
    public String toString() {
        return "PlatformBitmapDefaultMarker(hue=" + this.hue + ")";
    }
}
