package L0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface l {
    int B();

    void d(Bundle bundle);

    void e(int i9, B0.c cVar, long j9, int i10);

    void f(int i9, int i10, long j9, int i11);

    void flush();

    int g(MediaCodec.BufferInfo bufferInfo);

    void i(int i9);

    void k(int i9);

    default boolean m(E0.x xVar) {
        return false;
    }

    MediaFormat n();

    void o(Y0.k kVar, Handler handler);

    void q();

    ByteBuffer r(int i9);

    void release();

    void s(Surface surface);

    ByteBuffer v(int i9);

    void z(int i9, long j9);
}
