package com.google.mlkit.vision.common;

import J5.w5;
import J5.x5;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_common.zziv;
import com.google.mlkit.common.sdkinternal.MLTaskInput;
import com.google.mlkit.vision.common.internal.ImageConvertUtils;
import com.google.mlkit.vision.common.internal.ImageUtils;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class InputImage implements MLTaskInput {
    public static final int IMAGE_FORMAT_BITMAP = -1;
    public static final int IMAGE_FORMAT_NV21 = 17;
    public static final int IMAGE_FORMAT_YUV_420_888 = 35;
    public static final int IMAGE_FORMAT_YV12 = 842094169;
    private volatile Bitmap zza;
    private volatile ByteBuffer zzb;
    private volatile zzb zzc;
    private final int zzd;
    private final int zze;
    private final int zzf;

    @ImageFormat
    private final int zzg;
    private final Matrix zzh;

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    @Retention(RetentionPolicy.CLASS)
    public @interface ImageFormat {
    }

    private InputImage(@NonNull Bitmap bitmap, int i10) {
        C3247p.h(bitmap);
        this.zza = bitmap;
        this.zzd = bitmap.getWidth();
        this.zze = bitmap.getHeight();
        zza(i10);
        this.zzf = i10;
        this.zzg = -1;
        this.zzh = null;
    }

    private InputImage(@NonNull Image image, int i10, int i11, int i12, Matrix matrix) {
        C3247p.h(image);
        this.zzc = new zzb(image);
        this.zzd = i10;
        this.zze = i11;
        zza(i12);
        this.zzf = i12;
        this.zzg = 35;
        this.zzh = matrix;
    }

    private InputImage(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, @ImageFormat int i13) {
        boolean z10;
        if (i13 == 842094169) {
            z10 = true;
        } else if (i13 == 17) {
            i13 = 17;
            z10 = true;
        } else {
            z10 = false;
        }
        C3247p.b(z10);
        C3247p.h(byteBuffer);
        this.zzb = byteBuffer;
        C3247p.a("Image dimension, ByteBuffer size and format don't match. Please check if the ByteBuffer is in the decalred format.", byteBuffer.limit() > i10 * i11);
        byteBuffer.rewind();
        this.zzd = i10;
        this.zze = i11;
        zza(i12);
        this.zzf = i12;
        this.zzg = i13;
        this.zzh = null;
    }

    @NonNull
    public static InputImage fromBitmap(@NonNull Bitmap bitmap, int i10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(bitmap, i10);
        zzc(-1, 1, jElapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), i10);
        return inputImage;
    }

    @NonNull
    public static InputImage fromByteArray(@NonNull byte[] bArr, int i10, int i11, int i12, @ImageFormat int i13) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C3247p.h(bArr);
        InputImage inputImage = new InputImage(ByteBuffer.wrap(bArr), i10, i11, i12, i13);
        zzc(i13, 2, jElapsedRealtime, i11, i10, bArr.length, i12);
        return inputImage;
    }

    @NonNull
    public static InputImage fromByteBuffer(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, @ImageFormat int i13) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(byteBuffer, i10, i11, i12, i13);
        zzc(i13, 3, jElapsedRealtime, i11, i10, byteBuffer.limit(), i12);
        return inputImage;
    }

    @NonNull
    public static InputImage fromFilePath(@NonNull Context context, @NonNull Uri uri) throws IOException {
        C3247p.i(context, "Please provide a valid Context");
        C3247p.i(uri, "Please provide a valid imageUri");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmapZza = ImageUtils.getInstance().zza(context.getContentResolver(), uri);
        InputImage inputImage = new InputImage(bitmapZza, 0);
        zzc(-1, 4, jElapsedRealtime, bitmapZza.getHeight(), bitmapZza.getWidth(), bitmapZza.getAllocationByteCount(), 0);
        return inputImage;
    }

    @NonNull
    public static InputImage fromMediaImage(@NonNull Image image, int i10) {
        return zzb(image, i10, null);
    }

    @NonNull
    public static InputImage fromMediaImage(@NonNull Image image, int i10, @NonNull Matrix matrix) {
        C3247p.a("Only YUV_420_888 is supported now", image.getFormat() == 35);
        return zzb(image, i10, matrix);
    }

    private static int zza(int i10) {
        boolean z10 = true;
        if (i10 != 0 && i10 != 90 && i10 != 180) {
            if (i10 == 270) {
                i10 = 270;
            } else {
                z10 = false;
            }
        }
        C3247p.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z10);
        return i10;
    }

    private static InputImage zzb(@NonNull Image image, int i10, Matrix matrix) {
        InputImage inputImage;
        int iLimit;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C3247p.i(image, "Please provide a valid image");
        zza(i10);
        boolean z10 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z10 = false;
        }
        C3247p.a("Only JPEG and YUV_420_888 are supported now", z10);
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            inputImage = new InputImage(ImageConvertUtils.getInstance().convertJpegToUpRightBitmap(image, i10), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            inputImage = new InputImage(image, image.getWidth(), image.getHeight(), i10, matrix);
            iLimit = (image.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int i11 = iLimit;
        InputImage inputImage2 = inputImage;
        zzc(image.getFormat(), 5, jElapsedRealtime, image.getHeight(), image.getWidth(), i11, i10);
        return inputImage2;
    }

    private static void zzc(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        w5.h().a(new x5(i10, i11, i14, i12, i13, SystemClock.elapsedRealtime() - j10, i15), zziv.INPUT_IMAGE_CONSTRUCTION);
    }

    public Bitmap getBitmapInternal() {
        return this.zza;
    }

    public ByteBuffer getByteBuffer() {
        return this.zzb;
    }

    public Matrix getCoordinatesMatrix() {
        return this.zzh;
    }

    @ImageFormat
    public int getFormat() {
        return this.zzg;
    }

    public int getHeight() {
        return this.zze;
    }

    public Image getMediaImage() {
        if (this.zzc == null) {
            return null;
        }
        return this.zzc.zza();
    }

    public Image.Plane[] getPlanes() {
        if (this.zzc == null) {
            return null;
        }
        return this.zzc.zzb();
    }

    public int getRotationDegrees() {
        return this.zzf;
    }

    public int getWidth() {
        return this.zzd;
    }
}
