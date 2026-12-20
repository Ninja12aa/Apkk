package com.google.mlkit.vision.common.internal;

import J5.w5;
import J5.x5;
import J5.z5;
import J6.a;
import J6.b;
import J6.g;
import J6.h;
import J6.i;
import J6.k;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.Image;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_common.zziv;
import com.google.mlkit.vision.common.InputImage;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class CommonConvertUtils {
    public static InputImage convertMlImagetoInputImage(@NonNull b bVar) {
        InputImage inputImageFromBitmap;
        Integer numValueOf;
        a aVar = (a) Collections.singletonList(bVar.f3801a.zzb()).get(0);
        int iB = aVar.b();
        int i10 = bVar.f3802b;
        i iVar = bVar.f3801a;
        if (iB != 1) {
            inputImageFromBitmap = null;
            if (iB != 2) {
                if (iB == 3) {
                    if (iVar.zzb().f3810b != 3) {
                        throw new IllegalArgumentException("Extract Media Image from an MlImage created by objects other than Media Image is not supported");
                    }
                    Image image = ((k) iVar).f3816a;
                    zza(image.getFormat(), 5, SystemClock.elapsedRealtime(), bVar.f3804d, bVar.f3803c, image.getFormat() == 256 ? image.getPlanes()[0].getBuffer().limit() : (image.getPlanes()[0].getBuffer().limit() * 3) / 2, bVar.f3802b);
                    inputImageFromBitmap = InputImage.fromMediaImage(image, i10);
                }
            } else {
                if (iVar.zzb().f3810b != 2) {
                    throw new IllegalArgumentException("Extract ByteBuffer from an MlImage created by objects other than Bytebuffer is not supported");
                }
                ByteBuffer byteBufferAsReadOnlyBuffer = ((h) iVar).f3814a.asReadOnlyBuffer();
                int iA = aVar.a();
                if (iA != 4) {
                    numValueOf = iA != 5 ? null : Integer.valueOf(InputImage.IMAGE_FORMAT_YV12);
                } else {
                    numValueOf = 17;
                }
                if (numValueOf != null) {
                    zza(numValueOf.intValue(), 3, SystemClock.elapsedRealtime(), bVar.f3804d, bVar.f3803c, byteBufferAsReadOnlyBuffer.limit(), bVar.f3802b);
                    inputImageFromBitmap = InputImage.fromByteBuffer(byteBufferAsReadOnlyBuffer, bVar.f3803c, bVar.f3804d, i10, numValueOf.intValue());
                }
            }
        } else {
            if (iVar.zzb().f3810b != 1) {
                throw new IllegalArgumentException("Extracting Bitmap from an MlImage created by objects other than Bitmap is not supported");
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Bitmap bitmap = ((g) iVar).f3812a;
            zza(-1, 1, jElapsedRealtime, bVar.f3804d, bVar.f3803c, bitmap.getAllocationByteCount(), bVar.f3802b);
            inputImageFromBitmap = InputImage.fromBitmap(bitmap, i10);
        }
        if (inputImageFromBitmap != null) {
            z5.a();
        }
        return inputImageFromBitmap;
    }

    public static int convertToAndroidImageFormat(@InputImage.ImageFormat int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 35;
            if (i10 != 35) {
                i11 = InputImage.IMAGE_FORMAT_YV12;
                if (i10 != 842094169) {
                    return 0;
                }
            }
        }
        return i11;
    }

    public static int convertToMVRotation(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 90) {
            return 1;
        }
        if (i10 == 180) {
            return 2;
        }
        if (i10 == 270) {
            return 3;
        }
        throw new IllegalArgumentException(Dc.a.k(i10, "Invalid rotation: "));
    }

    public static void transformPointArray(@NonNull Point[] pointArr, @NonNull Matrix matrix) {
        int length = pointArr.length;
        float[] fArr = new float[length + length];
        for (int i10 = 0; i10 < pointArr.length; i10++) {
            Point point = pointArr[i10];
            int i11 = i10 + i10;
            fArr[i11] = point.x;
            fArr[i11 + 1] = point.y;
        }
        matrix.mapPoints(fArr);
        for (int i12 = 0; i12 < pointArr.length; i12++) {
            int i13 = i12 + i12;
            pointArr[i12].set((int) fArr[i13], (int) fArr[i13 + 1]);
        }
    }

    public static void transformPointF(@NonNull PointF pointF, @NonNull Matrix matrix) {
        float[] fArr = {pointF.x, pointF.y};
        matrix.mapPoints(fArr);
        pointF.set(fArr[0], fArr[1]);
    }

    public static void transformPointList(@NonNull List<PointF> list, @NonNull Matrix matrix) {
        int size = list.size();
        float[] fArr = new float[size + size];
        for (int i10 = 0; i10 < list.size(); i10++) {
            int i11 = i10 + i10;
            fArr[i11] = list.get(i10).x;
            fArr[i11 + 1] = list.get(i10).y;
        }
        matrix.mapPoints(fArr);
        for (int i12 = 0; i12 < list.size(); i12++) {
            int i13 = i12 + i12;
            list.get(i12).set(fArr[i13], fArr[i13 + 1]);
        }
    }

    public static void transformRect(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    private static void zza(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        w5.h().a(new x5(i10, i11, i14, i12, i13, SystemClock.elapsedRealtime() - j10, i15), zziv.ODML_IMAGE);
    }
}
