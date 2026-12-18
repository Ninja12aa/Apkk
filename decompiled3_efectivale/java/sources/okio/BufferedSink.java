package okio;

import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
