package N;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.V;
import androidx.camera.core.d0;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.r0;
import androidx.camera.core.u0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Image2Bitmap.java */
/* JADX INFO: loaded from: classes.dex */
public class v {
    public final Object a(Object obj) throws Throwable {
        Bitmap bitmapCreateBitmap;
        W.m mVar = (W.m) obj;
        r0 r0Var = null;
        try {
            try {
                int iE = mVar.e();
                if (iE == 35) {
                    InterfaceC1414b0 interfaceC1414b0 = (InterfaceC1414b0) mVar.c();
                    boolean z10 = mVar.f() % 180 != 0;
                    r0 r0Var2 = new r0(d0.a(z10 ? interfaceC1414b0.getHeight() : interfaceC1414b0.getWidth(), z10 ? interfaceC1414b0.getWidth() : interfaceC1414b0.getHeight(), 1, 2));
                    try {
                        u0 u0VarD = ImageProcessingUtil.d(interfaceC1414b0, r0Var2, ByteBuffer.allocateDirect(interfaceC1414b0.getWidth() * interfaceC1414b0.getHeight() * 4), mVar.f(), false);
                        interfaceC1414b0.close();
                        if (u0VarD == null) {
                            throw new V(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapCreateBitmap = ImageUtil.a(u0VarD);
                        u0VarD.close();
                        r0Var = r0Var2;
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new V(0, "Can't convert " + (mVar.e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th) {
                        th = th;
                        r0Var = r0Var2;
                        if (r0Var != null) {
                            r0Var.close();
                        }
                        throw th;
                    }
                } else {
                    if (iE != 256 && iE != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + mVar.e());
                    }
                    InterfaceC1414b0 interfaceC1414b1 = (InterfaceC1414b0) mVar.c();
                    Bitmap bitmapA = ImageUtil.a(interfaceC1414b1);
                    interfaceC1414b1.close();
                    int iF = mVar.f();
                    Matrix matrix = new Matrix();
                    matrix.postRotate(iF);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
                }
                if (r0Var != null) {
                    r0Var.close();
                }
                return bitmapCreateBitmap;
            } catch (UnsupportedOperationException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
