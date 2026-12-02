package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a, reason: collision with root package name */
    static final byte[] f6481a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b, reason: collision with root package name */
    static final byte[] f6482b = "MPF".getBytes(Charset.forName("UTF-8"));

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f6483c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Reader {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a extends IOException {
            a() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a();

        int b(byte[] bArr, int i6);

        short c();

        long skip(long j6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a implements Reader {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f6484a;

        a(ByteBuffer byteBuffer) {
            this.f6484a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] bArr, int i6) {
            int min = Math.min(i6, this.f6484a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f6484a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() {
            if (this.f6484a.remaining() >= 1) {
                return (short) (this.f6484a.get() & 255);
            }
            throw new Reader.a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j6) {
            int min = (int) Math.min(this.f6484a.remaining(), j6);
            ByteBuffer byteBuffer = this.f6484a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f6485a;

        b(byte[] bArr, int i6) {
            this.f6485a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i6);
        }

        private boolean c(int i6, int i7) {
            if (this.f6485a.remaining() - i6 >= i7) {
                return true;
            }
            return false;
        }

        short a(int i6) {
            if (c(i6, 2)) {
                return this.f6485a.getShort(i6);
            }
            return (short) -1;
        }

        int b(int i6) {
            if (c(i6, 4)) {
                return this.f6485a.getInt(i6);
            }
            return -1;
        }

        int d() {
            return this.f6485a.remaining();
        }

        void e(ByteOrder byteOrder) {
            this.f6485a.order(byteOrder);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class c implements Reader {

        /* renamed from: a, reason: collision with root package name */
        private final InputStream f6486a;

        c(InputStream inputStream) {
            this.f6486a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int b(byte[] bArr, int i6) {
            int i7 = 0;
            int i8 = 0;
            while (i7 < i6 && (i8 = this.f6486a.read(bArr, i7, i6 - i7)) != -1) {
                i7 += i8;
            }
            if (i7 == 0 && i8 == -1) {
                throw new Reader.a();
            }
            return i7;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short c() {
            int read = this.f6486a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j6) {
            if (j6 < 0) {
                return 0L;
            }
            long j7 = j6;
            while (j7 > 0) {
                long skip = this.f6486a.skip(j7);
                if (skip <= 0) {
                    if (this.f6486a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j7 -= skip;
            }
            return j6 - j7;
        }
    }

    private static int g(int i6, int i7) {
        return i6 + 2 + (i7 * 12);
    }

    private int h(Reader reader, ArrayPool arrayPool) {
        int p6;
        try {
            if (!j(reader.a()) || (p6 = p(reader)) == -1) {
                return -1;
            }
            byte[] bArr = (byte[]) arrayPool.d(p6, byte[].class);
            try {
                return s(reader, bArr, p6);
            } finally {
                arrayPool.put(bArr);
            }
        } catch (Reader.a unused) {
            return -1;
        }
    }

    private ImageHeaderParser.ImageType i(Reader reader) {
        try {
            int a7 = reader.a();
            if (a7 == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int c7 = (a7 << 8) | reader.c();
            if (c7 == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int c8 = (c7 << 8) | reader.c();
            if (c8 == -1991225785) {
                reader.skip(21L);
                try {
                    if (reader.c() >= 3) {
                        return ImageHeaderParser.ImageType.PNG_A;
                    }
                    return ImageHeaderParser.ImageType.PNG;
                } catch (Reader.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (c8 != 1380533830) {
                return t(reader, c8);
            }
            reader.skip(4L);
            if (((reader.a() << 16) | reader.a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int a8 = (reader.a() << 16) | reader.a();
            if ((a8 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i6 = a8 & 255;
            if (i6 == 88) {
                reader.skip(4L);
                short c9 = reader.c();
                if ((c9 & 2) != 0) {
                    return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                }
                if ((c9 & 16) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
            if (i6 == 76) {
                reader.skip(4L);
                if ((reader.c() & 8) != 0) {
                    return ImageHeaderParser.ImageType.WEBP_A;
                }
                return ImageHeaderParser.ImageType.WEBP;
            }
            return ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    private static boolean j(int i6) {
        if ((i6 & 65496) != 65496 && i6 != 19789 && i6 != 18761) {
            return false;
        }
        return true;
    }

    private boolean k(byte[] bArr, int i6) {
        return n(bArr, i6, f6481a);
    }

    private boolean l(Reader reader, ArrayPool arrayPool) {
        if (i(reader) != ImageHeaderParser.ImageType.JPEG) {
            return false;
        }
        int o6 = o(reader);
        while (o6 > 0) {
            byte[] bArr = (byte[]) arrayPool.d(o6, byte[].class);
            try {
                if (m(reader, bArr, o6)) {
                    arrayPool.put(bArr);
                    return true;
                }
                arrayPool.put(bArr);
                o6 = o(reader);
            } catch (Throwable th) {
                arrayPool.put(bArr);
                throw th;
            }
        }
        return false;
    }

    private boolean m(Reader reader, byte[] bArr, int i6) {
        if (reader.b(bArr, i6) != i6) {
            return false;
        }
        return n(bArr, i6, f6482b);
    }

    private boolean n(byte[] bArr, int i6, byte[] bArr2) {
        boolean z6;
        if (bArr != null && bArr2 != null && i6 > bArr2.length) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            for (int i7 = 0; i7 < bArr2.length; i7++) {
                if (bArr[i7] != bArr2[i7]) {
                    return false;
                }
            }
        }
        return z6;
    }

    private int o(Reader reader) {
        return q(reader, 226);
    }

    private int p(Reader reader) {
        return q(reader, 225);
    }

    private int q(Reader reader, int i6) {
        short c7;
        while (reader.c() == 255 && (c7 = reader.c()) != 218 && c7 != 217) {
            int a7 = reader.a() - 2;
            if (c7 != i6) {
                long j6 = a7;
                if (reader.skip(j6) != j6) {
                    return -1;
                }
            } else {
                return a7;
            }
        }
        return -1;
    }

    private static int r(b bVar) {
        ByteOrder byteOrder;
        short a7;
        int b7;
        int i6;
        int i7;
        short a8 = bVar.a(6);
        if (a8 != 18761) {
            if (a8 != 19789) {
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.e(byteOrder);
        int b8 = bVar.b(10) + 6;
        short a9 = bVar.a(b8);
        for (int i8 = 0; i8 < a9; i8++) {
            int g6 = g(b8, i8);
            if (bVar.a(g6) == 274 && (a7 = bVar.a(g6 + 2)) >= 1 && a7 <= 12 && (b7 = bVar.b(g6 + 4)) >= 0 && (i6 = b7 + f6483c[a7]) <= 4 && (i7 = g6 + 8) >= 0 && i7 <= bVar.d() && i6 >= 0 && i6 + i7 <= bVar.d()) {
                return bVar.a(i7);
            }
        }
        return -1;
    }

    private int s(Reader reader, byte[] bArr, int i6) {
        if (reader.b(bArr, i6) != i6 || !k(bArr, i6)) {
            return -1;
        }
        return r(new b(bArr, i6));
    }

    private ImageHeaderParser.ImageType t(Reader reader, int i6) {
        boolean z6;
        if (((reader.a() << 16) | reader.a()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int a7 = (reader.a() << 16) | reader.a();
        if (a7 == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i7 = 0;
        if (a7 == 1635150182) {
            z6 = true;
        } else {
            z6 = false;
        }
        reader.skip(4L);
        int i8 = i6 - 16;
        if (i8 % 4 == 0) {
            while (i7 < 5 && i8 > 0) {
                int a8 = (reader.a() << 16) | reader.a();
                if (a8 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (a8 == 1635150182) {
                    z6 = true;
                }
                i7++;
                i8 -= 4;
            }
        }
        if (z6) {
            return ImageHeaderParser.ImageType.AVIF;
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) {
        return i(new a((ByteBuffer) a1.j.e(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public boolean b(ByteBuffer byteBuffer, ArrayPool arrayPool) {
        return l(new a((ByteBuffer) a1.j.e(byteBuffer)), (ArrayPool) a1.j.e(arrayPool));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int c(ByteBuffer byteBuffer, ArrayPool arrayPool) {
        return h(new a((ByteBuffer) a1.j.e(byteBuffer)), (ArrayPool) a1.j.e(arrayPool));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType d(InputStream inputStream) {
        return i(new c((InputStream) a1.j.e(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int e(InputStream inputStream, ArrayPool arrayPool) {
        return h(new c((InputStream) a1.j.e(inputStream)), (ArrayPool) a1.j.e(arrayPool));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public boolean f(InputStream inputStream, ArrayPool arrayPool) {
        return l(new c((InputStream) a1.j.e(inputStream)), (ArrayPool) a1.j.e(arrayPool));
    }
}
