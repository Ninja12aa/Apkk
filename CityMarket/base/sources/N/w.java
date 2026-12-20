package N;

import O.i0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.V;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: Image2JpegBytes.java */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.d f4828a;

    /* JADX INFO: compiled from: Image2JpegBytes.java */
    public static abstract class a {
        public abstract int a();

        public abstract W.m<InterfaceC1414b0> b();
    }

    public w(i0 i0Var) {
        this.f4828a = new U.d(i0Var);
    }

    public static W.b c(a aVar) throws V {
        W.m<InterfaceC1414b0> mVarB = aVar.b();
        InterfaceC1414b0 interfaceC1414b0C = mVarB.c();
        Rect rectB = mVarB.b();
        try {
            byte[] bArrD = ImageUtil.d(interfaceC1414b0C, rectB, aVar.a(), mVarB.f());
            try {
                Q.f fVarC = Q.f.c(new ByteArrayInputStream(bArrD));
                Size size = new Size(rectB.width(), rectB.height());
                Rect rect = new Rect(0, 0, rectB.width(), rectB.height());
                int iF = mVarB.f();
                Matrix matrixG = mVarB.g();
                RectF rectF = Q.r.f6100a;
                Matrix matrix = new Matrix(matrixG);
                matrix.postTranslate(-rectB.left, -rectB.top);
                return new W.b(bArrD, fVarC, 256, size, rect, iF, matrix, mVarB.a());
            } catch (IOException e10) {
                throw new V(0, "Failed to extract Exif from YUV-generated JPEG", e10);
            }
        } catch (ImageUtil.CodecFailedException e11) {
            throw new V(1, "Failed to encode the image to JPEG.", e11);
        }
    }

    public final Object a(Object obj) throws Exception {
        W.b bVarC;
        a aVar = (a) obj;
        try {
            int iE = aVar.b().e();
            if (iE != 35) {
                if (iE != 256 && iE != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                bVarC = b(aVar, iE);
            } else {
                bVarC = c(aVar);
            }
            aVar.b().c().close();
            return bVarC;
        } catch (Throwable th) {
            aVar.b().c().close();
            throw th;
        }
    }

    public final W.b b(a aVar, int i10) {
        byte[] bArrCopyOfRange;
        byte b10;
        W.m<InterfaceC1414b0> mVarB = aVar.b();
        InterfaceC1414b0 interfaceC1414b0C = mVarB.c();
        int i11 = 0;
        if (this.f4828a.f8239a == null) {
            ByteBuffer buffer = interfaceC1414b0C.t()[0].getBuffer();
            bArrCopyOfRange = new byte[buffer.capacity()];
            buffer.rewind();
            buffer.get(bArrCopyOfRange);
        } else {
            ByteBuffer buffer2 = interfaceC1414b0C.t()[0].getBuffer();
            int iCapacity = buffer2.capacity();
            byte[] bArr = new byte[iCapacity];
            buffer2.rewind();
            buffer2.get(bArr);
            int i12 = 2;
            int i13 = 2;
            while (true) {
                if (i13 + 4 > iCapacity || (b10 = bArr[i13]) != -1) {
                    while (true) {
                        int i14 = i12 + 1;
                        if (i14 <= iCapacity) {
                            if (bArr[i12] == -1 && bArr[i14] == -40) {
                                i11 = i12;
                                break;
                            }
                            i12 = i14;
                        } else {
                            i11 = -1;
                            break;
                        }
                    }
                    if (i11 == -1) {
                        bArrCopyOfRange = bArr;
                    }
                } else if (b10 != -1 || bArr[i13 + 1] != -38) {
                    i13 += (((bArr[i13 + 2] & 255) << 8) | (bArr[i13 + 3] & 255)) + 2;
                }
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, buffer2.limit());
            }
        }
        byte[] bArr2 = bArrCopyOfRange;
        Q.f fVarD = mVarB.d();
        Objects.requireNonNull(fVarD);
        return new W.b(bArr2, fVarD, i10, mVarB.h(), mVarB.b(), mVarB.f(), mVarB.g(), mVarB.a());
    }
}
