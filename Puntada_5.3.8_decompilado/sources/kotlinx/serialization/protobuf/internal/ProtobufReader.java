package kotlinx.serialization.protobuf.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class ProtobufReader {
    public int currentId;
    public int currentType;
    private final ByteArrayInput input;
    private boolean pushBack;
    private int pushBackHeader;

    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProtoIntegerType.values().length];
            try {
                iArr[ProtoIntegerType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoIntegerType.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoIntegerType.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProtobufReader(@NotNull ByteArrayInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.input = input;
        this.currentId = -1;
        this.currentType = -1;
    }

    public final boolean getEof() {
        return !this.pushBack && this.input.getAvailableBytes() == 0;
    }

    public final int readTag() {
        if (this.pushBack) {
            this.pushBack = false;
            int i = (this.currentId << 3) | this.currentType;
            int updateIdAndType = updateIdAndType(this.pushBackHeader);
            this.pushBackHeader = i;
            return updateIdAndType;
        }
        this.pushBackHeader = (this.currentId << 3) | this.currentType;
        return updateIdAndType((int) this.input.readVarint64(true));
    }

    private final int updateIdAndType(int i) {
        if (i == -1) {
            this.currentId = -1;
            this.currentType = -1;
            return -1;
        }
        int i2 = i >>> 3;
        this.currentId = i2;
        this.currentType = i & 7;
        return i2;
    }

    public final void pushBackTag() {
        this.pushBack = true;
        int i = (this.currentId << 3) | this.currentType;
        updateIdAndType(this.pushBackHeader);
        this.pushBackHeader = i;
    }

    public final void skipElement() {
        int i = this.currentType;
        if (i == 0) {
            readInt(ProtoIntegerType.DEFAULT);
            return;
        }
        if (i == 1) {
            readLong(ProtoIntegerType.FIXED);
            return;
        }
        if (i == 2) {
            readByteArray();
        } else {
            if (i == 5) {
                readInt(ProtoIntegerType.FIXED);
                return;
            }
            throw new ProtobufDecodingException("Unsupported start group or end group wire type: " + this.currentType);
        }
    }

    @NotNull
    public final ByteArrayInput objectInput() {
        if (this.currentType != 2) {
            throw new ProtobufDecodingException("Expected wire type 2, but found " + this.currentType);
        }
        return objectTaglessInput();
    }

    @NotNull
    public final byte[] readByteArray() {
        if (this.currentType != 2) {
            throw new ProtobufDecodingException("Expected wire type 2, but found " + this.currentType);
        }
        return readByteArrayNoTag();
    }

    public final double readDouble() {
        if (this.currentType != 1) {
            throw new ProtobufDecodingException("Expected wire type 1, but found " + this.currentType);
        }
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
        return Double.longBitsToDouble(readLongLittleEndian());
    }

    public final float readFloat() {
        if (this.currentType != 5) {
            throw new ProtobufDecodingException("Expected wire type 5, but found " + this.currentType);
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat(readIntLittleEndian());
    }

    @NotNull
    public final String readString() {
        if (this.currentType != 2) {
            throw new ProtobufDecodingException("Expected wire type 2, but found " + this.currentType);
        }
        int decode32$default = decode32$default(this, null, 1, null);
        checkLength(decode32$default);
        return this.input.readString(decode32$default);
    }

    @NotNull
    public final byte[] readByteArrayNoTag() {
        int decode32$default = decode32$default(this, null, 1, null);
        checkLength(decode32$default);
        return this.input.readExactNBytes(decode32$default);
    }

    @NotNull
    public final ByteArrayInput objectTaglessInput() {
        int decode32$default = decode32$default(this, null, 1, null);
        checkLength(decode32$default);
        return this.input.slice(decode32$default);
    }

    public final int readInt(@NotNull ProtoIntegerType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        int i = format == ProtoIntegerType.FIXED ? 5 : 0;
        if (this.currentType != i) {
            throw new ProtobufDecodingException("Expected wire type " + i + ", but found " + this.currentType);
        }
        return decode32(format);
    }

    public final int readInt32NoTag() {
        return decode32$default(this, null, 1, null);
    }

    public final long readLong(@NotNull ProtoIntegerType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        int i = format == ProtoIntegerType.FIXED ? 1 : 0;
        if (this.currentType != i) {
            throw new ProtobufDecodingException("Expected wire type " + i + ", but found " + this.currentType);
        }
        return decode64(format);
    }

    public final long readLongNoTag() {
        return decode64(ProtoIntegerType.DEFAULT);
    }

    public final float readFloatNoTag() {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat(readIntLittleEndian());
    }

    private final int readIntLittleEndian() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i |= (this.input.read() & 255) << (i2 * 8);
        }
        return i;
    }

    private final long readLongLittleEndian() {
        long j = 0;
        for (int i = 0; i < 8; i++) {
            j |= (this.input.read() & 255) << (i * 8);
        }
        return j;
    }

    public final double readDoubleNoTag() {
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
        return Double.longBitsToDouble(readLongLittleEndian());
    }

    @NotNull
    public final String readStringNoTag() {
        int decode32$default = decode32$default(this, null, 1, null);
        checkLength(decode32$default);
        return this.input.readString(decode32$default);
    }

    private final void checkLength(int i) {
        if (i >= 0) {
            return;
        }
        throw new ProtobufDecodingException("Unexpected negative length: " + i);
    }

    private final int decode32(ProtoIntegerType protoIntegerType) {
        int i = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
        if (i == 1) {
            return (int) this.input.readVarint64(false);
        }
        if (i == 2) {
            return decodeSignedVarintInt(this.input);
        }
        if (i == 3) {
            return readIntLittleEndian();
        }
        throw new NoWhenBranchMatchedException();
    }

    static /* synthetic */ int decode32$default(ProtobufReader protobufReader, ProtoIntegerType protoIntegerType, int i, Object obj) {
        if ((i & 1) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        return protobufReader.decode32(protoIntegerType);
    }

    private final long decode64(ProtoIntegerType protoIntegerType) {
        int i = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
        if (i == 1) {
            return this.input.readVarint64(false);
        }
        if (i == 2) {
            return decodeSignedVarintLong(this.input);
        }
        if (i == 3) {
            return readLongLittleEndian();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int decodeSignedVarintInt(ByteArrayInput byteArrayInput) {
        int readVarint32 = byteArrayInput.readVarint32();
        return (readVarint32 & Integer.MIN_VALUE) ^ ((((readVarint32 << 31) >> 31) ^ readVarint32) >> 1);
    }

    private final long decodeSignedVarintLong(ByteArrayInput byteArrayInput) {
        long readVarint64 = byteArrayInput.readVarint64(false);
        return (readVarint64 & Long.MIN_VALUE) ^ ((((readVarint64 << 63) >> 63) ^ readVarint64) >> 1);
    }
}
