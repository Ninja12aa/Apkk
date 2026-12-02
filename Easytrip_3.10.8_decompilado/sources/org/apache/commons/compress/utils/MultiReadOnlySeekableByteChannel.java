package org.apache.commons.compress.utils;

import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import retrofit2.Platform$$ExternalSyntheticApiModelOutline0;

/* loaded from: classes4.dex */
public class MultiReadOnlySeekableByteChannel implements SeekableByteChannel {
    private final List<SeekableByteChannel> channels;
    private int currentChannelIdx;
    private long globalPosition;

    public MultiReadOnlySeekableByteChannel(List<SeekableByteChannel> list) {
        this.channels = DesugarCollections.unmodifiableList(new ArrayList((Collection) Objects.requireNonNull(list, "channels must not be null")));
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) throws IOException {
        int read;
        long position;
        long size;
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
        int i = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        while (byteBuffer.hasRemaining() && this.currentChannelIdx < this.channels.size()) {
            SeekableByteChannel m6506m = Platform$$ExternalSyntheticApiModelOutline0.m6506m((Object) this.channels.get(this.currentChannelIdx));
            read = m6506m.read(byteBuffer);
            if (read == -1) {
                this.currentChannelIdx++;
            } else {
                position = m6506m.position();
                size = m6506m.size();
                if (position >= size) {
                    this.currentChannelIdx++;
                }
                i += read;
            }
        }
        if (i <= 0) {
            return -1;
        }
        this.globalPosition += i;
        return i;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Iterator<SeekableByteChannel> it = this.channels.iterator();
        IOException iOException = null;
        while (it.hasNext()) {
            try {
                Platform$$ExternalSyntheticApiModelOutline0.m6506m((Object) it.next()).close();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                }
            }
        }
        if (iOException != null) {
            throw new IOException("failed to close wrapped channel", iOException);
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        boolean isOpen;
        Iterator<SeekableByteChannel> it = this.channels.iterator();
        while (it.hasNext()) {
            isOpen = Platform$$ExternalSyntheticApiModelOutline0.m6506m((Object) it.next()).isOpen();
            if (!isOpen) {
                return false;
            }
        }
        return true;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long position() {
        return this.globalPosition;
    }

    public synchronized SeekableByteChannel position(long j, long j2) throws IOException {
        long size;
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
        for (int i = 0; i < j; i++) {
            size = Platform$$ExternalSyntheticApiModelOutline0.m6506m((Object) this.channels.get(i)).size();
            j2 += size;
        }
        return position(j2);
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() throws IOException {
        long size;
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
        Iterator<SeekableByteChannel> it = this.channels.iterator();
        long j = 0;
        while (it.hasNext()) {
            size = Platform$$ExternalSyntheticApiModelOutline0.m6506m((Object) it.next()).size();
            j += size;
        }
        return j;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel truncate(long j) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized SeekableByteChannel position(long j) throws IOException {
        long size;
        try {
            if (j < 0) {
                throw new IOException("Negative position: " + j);
            }
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            this.globalPosition = j;
            int i = 0;
            while (i < this.channels.size()) {
                SeekableByteChannel m6506m = Platform$$ExternalSyntheticApiModelOutline0.m6506m((Object) this.channels.get(i));
                size = m6506m.size();
                long j2 = -1;
                if (j == -1) {
                    j2 = j;
                    j = 0;
                } else if (j <= size) {
                    this.currentChannelIdx = i;
                } else {
                    j2 = j - size;
                    j = size;
                }
                m6506m.position(j);
                i++;
                j = j2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public static SeekableByteChannel forSeekableByteChannels(SeekableByteChannel... seekableByteChannelArr) {
        if (((SeekableByteChannel[]) Objects.requireNonNull(seekableByteChannelArr, "channels must not be null")).length == 1) {
            return seekableByteChannelArr[0];
        }
        return new MultiReadOnlySeekableByteChannel(Arrays.asList(seekableByteChannelArr));
    }

    public static SeekableByteChannel forFiles(File... fileArr) throws IOException {
        Path path;
        StandardOpenOption standardOpenOption;
        SeekableByteChannel newByteChannel;
        ArrayList arrayList = new ArrayList();
        for (File file : (File[]) Objects.requireNonNull(fileArr, "files must not be null")) {
            path = file.toPath();
            standardOpenOption = StandardOpenOption.READ;
            newByteChannel = Files.newByteChannel(path, standardOpenOption);
            arrayList.add(newByteChannel);
        }
        if (arrayList.size() == 1) {
            return Platform$$ExternalSyntheticApiModelOutline0.m6506m(arrayList.get(0));
        }
        return new MultiReadOnlySeekableByteChannel(arrayList);
    }
}
