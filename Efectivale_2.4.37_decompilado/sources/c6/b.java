package c6;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a */
    private static final char[] f5739a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Code restructure failed: missing block: B:204:0x0065, code lost:
    
        r6 = g5.r.f11914a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01af, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(byte[] bArr, int i6) {
        int i7;
        byte b7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int length = bArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        loop0: while (true) {
            if (i13 >= length) {
                break;
            }
            byte b8 = bArr[i13];
            if (b8 >= 0) {
                int i16 = i15 + 1;
                if (i15 == i6) {
                    break;
                }
                if ((b8 == 10 || b8 == 13 || ((b8 < 0 || b8 >= 32) && (Byte.MAX_VALUE > b8 || b8 >= 160))) && b8 != 65533) {
                    if (b8 < 65536) {
                        i7 = 1;
                    } else {
                        i7 = 2;
                    }
                    i14 += i7;
                    i13++;
                    while (true) {
                        i15 = i16;
                        if (i13 >= length || (b7 = bArr[i13]) < 0) {
                            break;
                        }
                        i13++;
                        i16 = i15 + 1;
                        if (i15 == i6) {
                            return i14;
                        }
                        if ((b7 == 10 || b7 == 13 || ((b7 < 0 || b7 >= 32) && (Byte.MAX_VALUE > b7 || b7 >= 160))) && b7 != 65533) {
                            if (b7 < 65536) {
                                i8 = 1;
                            } else {
                                i8 = 2;
                            }
                            i14 += i8;
                        }
                    }
                }
            } else if ((b8 >> 5) == -2) {
                int i17 = i13 + 1;
                if (length <= i17) {
                    if (i15 == i6) {
                        break;
                    }
                    return -1;
                }
                byte b9 = bArr[i17];
                if ((b9 & 192) == 128) {
                    int i18 = (b8 << 6) ^ (b9 ^ 3968);
                    if (i18 < 128) {
                        if (i15 == i6) {
                            break;
                        }
                        return -1;
                    }
                    int i19 = i15 + 1;
                    if (i15 == i6) {
                        break;
                    }
                    if ((i18 == 10 || i18 == 13 || ((i18 < 0 || i18 >= 32) && (127 > i18 || i18 >= 160))) && i18 != 65533) {
                        if (i18 < 65536) {
                            i9 = 1;
                        } else {
                            i9 = 2;
                        }
                        i14 += i9;
                        g5.r rVar = g5.r.f11914a;
                        i13 += 2;
                        i15 = i19;
                    }
                } else {
                    if (i15 == i6) {
                        break;
                    }
                    return -1;
                }
            } else if ((b8 >> 4) == -2) {
                int i20 = i13 + 2;
                if (length <= i20) {
                    if (i15 == i6) {
                        break;
                    }
                    return -1;
                }
                byte b10 = bArr[i13 + 1];
                if ((b10 & 192) == 128) {
                    byte b11 = bArr[i20];
                    if ((b11 & 192) == 128) {
                        int i21 = (b8 << 12) ^ ((b11 ^ (-123008)) ^ (b10 << 6));
                        if (i21 < 2048) {
                            if (i15 == i6) {
                                break;
                            }
                            return -1;
                        }
                        if (55296 <= i21 && i21 < 57344) {
                            if (i15 == i6) {
                                break;
                            }
                            return -1;
                        }
                        i10 = i15 + 1;
                        if (i15 == i6) {
                            break;
                        }
                        if ((i21 == 10 || i21 == 13 || ((i21 < 0 || i21 >= 32) && (127 > i21 || i21 >= 160))) && i21 != 65533) {
                            if (i21 < 65536) {
                                i12 = 1;
                            } else {
                                i12 = 2;
                            }
                            i14 += i12;
                            g5.r rVar2 = g5.r.f11914a;
                            i13 += 3;
                            i15 = i10;
                        }
                    } else {
                        if (i15 == i6) {
                            break;
                        }
                        return -1;
                    }
                } else {
                    if (i15 == i6) {
                        break;
                    }
                    return -1;
                }
            } else if ((b8 >> 3) == -2) {
                int i22 = i13 + 3;
                if (length <= i22) {
                    if (i15 == i6) {
                        break;
                    }
                    return -1;
                }
                byte b12 = bArr[i13 + 1];
                if ((b12 & 192) == 128) {
                    byte b13 = bArr[i13 + 2];
                    if ((b13 & 192) == 128) {
                        byte b14 = bArr[i22];
                        if ((b14 & 192) == 128) {
                            int i23 = (b8 << 18) ^ (((b14 ^ 3678080) ^ (b13 << 6)) ^ (b12 << 12));
                            if (i23 > 1114111) {
                                if (i15 == i6) {
                                    break;
                                }
                                return -1;
                            }
                            if (55296 <= i23 && i23 < 57344) {
                                if (i15 == i6) {
                                    break;
                                }
                                return -1;
                            }
                            if (i23 < 65536) {
                                if (i15 == i6) {
                                    break;
                                }
                                return -1;
                            }
                            i10 = i15 + 1;
                            if (i15 == i6) {
                                break;
                            }
                            if ((i23 == 10 || i23 == 13 || ((i23 < 0 || i23 >= 32) && (127 > i23 || i23 >= 160))) && i23 != 65533) {
                                if (i23 < 65536) {
                                    i11 = 1;
                                } else {
                                    i11 = 2;
                                }
                                i14 += i11;
                                g5.r rVar3 = g5.r.f11914a;
                                i13 += 4;
                                i15 = i10;
                            }
                        } else {
                            if (i15 == i6) {
                                break;
                            }
                            return -1;
                        }
                    } else {
                        if (i15 == i6) {
                            break;
                        }
                        return -1;
                    }
                } else {
                    if (i15 == i6) {
                        break;
                    }
                    return -1;
                }
            } else {
                if (i15 == i6) {
                    break;
                }
                return -1;
            }
        }
        return -1;
    }

    public static final void c(okio.f fVar, okio.e eVar, int i6, int i7) {
        s5.h.f(fVar, "<this>");
        s5.h.f(eVar, "buffer");
        eVar.write(fVar.f(), i6, i7);
    }

    public static final char[] d() {
        return f5739a;
    }
}
