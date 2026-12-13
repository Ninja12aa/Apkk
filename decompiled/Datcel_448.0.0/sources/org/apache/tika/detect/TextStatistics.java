package org.apache.tika.detect;

import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public class TextStatistics {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final int[] counts = new int[256];
    private int total = 0;

    private int countSafeControl() {
        return count(27) + count(12) + count(13) + count(10) + count(9);
    }

    public void addData(byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int[] iArr = this.counts;
            int i12 = bArr[i9 + i11] & ForkServer.ERROR;
            iArr[i12] = iArr[i12] + 1;
            this.total++;
        }
    }

    public int count() {
        return this.total;
    }

    public int countControl() {
        return count(0, 32) - countSafeControl();
    }

    public int countEightBit() {
        return count(128, 256);
    }

    public int countSafeAscii() {
        return count(32, 128) + countSafeControl();
    }

    public boolean isMostlyAscii() {
        int count = count(0, 32);
        int count2 = count(32, 128);
        int countSafeControl = countSafeControl();
        int i9 = this.total;
        return i9 > 0 && (count - countSafeControl) * 100 < i9 * 2 && (count2 + countSafeControl) * 100 > i9 * 90;
    }

    public boolean looksLikeUTF8() {
        int count = count(0, 32);
        int count2 = count(32, 128);
        int countSafeControl = countSafeControl();
        int[] iArr = {count(192, 224), count(224, 240), count(240, 248)};
        int i9 = 0;
        int i10 = 0;
        while (i9 < 3) {
            int i11 = iArr[i9];
            count2 += i11;
            i9++;
            i10 += i11 * i9;
        }
        int count3 = count(128, 192);
        return count2 > 0 && count3 <= i10 && count3 >= i10 - 3 && count(248, 256) == 0 && (count - countSafeControl) * 100 < count2 * 2;
    }

    public int count(int i9) {
        return this.counts[i9 & 255];
    }

    private int count(int i9, int i10) {
        int i11 = 0;
        while (i9 < i10) {
            i11 += this.counts[i9];
            i9++;
        }
        return i11;
    }
}
