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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformTile;", "", "width", "", "height", "data", "", "<init>", "(JJ[B)V", "getWidth", "()J", "getHeight", "getData", "()[B", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformTile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final byte[] data;
    private final long height;
    private final long width;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformTile$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformTile;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformTile fromList(@NotNull List<? extends Object> pigeonVar_list) {
            long jLongValue = ((Long) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Long")).longValue();
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformTile(jLongValue, ((Long) obj).longValue(), (byte[]) pigeonVar_list.get(2));
        }
    }

    public PlatformTile(long j10, long j11, @Nullable byte[] bArr) {
        this.width = j10;
        this.height = j11;
        this.data = bArr;
    }

    public /* synthetic */ PlatformTile(long j10, long j11, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, (i10 & 4) != 0 ? null : bArr);
    }

    public static /* synthetic */ PlatformTile copy$default(PlatformTile platformTile, long j10, long j11, byte[] bArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = platformTile.width;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = platformTile.height;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            bArr = platformTile.data;
        }
        return platformTile.copy(j12, j13, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    @NotNull
    public final PlatformTile copy(long width, long height, @Nullable byte[] data) {
        return new PlatformTile(width, height, data);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformTile.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformTile platformTile = (PlatformTile) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Long.valueOf(this.width), Long.valueOf(platformTile.width)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.height), Long.valueOf(platformTile.height)) && messagesPigeonUtils.deepEquals(this.data, platformTile.data);
    }

    @Nullable
    public final byte[] getData() {
        return this.data;
    }

    public final long getHeight() {
        return this.height;
    }

    public final long getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = PlatformTile.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((iHashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.width))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.height))) * 31) + messagesPigeonUtils.deepHash(this.data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Long.valueOf(this.width), Long.valueOf(this.height), this.data);
    }

    @NotNull
    public String toString() {
        long j10 = this.width;
        long j11 = this.height;
        String string = Arrays.toString(this.data);
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "PlatformTile(width=", ", height=");
        sbM.append(j11);
        sbM.append(", data=");
        sbM.append(string);
        sbM.append(")");
        return sbM.toString();
    }
}
