package org.apache.tika.io;

import java.io.InputStream;

/* loaded from: classes.dex */
public class IOUtils {
    public static long skip(InputStream inputStream, long j9, byte[] bArr) {
        if (j9 < 0) {
            throw new IllegalArgumentException("Skip count must be non-negative, actual: " + j9);
        }
        long j10 = j9;
        while (j10 > 0) {
            long read = inputStream.read(bArr, 0, (int) Math.min(j10, bArr.length));
            if (read < 0) {
                break;
            }
            j10 -= read;
        }
        return j9 - j10;
    }
}
