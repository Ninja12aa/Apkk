package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class PlatformTile {
    public static final Companion Companion = new Companion(null);
    private final byte[] data;
    private final long height;
    private final long width;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformTile fromList(List<? extends Object> list) {
            long longValue = ((Long) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Long")).longValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformTile(longValue, ((Long) obj).longValue(), (byte[]) list.get(2));
        }

        private Companion() {
        }
    }

    public PlatformTile(long j, long j6, byte[] bArr) {
        this.width = j;
        this.height = j6;
        this.data = bArr;
    }

    public static /* synthetic */ PlatformTile copy$default(PlatformTile platformTile, long j, long j6, byte[] bArr, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j = platformTile.width;
        }
        long j7 = j;
        if ((i5 & 2) != 0) {
            j6 = platformTile.height;
        }
        long j8 = j6;
        if ((i5 & 4) != 0) {
            bArr = platformTile.data;
        }
        return platformTile.copy(j7, j8, bArr);
    }

    public final long component1() {
        return this.width;
    }

    public final long component2() {
        return this.height;
    }

    public final byte[] component3() {
        return this.data;
    }

    public final PlatformTile copy(long j, long j6, byte[] bArr) {
        return new PlatformTile(j, j6, bArr);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformTile.class)) {
            if (this == obj) {
                return true;
            }
            PlatformTile platformTile = (PlatformTile) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Long.valueOf(this.width), Long.valueOf(platformTile.width)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.height), Long.valueOf(platformTile.height)) && messagesPigeonUtils.deepEquals(this.data, platformTile.data)) {
                return true;
            }
        }
        return false;
    }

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
        int hashCode = PlatformTile.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.width))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.height))) * 31) + messagesPigeonUtils.deepHash(this.data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Object> toList() {
        return G4.l.f(Long.valueOf(this.width), Long.valueOf(this.height), this.data);
    }

    public String toString() {
        return "PlatformTile(width=" + this.width + ", height=" + this.height + ", data=" + Arrays.toString(this.data) + ")";
    }

    public /* synthetic */ PlatformTile(long j, long j6, byte[] bArr, int i5, kotlin.jvm.internal.f fVar) {
        this(j, j6, (i5 & 4) != 0 ? null : bArr);
    }
}
