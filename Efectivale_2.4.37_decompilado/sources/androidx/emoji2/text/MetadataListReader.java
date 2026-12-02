package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class MetadataListReader {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OpenTypeReader {
        int a();

        void b(int i6);

        long c();

        long getPosition();

        int readUnsignedShort();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements OpenTypeReader {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3239a;

        a(ByteBuffer byteBuffer) {
            this.f3239a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int a() {
            return this.f3239a.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public void b(int i6) {
            ByteBuffer byteBuffer = this.f3239a;
            byteBuffer.position(byteBuffer.position() + i6);
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long c() {
            return MetadataListReader.c(this.f3239a.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.f3239a.position();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() {
            return MetadataListReader.d(this.f3239a.getShort());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final long f3240a;

        /* renamed from: b, reason: collision with root package name */
        private final long f3241b;

        b(long j6, long j7) {
            this.f3240a = j6;
            this.f3241b = j7;
        }

        long a() {
            return this.f3240a;
        }
    }

    private static b a(OpenTypeReader openTypeReader) {
        long j6;
        openTypeReader.b(4);
        int readUnsignedShort = openTypeReader.readUnsignedShort();
        if (readUnsignedShort <= 100) {
            openTypeReader.b(6);
            int i6 = 0;
            while (true) {
                if (i6 < readUnsignedShort) {
                    int a7 = openTypeReader.a();
                    openTypeReader.b(4);
                    j6 = openTypeReader.c();
                    openTypeReader.b(4);
                    if (1835365473 == a7) {
                        break;
                    }
                    i6++;
                } else {
                    j6 = -1;
                    break;
                }
            }
            if (j6 != -1) {
                openTypeReader.b((int) (j6 - openTypeReader.getPosition()));
                openTypeReader.b(12);
                long c7 = openTypeReader.c();
                for (int i7 = 0; i7 < c7; i7++) {
                    int a8 = openTypeReader.a();
                    long c8 = openTypeReader.c();
                    long c9 = openTypeReader.c();
                    if (1164798569 == a8 || 1701669481 == a8) {
                        return new b(c8 + j6, c9);
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.emoji2.text.flatbuffer.b b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new a(duplicate)).a());
        return androidx.emoji2.text.flatbuffer.b.h(duplicate);
    }

    static long c(int i6) {
        return i6 & 4294967295L;
    }

    static int d(short s6) {
        return s6 & 65535;
    }
}
