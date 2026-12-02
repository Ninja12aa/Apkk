package com.google.mlkit.vision.common.internal;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.common.util.UriUtil;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: com.google.mlkit:vision-common@@16.5.0 */
/* loaded from: classes2.dex */
public class ImageUtils {
    private static final GmsLogger zza = new GmsLogger("MLKitImageUtils", "");
    private static ImageUtils zzb = new ImageUtils();

    private ImageUtils() {
    }

    public static ImageUtils getInstance() {
        return zzb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r0 == 842094169) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IObjectWrapper getImageDataWrapper(InputImage inputImage) throws MlKitException {
        int format = inputImage.getFormat();
        if (format != -1) {
            if (format != 17) {
                if (format == 35) {
                    if (Build.VERSION.SDK_INT >= 19) {
                        return ObjectWrapper.wrap(inputImage.getMediaImage());
                    }
                }
                int format2 = inputImage.getFormat();
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unsupported image format: ");
                sb.append(format2);
                throw new MlKitException(sb.toString(), 3);
            }
            return ObjectWrapper.wrap((ByteBuffer) Preconditions.checkNotNull(inputImage.getByteBuffer()));
        }
        return ObjectWrapper.wrap((Bitmap) Preconditions.checkNotNull(inputImage.getBitmapInternal()));
    }

    public int getMobileVisionImageFormat(InputImage inputImage) {
        return inputImage.getFormat();
    }

    public int getMobileVisionImageSize(InputImage inputImage) {
        if (inputImage.getFormat() == -1) {
            if (Build.VERSION.SDK_INT >= 19) {
                return ((Bitmap) Preconditions.checkNotNull(inputImage.getBitmapInternal())).getAllocationByteCount();
            }
            return ((Bitmap) Preconditions.checkNotNull(inputImage.getBitmapInternal())).getByteCount();
        }
        if (inputImage.getFormat() == 17 || inputImage.getFormat() == 842094169) {
            return ((ByteBuffer) Preconditions.checkNotNull(inputImage.getByteBuffer())).limit();
        }
        if (inputImage.getFormat() != 35) {
            return 0;
        }
        return (((Image.Plane[]) Preconditions.checkNotNull(inputImage.getPlanes()))[0].getBuffer().limit() * 3) / 2;
    }

    public Matrix getUprightRotationMatrix(int i, int i2, int i3) {
        if (i3 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(i3 * 90);
        int i4 = i3 % 2;
        int i5 = i4 != 0 ? i2 : i;
        if (i4 == 0) {
            i = i2;
        }
        matrix.postTranslate(i5 / 2.0f, i / 2.0f);
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b8 A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097 A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2 A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6 A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b A[Catch: FileNotFoundException -> 0x00cf, TryCatch #0 {FileNotFoundException -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:9:0x0072, B:10:0x0087, B:13:0x00b8, B:15:0x00c2, B:20:0x008c, B:22:0x0090, B:23:0x0097, B:24:0x009b, B:25:0x00a2, B:26:0x00a6, B:27:0x00ad, B:35:0x006b, B:40:0x0044, B:53:0x00c7, B:54:0x00ce), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap zza(ContentResolver contentResolver, Uri uri) throws IOException {
        ExifInterface exifInterface;
        Matrix matrix;
        Bitmap createBitmap;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            if (bitmap == null) {
                throw new IOException("The image Uri could not be resolved.");
            }
            int i = 0;
            if ("content".equals(uri.getScheme()) || UriUtil.LOCAL_FILE_SCHEME.equals(uri.getScheme())) {
                try {
                    InputStream openInputStream = contentResolver.openInputStream(uri);
                    if (openInputStream != null) {
                        try {
                            exifInterface = new ExifInterface(openInputStream);
                        } finally {
                        }
                    } else {
                        exifInterface = null;
                    }
                    if (openInputStream != null) {
                        try {
                            openInputStream.close();
                        } catch (IOException e) {
                            e = e;
                            GmsLogger gmsLogger = zza;
                            String valueOf = String.valueOf(uri);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                            sb.append("failed to open file to read rotation meta data: ");
                            sb.append(valueOf);
                            gmsLogger.e("MLKitImageUtils", sb.toString(), e);
                            if (exifInterface != null) {
                            }
                            Matrix matrix2 = new Matrix();
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            switch (i) {
                            }
                            if (matrix != null) {
                            }
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    exifInterface = null;
                    GmsLogger gmsLogger2 = zza;
                    String valueOf2 = String.valueOf(uri);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 48);
                    sb2.append("failed to open file to read rotation meta data: ");
                    sb2.append(valueOf2);
                    gmsLogger2.e("MLKitImageUtils", sb2.toString(), e);
                    if (exifInterface != null) {
                    }
                    Matrix matrix22 = new Matrix();
                    int width2 = bitmap.getWidth();
                    int height2 = bitmap.getHeight();
                    switch (i) {
                    }
                    return matrix != null ? bitmap : bitmap;
                }
                if (exifInterface != null) {
                    i = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                }
            }
            Matrix matrix222 = new Matrix();
            int width22 = bitmap.getWidth();
            int height22 = bitmap.getHeight();
            switch (i) {
                case 2:
                    matrix222 = new Matrix();
                    matrix222.postScale(-1.0f, 1.0f);
                    matrix = matrix222;
                    break;
                case 3:
                    matrix222.postRotate(180.0f);
                    matrix = matrix222;
                    break;
                case 4:
                    matrix222.postScale(1.0f, -1.0f);
                    matrix = matrix222;
                    break;
                case 5:
                    matrix222.postRotate(90.0f);
                    matrix222.postScale(-1.0f, 1.0f);
                    matrix = matrix222;
                    break;
                case 6:
                    matrix222.postRotate(90.0f);
                    matrix = matrix222;
                    break;
                case 7:
                    matrix222.postRotate(-90.0f);
                    matrix222.postScale(-1.0f, 1.0f);
                    matrix = matrix222;
                    break;
                case 8:
                    matrix222.postRotate(-90.0f);
                    matrix = matrix222;
                    break;
                default:
                    matrix = null;
                    break;
            }
            if (matrix != null && bitmap != (createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width22, height22, matrix, true))) {
                bitmap.recycle();
                return createBitmap;
            }
        } catch (FileNotFoundException e3) {
            GmsLogger gmsLogger3 = zza;
            String valueOf3 = String.valueOf(uri);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 21);
            sb3.append("Could not open file: ");
            sb3.append(valueOf3);
            gmsLogger3.e("MLKitImageUtils", sb3.toString(), e3);
            throw e3;
        }
    }
}
