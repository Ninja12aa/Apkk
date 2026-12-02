package coil.decode;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import coil.bitmap.BitmapPool;
import coil.size.PixelSize;
import coil.size.Size;
import coil.util.Bitmaps;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DebugKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* compiled from: BitmapFactoryDecoder.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 #2\u00020\u0001:\u0003#$%B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J1\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ(\u0010\u001b\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001a\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J$\u0010!\u001a\u00020\r*\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcoil/decode/BitmapFactoryDecoder;", "Lcoil/decode/Decoder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "paint", "Landroid/graphics/Paint;", "applyExifTransformations", "Landroid/graphics/Bitmap;", "pool", "Lcoil/bitmap/BitmapPool;", "inBitmap", "config", "Landroid/graphics/Bitmap$Config;", "isFlipped", "", "rotationDegrees", "", "decode", "Lcoil/decode/DecodeResult;", "source", "Lokio/BufferedSource;", "size", "Lcoil/size/Size;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcoil/decode/Options;", "(Lcoil/bitmap/BitmapPool;Lokio/BufferedSource;Lcoil/size/Size;Lcoil/decode/Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeInterruptible", "Lokio/Source;", "handles", "mimeType", "", "shouldReadExifData", "computeConfig", "Landroid/graphics/BitmapFactory$Options;", "Companion", "ExceptionCatchingSource", "ExifInterfaceInputStream", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class BitmapFactoryDecoder implements Decoder {
    private static final int GIGABYTE_IN_BYTES = 1073741824;
    private final Context context;
    private final Paint paint;
    private static final String MIME_TYPE_JPEG = "image/jpeg";
    private static final String MIME_TYPE_WEBP = "image/webp";
    private static final String MIME_TYPE_HEIC = "image/heic";
    private static final String MIME_TYPE_HEIF = "image/heif";
    private static final String[] SUPPORTED_EXIF_MIME_TYPES = {MIME_TYPE_JPEG, MIME_TYPE_WEBP, MIME_TYPE_HEIC, MIME_TYPE_HEIF};

    @Override // coil.decode.Decoder
    public boolean handles(BufferedSource source, String mimeType) {
        Intrinsics.checkNotNullParameter(source, "source");
        return true;
    }

    public BitmapFactoryDecoder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.paint = new Paint(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0216  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Throwable, android.graphics.Rect] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DecodeResult decodeInterruptible(BitmapPool pool, Source source, Size size, Options options) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        Throwable th;
        Bitmap dirty;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        ExceptionCatchingSource exceptionCatchingSource = new ExceptionCatchingSource(source);
        BufferedSource buffer = Okio.buffer(exceptionCatchingSource);
        boolean z3 = true;
        options2.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(buffer.peek().inputStream(), null, options2);
        Exception exception = exceptionCatchingSource.getException();
        if (exception != null) {
            throw exception;
        }
        options2.inJustDecodeBounds = false;
        if (shouldReadExifData(options2.outMimeType)) {
            ExifInterface exifInterface = new ExifInterface(new ExifInterfaceInputStream(buffer.peek().inputStream()));
            Exception exception2 = exceptionCatchingSource.getException();
            if (exception2 != null) {
                throw exception2;
            }
            z = exifInterface.isFlipped();
            i = exifInterface.getRotationDegrees();
        } else {
            z = false;
            i = 0;
        }
        boolean z4 = i == 90 || i == 270;
        int i3 = z4 ? options2.outHeight : options2.outWidth;
        int i4 = z4 ? options2.outWidth : options2.outHeight;
        options2.inPreferredConfig = computeConfig(options2, options, z, i);
        if (Build.VERSION.SDK_INT >= 26 && options.getColorSpace() != null) {
            options2.inPreferredColorSpace = options.getColorSpace();
        }
        options2.inPremultiplied = options.getPremultipliedAlpha();
        options2.inMutable = Build.VERSION.SDK_INT < 24;
        options2.inScaled = false;
        if (options2.outWidth <= 0 || options2.outHeight <= 0) {
            z2 = z;
            i2 = i;
            options2.inSampleSize = 1;
            options2.inScaled = false;
            th = 0;
            options2.inBitmap = null;
        } else if (!(size instanceof PixelSize)) {
            options2.inSampleSize = 1;
            options2.inScaled = false;
            if (options2.inMutable) {
                int i5 = options2.outWidth;
                int i6 = options2.outHeight;
                Bitmap.Config inPreferredConfig = options2.inPreferredConfig;
                Intrinsics.checkNotNullExpressionValue(inPreferredConfig, "inPreferredConfig");
                options2.inBitmap = pool.getDirty(i5, i6, inPreferredConfig);
            }
            th = 0;
            z2 = z;
            i2 = i;
        } else {
            PixelSize pixelSize = (PixelSize) size;
            int width = pixelSize.getWidth();
            int height = pixelSize.getHeight();
            DecodeUtils decodeUtils = DecodeUtils.INSTANCE;
            options2.inSampleSize = DecodeUtils.calculateInSampleSize(i3, i4, width, height, options.getScale());
            DecodeUtils decodeUtils2 = DecodeUtils.INSTANCE;
            i2 = i;
            double computeSizeMultiplier = DecodeUtils.computeSizeMultiplier(i3 / options2.inSampleSize, i4 / options2.inSampleSize, width, height, options.getScale());
            if (options.getAllowInexactSize()) {
                computeSizeMultiplier = RangesKt.coerceAtMost(computeSizeMultiplier, 1.0d);
            }
            options2.inScaled = !(computeSizeMultiplier == 1.0d);
            if (options2.inScaled) {
                if (computeSizeMultiplier > 1.0d) {
                    options2.inDensity = MathKt.roundToInt(Integer.MAX_VALUE / computeSizeMultiplier);
                    options2.inTargetDensity = Integer.MAX_VALUE;
                } else {
                    options2.inDensity = Integer.MAX_VALUE;
                    options2.inTargetDensity = MathKt.roundToInt(Integer.MAX_VALUE * computeSizeMultiplier);
                }
            }
            if (options2.inMutable) {
                if (options2.inSampleSize == 1 && !options2.inScaled) {
                    int i7 = options2.outWidth;
                    int i8 = options2.outHeight;
                    Bitmap.Config inPreferredConfig2 = options2.inPreferredConfig;
                    Intrinsics.checkNotNullExpressionValue(inPreferredConfig2, "inPreferredConfig");
                    dirty = pool.getDirty(i7, i8, inPreferredConfig2);
                    z2 = z;
                } else {
                    z2 = z;
                    int ceil = (int) Math.ceil(((options2.outWidth / options2.inSampleSize) * computeSizeMultiplier) + 0.5d);
                    int ceil2 = (int) Math.ceil((computeSizeMultiplier * (options2.outHeight / options2.inSampleSize)) + 0.5d);
                    Bitmap.Config inPreferredConfig3 = options2.inPreferredConfig;
                    Intrinsics.checkNotNullExpressionValue(inPreferredConfig3, "inPreferredConfig");
                    dirty = pool.getDirty(ceil, ceil2, inPreferredConfig3);
                }
                options2.inBitmap = dirty;
            } else {
                z2 = z;
            }
            th = 0;
        }
        Bitmap bitmap = options2.inBitmap;
        try {
            BufferedSource bufferedSource = buffer;
            Throwable th2 = th;
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(bufferedSource.inputStream(), th, options2);
                CloseableKt.closeFinally(bufferedSource, th);
                try {
                    Exception exception3 = exceptionCatchingSource.getException();
                    if (exception3 != null) {
                        try {
                            throw exception3;
                        } catch (Throwable th3) {
                            th = th3;
                            th = decodeStream;
                            if (bitmap != null) {
                                pool.put(bitmap);
                            }
                            if (th != bitmap && th != 0) {
                                pool.put(th);
                            }
                            throw th;
                        }
                    }
                    if (decodeStream == null) {
                        throw new IllegalStateException("BitmapFactory returned a null Bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network or disk) as it's not encoded as a valid image format.".toString());
                    }
                    Bitmap.Config inPreferredConfig4 = options2.inPreferredConfig;
                    Intrinsics.checkNotNullExpressionValue(inPreferredConfig4, "inPreferredConfig");
                    Bitmap applyExifTransformations = applyExifTransformations(pool, decodeStream, inPreferredConfig4, z2, i2);
                    applyExifTransformations.setDensity(0);
                    Resources resources = this.context.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, applyExifTransformations);
                    if (options2.inSampleSize <= 1 && !options2.inScaled) {
                        z3 = false;
                    }
                    return new DecodeResult(bitmapDrawable, z3);
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    try {
                        CloseableKt.closeFinally(bufferedSource, th5);
                        throw th6;
                    } catch (Throwable th7) {
                        th = th7;
                        if (bitmap != null) {
                        }
                        if (th != bitmap) {
                            pool.put(th);
                        }
                        throw th;
                    }
                }
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    private final boolean shouldReadExifData(String mimeType) {
        return mimeType != null && ArraysKt.contains(SUPPORTED_EXIF_MIME_TYPES, mimeType);
    }

    private final Bitmap.Config computeConfig(BitmapFactory.Options options, Options options2, boolean z, int i) {
        Bitmap.Config config;
        Bitmap.Config config2;
        Bitmap.Config config3;
        Bitmap.Config config4;
        Bitmap.Config config5 = options2.getConfig();
        if (z || i > 0) {
            config5 = Bitmaps.toSoftware(config5);
        }
        if (options2.getAllowRgb565() && config5 == Bitmap.Config.ARGB_8888 && Intrinsics.areEqual(options.outMimeType, MIME_TYPE_JPEG)) {
            config5 = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return config5;
        }
        config = options.outConfig;
        config2 = Bitmap.Config.RGBA_F16;
        if (config != config2) {
            return config5;
        }
        config3 = Bitmap.Config.HARDWARE;
        if (config5 == config3) {
            return config5;
        }
        config4 = Bitmap.Config.RGBA_F16;
        return config4;
    }

    private final Bitmap applyExifTransformations(BitmapPool pool, Bitmap inBitmap, Bitmap.Config config, boolean isFlipped, int rotationDegrees) {
        Bitmap bitmap;
        boolean z = rotationDegrees > 0;
        if (!isFlipped && !z) {
            return inBitmap;
        }
        Matrix matrix = new Matrix();
        float width = inBitmap.getWidth() / 2.0f;
        float height = inBitmap.getHeight() / 2.0f;
        if (isFlipped) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (z) {
            matrix.postRotate(rotationDegrees, width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, inBitmap.getWidth(), inBitmap.getHeight());
        matrix.mapRect(rectF);
        if (rectF.left != 0.0f || rectF.top != 0.0f) {
            matrix.postTranslate(-rectF.left, -rectF.top);
        }
        if (rotationDegrees == 90 || rotationDegrees == 270) {
            bitmap = pool.get(inBitmap.getHeight(), inBitmap.getWidth(), config);
        } else {
            bitmap = pool.get(inBitmap.getWidth(), inBitmap.getHeight(), config);
        }
        new Canvas(bitmap).drawBitmap(inBitmap, matrix, this.paint);
        pool.put(inBitmap);
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016R.\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\u000e\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcoil/decode/BitmapFactoryDecoder$ExceptionCatchingSource;", "Lokio/ForwardingSource;", "delegate", "Lokio/Source;", "(Lokio/Source;)V", "<set-?>", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "getException", "()Ljava/lang/Exception;", "read", "", "sink", "Lokio/Buffer;", "byteCount", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class ExceptionCatchingSource extends ForwardingSource {
        private Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExceptionCatchingSource(Source delegate) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
        }

        public final Exception getException() {
            return this.exception;
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(Buffer sink, long byteCount) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                return super.read(sink, byteCount);
            } catch (Exception e) {
                this.exception = e;
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcoil/decode/BitmapFactoryDecoder$ExifInterfaceInputStream;", "Ljava/io/InputStream;", "delegate", "(Ljava/io/InputStream;)V", "availableBytes", "", "available", "close", "", "interceptBytesRead", "bytesRead", "read", "b", "", DebugKt.DEBUG_PROPERTY_VALUE_OFF, "len", "skip", "", "n", "coil-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class ExifInterfaceInputStream extends InputStream {
        private volatile int availableBytes;
        private final InputStream delegate;

        public ExifInterfaceInputStream(InputStream delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.delegate = delegate;
            this.availableBytes = 1073741824;
        }

        @Override // java.io.InputStream
        public int read() {
            return interceptBytesRead(this.delegate.read());
        }

        @Override // java.io.InputStream
        public int read(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            return interceptBytesRead(this.delegate.read(b));
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int off, int len) {
            Intrinsics.checkNotNullParameter(b, "b");
            return interceptBytesRead(this.delegate.read(b, off, len));
        }

        @Override // java.io.InputStream
        public long skip(long n) {
            return this.delegate.skip(n);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.availableBytes;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        private final int interceptBytesRead(int bytesRead) {
            if (bytesRead == -1) {
                this.availableBytes = 0;
            }
            return bytesRead;
        }
    }

    @Override // coil.decode.Decoder
    public Object decode(BitmapPool bitmapPool, BufferedSource bufferedSource, Size size, Options options, Continuation<? super DecodeResult> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        try {
            InterruptibleSource interruptibleSource = new InterruptibleSource(cancellableContinuationImpl2, bufferedSource);
            try {
                DecodeResult decodeInterruptible = decodeInterruptible(bitmapPool, interruptibleSource, size, options);
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl2.resumeWith(Result.m4812constructorimpl(decodeInterruptible));
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return result;
            } finally {
                interruptibleSource.clearInterrupt();
            }
        } catch (Exception e) {
            if ((e instanceof InterruptedException) || (e instanceof InterruptedIOException)) {
                Throwable initCause = new CancellationException("Blocking call was interrupted due to parent cancellation.").initCause(e);
                Intrinsics.checkNotNullExpressionValue(initCause, "CancellationException(\"Blocking call was interrupted due to parent cancellation.\").initCause(exception)");
                throw initCause;
            }
            throw e;
        }
    }
}
