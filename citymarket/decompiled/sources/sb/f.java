package sb;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import hc.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class f extends Reader {

    /* renamed from: a, reason: collision with root package name */
    protected final InputStream f34004a;

    /* renamed from: b, reason: collision with root package name */
    protected final byte[] f34005b;

    /* renamed from: c, reason: collision with root package name */
    protected int f34006c;

    /* renamed from: d, reason: collision with root package name */
    private int f34007d = -1;

    /* renamed from: e, reason: collision with root package name */
    private final j f34008e;

    /* renamed from: f, reason: collision with root package name */
    private final Locale f34009f;

    public f(InputStream inputStream, byte[] bArr, j jVar, Locale locale) {
        this.f34004a = inputStream;
        this.f34005b = bArr;
        this.f34008e = jVar;
        this.f34009f = locale;
    }

    private void a(int i10, int i11) {
        throw new c(this.f34008e, this.f34009f, "http://www.w3.org/TR/1998/REC-xml-19980210", "ExpectedByte", new Object[]{Integer.toString(i10), Integer.toString(i11)});
    }

    private void b(int i10, int i11, int i12) {
        throw new c(this.f34008e, this.f34009f, "http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidByte", new Object[]{Integer.toString(i10), Integer.toString(i11)});
    }

    private void c(int i10) {
        throw new c(this.f34008e, this.f34009f, "http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidHighSurrogate", new Object[]{Integer.toHexString(i10)});
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34004a.close();
    }

    @Override // java.io.Reader
    public void mark(int i10) {
        throw new IOException(this.f34008e.a(this.f34009f, "OperationNotSupported", new Object[]{"mark()", "UTF-8"}));
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.Reader
    public int read() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = this.f34007d;
        int i15 = -1;
        if (i14 == -1) {
            int i16 = 0;
            if (this.f34006c == 0) {
                i10 = this.f34004a.read();
            } else {
                i10 = this.f34005b[0] & UnsignedBytes.MAX_VALUE;
                i16 = 1;
            }
            if (i10 == -1) {
                return -1;
            }
            if (i10 < 128) {
                return (char) i10;
            }
            if ((i10 & 224) == 192 && (i10 & 30) != 0) {
                int read = i16 == this.f34006c ? this.f34004a.read() : this.f34005b[i16] & UnsignedBytes.MAX_VALUE;
                if (read == -1) {
                    a(2, 2);
                }
                if ((read & 192) != 128) {
                    b(2, 2, read);
                }
                return (read & 63) | ((i10 << 6) & 1984);
            }
            if ((i10 & 240) == 224) {
                if (i16 == this.f34006c) {
                    i13 = this.f34004a.read();
                } else {
                    i13 = this.f34005b[i16] & UnsignedBytes.MAX_VALUE;
                    i16++;
                }
                if (i13 == -1) {
                    a(2, 3);
                }
                if ((i13 & 192) != 128 || ((i10 == 237 && i13 >= 160) || ((i10 & 15) == 0 && (i13 & 32) == 0))) {
                    b(2, 3, i13);
                }
                int read2 = i16 == this.f34006c ? this.f34004a.read() : this.f34005b[i16] & UnsignedBytes.MAX_VALUE;
                if (read2 == -1) {
                    a(3, 3);
                }
                if ((read2 & 192) != 128) {
                    b(3, 3, read2);
                }
                return ((i13 << 6) & 4032) | ((i10 << 12) & 61440) | (read2 & 63);
            }
            if ((i10 & 248) != 240) {
                b(1, 1, i10);
                return i14;
            }
            if (i16 == this.f34006c) {
                i11 = this.f34004a.read();
            } else {
                i11 = this.f34005b[i16] & UnsignedBytes.MAX_VALUE;
                i16++;
            }
            if (i11 == -1) {
                a(2, 4);
            }
            if ((i11 & 192) != 128 || ((i11 & 48) == 0 && (i10 & 7) == 0)) {
                b(2, 3, i11);
            }
            if (i16 == this.f34006c) {
                i12 = this.f34004a.read();
            } else {
                i12 = this.f34005b[i16] & UnsignedBytes.MAX_VALUE;
                i16++;
            }
            if (i12 == -1) {
                a(3, 4);
            }
            if ((i12 & 192) != 128) {
                b(3, 3, i12);
            }
            int read3 = i16 == this.f34006c ? this.f34004a.read() : this.f34005b[i16] & UnsignedBytes.MAX_VALUE;
            if (read3 == -1) {
                a(4, 4);
            }
            if ((read3 & 192) != 128) {
                b(4, 4, read3);
            }
            int i17 = ((i10 << 2) & 28) | ((i11 >> 4) & 3);
            if (i17 > 16) {
                c(i17);
            }
            i14 = ((i11 << 2) & 60) | (((i17 - 1) << 6) & 960) | GeneratorBase.SURR1_FIRST | ((i12 >> 4) & 3);
            i15 = ((i12 << 6) & 960) | GeneratorBase.SURR2_FIRST | (read3 & 63);
        }
        this.f34007d = i15;
        return i14;
    }

    @Override // java.io.Reader
    public boolean ready() {
        return false;
    }

    @Override // java.io.Reader
    public void reset() {
        this.f34006c = 0;
        this.f34007d = -1;
    }

    @Override // java.io.Reader
    public long skip(long j10) {
        int length = this.f34005b.length;
        char[] cArr = new char[length];
        long j11 = j10;
        do {
            int read = read(cArr, 0, ((long) length) < j11 ? length : (int) j11);
            if (read <= 0) {
                break;
            }
            j11 -= read;
        } while (j11 > 0);
        return j10 - j11;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) {
        int i12;
        int i13;
        int read;
        int read2;
        int read3;
        int i14;
        int i15;
        int read4;
        int read5;
        int read6;
        int i16 = this.f34006c;
        int i17 = -1;
        if (i16 == 0) {
            byte[] bArr = this.f34005b;
            i13 = i11 > bArr.length ? bArr.length : i11;
            int i18 = this.f34007d;
            if (i18 != -1) {
                i12 = i10 + 1;
                cArr[i10] = (char) i18;
                this.f34007d = -1;
                i13--;
            } else {
                i12 = i10;
            }
            int read7 = this.f34004a.read(bArr, 0, i13);
            if (read7 == -1) {
                return -1;
            }
            i16 = read7 + (i12 - i10);
        } else {
            this.f34006c = 0;
            i12 = i10;
            i13 = i11;
        }
        int i19 = 0;
        while (i19 < i16) {
            byte b10 = this.f34005b[i19];
            if (b10 < 0) {
                break;
            }
            cArr[i12] = (char) b10;
            i19++;
            i12++;
        }
        int i20 = i16;
        while (i19 < i16) {
            byte[] bArr2 = this.f34005b;
            byte b11 = bArr2[i19];
            if (b11 >= 0) {
                cArr[i12] = (char) b11;
                i12++;
            } else {
                int i21 = b11 & UnsignedBytes.MAX_VALUE;
                int i22 = 2;
                if ((b11 & 224) != 192 || (b11 & Ascii.RS) == 0) {
                    i22 = 3;
                    if ((b11 & 240) == 224) {
                        int i23 = i19 + 1;
                        if (i23 < i16) {
                            read4 = bArr2[i23] & UnsignedBytes.MAX_VALUE;
                        } else {
                            read4 = this.f34004a.read();
                            if (read4 == i17) {
                                if (i12 > i10) {
                                    this.f34005b[0] = (byte) i21;
                                    this.f34006c = 1;
                                } else {
                                    a(2, 3);
                                }
                            }
                            i20++;
                        }
                        if ((read4 & 192) != 128 || ((i21 == 237 && read4 >= 160) || ((b11 & Ascii.SI) == 0 && (read4 & 32) == 0))) {
                            if (i12 > i10) {
                                byte[] bArr3 = this.f34005b;
                                bArr3[0] = (byte) i21;
                                bArr3[1] = (byte) read4;
                                this.f34006c = 2;
                            } else {
                                b(2, 3, read4);
                            }
                        }
                        i19 += 2;
                        if (i19 < i16) {
                            read5 = this.f34005b[i19] & UnsignedBytes.MAX_VALUE;
                        } else {
                            read5 = this.f34004a.read();
                            if (read5 == i17) {
                                if (i12 > i10) {
                                    byte[] bArr4 = this.f34005b;
                                    bArr4[0] = (byte) i21;
                                    bArr4[1] = (byte) read4;
                                    i14 = 2;
                                    this.f34006c = i14;
                                } else {
                                    a(3, 3);
                                }
                            }
                            i20++;
                        }
                        if ((read5 & 192) != 128) {
                            if (i12 > i10) {
                                byte[] bArr5 = this.f34005b;
                                bArr5[0] = (byte) i21;
                                bArr5[1] = (byte) read4;
                                bArr5[2] = (byte) read5;
                                this.f34006c = i22;
                            } else {
                                b(3, 3, read5);
                            }
                        }
                        int i24 = ((read4 << 6) & 4032) | ((i21 << 12) & 61440) | (read5 & 63);
                        i15 = i12 + 1;
                        cArr[i12] = (char) i24;
                        i20 -= 2;
                        i12 = i15;
                    } else if ((b11 & 248) == 240) {
                        int i25 = i19 + 1;
                        if (i25 < i16) {
                            read = bArr2[i25] & UnsignedBytes.MAX_VALUE;
                        } else {
                            read = this.f34004a.read();
                            if (read == i17) {
                                if (i12 > i10) {
                                    this.f34005b[0] = (byte) i21;
                                    this.f34006c = 1;
                                } else {
                                    a(2, 4);
                                }
                            }
                            i20++;
                        }
                        if ((read & 192) != 128 || ((read & 48) == 0 && (b11 & 7) == 0)) {
                            if (i12 > i10) {
                                byte[] bArr6 = this.f34005b;
                                bArr6[0] = (byte) i21;
                                bArr6[1] = (byte) read;
                                this.f34006c = 2;
                            } else {
                                b(2, 4, read);
                            }
                        }
                        int i26 = i19 + 2;
                        if (i26 < i16) {
                            read2 = this.f34005b[i26] & UnsignedBytes.MAX_VALUE;
                        } else {
                            read2 = this.f34004a.read();
                            if (read2 == i17) {
                                if (i12 > i10) {
                                    byte[] bArr7 = this.f34005b;
                                    bArr7[0] = (byte) i21;
                                    bArr7[1] = (byte) read;
                                    i14 = 2;
                                    this.f34006c = i14;
                                } else {
                                    a(3, 4);
                                }
                            }
                            i20++;
                        }
                        if ((read2 & 192) != 128) {
                            if (i12 > i10) {
                                byte[] bArr8 = this.f34005b;
                                bArr8[0] = (byte) i21;
                                bArr8[1] = (byte) read;
                                bArr8[2] = (byte) read2;
                                this.f34006c = 3;
                            } else {
                                b(3, 4, read2);
                            }
                        }
                        i19 += 3;
                        if (i19 < i16) {
                            read3 = this.f34005b[i19] & UnsignedBytes.MAX_VALUE;
                        } else {
                            read3 = this.f34004a.read();
                            if (read3 == i17) {
                                if (i12 > i10) {
                                    byte[] bArr9 = this.f34005b;
                                    bArr9[0] = (byte) i21;
                                    bArr9[1] = (byte) read;
                                    bArr9[2] = (byte) read2;
                                    i14 = 3;
                                    this.f34006c = i14;
                                } else {
                                    a(4, 4);
                                }
                            }
                            i20++;
                        }
                        if ((read3 & 192) != 128) {
                            if (i12 > i10) {
                                byte[] bArr10 = this.f34005b;
                                bArr10[0] = (byte) i21;
                                bArr10[1] = (byte) read;
                                bArr10[2] = (byte) read2;
                                bArr10[3] = (byte) read3;
                                this.f34006c = 4;
                            } else {
                                b(4, 4, read2);
                            }
                        }
                        int i27 = ((i21 << 2) & 28) | ((read >> 4) & 3);
                        if (i27 > 16) {
                            c(i27);
                        }
                        int i28 = read2 & 63;
                        int i29 = (((i27 - 1) << 6) & 960) | GeneratorBase.SURR1_FIRST | ((read & 15) << 2) | (i28 >> 4);
                        int i30 = ((i28 << 6) & 960) | GeneratorBase.SURR2_FIRST | (read3 & 63);
                        i15 = i12 + 1;
                        cArr[i12] = (char) i29;
                        int i31 = i20 - 2;
                        if (i31 <= i13) {
                            i12 += 2;
                            cArr[i15] = (char) i30;
                            i20 = i31;
                        } else {
                            this.f34007d = i30;
                            i20 -= 3;
                            i12 = i15;
                        }
                    } else if (i12 > i10) {
                        bArr2[0] = (byte) i21;
                        this.f34006c = 1;
                    } else {
                        b(1, 1, i21);
                    }
                    return i12 - i10;
                }
                i19++;
                if (i19 < i16) {
                    read6 = bArr2[i19] & UnsignedBytes.MAX_VALUE;
                } else {
                    read6 = this.f34004a.read();
                    if (read6 == i17) {
                        if (i12 > i10) {
                            this.f34005b[0] = (byte) i21;
                            this.f34006c = 1;
                            return i12 - i10;
                        }
                        a(2, 2);
                    }
                    i20++;
                }
                if ((read6 & 192) != 128) {
                    if (i12 > i10) {
                        byte[] bArr11 = this.f34005b;
                        bArr11[0] = (byte) i21;
                        bArr11[1] = (byte) read6;
                        this.f34006c = i22;
                        return i12 - i10;
                    }
                    b(2, 2, read6);
                }
                i15 = i12 + 1;
                cArr[i12] = (char) ((read6 & 63) | ((i21 << 6) & 1984));
                i20 += i17;
                i12 = i15;
            }
            i19++;
            i17 = -1;
        }
        return i20;
    }
}
