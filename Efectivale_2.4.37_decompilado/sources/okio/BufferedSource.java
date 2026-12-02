package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
