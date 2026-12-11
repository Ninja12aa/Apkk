package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class S0 extends F0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8298c;

    public /* synthetic */ S0(int i5) {
        this.f8298c = i5;
    }

    public static int z(long j, byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            F0 f02 = U0.f8299a;
            if (i5 > -12) {
                return -1;
            }
            return i5;
        }
        if (i6 == 1) {
            return U0.c(i5, R0.g(bArr, j));
        }
        if (i6 == 2) {
            return U0.d(i5, R0.g(bArr, j), R0.g(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    @Override // com.google.protobuf.F0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String j(byte[] r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.S0.j(byte[], int, int):java.lang.String");
    }

    @Override // com.google.protobuf.F0
    public final String l(int i5, ByteBuffer byteBuffer, int i6) {
        long j;
        byte e6;
        byte e7;
        switch (this.f8298c) {
            case 0:
                return F0.k(i5, byteBuffer, i6);
            default:
                if ((i5 | i6 | ((byteBuffer.limit() - i5) - i6)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i5), Integer.valueOf(i6)));
                }
                long j6 = R0.f8292c.j(R0.f8296g, byteBuffer) + i5;
                long j7 = i6 + j6;
                char[] cArr = new char[i6];
                int i7 = 0;
                while (true) {
                    j = 1;
                    if (j6 < j7 && (e7 = R0.f8292c.e(j6)) >= 0) {
                        j6++;
                        cArr[i7] = (char) e7;
                        i7++;
                    }
                }
                int i8 = i7;
                while (j6 < j7) {
                    long j8 = j6 + j;
                    Q0 q0 = R0.f8292c;
                    byte e8 = q0.e(j6);
                    if (e8 >= 0) {
                        int i9 = i8 + 1;
                        cArr[i8] = (char) e8;
                        while (j8 < j7 && (e6 = R0.f8292c.e(j8)) >= 0) {
                            j8 += j;
                            cArr[i9] = (char) e6;
                            i9++;
                        }
                        i8 = i9;
                        j6 = j8;
                    } else {
                        if (!(e8 < -32)) {
                            if (e8 < -16) {
                                if (j8 >= j7 - j) {
                                    throw X.b();
                                }
                                long j9 = j6 + 2;
                                j6 += 3;
                                F0.c(e8, q0.e(j8), q0.e(j9), cArr, i8);
                                i8++;
                            } else {
                                if (j8 >= j7 - 2) {
                                    throw X.b();
                                }
                                byte e9 = q0.e(j8);
                                long j10 = j6 + 3;
                                byte e10 = q0.e(j6 + 2);
                                j6 += 4;
                                F0.a(e8, e9, e10, q0.e(j10), cArr, i8);
                                i8 += 2;
                            }
                        } else {
                            if (j8 >= j7) {
                                throw X.b();
                            }
                            j6 += 2;
                            F0.b(e8, q0.e(j8), cArr, i8);
                            i8++;
                        }
                    }
                    j = 1;
                }
                return new String(cArr, 0, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return r27 + r3;
     */
    @Override // com.google.protobuf.F0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int q(java.lang.String r25, byte[] r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.S0.q(java.lang.String, byte[], int, int):int");
    }

    @Override // com.google.protobuf.F0
    public final int w(byte[] bArr, int i5, int i6) {
        int i7;
        long j;
        int i8 = i5;
        switch (this.f8298c) {
            case 0:
                break;
            default:
                if ((i8 | i6 | (bArr.length - i6)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i8), Integer.valueOf(i6)));
                }
                long j6 = i8;
                int i9 = (int) (i6 - j6);
                long j7 = 1;
                if (i9 < 16) {
                    i7 = 0;
                } else {
                    int i10 = 8 - (((int) j6) & 7);
                    long j8 = j6;
                    i7 = 0;
                    while (true) {
                        if (i7 < i10) {
                            long j9 = j8 + 1;
                            if (R0.g(bArr, j8) >= 0) {
                                i7++;
                                j8 = j9;
                            }
                        } else {
                            while (true) {
                                int i11 = i7 + 8;
                                if (i11 <= i9) {
                                    if ((R0.f8292c.j(R0.f8295f + j8, bArr) & (-9187201950435737472L)) == 0) {
                                        j8 += 8;
                                        i7 = i11;
                                    }
                                }
                            }
                            while (true) {
                                if (i7 < i9) {
                                    long j10 = j8 + 1;
                                    if (R0.g(bArr, j8) >= 0) {
                                        i7++;
                                        j8 = j10;
                                    }
                                } else {
                                    i7 = i9;
                                }
                            }
                        }
                    }
                }
                int i12 = i9 - i7;
                long j11 = j6 + i7;
                while (true) {
                    byte b2 = 0;
                    while (true) {
                        if (i12 > 0) {
                            long j12 = j11 + j7;
                            b2 = R0.g(bArr, j11);
                            if (b2 >= 0) {
                                i12--;
                                j11 = j12;
                            } else {
                                j11 = j12;
                            }
                        }
                    }
                    if (i12 == 0) {
                        return 0;
                    }
                    int i13 = i12 - 1;
                    if (b2 < -32) {
                        if (i13 == 0) {
                            return b2;
                        }
                        i12 -= 2;
                        if (b2 >= -62) {
                            long j13 = j11 + j7;
                            if (R0.g(bArr, j11) <= -65) {
                                j = j7;
                                j11 = j13;
                                j7 = j;
                            }
                        }
                    } else if (b2 >= -16) {
                        j = j7;
                        if (i13 < 3) {
                            return z(j11, bArr, b2, i13);
                        }
                        i12 -= 4;
                        long j14 = j11 + j;
                        byte g2 = R0.g(bArr, j11);
                        if (g2 <= -65) {
                            if ((((g2 + 112) + (b2 << 28)) >> 30) == 0) {
                                long j15 = 2 + j11;
                                if (R0.g(bArr, j14) <= -65) {
                                    j11 += 3;
                                    if (R0.g(bArr, j15) <= -65) {
                                        j7 = j;
                                    }
                                }
                            }
                        }
                    } else {
                        if (i13 < 2) {
                            return z(j11, bArr, b2, i13);
                        }
                        i12 -= 3;
                        j = j7;
                        long j16 = j11 + j;
                        byte g6 = R0.g(bArr, j11);
                        if (g6 <= -65 && ((b2 != -32 || g6 >= -96) && (b2 != -19 || g6 < -96))) {
                            j11 += 2;
                            if (R0.g(bArr, j16) <= -65) {
                                j7 = j;
                            }
                        }
                    }
                }
                return -1;
        }
        while (i8 < i6 && bArr[i8] >= 0) {
            i8++;
        }
        if (i8 < i6) {
            while (i8 < i6) {
                int i14 = i8 + 1;
                byte b4 = bArr[i8];
                if (b4 < 0) {
                    if (b4 < -32) {
                        if (i14 >= i6) {
                            return b4;
                        }
                        if (b4 >= -62) {
                            i8 += 2;
                            if (bArr[i14] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b4 < -16) {
                        if (i14 >= i6 - 1) {
                            return U0.a(bArr, i14, i6);
                        }
                        int i15 = i8 + 2;
                        byte b6 = bArr[i14];
                        if (b6 <= -65 && ((b4 != -32 || b6 >= -96) && (b4 != -19 || b6 < -96))) {
                            i8 += 3;
                            if (bArr[i15] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i14 >= i6 - 2) {
                        return U0.a(bArr, i14, i6);
                    }
                    int i16 = i8 + 2;
                    byte b7 = bArr[i14];
                    if (b7 <= -65) {
                        if ((((b7 + 112) + (b4 << 28)) >> 30) == 0) {
                            int i17 = i8 + 3;
                            if (bArr[i16] <= -65) {
                                i8 += 4;
                                if (bArr[i17] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                i8 = i14;
            }
        }
        return 0;
    }
}
