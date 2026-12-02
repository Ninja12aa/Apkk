package okio;

import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface BufferedSink extends Sink, WritableByteChannel {
    BufferedSink H(String str);

    BufferedSink N(String str, int i6, int i7);

    long O(Source source);

    BufferedSink P(long j6);

    e a();

    BufferedSink e0(f fVar);

    @Override // okio.Sink, java.io.Flushable
    void flush();

    BufferedSink n(int i6);

    BufferedSink o0(long j6);

    BufferedSink write(byte[] bArr);

    BufferedSink write(byte[] bArr, int i6, int i7);

    BufferedSink writeByte(int i6);

    BufferedSink writeInt(int i6);

    BufferedSink writeShort(int i6);

    BufferedSink z();
}
