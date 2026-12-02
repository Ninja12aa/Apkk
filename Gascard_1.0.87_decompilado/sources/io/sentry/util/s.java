package io.sentry.util;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f10419a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    static {
        long[] jArr = new long[RecognitionOptions.ITF];
        Arrays.fill(jArr, -1L);
        jArr[48] = 0;
        jArr[49] = 1;
        jArr[50] = 2;
        jArr[51] = 3;
        jArr[52] = 4;
        jArr[53] = 5;
        jArr[54] = 6;
        jArr[55] = 7;
        jArr[56] = 8;
        jArr[57] = 9;
        jArr[97] = 10;
        jArr[98] = 11;
        jArr[99] = 12;
        jArr[100] = 13;
        jArr[101] = 14;
        jArr[102] = 15;
        jArr[65] = 10;
        jArr[66] = 11;
        jArr[67] = 12;
        jArr[68] = 13;
        jArr[69] = 14;
        jArr[70] = 15;
    }

    public static void a(char[] cArr, long j) {
        char[] cArr2 = f10419a;
        cArr[0] = cArr2[(int) (((-1152921504606846976L) & j) >>> 60)];
        cArr[1] = cArr2[(int) ((1080863910568919040L & j) >>> 56)];
        cArr[2] = cArr2[(int) ((67553994410557440L & j) >>> 52)];
        cArr[3] = cArr2[(int) ((4222124650659840L & j) >>> 48)];
        cArr[4] = cArr2[(int) ((263882790666240L & j) >>> 44)];
        cArr[5] = cArr2[(int) ((16492674416640L & j) >>> 40)];
        cArr[6] = cArr2[(int) ((1030792151040L & j) >>> 36)];
        cArr[7] = cArr2[(int) ((64424509440L & j) >>> 32)];
        cArr[8] = cArr2[(int) ((4026531840L & j) >>> 28)];
        cArr[9] = cArr2[(int) ((251658240 & j) >>> 24)];
        cArr[10] = cArr2[(int) ((15728640 & j) >>> 20)];
        cArr[11] = cArr2[(int) ((983040 & j) >>> 16)];
        cArr[12] = cArr2[(int) ((61440 & j) >>> 12)];
        cArr[13] = cArr2[(int) ((3840 & j) >>> 8)];
        cArr[14] = cArr2[(int) ((240 & j) >>> 4)];
        cArr[15] = cArr2[(int) (j & 15)];
    }

    public static String b(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        a(r4, mostSignificantBits);
        char[] cArr = f10419a;
        char[] cArr2 = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, cArr[(int) (((-1152921504606846976L) & leastSignificantBits) >>> 60)], cArr[(int) ((1080863910568919040L & leastSignificantBits) >>> 56)], cArr[(int) ((67553994410557440L & leastSignificantBits) >>> 52)], cArr[(int) ((4222124650659840L & leastSignificantBits) >>> 48)], cArr[(int) ((263882790666240L & leastSignificantBits) >>> 44)], cArr[(int) ((16492674416640L & leastSignificantBits) >>> 40)], cArr[(int) ((1030792151040L & leastSignificantBits) >>> 36)], cArr[(int) ((64424509440L & leastSignificantBits) >>> 32)], cArr[(int) ((4026531840L & leastSignificantBits) >>> 28)], cArr[(int) ((251658240 & leastSignificantBits) >>> 24)], cArr[(int) ((15728640 & leastSignificantBits) >>> 20)], cArr[(int) ((983040 & leastSignificantBits) >>> 16)], cArr[(int) ((61440 & leastSignificantBits) >>> 12)], cArr[(int) ((3840 & leastSignificantBits) >>> 8)], cArr[(int) ((240 & leastSignificantBits) >>> 4)], cArr[(int) (leastSignificantBits & 15)]};
        return new String(cArr2);
    }
}
