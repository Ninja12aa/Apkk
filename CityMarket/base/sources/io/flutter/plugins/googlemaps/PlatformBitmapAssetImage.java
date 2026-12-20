package io.flutter.plugins.googlemaps;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapAssetImage;", "", Constants.NAME, "", "scale", "", "size", "Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "<init>", "(Ljava/lang/String;DLio/flutter/plugins/googlemaps/PlatformDoublePair;)V", "getName", "()Ljava/lang/String;", "getScale", "()D", "getSize", "()Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformBitmapAssetImage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String name;
    private final double scale;

    @Nullable
    private final PlatformDoublePair size;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapAssetImage$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformBitmapAssetImage;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformBitmapAssetImage fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformBitmapAssetImage(str, ((Double) obj).doubleValue(), (PlatformDoublePair) pigeonVar_list.get(2));
        }
    }

    public PlatformBitmapAssetImage(@NotNull String name, double d10, @Nullable PlatformDoublePair platformDoublePair) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.scale = d10;
        this.size = platformDoublePair;
    }

    public /* synthetic */ PlatformBitmapAssetImage(String str, double d10, PlatformDoublePair platformDoublePair, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d10, (i10 & 4) != 0 ? null : platformDoublePair);
    }

    public static /* synthetic */ PlatformBitmapAssetImage copy$default(PlatformBitmapAssetImage platformBitmapAssetImage, String str, double d10, PlatformDoublePair platformDoublePair, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = platformBitmapAssetImage.name;
        }
        if ((i10 & 2) != 0) {
            d10 = platformBitmapAssetImage.scale;
        }
        if ((i10 & 4) != 0) {
            platformDoublePair = platformBitmapAssetImage.size;
        }
        return platformBitmapAssetImage.copy(str, d10, platformDoublePair);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getScale() {
        return this.scale;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformDoublePair getSize() {
        return this.size;
    }

    @NotNull
    public final PlatformBitmapAssetImage copy(@NotNull String name, double scale, @Nullable PlatformDoublePair size) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PlatformBitmapAssetImage(name, scale, size);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformBitmapAssetImage.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformBitmapAssetImage platformBitmapAssetImage = (PlatformBitmapAssetImage) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.name, platformBitmapAssetImage.name) && messagesPigeonUtils.deepEquals(Double.valueOf(this.scale), Double.valueOf(platformBitmapAssetImage.scale)) && messagesPigeonUtils.deepEquals(this.size, platformBitmapAssetImage.size);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final double getScale() {
        return this.scale;
    }

    @Nullable
    public final PlatformDoublePair getSize() {
        return this.size;
    }

    public int hashCode() {
        int iHashCode = PlatformBitmapAssetImage.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((iHashCode + messagesPigeonUtils.deepHash(this.name)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.scale))) * 31) + messagesPigeonUtils.deepHash(this.size);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.name, Double.valueOf(this.scale), this.size);
    }

    @NotNull
    public String toString() {
        return "PlatformBitmapAssetImage(name=" + this.name + ", scale=" + this.scale + ", size=" + this.size + ")";
    }
}
