package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class PlatformBitmapBytes {
    public static final Companion Companion = new Companion(null);
    private final byte[] byteData;
    private final PlatformDoublePair size;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmapBytes fromList(List<? extends Object> list) {
            return new PlatformBitmapBytes((byte[]) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.ByteArray"), (PlatformDoublePair) list.get(1));
        }

        private Companion() {
        }
    }

    public PlatformBitmapBytes(byte[] byteData, PlatformDoublePair platformDoublePair) {
        kotlin.jvm.internal.l.f(byteData, "byteData");
        this.byteData = byteData;
        this.size = platformDoublePair;
    }

    public static /* synthetic */ PlatformBitmapBytes copy$default(PlatformBitmapBytes platformBitmapBytes, byte[] bArr, PlatformDoublePair platformDoublePair, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            bArr = platformBitmapBytes.byteData;
        }
        if ((i5 & 2) != 0) {
            platformDoublePair = platformBitmapBytes.size;
        }
        return platformBitmapBytes.copy(bArr, platformDoublePair);
    }

    public final byte[] component1() {
        return this.byteData;
    }

    public final PlatformDoublePair component2() {
        return this.size;
    }

    public final PlatformBitmapBytes copy(byte[] byteData, PlatformDoublePair platformDoublePair) {
        kotlin.jvm.internal.l.f(byteData, "byteData");
        return new PlatformBitmapBytes(byteData, platformDoublePair);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformBitmapBytes.class)) {
            if (this == obj) {
                return true;
            }
            PlatformBitmapBytes platformBitmapBytes = (PlatformBitmapBytes) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.byteData, platformBitmapBytes.byteData) && messagesPigeonUtils.deepEquals(this.size, platformBitmapBytes.size)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] getByteData() {
        return this.byteData;
    }

    public final PlatformDoublePair getSize() {
        return this.size;
    }

    public int hashCode() {
        int hashCode = PlatformBitmapBytes.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.byteData)) * 31) + messagesPigeonUtils.deepHash(this.size);
    }

    public final List<Object> toList() {
        return G4.l.f(this.byteData, this.size);
    }

    public String toString() {
        return "PlatformBitmapBytes(byteData=" + Arrays.toString(this.byteData) + ", size=" + this.size + ")";
    }

    public /* synthetic */ PlatformBitmapBytes(byte[] bArr, PlatformDoublePair platformDoublePair, int i5, kotlin.jvm.internal.f fVar) {
        this(bArr, (i5 & 2) != 0 ? null : platformDoublePair);
    }
}
