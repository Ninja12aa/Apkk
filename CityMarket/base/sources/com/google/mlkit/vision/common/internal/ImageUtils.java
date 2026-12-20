package com.google.mlkit.vision.common.internal;

import A5.b;
import A5.c;
import Dc.a;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p275r5.C3241j;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class ImageUtils {
    private static final C3241j zza = new C3241j("MLKitImageUtils", "");
    private static final ImageUtils zzb = new ImageUtils();

    private ImageUtils() {
    }

    @NonNull
    public static ImageUtils getInstance() {
        return zzb;
    }

    @NonNull
    public b getImageDataWrapper(@NonNull InputImage inputImage) throws MlKitException {
        int format = inputImage.getFormat();
        if (format == -1) {
            Bitmap bitmapInternal = inputImage.getBitmapInternal();
            C3247p.h(bitmapInternal);
            return c.U3(bitmapInternal);
        }
        if (format != 17) {
            if (format == 35) {
                return c.U3(inputImage.getMediaImage());
            }
            if (format != 842094169) {
                throw new MlKitException(a.k(inputImage.getFormat(), "Unsupported image format: "), 3);
            }
        }
        ByteBuffer byteBuffer = inputImage.getByteBuffer();
        C3247p.h(byteBuffer);
        return c.U3(byteBuffer);
    }

    public int getMobileVisionImageFormat(@NonNull InputImage inputImage) {
        return inputImage.getFormat();
    }

    public int getMobileVisionImageSize(@NonNull InputImage inputImage) {
        if (inputImage.getFormat() == -1) {
            Bitmap bitmapInternal = inputImage.getBitmapInternal();
            C3247p.h(bitmapInternal);
            return bitmapInternal.getAllocationByteCount();
        }
        if (inputImage.getFormat() == 17 || inputImage.getFormat() == 842094169) {
            ByteBuffer byteBuffer = inputImage.getByteBuffer();
            C3247p.h(byteBuffer);
            return byteBuffer.limit();
        }
        if (inputImage.getFormat() != 35) {
            return 0;
        }
        Image.Plane[] planes = inputImage.getPlanes();
        C3247p.h(planes);
        return (planes[0].getBuffer().limit() * 3) / 2;
    }

    public Matrix getUprightRotationMatrix(int i10, int i11, int i12) {
        if (i12 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i10) / 2.0f, (-i11) / 2.0f);
        matrix.postRotate(i12 * 90);
        int i13 = i12 % 2;
        int i14 = i13 != 0 ? i11 : i10;
        if (i13 == 0) {
            i10 = i11;
        }
        matrix.postTranslate(i14 / 2.0f, i10 / 2.0f);
        return matrix;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:38:0x008b A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008f A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0096 A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009a A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5 A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac A[Catch: FileNotFoundException -> 0x0025, TryCatch #3 {FileNotFoundException -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:35:0x0071, B:36:0x0086, B:47:0x00b7, B:49:0x00c1, B:38:0x008b, B:39:0x008f, B:40:0x0096, B:41:0x009a, B:42:0x00a1, B:43:0x00a5, B:45:0x00ac, B:34:0x006a, B:31:0x0058, B:51:0x00c6, B:52:0x00cd), top: B:62:0x0004 }] */
    @NonNull
    public final Bitmap zza(@NonNull ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        X0.a aVar;
        Matrix matrix;
        Matrix matrix2;
        Bitmap bitmapCreateBitmap;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            if (bitmap == null) {
                throw new IOException("The image Uri could not be resolved.");
            }
            int iD = 0;
            if ("content".equals(uri.getScheme()) || Constants.FILE.equals(uri.getScheme())) {
                try {
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            aVar = new X0.a(inputStreamOpenInputStream);
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        aVar = null;
                    }
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e10) {
                            e = e10;
                            zza.c("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                    aVar = null;
                    zza.c("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                    if (aVar == null) {
                        iD = aVar.d(1, "Orientation");
                    }
                    matrix = new Matrix();
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    switch (iD) {
                        case 2:
                            matrix = new Matrix();
                            matrix.postScale(-1.0f, 1.0f);
                            matrix2 = matrix;
                            break;
                        case 3:
                            matrix.postRotate(180.0f);
                            matrix2 = matrix;
                            break;
                        case 4:
                            matrix.postScale(1.0f, -1.0f);
                            matrix2 = matrix;
                            break;
                        case 5:
                            matrix.postRotate(90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            matrix2 = matrix;
                            break;
                        case 6:
                            matrix.postRotate(90.0f);
                            matrix2 = matrix;
                            break;
                        case 7:
                            matrix.postRotate(-90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            matrix2 = matrix;
                            break;
                        case 8:
                            matrix.postRotate(-90.0f);
                            matrix2 = matrix;
                            break;
                        default:
                            matrix2 = null;
                            break;
                    }
                    return matrix2 == null ? bitmap : bitmap;
                }
                if (aVar == null) {
                    iD = aVar.d(1, "Orientation");
                }
            }
            matrix = new Matrix();
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            switch (iD) {
                case 2:
                    matrix = new Matrix();
                    matrix.postScale(-1.0f, 1.0f);
                    matrix2 = matrix;
                    break;
                case 3:
                    matrix.postRotate(180.0f);
                    matrix2 = matrix;
                    break;
                case 4:
                    matrix.postScale(1.0f, -1.0f);
                    matrix2 = matrix;
                    break;
                case 5:
                    matrix.postRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    matrix2 = matrix;
                    break;
                case 6:
                    matrix.postRotate(90.0f);
                    matrix2 = matrix;
                    break;
                case 7:
                    matrix.postRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    matrix2 = matrix;
                    break;
                case 8:
                    matrix.postRotate(-90.0f);
                    matrix2 = matrix;
                    break;
                default:
                    matrix2 = null;
                    break;
            }
            if (matrix2 == null && bitmap != (bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width2, height2, matrix2, true))) {
                bitmap.recycle();
                return bitmapCreateBitmap;
            }
        } catch (FileNotFoundException e12) {
            zza.c("MLKitImageUtils", "Could not open file: ".concat(String.valueOf(uri)), e12);
            throw e12;
        }
    }
}
