package O;

import android.view.Surface;
import androidx.camera.core.InterfaceC1414b0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface S {

    /* JADX INFO: compiled from: ImageReaderProxy.java */
    public interface a {
        void d(S s10);
    }

    InterfaceC1414b0 acquireLatestImage();

    int b();

    int c();

    void close();

    void d();

    void e(a aVar, Executor executor);

    InterfaceC1414b0 f();

    int getHeight();

    Surface getSurface();

    int getWidth();
}
