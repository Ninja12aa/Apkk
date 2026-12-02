package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.c0;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ImageHeaderParserUtils {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface JpegMpfReader {
        boolean a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OrientationReader {
        int a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface TypeReader {
        ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements TypeReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f5970a;

        a(InputStream inputStream) {
            this.f5970a = inputStream;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.TypeReader
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.d(this.f5970a);
            } finally {
                this.f5970a.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements TypeReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f5971a;

        b(ByteBuffer byteBuffer) {
            this.f5971a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.TypeReader
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.a(this.f5971a);
            } finally {
                a1.a.d(this.f5971a);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements TypeReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f5972a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayPool f5973b;

        c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool arrayPool) {
            this.f5972a = parcelFileDescriptorRewinder;
            this.f5973b = arrayPool;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.TypeReader
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
            c0 c0Var = null;
            try {
                c0 c0Var2 = new c0(new FileInputStream(this.f5972a.a().getFileDescriptor()), this.f5973b);
                try {
                    ImageHeaderParser.ImageType d6 = imageHeaderParser.d(c0Var2);
                    c0Var2.j();
                    this.f5972a.a();
                    return d6;
                } catch (Throwable th) {
                    th = th;
                    c0Var = c0Var2;
                    if (c0Var != null) {
                        c0Var.j();
                    }
                    this.f5972a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d implements OrientationReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f5974a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayPool f5975b;

        d(ByteBuffer byteBuffer, ArrayPool arrayPool) {
            this.f5974a = byteBuffer;
            this.f5975b = arrayPool;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.OrientationReader
        public int a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.c(this.f5974a, this.f5975b);
            } finally {
                a1.a.d(this.f5974a);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e implements OrientationReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f5976a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayPool f5977b;

        e(InputStream inputStream, ArrayPool arrayPool) {
            this.f5976a = inputStream;
            this.f5977b = arrayPool;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.OrientationReader
        public int a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.e(this.f5976a, this.f5977b);
            } finally {
                this.f5976a.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f implements OrientationReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f5978a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayPool f5979b;

        f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool arrayPool) {
            this.f5978a = parcelFileDescriptorRewinder;
            this.f5979b = arrayPool;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.OrientationReader
        public int a(ImageHeaderParser imageHeaderParser) {
            c0 c0Var = null;
            try {
                c0 c0Var2 = new c0(new FileInputStream(this.f5978a.a().getFileDescriptor()), this.f5979b);
                try {
                    int e6 = imageHeaderParser.e(c0Var2, this.f5979b);
                    c0Var2.j();
                    this.f5978a.a();
                    return e6;
                } catch (Throwable th) {
                    th = th;
                    c0Var = c0Var2;
                    if (c0Var != null) {
                        c0Var.j();
                    }
                    this.f5978a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class g implements JpegMpfReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f5980a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayPool f5981b;

        g(ByteBuffer byteBuffer, ArrayPool arrayPool) {
            this.f5980a = byteBuffer;
            this.f5981b = arrayPool;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.JpegMpfReader
        public boolean a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.b(this.f5980a, this.f5981b);
            } finally {
                a1.a.d(this.f5980a);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class h implements JpegMpfReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f5982a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayPool f5983b;

        h(InputStream inputStream, ArrayPool arrayPool) {
            this.f5982a = inputStream;
            this.f5983b = arrayPool;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.JpegMpfReader
        public boolean a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.f(this.f5982a, this.f5983b);
            } finally {
                this.f5982a.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class i implements JpegMpfReader {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f5984a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayPool f5985b;

        i(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool arrayPool) {
            this.f5984a = parcelFileDescriptorRewinder;
            this.f5985b = arrayPool;
        }

        @Override // com.bumptech.glide.load.ImageHeaderParserUtils.JpegMpfReader
        public boolean a(ImageHeaderParser imageHeaderParser) {
            c0 c0Var = null;
            try {
                c0 c0Var2 = new c0(new FileInputStream(this.f5984a.a().getFileDescriptor()), this.f5985b);
                try {
                    boolean f6 = imageHeaderParser.f(c0Var2, this.f5985b);
                    c0Var2.j();
                    this.f5984a.a();
                    return f6;
                } catch (Throwable th) {
                    th = th;
                    c0Var = c0Var2;
                    if (c0Var != null) {
                        c0Var.j();
                    }
                    this.f5984a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static int a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool arrayPool) {
        return d(list, new f(parcelFileDescriptorRewinder, arrayPool));
    }

    public static int b(List list, InputStream inputStream, ArrayPool arrayPool) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new c0(inputStream, arrayPool);
        }
        inputStream.mark(5242880);
        return d(list, new e(inputStream, arrayPool));
    }

    public static int c(List list, ByteBuffer byteBuffer, ArrayPool arrayPool) {
        if (byteBuffer == null) {
            return -1;
        }
        return d(list, new d(byteBuffer, arrayPool));
    }

    private static int d(List list, OrientationReader orientationReader) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            int a7 = orientationReader.a((ImageHeaderParser) list.get(i6));
            if (a7 != -1) {
                return a7;
            }
        }
        return -1;
    }

    public static ImageHeaderParser.ImageType e(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool arrayPool) {
        return h(list, new c(parcelFileDescriptorRewinder, arrayPool));
    }

    public static ImageHeaderParser.ImageType f(List list, InputStream inputStream, ArrayPool arrayPool) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new c0(inputStream, arrayPool);
        }
        inputStream.mark(5242880);
        return h(list, new a(inputStream));
    }

    public static ImageHeaderParser.ImageType g(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        return h(list, new b(byteBuffer));
    }

    private static ImageHeaderParser.ImageType h(List list, TypeReader typeReader) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ImageHeaderParser.ImageType a7 = typeReader.a((ImageHeaderParser) list.get(i6));
            if (a7 != ImageHeaderParser.ImageType.UNKNOWN) {
                return a7;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static boolean i(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool arrayPool) {
        return l(list, new i(parcelFileDescriptorRewinder, arrayPool));
    }

    public static boolean j(List list, InputStream inputStream, ArrayPool arrayPool) {
        if (inputStream == null) {
            return false;
        }
        if (!inputStream.markSupported()) {
            inputStream = new c0(inputStream, arrayPool);
        }
        inputStream.mark(5242880);
        return l(list, new h(inputStream, arrayPool));
    }

    public static boolean k(List list, ByteBuffer byteBuffer, ArrayPool arrayPool) {
        if (byteBuffer == null) {
            return false;
        }
        return l(list, new g(byteBuffer, arrayPool));
    }

    private static boolean l(List list, JpegMpfReader jpegMpfReader) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (jpegMpfReader.a((ImageHeaderParser) list.get(i6))) {
                return true;
            }
        }
        return false;
    }
}
