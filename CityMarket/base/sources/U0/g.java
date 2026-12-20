package U0;

import androidx.annotation.NonNull;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;

/* JADX INFO: compiled from: MetadataListReader.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: compiled from: MetadataListReader.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ByteBuffer f8251a;

        public a(@NonNull ByteBuffer byteBuffer) {
            this.f8251a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        public final void a(int i10) {
            ByteBuffer byteBuffer = this.f8251a;
            byteBuffer.position(byteBuffer.position() + i10);
        }
    }

    /* JADX INFO: compiled from: MetadataListReader.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f8252a;

        public b(long j10, long j11) {
            this.f8252a = j10;
        }
    }

    private g() {
    }

    public static V0.b a(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j10;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        a aVar = new a(byteBufferDuplicate);
        aVar.a(4);
        ByteBuffer byteBuffer = aVar.f8251a;
        int i10 = byteBuffer.getShort() & 65535;
        if (i10 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        aVar.a(6);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= i10) {
                j10 = -1;
                break;
            }
            int i13 = byteBuffer.getInt();
            aVar.a(4);
            j10 = ((long) byteBuffer.getInt()) & KeyboardMap.kValueMask;
            aVar.a(4);
            if (1835365473 == i13) {
                break;
            }
            i12++;
        }
        if (j10 != -1) {
            aVar.a((int) (j10 - ((long) byteBuffer.position())));
            aVar.a(12);
            long j11 = ((long) byteBuffer.getInt()) & KeyboardMap.kValueMask;
            while (i11 < j11) {
                int i14 = byteBuffer.getInt();
                long j12 = ((long) byteBuffer.getInt()) & KeyboardMap.kValueMask;
                long j13 = j11;
                long j14 = ((long) byteBuffer.getInt()) & KeyboardMap.kValueMask;
                if (1164798569 == i14 || 1701669481 == i14) {
                    byteBufferDuplicate.position((int) new b(j12 + j10, j14).f8252a);
                    V0.b bVar = new V0.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f8417b = byteBufferDuplicate;
                    bVar.f8416a = iPosition;
                    int i15 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f8418c = i15;
                    bVar.f8419d = bVar.f8417b.getShort(i15);
                    return bVar;
                }
                i11++;
                j11 = j13;
            }
        }
        throw new IOException("Cannot read metadata.");
    }
}
