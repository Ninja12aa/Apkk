package org.apache.commons.lang;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.android.gms.common.api.Api;
import com.medallia.digital.mobilesdk.j3;
import java.util.Random;

/* loaded from: classes3.dex */
public class RandomStringUtils {
    private static final Random RANDOM = new Random();

    public static String random(int i10) {
        return random(i10, false, false);
    }

    public static String randomAlphabetic(int i10) {
        return random(i10, true, false);
    }

    public static String randomAlphanumeric(int i10) {
        return random(i10, true, true);
    }

    public static String randomAscii(int i10) {
        return random(i10, 32, j3.f23712d, false, false);
    }

    public static String randomNumeric(int i10) {
        return random(i10, false, true);
    }

    public static String random(int i10, int i11, int i12, boolean z10, boolean z11) {
        return random(i10, i11, i12, z10, z11, null, RANDOM);
    }

    public static String random(int i10, int i11, int i12, boolean z10, boolean z11, char[] cArr) {
        return random(i10, i11, i12, z10, z11, cArr, RANDOM);
    }

    public static String random(int i10, int i11, int i12, boolean z10, boolean z11, char[] cArr, Random random) {
        if (i10 == 0) {
            return "";
        }
        if (i10 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Requested random string length ");
            stringBuffer.append(i10);
            stringBuffer.append(" is less than 0.");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (i11 == 0 && i12 == 0) {
            if (z10 || z11) {
                i12 = 123;
                i11 = 32;
            } else {
                i11 = 0;
                i12 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            }
        }
        char[] cArr2 = new char[i10];
        int i13 = i12 - i11;
        while (true) {
            int i14 = i10 - 1;
            if (i10 == 0) {
                return new String(cArr2);
            }
            int nextInt = random.nextInt(i13) + i11;
            char c10 = cArr == null ? (char) nextInt : cArr[nextInt];
            if ((z10 && Character.isLetter(c10)) || ((z11 && Character.isDigit(c10)) || (!z10 && !z11))) {
                if (c10 < 56320 || c10 > 57343) {
                    if (c10 < 55296 || c10 > 56191) {
                        if (c10 < 56192 || c10 > 56319) {
                            cArr2[i14] = c10;
                            i10 = i14;
                        }
                    } else if (i14 != 0) {
                        cArr2[i14] = (char) (random.nextInt(128) + GeneratorBase.SURR2_FIRST);
                        i10 -= 2;
                        cArr2[i10] = c10;
                    }
                } else if (i14 != 0) {
                    cArr2[i14] = c10;
                    i10 -= 2;
                    cArr2[i10] = (char) (random.nextInt(128) + GeneratorBase.SURR1_FIRST);
                }
            }
        }
    }

    public static String random(int i10, String str) {
        return str == null ? random(i10, 0, 0, false, false, null, RANDOM) : random(i10, str.toCharArray());
    }

    public static String random(int i10, boolean z10, boolean z11) {
        return random(i10, 0, 0, z10, z11);
    }

    public static String random(int i10, char[] cArr) {
        int length;
        boolean z10;
        boolean z11;
        Random random;
        int i11;
        char[] cArr2;
        if (cArr == null) {
            length = 0;
            z10 = false;
            z11 = false;
            cArr2 = null;
            random = RANDOM;
            i11 = i10;
        } else {
            length = cArr.length;
            z10 = false;
            z11 = false;
            random = RANDOM;
            i11 = i10;
            cArr2 = cArr;
        }
        return random(i11, 0, length, z10, z11, cArr2, random);
    }
}
