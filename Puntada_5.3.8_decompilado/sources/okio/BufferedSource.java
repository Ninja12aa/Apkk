package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;

/* loaded from: classes2.dex */
public interface BufferedSource extends Source, ReadableByteChannel {
    boolean exhausted();

    Buffer getBuffer();

    InputStream inputStream();

    byte readByte();

    byte[] readByteArray();

    int readIntLe();

    long readLongLe();

    short readShortLe();

    String readUtf8(long j);

    boolean request(long j);

    void require(long j);

    int select(Options options);

    void skip(long j);
}
