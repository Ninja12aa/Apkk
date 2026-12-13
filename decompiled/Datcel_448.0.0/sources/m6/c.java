package m6;

import B.j;
import java.math.BigInteger;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f14265a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f14266b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: c, reason: collision with root package name */
    public static final BigInteger[] f14267c;

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f14267c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = valueOf;
        int i9 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f14267c;
            if (i9 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i9] = bigIntegerArr2[i9 - 1].multiply(valueOf);
            i9++;
        }
    }

    public static String a(int[] iArr, int i9) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i10 = 0; i10 < i9; i10++) {
            bigInteger = bigInteger.add(f14267c[(i9 - i10) - 1].multiply(BigInteger.valueOf(iArr[i10])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw V5.e.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        r10.append(a(r0, r3));
        r3 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0038 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(int[] iArr, int i9, StringBuilder sb) {
        int[] iArr2 = new int[15];
        boolean z8 = false;
        int i10 = 0;
        while (true) {
            int i11 = iArr[0];
            if (i9 < i11 && !z8) {
                int i12 = i9 + 1;
                int i13 = iArr[i9];
                if (i12 == i11) {
                    z8 = true;
                }
                if (i13 < 900) {
                    iArr2[i10] = i13;
                    i10++;
                } else {
                    if (i13 != 900 && i13 != 901 && i13 != 928) {
                        switch (i13) {
                        }
                        if (i10 % 15 == 0 || i13 == 902 || z8) {
                        }
                    }
                    z8 = true;
                    if (i10 % 15 == 0) {
                    }
                }
                i9 = i12;
                if (i10 % 15 == 0) {
                }
            }
        }
        return i9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a5, code lost:
    
        if (r12 != 900) goto L43;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0035. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0038. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:92:0x00f0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(int[] iArr, int i9, StringBuilder sb) {
        char c3;
        char c9;
        int i10;
        int i11 = 1;
        int i12 = (iArr[0] - i9) << 1;
        int[] iArr2 = new int[i12];
        int[] iArr3 = new int[i12];
        int i13 = i9;
        boolean z8 = false;
        int i14 = 0;
        while (i13 < iArr[0] && !z8) {
            int i15 = i13 + 1;
            int i16 = iArr[i13];
            if (i16 < 900) {
                iArr2[i14] = i16 / 30;
                iArr2[i14 + 1] = i16 % 30;
                i14 += 2;
            } else if (i16 != 913) {
                if (i16 != 928) {
                    switch (i16) {
                        case 900:
                            iArr2[i14] = 900;
                            i14++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i16) {
                            }
                    }
                }
                z8 = true;
            } else {
                iArr2[i14] = 913;
                i13 += 2;
                iArr3[i14] = iArr[i15];
                i14++;
            }
            i13 = i15;
        }
        int i17 = 0;
        int i18 = 1;
        int i19 = 1;
        while (i17 < i14) {
            int i20 = iArr2[i17];
            int d4 = j.d(i18);
            char c10 = ' ';
            if (d4 != 0) {
                if (d4 != i11) {
                    if (d4 != 2) {
                        char[] cArr = f14265a;
                        if (d4 != 3) {
                            if (d4 != 4) {
                                if (d4 == 5) {
                                    if (i20 < 29) {
                                        c10 = cArr[i20];
                                        i18 = i19;
                                        c9 = c10;
                                        c3 = 913;
                                    } else {
                                        if (i20 != 29 && i20 != 900) {
                                            if (i20 == 913) {
                                                sb.append((char) iArr3[i17]);
                                            }
                                            i18 = i19;
                                        }
                                        c3 = 913;
                                        c9 = 0;
                                        i18 = 1;
                                    }
                                }
                                c3 = 913;
                                c9 = 0;
                            } else if (i20 < 26) {
                                c9 = (char) (i20 + 65);
                                i18 = i19;
                                c3 = 913;
                            } else {
                                if (i20 != 26) {
                                }
                                i18 = i19;
                                c9 = c10;
                                c3 = 913;
                            }
                        } else if (i20 < 29) {
                            c10 = cArr[i20];
                            c9 = c10;
                            c3 = 913;
                        } else {
                            if (i20 != 29) {
                                if (i20 != 900) {
                                    if (i20 == 913) {
                                        sb.append((char) iArr3[i17]);
                                    }
                                    c3 = 913;
                                    c9 = 0;
                                }
                                i18 = 1;
                                c3 = 913;
                                c9 = 0;
                            }
                            c3 = 913;
                            c9 = 0;
                            i18 = 1;
                        }
                    } else {
                        if (i20 < 25) {
                            c10 = f14266b[i20];
                        } else {
                            if (i20 != 900) {
                                if (i20 != 913) {
                                    switch (i20) {
                                        case 25:
                                            i18 = 4;
                                            break;
                                        case 27:
                                            i18 = 2;
                                            break;
                                        case 28:
                                            c3 = 913;
                                            c9 = 0;
                                            i18 = 1;
                                            break;
                                        case 29:
                                            i19 = i18;
                                            i18 = 6;
                                            break;
                                    }
                                } else {
                                    sb.append((char) iArr3[i17]);
                                }
                                c3 = 913;
                                c9 = 0;
                            }
                            i18 = 1;
                            c3 = 913;
                            c9 = 0;
                        }
                        c9 = c10;
                        c3 = 913;
                    }
                } else if (i20 < 26) {
                    i10 = i20 + 97;
                    c9 = (char) i10;
                    c3 = 913;
                } else {
                    if (i20 != 900) {
                        if (i20 != 913) {
                            switch (i20) {
                                case 26:
                                    c9 = c10;
                                    c3 = 913;
                                    break;
                                case 27:
                                    i19 = i18;
                                    c9 = 0;
                                    i18 = 5;
                                    c3 = 913;
                                    break;
                                case 28:
                                    i18 = 3;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr3[i17]);
                        }
                        c3 = 913;
                        c9 = 0;
                    }
                    i18 = 1;
                    c3 = 913;
                    c9 = 0;
                }
                if (c9 == 0) {
                    sb.append(c9);
                }
                i17++;
                i11 = 1;
            } else if (i20 < 26) {
                i10 = i20 + 65;
                c9 = (char) i10;
                c3 = 913;
                if (c9 == 0) {
                }
                i17++;
                i11 = 1;
            } else {
                if (i20 != 900) {
                    c3 = 913;
                    if (i20 != 913) {
                        switch (i20) {
                            case 26:
                                c9 = ' ';
                                break;
                            case 27:
                                i18 = 2;
                                break;
                            case 28:
                                i18 = 3;
                                break;
                            case 29:
                                i19 = i18;
                                i18 = 6;
                                break;
                        }
                        if (c9 == 0) {
                        }
                        i17++;
                        i11 = 1;
                    } else {
                        sb.append((char) iArr3[i17]);
                    }
                } else {
                    c3 = 913;
                    i18 = 1;
                }
                c9 = 0;
                if (c9 == 0) {
                }
                i17++;
                i11 = 1;
            }
        }
        return i13;
    }
}
