package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.medallia.digital.mobilesdk.j3;
import java.util.Arrays;
import org.apache.commons.io.IOUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class JsonStringEncoder {
    private static final int INITIAL_BYTE_BUFFER_SIZE = 200;
    private static final int INITIAL_CHAR_BUFFER_SIZE = 120;
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;
    private static final char[] HC = CharTypes.copyHexChars();
    private static final byte[] HB = CharTypes.copyHexBytes();
    private static final JsonStringEncoder instance = new JsonStringEncoder();

    private int _appendByte(int i10, int i11, ByteArrayBuilder byteArrayBuilder, int i12) {
        byte b10;
        byteArrayBuilder.setCurrentSegmentLength(i12);
        byteArrayBuilder.append(92);
        if (i11 < 0) {
            byteArrayBuilder.append(117);
            if (i10 > 255) {
                byte[] bArr = HB;
                byteArrayBuilder.append(bArr[i10 >> 12]);
                byteArrayBuilder.append(bArr[(i10 >> 8) & 15]);
                i10 &= j3.f23711c;
            } else {
                byteArrayBuilder.append(48);
                byteArrayBuilder.append(48);
            }
            byte[] bArr2 = HB;
            byteArrayBuilder.append(bArr2[i10 >> 4]);
            b10 = bArr2[i10 & 15];
        } else {
            b10 = (byte) i11;
        }
        byteArrayBuilder.append(b10);
        return byteArrayBuilder.getCurrentSegmentLength();
    }

    private int _appendNamed(int i10, char[] cArr) {
        cArr[1] = (char) i10;
        return 2;
    }

    private int _appendNumeric(int i10, char[] cArr) {
        cArr[1] = 'u';
        char[] cArr2 = HC;
        cArr[4] = cArr2[i10 >> 4];
        cArr[5] = cArr2[i10 & 15];
        return 6;
    }

    private static int _convert(int i10, int i11) {
        if (i11 >= 56320 && i11 <= 57343) {
            return ((i10 - 55296) << 10) + 65536 + (i11 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i11) + "; illegal combination");
    }

    private static void _illegal(int i10) {
        throw new IllegalArgumentException(UTF8Writer.illegalSurrogateDesc(i10));
    }

    private char[] _qbuf() {
        return new char[]{IOUtils.DIR_SEPARATOR_WINDOWS, 0, PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_POINT, 0, 0};
    }

    public static JsonStringEncoder getInstance() {
        return instance;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] encodeAsUTF8(CharSequence charSequence) {
        int i10;
        int i11;
        int length = charSequence.length();
        int i12 = 200;
        byte[] bArr = new byte[200];
        ByteArrayBuilder byteArrayBuilder = null;
        int i13 = 0;
        int i14 = 0;
        loop0: while (true) {
            if (i13 >= length) {
                break;
            }
            int i15 = i13 + 1;
            int charAt = charSequence.charAt(i13);
            while (charAt <= 127) {
                if (i14 >= i12) {
                    if (byteArrayBuilder == null) {
                        byteArrayBuilder = ByteArrayBuilder.fromInitial(bArr, i14);
                    }
                    byte[] finishCurrentSegment = byteArrayBuilder.finishCurrentSegment();
                    i14 = 0;
                    bArr = finishCurrentSegment;
                    i12 = finishCurrentSegment.length;
                }
                int i16 = i14 + 1;
                bArr[i14] = (byte) charAt;
                if (i15 >= length) {
                    i14 = i16;
                    break loop0;
                }
                int charAt2 = charSequence.charAt(i15);
                i15++;
                charAt = charAt2;
                i14 = i16;
            }
            if (byteArrayBuilder == null) {
                byteArrayBuilder = ByteArrayBuilder.fromInitial(bArr, i14);
            }
            if (i14 >= i12) {
                bArr = byteArrayBuilder.finishCurrentSegment();
                i12 = bArr.length;
                i14 = 0;
            }
            if (charAt < 2048) {
                i10 = i14 + 1;
                bArr[i14] = (byte) ((charAt >> 6) | 192);
            } else if (charAt < 55296 || charAt > 57343) {
                int i17 = i14 + 1;
                bArr[i14] = (byte) ((charAt >> 12) | 224);
                if (i17 >= i12) {
                    bArr = byteArrayBuilder.finishCurrentSegment();
                    i12 = bArr.length;
                    i17 = 0;
                }
                bArr[i17] = (byte) (((charAt >> 6) & 63) | 128);
                i10 = i17 + 1;
            } else {
                if (charAt > 56319) {
                    _illegal(charAt);
                }
                if (i15 >= length) {
                    _illegal(charAt);
                }
                int i18 = i15 + 1;
                int _convert = _convert(charAt, charSequence.charAt(i15));
                if (_convert > 1114111) {
                    _illegal(_convert);
                }
                int i19 = i14 + 1;
                bArr[i14] = (byte) ((_convert >> 18) | 240);
                if (i19 >= i12) {
                    bArr = byteArrayBuilder.finishCurrentSegment();
                    i12 = bArr.length;
                    i19 = 0;
                }
                int i20 = i19 + 1;
                bArr[i19] = (byte) (((_convert >> 12) & 63) | 128);
                if (i20 >= i12) {
                    byte[] finishCurrentSegment2 = byteArrayBuilder.finishCurrentSegment();
                    i20 = 0;
                    bArr = finishCurrentSegment2;
                    i12 = finishCurrentSegment2.length;
                }
                int i21 = i20 + 1;
                bArr[i20] = (byte) (((_convert >> 6) & 63) | 128);
                i11 = _convert;
                i13 = i18;
                i10 = i21;
                if (i10 < i12) {
                    byte[] finishCurrentSegment3 = byteArrayBuilder.finishCurrentSegment();
                    i10 = 0;
                    bArr = finishCurrentSegment3;
                    i12 = finishCurrentSegment3.length;
                }
                bArr[i10] = (byte) ((i11 & 63) | 128);
                i14 = i10 + 1;
            }
            i11 = charAt;
            i13 = i15;
            if (i10 < i12) {
            }
            bArr[i10] = (byte) ((i11 & 63) | 128);
            i14 = i10 + 1;
        }
        return byteArrayBuilder == null ? Arrays.copyOfRange(bArr, 0, i14) : byteArrayBuilder.completeAndCoalesce(i14);
    }

    public void quoteAsString(CharSequence charSequence, StringBuilder sb2) {
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = charSequence.length();
        char[] cArr = null;
        int i10 = 0;
        while (i10 < length2) {
            do {
                char charAt = charSequence.charAt(i10);
                if (charAt >= length || iArr[charAt] == 0) {
                    sb2.append(charAt);
                    i10++;
                } else {
                    if (cArr == null) {
                        cArr = _qbuf();
                    }
                    int i11 = i10 + 1;
                    char charAt2 = charSequence.charAt(i10);
                    int i12 = iArr[charAt2];
                    sb2.append(cArr, 0, i12 < 0 ? _appendNumeric(charAt2, cArr) : _appendNamed(i12, cArr));
                    i10 = i11;
                }
            } while (i10 < length2);
            return;
        }
    }

    public byte[] quoteAsUTF8(String str) {
        int i10;
        int i11;
        int i12;
        int length = str.length();
        byte[] bArr = new byte[200];
        ByteArrayBuilder byteArrayBuilder = null;
        int i13 = 0;
        int i14 = 0;
        loop0: while (i13 < length) {
            int[] iArr = CharTypes.get7BitOutputEscapes();
            do {
                char charAt = str.charAt(i13);
                if (charAt > 127 || iArr[charAt] != 0) {
                    if (byteArrayBuilder == null) {
                        byteArrayBuilder = ByteArrayBuilder.fromInitial(bArr, i14);
                    }
                    if (i14 >= bArr.length) {
                        bArr = byteArrayBuilder.finishCurrentSegment();
                        i14 = 0;
                    }
                    int i15 = i13 + 1;
                    char charAt2 = str.charAt(i13);
                    if (charAt2 <= 127) {
                        i14 = _appendByte(charAt2, iArr[charAt2], byteArrayBuilder, i14);
                        bArr = byteArrayBuilder.getCurrentSegment();
                    } else {
                        if (charAt2 <= 2047) {
                            i12 = i14 + 1;
                            bArr[i14] = (byte) ((charAt2 >> 6) | 192);
                            i11 = (charAt2 & '?') | 128;
                        } else {
                            if (charAt2 < 55296 || charAt2 > 57343) {
                                int i16 = i14 + 1;
                                bArr[i14] = (byte) ((charAt2 >> '\f') | 224);
                                if (i16 >= bArr.length) {
                                    bArr = byteArrayBuilder.finishCurrentSegment();
                                    i16 = 0;
                                }
                                bArr[i16] = (byte) (((charAt2 >> 6) & 63) | 128);
                                i10 = i16 + 1;
                                i11 = (charAt2 & '?') | 128;
                            } else {
                                if (charAt2 > 56319) {
                                    _illegal(charAt2);
                                }
                                if (i15 >= length) {
                                    _illegal(charAt2);
                                }
                                int i17 = i13 + 2;
                                int _convert = _convert(charAt2, str.charAt(i15));
                                if (_convert > 1114111) {
                                    _illegal(_convert);
                                }
                                int i18 = i14 + 1;
                                bArr[i14] = (byte) ((_convert >> 18) | 240);
                                if (i18 >= bArr.length) {
                                    bArr = byteArrayBuilder.finishCurrentSegment();
                                    i18 = 0;
                                }
                                int i19 = i18 + 1;
                                bArr[i18] = (byte) (((_convert >> 12) & 63) | 128);
                                if (i19 >= bArr.length) {
                                    bArr = byteArrayBuilder.finishCurrentSegment();
                                    i19 = 0;
                                }
                                int i20 = i19 + 1;
                                bArr[i19] = (byte) (((_convert >> 6) & 63) | 128);
                                i11 = (_convert & 63) | 128;
                                i10 = i20;
                                i15 = i17;
                            }
                            i12 = i10;
                        }
                        if (i12 >= bArr.length) {
                            bArr = byteArrayBuilder.finishCurrentSegment();
                            i12 = 0;
                        }
                        bArr[i12] = (byte) i11;
                        i14 = i12 + 1;
                    }
                    i13 = i15;
                } else {
                    if (i14 >= bArr.length) {
                        if (byteArrayBuilder == null) {
                            byteArrayBuilder = ByteArrayBuilder.fromInitial(bArr, i14);
                        }
                        bArr = byteArrayBuilder.finishCurrentSegment();
                        i14 = 0;
                    }
                    bArr[i14] = (byte) charAt;
                    i13++;
                    i14++;
                }
            } while (i13 < length);
        }
        return byteArrayBuilder == null ? Arrays.copyOfRange(bArr, 0, i14) : byteArrayBuilder.completeAndCoalesce(i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] encodeAsUTF8(String str) {
        int i10;
        int i11;
        int length = str.length();
        int i12 = 200;
        byte[] bArr = new byte[200];
        ByteArrayBuilder byteArrayBuilder = null;
        int i13 = 0;
        int i14 = 0;
        loop0: while (true) {
            if (i13 >= length) {
                break;
            }
            int i15 = i13 + 1;
            int charAt = str.charAt(i13);
            while (charAt <= 127) {
                if (i14 >= i12) {
                    if (byteArrayBuilder == null) {
                        byteArrayBuilder = ByteArrayBuilder.fromInitial(bArr, i14);
                    }
                    byte[] finishCurrentSegment = byteArrayBuilder.finishCurrentSegment();
                    i14 = 0;
                    bArr = finishCurrentSegment;
                    i12 = finishCurrentSegment.length;
                }
                int i16 = i14 + 1;
                bArr[i14] = (byte) charAt;
                if (i15 >= length) {
                    i14 = i16;
                    break loop0;
                }
                int charAt2 = str.charAt(i15);
                i15++;
                charAt = charAt2;
                i14 = i16;
            }
            if (byteArrayBuilder == null) {
                byteArrayBuilder = ByteArrayBuilder.fromInitial(bArr, i14);
            }
            if (i14 >= i12) {
                bArr = byteArrayBuilder.finishCurrentSegment();
                i12 = bArr.length;
                i14 = 0;
            }
            if (charAt < 2048) {
                i10 = i14 + 1;
                bArr[i14] = (byte) ((charAt >> 6) | 192);
            } else if (charAt < 55296 || charAt > 57343) {
                int i17 = i14 + 1;
                bArr[i14] = (byte) ((charAt >> 12) | 224);
                if (i17 >= i12) {
                    bArr = byteArrayBuilder.finishCurrentSegment();
                    i12 = bArr.length;
                    i17 = 0;
                }
                bArr[i17] = (byte) (((charAt >> 6) & 63) | 128);
                i10 = i17 + 1;
            } else {
                if (charAt > 56319) {
                    _illegal(charAt);
                }
                if (i15 >= length) {
                    _illegal(charAt);
                }
                int i18 = i15 + 1;
                int _convert = _convert(charAt, str.charAt(i15));
                if (_convert > 1114111) {
                    _illegal(_convert);
                }
                int i19 = i14 + 1;
                bArr[i14] = (byte) ((_convert >> 18) | 240);
                if (i19 >= i12) {
                    bArr = byteArrayBuilder.finishCurrentSegment();
                    i12 = bArr.length;
                    i19 = 0;
                }
                int i20 = i19 + 1;
                bArr[i19] = (byte) (((_convert >> 12) & 63) | 128);
                if (i20 >= i12) {
                    byte[] finishCurrentSegment2 = byteArrayBuilder.finishCurrentSegment();
                    i20 = 0;
                    bArr = finishCurrentSegment2;
                    i12 = finishCurrentSegment2.length;
                }
                int i21 = i20 + 1;
                bArr[i20] = (byte) (((_convert >> 6) & 63) | 128);
                i11 = _convert;
                i13 = i18;
                i10 = i21;
                if (i10 < i12) {
                    byte[] finishCurrentSegment3 = byteArrayBuilder.finishCurrentSegment();
                    i10 = 0;
                    bArr = finishCurrentSegment3;
                    i12 = finishCurrentSegment3.length;
                }
                bArr[i10] = (byte) ((i11 & 63) | 128);
                i14 = i10 + 1;
            }
            i11 = charAt;
            i13 = i15;
            if (i10 < i12) {
            }
            bArr[i10] = (byte) ((i11 & 63) | 128);
            i14 = i10 + 1;
        }
        return byteArrayBuilder == null ? Arrays.copyOfRange(bArr, 0, i14) : byteArrayBuilder.completeAndCoalesce(i14);
    }

    public char[] quoteAsString(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return quoteAsString((String) charSequence);
        }
        char[] cArr = new char[INITIAL_CHAR_BUFFER_SIZE];
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = charSequence.length();
        TextBuffer textBuffer = null;
        char[] cArr2 = null;
        int i10 = 0;
        int i11 = 0;
        loop0: while (i10 < length2) {
            do {
                char charAt = charSequence.charAt(i10);
                if (charAt >= length || iArr[charAt] == 0) {
                    if (i11 >= cArr.length) {
                        if (textBuffer == null) {
                            textBuffer = TextBuffer.fromInitial(cArr);
                        }
                        cArr = textBuffer.finishCurrentSegment();
                        i11 = 0;
                    }
                    cArr[i11] = charAt;
                    i10++;
                    i11++;
                } else {
                    if (cArr2 == null) {
                        cArr2 = _qbuf();
                    }
                    int i12 = i10 + 1;
                    char charAt2 = charSequence.charAt(i10);
                    int i13 = iArr[charAt2];
                    int _appendNumeric = i13 < 0 ? _appendNumeric(charAt2, cArr2) : _appendNamed(i13, cArr2);
                    int i14 = i11 + _appendNumeric;
                    if (i14 > cArr.length) {
                        int length3 = cArr.length - i11;
                        if (length3 > 0) {
                            System.arraycopy(cArr2, 0, cArr, i11, length3);
                        }
                        if (textBuffer == null) {
                            textBuffer = TextBuffer.fromInitial(cArr);
                        }
                        cArr = textBuffer.finishCurrentSegment();
                        int i15 = _appendNumeric - length3;
                        System.arraycopy(cArr2, length3, cArr, 0, i15);
                        i11 = i15;
                    } else {
                        System.arraycopy(cArr2, 0, cArr, i11, _appendNumeric);
                        i11 = i14;
                    }
                    i10 = i12;
                }
            } while (i10 < length2);
        }
        if (textBuffer == null) {
            return Arrays.copyOfRange(cArr, 0, i11);
        }
        textBuffer.setCurrentLength(i11);
        return textBuffer.contentsAsArray();
    }

    public char[] quoteAsString(String str) {
        char[] cArr = new char[INITIAL_CHAR_BUFFER_SIZE];
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = str.length();
        TextBuffer textBuffer = null;
        char[] cArr2 = null;
        int i10 = 0;
        int i11 = 0;
        loop0: while (i10 < length2) {
            do {
                char charAt = str.charAt(i10);
                if (charAt >= length || iArr[charAt] == 0) {
                    if (i11 >= cArr.length) {
                        if (textBuffer == null) {
                            textBuffer = TextBuffer.fromInitial(cArr);
                        }
                        cArr = textBuffer.finishCurrentSegment();
                        i11 = 0;
                    }
                    cArr[i11] = charAt;
                    i10++;
                    i11++;
                } else {
                    if (cArr2 == null) {
                        cArr2 = _qbuf();
                    }
                    int i12 = i10 + 1;
                    char charAt2 = str.charAt(i10);
                    int i13 = iArr[charAt2];
                    int _appendNumeric = i13 < 0 ? _appendNumeric(charAt2, cArr2) : _appendNamed(i13, cArr2);
                    int i14 = i11 + _appendNumeric;
                    if (i14 > cArr.length) {
                        int length3 = cArr.length - i11;
                        if (length3 > 0) {
                            System.arraycopy(cArr2, 0, cArr, i11, length3);
                        }
                        if (textBuffer == null) {
                            textBuffer = TextBuffer.fromInitial(cArr);
                        }
                        cArr = textBuffer.finishCurrentSegment();
                        int i15 = _appendNumeric - length3;
                        System.arraycopy(cArr2, length3, cArr, 0, i15);
                        i11 = i15;
                    } else {
                        System.arraycopy(cArr2, 0, cArr, i11, _appendNumeric);
                        i11 = i14;
                    }
                    i10 = i12;
                }
            } while (i10 < length2);
        }
        if (textBuffer == null) {
            return Arrays.copyOfRange(cArr, 0, i11);
        }
        textBuffer.setCurrentLength(i11);
        return textBuffer.contentsAsArray();
    }
}
