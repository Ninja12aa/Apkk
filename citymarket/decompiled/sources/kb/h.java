package kb;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public interface h extends d0, ReadableByteChannel {
    byte[] A0(long j10);

    long H0(i iVar);

    byte[] I();

    long J0(i iVar);

    boolean K();

    void L(f fVar, long j10);

    void M0(long j10);

    long R();

    String S(long j10);

    long T0();

    InputStream V0();

    String k0(Charset charset);

    f l();

    int o(t tVar);

    h peek();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j10);

    f t();

    boolean t0(long j10);

    i x(long j10);

    String x0();

    boolean y(long j10, i iVar);
}
