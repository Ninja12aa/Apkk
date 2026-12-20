package org.apache.commons.io;

import java.io.OutputStream;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class HexDump {
    public static final String EOL = System.getProperty("line.separator");
    private static final char[] _hexcodes = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final int[] _shifts = {28, 24, 20, 16, 12, 8, 4, 0};

    private static StringBuilder dump(StringBuilder sb2, byte b10) {
        for (int i10 = 0; i10 < 2; i10++) {
            sb2.append(_hexcodes[(b10 >> _shifts[i10 + 6]) & 15]);
        }
        return sb2;
    }

    private static StringBuilder dump(StringBuilder sb2, long j10) {
        for (int i10 = 0; i10 < 8; i10++) {
            sb2.append(_hexcodes[((int) (j10 >> _shifts[i10])) & 15]);
        }
        return sb2;
    }

    public static void dump(byte[] bArr, long j10, OutputStream outputStream, int i10) {
        if (i10 < 0 || i10 >= bArr.length) {
            throw new ArrayIndexOutOfBoundsException("illegal index: " + i10 + " into array of length " + bArr.length);
        }
        if (outputStream == null) {
            throw new IllegalArgumentException("cannot write to nullstream");
        }
        long j11 = j10 + i10;
        StringBuilder sb2 = new StringBuilder(74);
        while (i10 < bArr.length) {
            int length = bArr.length - i10;
            if (length > 16) {
                length = 16;
            }
            dump(sb2, j11).append(PolyshapeWriter.KEY_SEPERATOR);
            for (int i11 = 0; i11 < 16; i11++) {
                if (i11 < length) {
                    dump(sb2, bArr[i11 + i10]);
                } else {
                    sb2.append("  ");
                }
                sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            }
            for (int i12 = 0; i12 < length; i12++) {
                byte b10 = bArr[i12 + i10];
                sb2.append((b10 < 32 || b10 >= Byte.MAX_VALUE) ? '.' : (char) b10);
            }
            sb2.append(EOL);
            outputStream.write(sb2.toString().getBytes());
            outputStream.flush();
            sb2.setLength(0);
            j11 += length;
            i10 += 16;
        }
    }
}
