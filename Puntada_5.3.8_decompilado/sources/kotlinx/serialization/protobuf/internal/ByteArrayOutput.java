package kotlinx.serialization.protobuf.internal;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class ByteArrayOutput {
    private static final Companion Companion = new Companion(null);
    private static final int[] VAR_INT_LENGTHS;
    private byte[] array = new byte[32];
    private int position;

    /* loaded from: classes2.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        int[] iArr = new int[65];
        for (int i = 0; i < 65; i++) {
            iArr[i] = (63 - i) / 7;
        }
        VAR_INT_LENGTHS = iArr;
    }

    private final void ensureCapacity(int i) {
        int i2 = this.position;
        if (i2 + i <= this.array.length) {
            return;
        }
        byte[] bArr = new byte[Integer.highestOneBit(i2 + i) << 1];
        ArraysKt.copyInto$default(this.array, bArr, 0, 0, 0, 14, (Object) null);
        this.array = bArr;
    }

    public final int size() {
        return this.position;
    }

    @NotNull
    public final byte[] toByteArray() {
        int i = this.position;
        byte[] bArr = new byte[i];
        ArraysKt.copyInto$default(this.array, bArr, 0, 0, i, 2, (Object) null);
        return bArr;
    }

    public final void write(@NotNull byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int length = buffer.length;
        if (length == 0) {
            return;
        }
        ensureCapacity(length);
        ArraysKt.copyInto(buffer, this.array, this.position, 0, length);
        this.position += length;
    }

    public final void write(@NotNull ByteArrayOutput output) {
        Intrinsics.checkNotNullParameter(output, "output");
        int size = output.size();
        ensureCapacity(size);
        ArraysKt.copyInto(output.array, this.array, this.position, 0, size);
        this.position += size;
    }

    public final void writeInt(int i) {
        ensureCapacity(4);
        for (int i2 = 3; -1 < i2; i2--) {
            byte[] bArr = this.array;
            int i3 = this.position;
            this.position = i3 + 1;
            bArr[i3] = (byte) (i >> (i2 * 8));
        }
    }

    public final void writeLong(long j) {
        ensureCapacity(8);
        for (int i = 7; -1 < i; i--) {
            byte[] bArr = this.array;
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) (j >> (i * 8));
        }
    }

    public final void encodeVarint32(int i) {
        ensureCapacity(5);
        if ((i & (-128)) == 0) {
            byte[] bArr = this.array;
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) i;
            return;
        }
        long j = i;
        encodeVarint(j, varIntLength(j));
    }

    public final void encodeVarint64(long j) {
        int varIntLength = varIntLength(j);
        ensureCapacity(varIntLength + 1);
        encodeVarint(j, varIntLength);
    }

    private final void encodeVarint(long j, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.array[this.position + i2] = (byte) ((127 & j) | 128);
            j >>>= 7;
        }
        byte[] bArr = this.array;
        int i3 = this.position;
        bArr[i3 + i] = (byte) j;
        this.position = i3 + i + 1;
    }

    private final int varIntLength(long j) {
        return VAR_INT_LENGTHS[Long.numberOfLeadingZeros(j)];
    }
}
