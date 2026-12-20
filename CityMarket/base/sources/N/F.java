package N;

import O.InterfaceC0963n;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.V;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ProcessingInput2Packet.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {
    public final Object a(Object obj) throws V {
        Q.f fVarC;
        H.b bVar = (H.b) obj;
        InterfaceC1414b0 interfaceC1414b0A = bVar.a();
        I iB = bVar.b();
        if (ImageUtil.c(interfaceC1414b0A.getFormat())) {
            try {
                Q.f.a aVar = Q.f.f6076b;
                ByteBuffer buffer = interfaceC1414b0A.t()[0].getBuffer();
                buffer.rewind();
                byte[] bArr = new byte[buffer.capacity()];
                buffer.get(bArr);
                fVarC = Q.f.c(new ByteArrayInputStream(bArr));
                interfaceC1414b0A.t()[0].getBuffer().rewind();
            } catch (IOException e10) {
                throw new V(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            fVarC = null;
        }
        Q.f fVar = fVarC;
        y.f4830g.getClass();
        if (((ImageCaptureRotationOptionQuirk) T.b.f7904a.b(ImageCaptureRotationOptionQuirk.class)) != null) {
            androidx.camera.core.impl.d dVar = androidx.camera.core.impl.i.f13732h;
        } else if (ImageUtil.c(interfaceC1414b0A.getFormat())) {
            D0.f.f(fVar, "JPEG image must have exif.");
            Size size = new Size(interfaceC1414b0A.getWidth(), interfaceC1414b0A.getHeight());
            int iD = iB.f4737f - fVar.d();
            Size size2 = Q.r.d(Q.r.j(iD)) ? new Size(size.getHeight(), size.getWidth()) : size;
            Matrix matrixA = Q.r.a(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), iD, false);
            RectF rectF = new RectF(iB.f4736e);
            matrixA.mapRect(rectF);
            rectF.sort();
            Rect rect = new Rect();
            rectF.round(rect);
            int iD2 = fVar.d();
            Matrix matrix = new Matrix(iB.f4739h);
            matrix.postConcat(matrixA);
            InterfaceC0963n aVar2 = interfaceC1414b0A.p0() instanceof S.c ? ((S.c) interfaceC1414b0A.p0()).f6670a : new InterfaceC0963n.a();
            interfaceC1414b0A.getFormat();
            return new W.b(interfaceC1414b0A, fVar, interfaceC1414b0A.getFormat(), size2, rect, iD2, matrix, aVar2);
        }
        Rect rect2 = iB.f4736e;
        InterfaceC0963n aVar3 = interfaceC1414b0A.p0() instanceof S.c ? ((S.c) interfaceC1414b0A.p0()).f6670a : new InterfaceC0963n.a();
        int i10 = iB.f4737f;
        Matrix matrix2 = iB.f4739h;
        Size size3 = new Size(interfaceC1414b0A.getWidth(), interfaceC1414b0A.getHeight());
        if (ImageUtil.c(interfaceC1414b0A.getFormat())) {
            D0.f.f(fVar, "JPEG image must have Exif.");
        }
        return new W.b(interfaceC1414b0A, fVar, interfaceC1414b0A.getFormat(), size3, rect2, i10, matrix2, aVar3);
    }
}
