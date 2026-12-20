package kb;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes3.dex */
public interface b0 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    e0 m();

    void s0(f fVar, long j10);
}
