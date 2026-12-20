package i8;

import aa.k;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.Surface;
import k8.a;
import m8.f;
import n9.l;
import x8.e;

/* loaded from: classes3.dex */
public abstract class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final f c(Camera camera, k8.a aVar) {
        Camera.Parameters parameters = camera.getParameters();
        k.b(parameters, "parameters");
        Camera.Size previewSize = parameters.getPreviewSize();
        f fVar = new f(previewSize.width, previewSize.height);
        if (aVar instanceof a.b) {
            return fVar;
        }
        if (aVar instanceof a.AbstractC0242a) {
            return fVar.a();
        }
        throw new l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Surface d(Camera camera, x8.e eVar) {
        if (!(eVar instanceof e.a)) {
            throw new l();
        }
        SurfaceTexture a10 = ((e.a) eVar).a();
        camera.setPreviewTexture(a10);
        return new Surface(a10);
    }
}
