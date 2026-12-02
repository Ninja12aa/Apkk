package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface ImageReader {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements ImageReader {

        /* renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.h f6504a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayPool f6505b;

        /* renamed from: c, reason: collision with root package name */
        private final List f6506c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(InputStream inputStream, List list, ArrayPool arrayPool) {
            this.f6505b = (ArrayPool) a1.j.e(arrayPool);
            this.f6506c = (List) a1.j.e(list);
            this.f6504a = new com.bumptech.glide.load.data.h(inputStream, arrayPool);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int a() {
            return ImageHeaderParserUtils.b(this.f6506c, this.f6504a.a(), this.f6505b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap b(BitmapFactory.Options options) {
            return w.b(this.f6504a.a(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public boolean c() {
            return ImageHeaderParserUtils.j(this.f6506c, this.f6504a.a(), this.f6505b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void d() {
            this.f6504a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType e() {
            return ImageHeaderParserUtils.f(this.f6506c, this.f6504a.a(), this.f6505b);
        }
    }

    int a();

    Bitmap b(BitmapFactory.Options options);

    boolean c();

    void d();

    ImageHeaderParser.ImageType e();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements ImageReader {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f6501a;

        /* renamed from: b, reason: collision with root package name */
        private final List f6502b;

        /* renamed from: c, reason: collision with root package name */
        private final ArrayPool f6503c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ByteBuffer byteBuffer, List list, ArrayPool arrayPool) {
            this.f6501a = byteBuffer;
            this.f6502b = list;
            this.f6503c = arrayPool;
        }

        private InputStream f() {
            return a1.a.g(a1.a.d(this.f6501a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int a() {
            return ImageHeaderParserUtils.c(this.f6502b, a1.a.d(this.f6501a), this.f6503c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap b(BitmapFactory.Options options) {
            return w.b(f(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public boolean c() {
            return ImageHeaderParserUtils.k(this.f6502b, a1.a.d(this.f6501a), this.f6503c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType e() {
            return ImageHeaderParserUtils.g(this.f6502b, a1.a.d(this.f6501a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void d() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c implements ImageReader {

        /* renamed from: a, reason: collision with root package name */
        private final ArrayPool f6507a;

        /* renamed from: b, reason: collision with root package name */
        private final List f6508b;

        /* renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f6509c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(ParcelFileDescriptor parcelFileDescriptor, List list, ArrayPool arrayPool) {
            this.f6507a = (ArrayPool) a1.j.e(arrayPool);
            this.f6508b = (List) a1.j.e(list);
            this.f6509c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int a() {
            return ImageHeaderParserUtils.a(this.f6508b, this.f6509c, this.f6507a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap b(BitmapFactory.Options options) {
            return w.a(this.f6509c.a().getFileDescriptor(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public boolean c() {
            return ImageHeaderParserUtils.i(this.f6508b, this.f6509c, this.f6507a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType e() {
            return ImageHeaderParserUtils.e(this.f6508b, this.f6509c, this.f6507a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void d() {
        }
    }
}
