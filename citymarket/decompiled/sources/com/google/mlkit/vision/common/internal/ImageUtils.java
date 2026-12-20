package com.google.mlkit.vision.common.internal;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_common.zzae;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import e0.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

@KeepForSdk
/* loaded from: classes2.dex */
public class ImageUtils {
    private static final GmsLogger zza = new GmsLogger("MLKitImageUtils", "");
    private static ImageUtils zzb = new ImageUtils();

    private ImageUtils() {
    }

    @RecentlyNonNull
    @KeepForSdk
    public static ImageUtils getInstance() {
        return zzb;
    }

    @RecentlyNonNull
    @KeepForSdk
    public IObjectWrapper getImageDataWrapper(@RecentlyNonNull InputImage inputImage) {
        Object obj;
        int format = inputImage.getFormat();
        if (format != -1) {
            if (format != 17) {
                if (format == 35) {
                    obj = inputImage.getMediaImage();
                } else if (format != 842094169) {
                    int format2 = inputImage.getFormat();
                    StringBuilder sb2 = new StringBuilder(37);
                    sb2.append("Unsupported image format: ");
                    sb2.append(format2);
                    throw new MlKitException(sb2.toString(), 3);
                }
            }
            obj = (ByteBuffer) Preconditions.checkNotNull(inputImage.getByteBuffer());
        } else {
            obj = (Bitmap) Preconditions.checkNotNull(inputImage.getBitmapInternal());
        }
        return ObjectWrapper.wrap(obj);
    }

    @KeepForSdk
    public int getMobileVisionImageFormat(@RecentlyNonNull InputImage inputImage) {
        return inputImage.getFormat();
    }

    @KeepForSdk
    @TargetApi(19)
    public int getMobileVisionImageSize(@RecentlyNonNull InputImage inputImage) {
        if (inputImage.getFormat() == -1) {
            return ((Bitmap) Preconditions.checkNotNull(inputImage.getBitmapInternal())).getAllocationByteCount();
        }
        if (inputImage.getFormat() == 17 || inputImage.getFormat() == 842094169) {
            return ((ByteBuffer) Preconditions.checkNotNull(inputImage.getByteBuffer())).limit();
        }
        if (inputImage.getFormat() != 35) {
            return 0;
        }
        return (((Image.Plane[]) Preconditions.checkNotNull(inputImage.getPlanes()))[0].getBuffer().limit() * 3) / 2;
    }

    @RecentlyNullable
    @KeepForSdk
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b0 A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008e A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1 A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8 A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[Catch: FileNotFoundException -> 0x0021, TryCatch #2 {FileNotFoundException -> 0x0021, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0070, B:8:0x0085, B:11:0x00b0, B:13:0x00ba, B:20:0x008a, B:22:0x008e, B:23:0x0091, B:24:0x0095, B:25:0x0099, B:26:0x009d, B:27:0x00a1, B:28:0x00a8, B:36:0x0069, B:41:0x0046), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0088  */
    @RecentlyNonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap zza(@RecentlyNonNull ContentResolver contentResolver, @RecentlyNonNull Uri uri) {
        a aVar;
        Matrix matrix;
        Bitmap createBitmap;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            int i10 = 0;
            if (FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) || "file".equals(uri.getScheme())) {
                try {
                    InputStream openInputStream = contentResolver.openInputStream(uri);
                    if (openInputStream != null) {
                        try {
                            aVar = new a(openInputStream);
                        } catch (Throwable th) {
                            try {
                                openInputStream.close();
                            } catch (Throwable th2) {
                                zzae.zza(th, th2);
                            }
                            throw th;
                        }
                    } else {
                        aVar = null;
                    }
                    if (openInputStream != null) {
                        try {
                            openInputStream.close();
                        } catch (IOException e10) {
                            e = e10;
                            GmsLogger gmsLogger = zza;
                            String valueOf = String.valueOf(uri);
                            StringBuilder sb2 = new StringBuilder(valueOf.length() + 48);
                            sb2.append("failed to open file to read rotation meta data: ");
                            sb2.append(valueOf);
                            gmsLogger.e("MLKitImageUtils", sb2.toString(), e);
                            if (aVar != null) {
                            }
                            Matrix matrix2 = new Matrix();
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            switch (i10) {
                            }
                            if (matrix != null) {
                            }
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                    aVar = null;
                    GmsLogger gmsLogger2 = zza;
                    String valueOf2 = String.valueOf(uri);
                    StringBuilder sb22 = new StringBuilder(valueOf2.length() + 48);
                    sb22.append("failed to open file to read rotation meta data: ");
                    sb22.append(valueOf2);
                    gmsLogger2.e("MLKitImageUtils", sb22.toString(), e);
                    if (aVar != null) {
                    }
                    Matrix matrix22 = new Matrix();
                    int width2 = bitmap.getWidth();
                    int height2 = bitmap.getHeight();
                    switch (i10) {
                    }
                    return matrix != null ? bitmap : bitmap;
                }
                if (aVar != null) {
                    i10 = aVar.f("Orientation", 1);
                }
            }
            Matrix matrix222 = new Matrix();
            int width22 = bitmap.getWidth();
            int height22 = bitmap.getHeight();
            switch (i10) {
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
        } catch (FileNotFoundException e12) {
            GmsLogger gmsLogger3 = zza;
            String valueOf3 = String.valueOf(uri);
            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 21);
            sb3.append("Could not open file: ");
            sb3.append(valueOf3);
            gmsLogger3.e("MLKitImageUtils", sb3.toString(), e12);
            throw e12;
        }
    }
}
