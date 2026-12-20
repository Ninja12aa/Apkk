package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapBytes;", "", "byteData", "", "size", "Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "<init>", "([BLio/flutter/plugins/googlemaps/PlatformDoublePair;)V", "getByteData", "()[B", "getSize", "()Lio/flutter/plugins/googlemaps/PlatformDoublePair;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformBitmapBytes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final byte[] byteData;

    @Nullable
    private final PlatformDoublePair size;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapBytes$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformBitmapBytes;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformBitmapBytes fromList(@NotNull List<? extends Object> pigeonVar_list) {
            return new PlatformBitmapBytes((byte[]) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.ByteArray"), (PlatformDoublePair) pigeonVar_list.get(1));
        }
    }

    public PlatformBitmapBytes(@NotNull byte[] byteData, @Nullable PlatformDoublePair platformDoublePair) {
        Intrinsics.checkNotNullParameter(byteData, "byteData");
        this.byteData = byteData;
        this.size = platformDoublePair;
    }

    public /* synthetic */ PlatformBitmapBytes(byte[] bArr, PlatformDoublePair platformDoublePair, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i10 & 2) != 0 ? null : platformDoublePair);
    }

    public static /* synthetic */ PlatformBitmapBytes copy$default(PlatformBitmapBytes platformBitmapBytes, byte[] bArr, PlatformDoublePair platformDoublePair, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bArr = platformBitmapBytes.byteData;
        }
        if ((i10 & 2) != 0) {
            platformDoublePair = platformBitmapBytes.size;
        }
        return platformBitmapBytes.copy(bArr, platformDoublePair);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getByteData() {
        return this.byteData;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformDoublePair getSize() {
        return this.size;
    }

    @NotNull
    public final PlatformBitmapBytes copy(@NotNull byte[] byteData, @Nullable PlatformDoublePair size) {
        Intrinsics.checkNotNullParameter(byteData, "byteData");
        return new PlatformBitmapBytes(byteData, size);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformBitmapBytes.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformBitmapBytes platformBitmapBytes = (PlatformBitmapBytes) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.byteData, platformBitmapBytes.byteData) && messagesPigeonUtils.deepEquals(this.size, platformBitmapBytes.size);
    }

    @NotNull
    public final byte[] getByteData() {
        return this.byteData;
    }

    @Nullable
    public final PlatformDoublePair getSize() {
        return this.size;
    }

    public int hashCode() {
        int iHashCode = PlatformBitmapBytes.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(this.byteData)) * 31) + messagesPigeonUtils.deepHash(this.size);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.byteData, this.size);
    }

    @NotNull
    public String toString() {
        return "PlatformBitmapBytes(byteData=" + Arrays.toString(this.byteData) + ", size=" + this.size + ")";
    }
}
