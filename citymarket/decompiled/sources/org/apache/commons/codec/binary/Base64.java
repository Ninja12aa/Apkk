package org.apache.commons.codec.binary;

import com.google.android.gms.common.api.Api;
import com.google.common.base.Ascii;
import com.medallia.digital.mobilesdk.j3;
import java.math.BigInteger;
import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class Base64 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 6;
    private static final int BYTES_PER_ENCODED_BLOCK = 4;
    private static final int BYTES_PER_UNENCODED_BLOCK = 3;
    private static final int MASK_6BITS = 63;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;
    static final byte[] CHUNK_SEPARATOR = {Ascii.CR, 10};
    private static final byte[] STANDARD_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] URL_SAFE_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, 63, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    public Base64() {
        this(0);
    }

    public static byte[] decodeBase64(String str) {
        return new Base64().decode(str);
    }

    public static BigInteger decodeInteger(byte[] bArr) {
        return new BigInteger(1, decodeBase64(bArr));
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public static byte[] encodeBase64Chunked(byte[] bArr) {
        return encodeBase64(bArr, true);
    }

    public static String encodeBase64String(byte[] bArr) {
        return StringUtils.newStringUsAscii(encodeBase64(bArr, false));
    }

    public static byte[] encodeBase64URLSafe(byte[] bArr) {
        return encodeBase64(bArr, false, true);
    }

    public static String encodeBase64URLSafeString(byte[] bArr) {
        return StringUtils.newStringUsAscii(encodeBase64(bArr, false, true));
    }

    public static byte[] encodeInteger(BigInteger bigInteger) {
        if (bigInteger != null) {
            return encodeBase64(toIntegerBytes(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    @Deprecated
    public static boolean isArrayByteBase64(byte[] bArr) {
        return isBase64(bArr);
    }

    public static boolean isBase64(byte b10) {
        if (b10 != 61) {
            if (b10 >= 0) {
                byte[] bArr = DECODE_TABLE;
                if (b10 >= bArr.length || bArr[b10] == -1) {
                }
            }
            return false;
        }
        return true;
    }

    static byte[] toIntegerBytes(BigInteger bigInteger) {
        int bitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i10 = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == bitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i10 = 0;
        }
        int i11 = bitLength / 8;
        int i12 = i11 - length;
        byte[] bArr = new byte[i11];
        System.arraycopy(byteArray, i10, bArr, i12, length);
        return bArr;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    void decode(byte[] bArr, int i10, int i11, BaseNCodec.Context context) {
        byte b10;
        if (context.eof) {
            return;
        }
        if (i11 < 0) {
            context.eof = true;
        }
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            byte[] ensureBufferSize = ensureBufferSize(this.decodeSize, context);
            int i13 = i10 + 1;
            byte b11 = bArr[i10];
            if (b11 == this.pad) {
                context.eof = true;
                break;
            }
            if (b11 >= 0) {
                byte[] bArr2 = DECODE_TABLE;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i14 = (context.modulus + 1) % 4;
                    context.modulus = i14;
                    int i15 = (context.ibitWorkArea << 6) + b10;
                    context.ibitWorkArea = i15;
                    if (i14 == 0) {
                        int i16 = context.pos;
                        ensureBufferSize[i16] = (byte) ((i15 >> 16) & j3.f23711c);
                        ensureBufferSize[i16 + 1] = (byte) ((i15 >> 8) & j3.f23711c);
                        context.pos = i16 + 3;
                        ensureBufferSize[i16 + 2] = (byte) (i15 & j3.f23711c);
                    }
                }
            }
            i12++;
            i10 = i13;
        }
        if (!context.eof || context.modulus == 0) {
            return;
        }
        byte[] ensureBufferSize2 = ensureBufferSize(this.decodeSize, context);
        int i17 = context.modulus;
        if (i17 != 1) {
            if (i17 == 2) {
                int i18 = context.ibitWorkArea >> 4;
                context.ibitWorkArea = i18;
                int i19 = context.pos;
                context.pos = i19 + 1;
                ensureBufferSize2[i19] = (byte) (i18 & j3.f23711c);
                return;
            }
            if (i17 != 3) {
                throw new IllegalStateException("Impossible modulus " + context.modulus);
            }
            int i20 = context.ibitWorkArea;
            int i21 = i20 >> 2;
            context.ibitWorkArea = i21;
            int i22 = context.pos;
            ensureBufferSize2[i22] = (byte) ((i20 >> 10) & j3.f23711c);
            context.pos = i22 + 2;
            ensureBufferSize2[i22 + 1] = (byte) (i21 & j3.f23711c);
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    void encode(byte[] bArr, int i10, int i11, BaseNCodec.Context context) {
        if (context.eof) {
            return;
        }
        if (i11 >= 0) {
            int i12 = 0;
            while (i12 < i11) {
                byte[] ensureBufferSize = ensureBufferSize(this.encodeSize, context);
                int i13 = (context.modulus + 1) % 3;
                context.modulus = i13;
                int i14 = i10 + 1;
                int i15 = bArr[i10];
                if (i15 < 0) {
                    i15 += 256;
                }
                int i16 = (context.ibitWorkArea << 8) + i15;
                context.ibitWorkArea = i16;
                if (i13 == 0) {
                    int i17 = context.pos;
                    byte[] bArr2 = this.encodeTable;
                    ensureBufferSize[i17] = bArr2[(i16 >> 18) & 63];
                    ensureBufferSize[i17 + 1] = bArr2[(i16 >> 12) & 63];
                    int i18 = i17 + 3;
                    ensureBufferSize[i17 + 2] = bArr2[(i16 >> 6) & 63];
                    int i19 = i17 + 4;
                    context.pos = i19;
                    ensureBufferSize[i18] = bArr2[i16 & 63];
                    int i20 = context.currentLinePos + 4;
                    context.currentLinePos = i20;
                    int i21 = this.lineLength;
                    if (i21 > 0 && i21 <= i20) {
                        byte[] bArr3 = this.lineSeparator;
                        System.arraycopy(bArr3, 0, ensureBufferSize, i19, bArr3.length);
                        context.pos += this.lineSeparator.length;
                        context.currentLinePos = 0;
                    }
                }
                i12++;
                i10 = i14;
            }
            return;
        }
        context.eof = true;
        if (context.modulus == 0 && this.lineLength == 0) {
            return;
        }
        byte[] ensureBufferSize2 = ensureBufferSize(this.encodeSize, context);
        int i22 = context.pos;
        int i23 = context.modulus;
        if (i23 != 0) {
            if (i23 == 1) {
                byte[] bArr4 = this.encodeTable;
                int i24 = context.ibitWorkArea;
                ensureBufferSize2[i22] = bArr4[(i24 >> 2) & 63];
                int i25 = i22 + 2;
                context.pos = i25;
                ensureBufferSize2[i22 + 1] = bArr4[(i24 << 4) & 63];
                if (bArr4 == STANDARD_ENCODE_TABLE) {
                    byte b10 = this.pad;
                    ensureBufferSize2[i25] = b10;
                    context.pos = i22 + 4;
                    ensureBufferSize2[i22 + 3] = b10;
                }
            } else {
                if (i23 != 2) {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
                byte[] bArr5 = this.encodeTable;
                int i26 = context.ibitWorkArea;
                ensureBufferSize2[i22] = bArr5[(i26 >> 10) & 63];
                ensureBufferSize2[i22 + 1] = bArr5[(i26 >> 4) & 63];
                int i27 = i22 + 3;
                context.pos = i27;
                ensureBufferSize2[i22 + 2] = bArr5[(i26 << 2) & 63];
                if (bArr5 == STANDARD_ENCODE_TABLE) {
                    context.pos = i22 + 4;
                    ensureBufferSize2[i27] = this.pad;
                }
            }
        }
        int i28 = context.currentLinePos;
        int i29 = context.pos;
        int i30 = i28 + (i29 - i22);
        context.currentLinePos = i30;
        if (this.lineLength <= 0 || i30 <= 0) {
            return;
        }
        byte[] bArr6 = this.lineSeparator;
        System.arraycopy(bArr6, 0, ensureBufferSize2, i29, bArr6.length);
        context.pos += this.lineSeparator.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    protected boolean isInAlphabet(byte b10) {
        if (b10 >= 0) {
            byte[] bArr = this.decodeTable;
            if (b10 < bArr.length && bArr[b10] != -1) {
                return true;
            }
        }
        return false;
    }

    public boolean isUrlSafe() {
        return this.encodeTable == URL_SAFE_ENCODE_TABLE;
    }

    public Base64(int i10) {
        this(i10, CHUNK_SEPARATOR);
    }

    public static byte[] decodeBase64(byte[] bArr) {
        return new Base64().decode(bArr);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10) {
        return encodeBase64(bArr, z10, false);
    }

    public static boolean isBase64(String str) {
        return isBase64(StringUtils.getBytesUtf8(str));
    }

    public Base64(int i10, byte[] bArr) {
        this(i10, bArr, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11) {
        return encodeBase64(bArr, z10, z11, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    public static boolean isBase64(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (!isBase64(bArr[i10]) && !BaseNCodec.isWhiteSpace(bArr[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Base64(int i10, byte[] bArr, boolean z10) {
        super(3, 4, i10, bArr == null ? 0 : bArr.length);
        this.decodeTable = DECODE_TABLE;
        if (bArr != null) {
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + StringUtils.newStringUtf8(bArr) + "]");
            }
            if (i10 > 0) {
                this.encodeSize = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.decodeSize = this.encodeSize - 1;
                this.encodeTable = !z10 ? URL_SAFE_ENCODE_TABLE : STANDARD_ENCODE_TABLE;
            }
        }
        this.encodeSize = 4;
        this.lineSeparator = null;
        this.decodeSize = this.encodeSize - 1;
        this.encodeTable = !z10 ? URL_SAFE_ENCODE_TABLE : STANDARD_ENCODE_TABLE;
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11, int i10) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Base64 base64 = z10 ? new Base64(z11) : new Base64(0, CHUNK_SEPARATOR, z11);
        long encodedLength = base64.getEncodedLength(bArr);
        if (encodedLength <= i10) {
            return base64.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + encodedLength + ") than the specified maximum size of " + i10);
    }

    public Base64(boolean z10) {
        this(76, CHUNK_SEPARATOR, z10);
    }
}
