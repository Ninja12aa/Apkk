package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.os.Build;
import com.bumptech.glide.load.resource.bitmap.w;
import com.bumptech.glide.util.GlideSuppliers;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class w {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final ColorMatrixColorFilter f6572a = new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f});

        public static Gainmap a(Gainmap gainmap) {
            Bitmap gainmapContents = gainmap.getGainmapContents();
            if (gainmapContents.getConfig() != Bitmap.Config.ALPHA_8) {
                return gainmap;
            }
            Gainmap a7 = v.a(b(gainmapContents));
            float[] ratioMin = gainmap.getRatioMin();
            a7.setRatioMin(ratioMin[0], ratioMin[1], ratioMin[2]);
            float[] ratioMax = gainmap.getRatioMax();
            a7.setRatioMax(ratioMax[0], ratioMax[1], ratioMax[2]);
            float[] gamma = gainmap.getGamma();
            a7.setGamma(gamma[0], gamma[1], gamma[2]);
            float[] epsilonSdr = gainmap.getEpsilonSdr();
            a7.setEpsilonSdr(epsilonSdr[0], epsilonSdr[1], epsilonSdr[2]);
            float[] epsilonHdr = gainmap.getEpsilonHdr();
            a7.setEpsilonHdr(epsilonHdr[0], epsilonHdr[1], epsilonHdr[2]);
            a7.setDisplayRatioForFullHdr(gainmap.getDisplayRatioForFullHdr());
            a7.setMinDisplayRatioForHdrTransition(gainmap.getMinDisplayRatioForHdrTransition());
            return a7;
        }

        private static Bitmap b(Bitmap bitmap) {
            boolean z6;
            if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
                z6 = true;
            } else {
                z6 = false;
            }
            a1.j.a(z6);
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setColorFilter(f6572a);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            canvas.setBitmap(null);
            return createBitmap;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private static final GlideSuppliers.GlideSupplier f6573a = GlideSuppliers.a(new GlideSuppliers.GlideSupplier() { // from class: com.bumptech.glide.load.resource.bitmap.x
            @Override // com.bumptech.glide.util.GlideSuppliers.GlideSupplier
            public final Object get() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(w.b.c());
                return valueOf;
            }
        });

        private static boolean c() {
            Bitmap.Config config;
            boolean z6 = false;
            if (Build.VERSION.SDK_INT != 34) {
                return false;
            }
            Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
            config = Bitmap.Config.HARDWARE;
            Bitmap copy = createBitmap.copy(config, false);
            createBitmap.recycle();
            if (copy == null) {
                z6 = true;
            }
            if (copy != null) {
                copy.recycle();
            }
            return z6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean d(BitmapFactory.Options options) {
            Bitmap.Config config;
            if (Build.VERSION.SDK_INT != 34) {
                return false;
            }
            Bitmap.Config config2 = options.inPreferredConfig;
            config = Bitmap.Config.HARDWARE;
            if (config2 != config) {
                return false;
            }
            return ((Boolean) f6573a.get()).booleanValue();
        }
    }

    public static Bitmap a(FileDescriptor fileDescriptor, BitmapFactory.Options options, ImageReader imageReader) {
        if (Build.VERSION.SDK_INT == 34 && b.d(options) && c(imageReader)) {
            return d(fileDescriptor, options);
        }
        return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    public static Bitmap b(InputStream inputStream, BitmapFactory.Options options, ImageReader imageReader) {
        if (Build.VERSION.SDK_INT == 34 && b.d(options) && c(imageReader)) {
            return e(inputStream, options);
        }
        return BitmapFactory.decodeStream(inputStream, null, options);
    }

    private static boolean c(ImageReader imageReader) {
        try {
            return imageReader.c();
        } catch (IOException unused) {
            return false;
        }
    }

    private static Bitmap d(FileDescriptor fileDescriptor, BitmapFactory.Options options) {
        Bitmap.Config config;
        boolean z6;
        Throwable th;
        Bitmap bitmap;
        Bitmap.Config config2;
        Bitmap.Config config3 = options.inPreferredConfig;
        config = Bitmap.Config.HARDWARE;
        if (config3 == config) {
            z6 = true;
        } else {
            z6 = false;
        }
        a1.j.a(z6);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        try {
            bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            if (bitmap == null) {
                if (bitmap != null) {
                    bitmap.recycle();
                }
                options.inPreferredConfig = config;
                return null;
            }
            try {
                Bitmap f6 = f(bitmap);
                bitmap.recycle();
                options.inPreferredConfig = config;
                return f6;
            } catch (Throwable th2) {
                th = th2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                config2 = Bitmap.Config.HARDWARE;
                options.inPreferredConfig = config2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = null;
        }
    }

    private static Bitmap e(InputStream inputStream, BitmapFactory.Options options) {
        Bitmap.Config config;
        boolean z6;
        Throwable th;
        Bitmap bitmap;
        Bitmap.Config config2;
        Bitmap.Config config3 = options.inPreferredConfig;
        config = Bitmap.Config.HARDWARE;
        if (config3 == config) {
            z6 = true;
        } else {
            z6 = false;
        }
        a1.j.a(z6);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        try {
            bitmap = BitmapFactory.decodeStream(inputStream, null, options);
            if (bitmap == null) {
                if (bitmap != null) {
                    bitmap.recycle();
                }
                options.inPreferredConfig = config;
                return null;
            }
            try {
                Bitmap f6 = f(bitmap);
                bitmap.recycle();
                options.inPreferredConfig = config;
                return f6;
            } catch (Throwable th2) {
                th = th2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                config2 = Bitmap.Config.HARDWARE;
                options.inPreferredConfig = config2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = null;
        }
    }

    private static Bitmap f(Bitmap bitmap) {
        Bitmap.Config config;
        Gainmap gainmap = bitmap.getGainmap();
        if (gainmap != null && gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8) {
            bitmap.setGainmap(a.a(gainmap));
        }
        config = Bitmap.Config.HARDWARE;
        return bitmap.copy(config, false);
    }
}
