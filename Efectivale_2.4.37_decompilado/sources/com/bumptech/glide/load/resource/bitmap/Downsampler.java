package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.ImageReader;
import com.bumptech.glide.load.resource.bitmap.l;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class Downsampler {

    /* renamed from: f, reason: collision with root package name */
    public static final Option f6487f = Option.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", com.bumptech.glide.load.b.f6000f);

    /* renamed from: g, reason: collision with root package name */
    public static final Option f6488g = Option.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* renamed from: h, reason: collision with root package name */
    public static final Option f6489h = l.f6563h;

    /* renamed from: i, reason: collision with root package name */
    public static final Option f6490i;

    /* renamed from: j, reason: collision with root package name */
    public static final Option f6491j;

    /* renamed from: k, reason: collision with root package name */
    private static final Set f6492k;

    /* renamed from: l, reason: collision with root package name */
    private static final DecodeCallbacks f6493l;

    /* renamed from: m, reason: collision with root package name */
    private static final Set f6494m;

    /* renamed from: n, reason: collision with root package name */
    private static final Queue f6495n;

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f6496a;

    /* renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f6497b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayPool f6498c;

    /* renamed from: d, reason: collision with root package name */
    private final List f6499d;

    /* renamed from: e, reason: collision with root package name */
    private final y f6500e = y.b();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface DecodeCallbacks {
        void a(BitmapPool bitmapPool, Bitmap bitmap);

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f6490i = Option.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f6491j = Option.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f6492k = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f6493l = new a();
        f6494m = DesugarCollections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f6495n = a1.k.f(0);
    }

    public Downsampler(List list, DisplayMetrics displayMetrics, BitmapPool bitmapPool, ArrayPool arrayPool) {
        this.f6499d = list;
        this.f6497b = (DisplayMetrics) a1.j.e(displayMetrics);
        this.f6496a = (BitmapPool) a1.j.e(bitmapPool);
        this.f6498c = (ArrayPool) a1.j.e(arrayPool);
    }

    private static int a(double d6) {
        return x((d6 / (r1 / r0)) * x(l(d6) * d6));
    }

    private void b(ImageReader imageReader, com.bumptech.glide.load.b bVar, boolean z6, boolean z7, BitmapFactory.Options options, int i6, int i7) {
        boolean z8;
        Bitmap.Config config;
        if (!this.f6500e.g(i6, i7, options, z6, z7)) {
            if (bVar != com.bumptech.glide.load.b.PREFER_ARGB_8888) {
                try {
                    z8 = imageReader.e().hasAlpha();
                } catch (IOException unused) {
                    if (Log.isLoggable("Downsampler", 3)) {
                        Objects.toString(bVar);
                    }
                    z8 = false;
                }
                if (z8) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config;
                if (config == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                    return;
                }
                return;
            }
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, ImageReader imageReader, DecodeCallbacks decodeCallbacks, BitmapPool bitmapPool, l lVar, int i6, int i7, int i8, int i9, int i10, BitmapFactory.Options options) {
        int i11;
        int i12;
        int min;
        int i13;
        int floor;
        double floor2;
        int i14;
        if (i7 > 0 && i8 > 0) {
            if (r(i6)) {
                i12 = i7;
                i11 = i8;
            } else {
                i11 = i7;
                i12 = i8;
            }
            float b7 = lVar.b(i11, i12, i9, i10);
            if (b7 > 0.0f) {
                l.g a7 = lVar.a(i11, i12, i9, i10);
                if (a7 != null) {
                    float f6 = i11;
                    float f7 = i12;
                    int x6 = i11 / x(b7 * f6);
                    int x7 = i12 / x(b7 * f7);
                    l.g gVar = l.g.MEMORY;
                    if (a7 == gVar) {
                        min = Math.max(x6, x7);
                    } else {
                        min = Math.min(x6, x7);
                    }
                    int i15 = Build.VERSION.SDK_INT;
                    if (i15 > 23 || !f6492k.contains(options.outMimeType)) {
                        int max = Math.max(1, Integer.highestOneBit(min));
                        i13 = (a7 != gVar || ((float) max) >= 1.0f / b7) ? max : max << 1;
                    } else {
                        i13 = 1;
                    }
                    options.inSampleSize = i13;
                    if (imageType == ImageHeaderParser.ImageType.JPEG) {
                        float min2 = Math.min(i13, 8);
                        floor = (int) Math.ceil(f6 / min2);
                        i14 = (int) Math.ceil(f7 / min2);
                        int i16 = i13 / 8;
                        if (i16 > 0) {
                            floor /= i16;
                            i14 /= i16;
                        }
                    } else {
                        if (imageType != ImageHeaderParser.ImageType.PNG && imageType != ImageHeaderParser.ImageType.PNG_A) {
                            if (imageType.isWebp()) {
                                if (i15 >= 24) {
                                    float f8 = i13;
                                    floor = Math.round(f6 / f8);
                                    i14 = Math.round(f7 / f8);
                                } else {
                                    float f9 = i13;
                                    floor = (int) Math.floor(f6 / f9);
                                    floor2 = Math.floor(f7 / f9);
                                }
                            } else if (i11 % i13 == 0 && i12 % i13 == 0) {
                                floor = i11 / i13;
                                i14 = i12 / i13;
                            } else {
                                int[] m6 = m(imageReader, options, decodeCallbacks, bitmapPool);
                                floor = m6[0];
                                i14 = m6[1];
                            }
                        } else {
                            float f10 = i13;
                            floor = (int) Math.floor(f6 / f10);
                            floor2 = Math.floor(f7 / f10);
                        }
                        i14 = (int) floor2;
                    }
                    double b8 = lVar.b(floor, i14, i9, i10);
                    options.inTargetDensity = a(b8);
                    options.inDensity = l(b8);
                    if (s(options)) {
                        options.inScaled = true;
                        return;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                        return;
                    }
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + b7 + " from: " + lVar + ", source: [" + i7 + "x" + i8 + "], target: [" + i9 + "x" + i10 + "]");
        }
        if (Log.isLoggable("Downsampler", 3)) {
            Objects.toString(imageType);
        }
    }

    private Resource e(ImageReader imageReader, int i6, int i7, com.bumptech.glide.load.e eVar, DecodeCallbacks decodeCallbacks) {
        boolean z6;
        byte[] bArr = (byte[]) this.f6498c.d(65536, byte[].class);
        BitmapFactory.Options k6 = k();
        k6.inTempStorage = bArr;
        com.bumptech.glide.load.b bVar = (com.bumptech.glide.load.b) eVar.c(f6487f);
        com.bumptech.glide.load.f fVar = (com.bumptech.glide.load.f) eVar.c(f6488g);
        l lVar = (l) eVar.c(l.f6563h);
        boolean booleanValue = ((Boolean) eVar.c(f6490i)).booleanValue();
        Option option = f6491j;
        if (eVar.c(option) != null && ((Boolean) eVar.c(option)).booleanValue()) {
            z6 = true;
        } else {
            z6 = false;
        }
        try {
            return f.f(h(imageReader, k6, lVar, bVar, fVar, z6, i6, i7, booleanValue, decodeCallbacks), this.f6496a);
        } finally {
            v(k6);
            this.f6498c.put(bArr);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ca, code lost:
    
        r0 = r22.outColorSpace;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Bitmap h(ImageReader imageReader, BitmapFactory.Options options, l lVar, com.bumptech.glide.load.b bVar, com.bumptech.glide.load.f fVar, boolean z6, int i6, int i7, boolean z7, DecodeCallbacks decodeCallbacks) {
        boolean z8;
        int i8;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        float f6;
        long b7 = a1.f.b();
        int[] m6 = m(imageReader, options, decodeCallbacks, this.f6496a);
        int i9 = m6[0];
        int i10 = m6[1];
        String str = options.outMimeType;
        if (i9 != -1 && i10 != -1) {
            z8 = z6;
        } else {
            z8 = false;
        }
        int a7 = imageReader.a();
        int g6 = TransformationUtils.g(a7);
        boolean j6 = TransformationUtils.j(a7);
        int i11 = i6;
        if (i11 == Integer.MIN_VALUE) {
            if (r(g6)) {
                i8 = i7;
                i11 = i10;
            } else {
                i8 = i7;
                i11 = i9;
            }
        } else {
            i8 = i7;
        }
        if (i8 == Integer.MIN_VALUE) {
            if (r(g6)) {
                i8 = i9;
            } else {
                i8 = i10;
            }
        }
        ImageHeaderParser.ImageType e6 = imageReader.e();
        c(e6, imageReader, decodeCallbacks, this.f6496a, lVar, g6, i9, i10, i11, i8, options);
        int i12 = i11;
        int i13 = i8;
        b(imageReader, bVar, z8, j6, options, i12, i13);
        int i14 = Build.VERSION.SDK_INT;
        if (z(e6)) {
            if (i9 < 0 || i10 < 0 || !z7) {
                if (s(options)) {
                    f6 = options.inTargetDensity / options.inDensity;
                } else {
                    f6 = 1.0f;
                }
                float f7 = options.inSampleSize;
                int ceil = (int) Math.ceil(i9 / f7);
                int ceil2 = (int) Math.ceil(i10 / f7);
                int round = Math.round(ceil * f6);
                i13 = Math.round(ceil2 * f6);
                i12 = round;
            }
            if (i12 > 0 && i13 > 0) {
                y(options, this.f6496a, i12, i13);
            }
        }
        if (fVar != null) {
            if (i14 >= 28) {
                ColorSpace.Named named2 = (fVar == com.bumptech.glide.load.f.DISPLAY_P3 && colorSpace != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB;
                options.inPreferredColorSpace = ColorSpace.get(named2);
            } else if (i14 >= 26) {
                named = ColorSpace.Named.SRGB;
                options.inPreferredColorSpace = ColorSpace.get(named);
            }
        }
        Bitmap i15 = i(imageReader, options, decodeCallbacks, this.f6496a);
        decodeCallbacks.a(this.f6496a, i15);
        if (Log.isLoggable("Downsampler", 2)) {
            t(i9, i10, str, options, i15, i6, i7, b7);
        }
        if (i15 != null) {
            i15.setDensity(this.f6497b.densityDpi);
            Bitmap k6 = TransformationUtils.k(this.f6496a, i15, a7);
            if (!i15.equals(k6)) {
                this.f6496a.c(i15);
            }
            return k6;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap i(ImageReader imageReader, BitmapFactory.Options options, DecodeCallbacks decodeCallbacks, BitmapPool bitmapPool) {
        Bitmap i6;
        if (!options.inJustDecodeBounds) {
            decodeCallbacks.b();
            imageReader.d();
        }
        int i7 = options.outWidth;
        int i8 = options.outHeight;
        String str = options.outMimeType;
        TransformationUtils.f().lock();
        try {
            try {
                i6 = imageReader.b(options);
            } catch (IllegalArgumentException e6) {
                IOException u6 = u(e6, i7, i8, str, options);
                Bitmap bitmap = options.inBitmap;
                if (bitmap != null) {
                    try {
                        bitmapPool.c(bitmap);
                        options.inBitmap = null;
                        i6 = i(imageReader, options, decodeCallbacks, bitmapPool);
                    } catch (IOException unused) {
                        throw u6;
                    }
                } else {
                    throw u6;
                }
            }
            return i6;
        } finally {
            TransformationUtils.f().unlock();
        }
    }

    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options options;
        synchronized (Downsampler.class) {
            Queue queue = f6495n;
            synchronized (queue) {
                options = (BitmapFactory.Options) queue.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                w(options);
            }
        }
        return options;
    }

    private static int l(double d6) {
        if (d6 > 1.0d) {
            d6 = 1.0d / d6;
        }
        return (int) Math.round(d6 * 2.147483647E9d);
    }

    private static int[] m(ImageReader imageReader, BitmapFactory.Options options, DecodeCallbacks decodeCallbacks, BitmapPool bitmapPool) {
        options.inJustDecodeBounds = true;
        i(imageReader, options, decodeCallbacks, bitmapPool);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i6) {
        if (i6 != 90 && i6 != 270) {
            return false;
        }
        return true;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i6;
        int i7 = options.inTargetDensity;
        if (i7 > 0 && (i6 = options.inDensity) > 0 && i7 != i6) {
            return true;
        }
        return false;
    }

    private static void t(int i6, int i7, String str, BitmapFactory.Options options, Bitmap bitmap, int i8, int i9, long j6) {
        j(bitmap);
        n(options);
        int i10 = options.inSampleSize;
        Thread.currentThread().getName();
        a1.f.a(j6);
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i6, int i7, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i6 + ", outHeight: " + i7 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue queue = f6495n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d6) {
        return (int) (d6 + 0.5d);
    }

    private static void y(BitmapFactory.Options options, BitmapPool bitmapPool, int i6, int i7) {
        Bitmap.Config config;
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config3 = options.inPreferredConfig;
            config2 = Bitmap.Config.HARDWARE;
            if (config3 != config2) {
                config = options.outConfig;
            } else {
                return;
            }
        } else {
            config = null;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = bitmapPool.e(i6, i7, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public Resource d(ParcelFileDescriptor parcelFileDescriptor, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return e(new ImageReader.c(parcelFileDescriptor, this.f6499d, this.f6498c), i6, i7, eVar, f6493l);
    }

    public Resource f(InputStream inputStream, int i6, int i7, com.bumptech.glide.load.e eVar, DecodeCallbacks decodeCallbacks) {
        return e(new ImageReader.b(inputStream, this.f6499d, this.f6498c), i6, i7, eVar, decodeCallbacks);
    }

    public Resource g(ByteBuffer byteBuffer, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return e(new ImageReader.a(byteBuffer, this.f6499d, this.f6498c), i6, i7, eVar, f6493l);
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements DecodeCallbacks {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        public void a(BitmapPool bitmapPool, Bitmap bitmap) {
        }
    }
}
