package O2;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import n0.AbstractC1470q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.p8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0313p8 {
    /* JADX WARN: Type inference failed for: r0v14, types: [n0.q, x0.b] */
    public static x0.b a(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i6 = duplicate.getShort() & 65535;
        if (i6 <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    int i8 = duplicate.getInt();
                    duplicate.position(duplicate.position() + 4);
                    j = duplicate.getInt() & 4294967295L;
                    duplicate.position(duplicate.position() + 4);
                    if (1835365473 == i8) {
                        break;
                    }
                    i7++;
                } else {
                    j = -1;
                    break;
                }
            }
            if (j != -1) {
                duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
                duplicate.position(duplicate.position() + 12);
                long j6 = duplicate.getInt() & 4294967295L;
                for (int i9 = 0; i9 < j6; i9++) {
                    int i10 = duplicate.getInt();
                    long j7 = duplicate.getInt() & 4294967295L;
                    duplicate.getInt();
                    if (1164798569 == i10 || 1701669481 == i10) {
                        duplicate.position((int) (j7 + j));
                        ?? abstractC1470q = new AbstractC1470q();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        abstractC1470q.f12100Q = duplicate;
                        abstractC1470q.f12097H = position;
                        int i11 = position - duplicate.getInt(position);
                        abstractC1470q.f12098L = i11;
                        abstractC1470q.f12099M = ((ByteBuffer) abstractC1470q.f12100Q).getShort(i11);
                        return abstractC1470q;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }
}
