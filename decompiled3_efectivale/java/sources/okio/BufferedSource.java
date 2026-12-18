package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface BufferedSource extends Source, ReadableByteChannel {
    long A();

    String C(long j6);

    String K(Charset charset);

    int M();

    f Q();

    String X();

    int Y();

    e a();

    String f(long j6);

    short g0();

    f i(long j6);

    long i0();

    long j0(Sink sink);

    void n0(long j6);

    BufferedSource peek();

    long q0();

    InputStream r0();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j6);

    byte[] s();

    int s0(m0 m0Var);

    void skip(long j6);

    boolean u();

    void x(e eVar, long j6);
}
