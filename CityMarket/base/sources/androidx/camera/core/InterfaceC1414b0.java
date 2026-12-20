package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.Image;
import androidx.camera.core.internal.utils.ImageUtil;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: androidx.camera.core.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1414b0 extends AutoCloseable {

    /* JADX INFO: renamed from: androidx.camera.core.b0$a */
    /* JADX INFO: compiled from: ImageProxy.java */
    public interface a {
        int a();

        int b();

        ByteBuffer getBuffer();
    }

    Image K0();

    int getFormat();

    int getHeight();

    int getWidth();

    W p0();

    @SuppressLint({"ArrayReturn"})
    a[] t();

    default Bitmap y0() {
        return ImageUtil.a(this);
    }
}
