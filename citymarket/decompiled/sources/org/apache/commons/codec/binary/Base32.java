package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {Ascii.CR, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM};
    private static final byte[] ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US};
    private static final byte[] HEX_ENCODE_TABLE = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};
    private static final int MASK_5BITS = 31;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // org.apache.commons.codec.binary.BaseNCodec
    void decode(byte[] bArr, int i10, int i11, BaseNCodec.Context context) {
        byte b10;
        if (context.eof) {
            return;
        }
        ?? r32 = 1;
        if (i11 < 0) {
            context.eof = true;
        }
        int i12 = i10;
        int i13 = 0;
        while (true) {
            if (i13 >= i11) {
                break;
            }
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 == this.pad) {
                context.eof = r32;
                break;
            }
            byte[] ensureBufferSize = ensureBufferSize(this.decodeSize, context);
            if (b11 >= 0) {
                byte[] bArr2 = this.decodeTable;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i15 = (context.modulus + r32) % 8;
                    context.modulus = i15;
                    context.lbitWorkArea = (context.lbitWorkArea << 5) + b10;
                    if (i15 == 0) {
                        int i16 = context.pos;
                        ensureBufferSize[i16] = (byte) ((r12 >> 32) & 255);
                        ensureBufferSize[i16 + 1] = (byte) ((r12 >> 24) & 255);
                        ensureBufferSize[i16 + 2] = (byte) ((r12 >> 16) & 255);
                        ensureBufferSize[i16 + 3] = (byte) ((r12 >> 8) & 255);
                        context.pos = i16 + 5;
                        ensureBufferSize[i16 + 4] = (byte) (r12 & 255);
                    }
                }
            }
            i13++;
            i12 = i14;
            r32 = 1;
        }
        if (!context.eof || context.modulus < 2) {
            return;
        }
        byte[] ensureBufferSize2 = ensureBufferSize(this.decodeSize, context);
        switch (context.modulus) {
            case 2:
                int i17 = context.pos;
                context.pos = i17 + 1;
                ensureBufferSize2[i17] = (byte) ((context.lbitWorkArea >> 2) & 255);
                return;
            case 3:
                int i18 = context.pos;
                context.pos = i18 + 1;
                ensureBufferSize2[i18] = (byte) ((context.lbitWorkArea >> 7) & 255);
                return;
            case 4:
                context.lbitWorkArea = context.lbitWorkArea >> 4;
                int i19 = context.pos;
                ensureBufferSize2[i19] = (byte) ((r8 >> 12) & 255);
                context.pos = i19 + 2;
                ensureBufferSize2[i19 + 1] = (byte) (r4 & 255);
                return;
            case 5:
                context.lbitWorkArea = context.lbitWorkArea >> 1;
                int i20 = context.pos;
                ensureBufferSize2[i20] = (byte) ((r3 >> 17) & 255);
                ensureBufferSize2[i20 + 1] = (byte) ((r3 >> 9) & 255);
                context.pos = i20 + 3;
                ensureBufferSize2[i20 + 2] = (byte) (r9 & 255);
                return;
            case 6:
                context.lbitWorkArea = context.lbitWorkArea >> 6;
                int i21 = context.pos;
                ensureBufferSize2[i21] = (byte) ((r3 >> 22) & 255);
                ensureBufferSize2[i21 + 1] = (byte) ((r3 >> 14) & 255);
                context.pos = i21 + 3;
                ensureBufferSize2[i21 + 2] = (byte) (r9 & 255);
                return;
            case 7:
                context.lbitWorkArea = context.lbitWorkArea >> 3;
                int i22 = context.pos;
                ensureBufferSize2[i22] = (byte) ((r3 >> 27) & 255);
                ensureBufferSize2[i22 + 1] = (byte) ((r3 >> 19) & 255);
                ensureBufferSize2[i22 + 2] = (byte) ((r3 >> 11) & 255);
                context.pos = i22 + 4;
                ensureBufferSize2[i22 + 3] = (byte) (r8 & 255);
                return;
            default:
                throw new IllegalStateException("Impossible modulus " + context.modulus);
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    void encode(byte[] bArr, int i10, int i11, BaseNCodec.Context context) {
        int i12;
        if (context.eof) {
            return;
        }
        int i13 = 1;
        if (i11 >= 0) {
            int i14 = i10;
            int i15 = 0;
            while (i15 < i11) {
                byte[] ensureBufferSize = ensureBufferSize(this.encodeSize, context);
                int i16 = (context.modulus + i13) % 5;
                context.modulus = i16;
                int i17 = i14 + 1;
                int i18 = bArr[i14];
                if (i18 < 0) {
                    i18 += 256;
                }
                long j10 = (context.lbitWorkArea << 8) + i18;
                context.lbitWorkArea = j10;
                if (i16 == 0) {
                    int i19 = context.pos;
                    byte[] bArr2 = this.encodeTable;
                    ensureBufferSize[i19] = bArr2[((int) (j10 >> 35)) & 31];
                    i12 = i17;
                    ensureBufferSize[i19 + 1] = bArr2[((int) (j10 >> 30)) & 31];
                    ensureBufferSize[i19 + 2] = bArr2[((int) (j10 >> 25)) & 31];
                    ensureBufferSize[i19 + 3] = bArr2[((int) (j10 >> 20)) & 31];
                    ensureBufferSize[i19 + 4] = bArr2[((int) (j10 >> 15)) & 31];
                    ensureBufferSize[i19 + 5] = bArr2[((int) (j10 >> 10)) & 31];
                    int i20 = i19 + 7;
                    ensureBufferSize[i19 + 6] = bArr2[((int) (j10 >> 5)) & 31];
                    int i21 = i19 + 8;
                    context.pos = i21;
                    ensureBufferSize[i20] = bArr2[((int) j10) & 31];
                    int i22 = context.currentLinePos + 8;
                    context.currentLinePos = i22;
                    int i23 = this.lineLength;
                    if (i23 > 0 && i23 <= i22) {
                        byte[] bArr3 = this.lineSeparator;
                        System.arraycopy(bArr3, 0, ensureBufferSize, i21, bArr3.length);
                        context.pos += this.lineSeparator.length;
                        context.currentLinePos = 0;
                        i15++;
                        i14 = i12;
                        i13 = 1;
                    }
                } else {
                    i12 = i17;
                }
                i15++;
                i14 = i12;
                i13 = 1;
            }
            return;
        }
        context.eof = true;
        if (context.modulus == 0 && this.lineLength == 0) {
            return;
        }
        byte[] ensureBufferSize2 = ensureBufferSize(this.encodeSize, context);
        int i24 = context.pos;
        int i25 = context.modulus;
        if (i25 != 0) {
            if (i25 == 1) {
                byte[] bArr4 = this.encodeTable;
                long j11 = context.lbitWorkArea;
                ensureBufferSize2[i24] = bArr4[((int) (j11 >> 3)) & 31];
                ensureBufferSize2[i24 + 1] = bArr4[((int) (j11 << 2)) & 31];
                byte b10 = this.pad;
                ensureBufferSize2[i24 + 2] = b10;
                ensureBufferSize2[i24 + 3] = b10;
                ensureBufferSize2[i24 + 4] = b10;
                ensureBufferSize2[i24 + 5] = b10;
                ensureBufferSize2[i24 + 6] = b10;
                context.pos = i24 + 8;
                ensureBufferSize2[i24 + 7] = b10;
            } else if (i25 == 2) {
                byte[] bArr5 = this.encodeTable;
                long j12 = context.lbitWorkArea;
                ensureBufferSize2[i24] = bArr5[((int) (j12 >> 11)) & 31];
                ensureBufferSize2[i24 + 1] = bArr5[((int) (j12 >> 6)) & 31];
                ensureBufferSize2[i24 + 2] = bArr5[((int) (j12 >> 1)) & 31];
                ensureBufferSize2[i24 + 3] = bArr5[((int) (j12 << 4)) & 31];
                byte b11 = this.pad;
                ensureBufferSize2[i24 + 4] = b11;
                ensureBufferSize2[i24 + 5] = b11;
                ensureBufferSize2[i24 + 6] = b11;
                context.pos = i24 + 8;
                ensureBufferSize2[i24 + 7] = b11;
            } else if (i25 == 3) {
                byte[] bArr6 = this.encodeTable;
                long j13 = context.lbitWorkArea;
                ensureBufferSize2[i24] = bArr6[((int) (j13 >> 19)) & 31];
                ensureBufferSize2[i24 + 1] = bArr6[((int) (j13 >> 14)) & 31];
                ensureBufferSize2[i24 + 2] = bArr6[((int) (j13 >> 9)) & 31];
                ensureBufferSize2[i24 + 3] = bArr6[((int) (j13 >> 4)) & 31];
                ensureBufferSize2[i24 + 4] = bArr6[((int) (j13 << 1)) & 31];
                byte b12 = this.pad;
                ensureBufferSize2[i24 + 5] = b12;
                ensureBufferSize2[i24 + 6] = b12;
                context.pos = i24 + 8;
                ensureBufferSize2[i24 + 7] = b12;
            } else {
                if (i25 != 4) {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
                byte[] bArr7 = this.encodeTable;
                long j14 = context.lbitWorkArea;
                ensureBufferSize2[i24] = bArr7[((int) (j14 >> 27)) & 31];
                ensureBufferSize2[i24 + 1] = bArr7[((int) (j14 >> 22)) & 31];
                ensureBufferSize2[i24 + 2] = bArr7[((int) (j14 >> 17)) & 31];
                ensureBufferSize2[i24 + 3] = bArr7[((int) (j14 >> 12)) & 31];
                ensureBufferSize2[i24 + 4] = bArr7[((int) (j14 >> 7)) & 31];
                ensureBufferSize2[i24 + 5] = bArr7[((int) (j14 >> 2)) & 31];
                ensureBufferSize2[i24 + 6] = bArr7[((int) (j14 << 3)) & 31];
                context.pos = i24 + 8;
                ensureBufferSize2[i24 + 7] = this.pad;
            }
        }
        int i26 = context.currentLinePos;
        int i27 = context.pos;
        int i28 = i26 + (i27 - i24);
        context.currentLinePos = i28;
        if (this.lineLength <= 0 || i28 <= 0) {
            return;
        }
        byte[] bArr8 = this.lineSeparator;
        System.arraycopy(bArr8, 0, ensureBufferSize2, i27, bArr8.length);
        context.pos += this.lineSeparator.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b10) {
        if (b10 >= 0) {
            byte[] bArr = this.decodeTable;
            if (b10 < bArr.length && bArr[b10] != -1) {
                return true;
            }
        }
        return false;
    }

    public Base32(byte b10) {
        this(false, b10);
    }

    public Base32(int i10) {
        this(i10, CHUNK_SEPARATOR);
    }

    public Base32(int i10, byte[] bArr) {
        this(i10, bArr, false, (byte) 61);
    }

    public Base32(int i10, byte[] bArr, boolean z10) {
        this(i10, bArr, z10, (byte) 61);
    }

    public Base32(int i10, byte[] bArr, boolean z10, byte b10) {
        super(5, 8, i10, bArr == null ? 0 : bArr.length, b10);
        if (z10) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (i10 <= 0) {
            this.encodeSize = 8;
            this.lineSeparator = null;
        } else {
            if (bArr == null) {
                throw new IllegalArgumentException("lineLength " + i10 + " > 0, but lineSeparator is null");
            }
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + StringUtils.newStringUtf8(bArr) + "]");
            }
            this.encodeSize = bArr.length + 8;
            byte[] bArr2 = new byte[bArr.length];
            this.lineSeparator = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        this.decodeSize = this.encodeSize - 1;
        if (isInAlphabet(b10) || BaseNCodec.isWhiteSpace(b10)) {
            throw new IllegalArgumentException("pad must not be in alphabet or whitespace");
        }
    }

    public Base32(boolean z10) {
        this(0, null, z10, (byte) 61);
    }

    public Base32(boolean z10, byte b10) {
        this(0, null, z10, b10);
    }
}
