package okhttp3.internal.cache2;

import g5.r;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.concurrent.Lockable;
import okio.Source;
import okio.e;
import okio.f;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class Relay implements Lockable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long FILE_HEADER_SIZE = 32;

    @JvmField
    @NotNull
    public static final f PREFIX_CLEAN;

    @JvmField
    @NotNull
    public static final f PREFIX_DIRTY;
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;

    @NotNull
    private final e buffer;
    private final long bufferMaxSize;
    private boolean complete;

    @Nullable
    private RandomAccessFile file;

    @NotNull
    private final f metadata;
    private int sourceCount;

    @Nullable
    private Source upstream;

    @NotNull
    private final e upstreamBuffer;
    private long upstreamPos;

    @Nullable
    private Thread upstreamReader;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(s5.f fVar) {
            this();
        }

        @NotNull
        public final Relay edit(@NotNull File file, @NotNull Source source, @NotNull f fVar, long j6) {
            h.f(file, "file");
            h.f(source, "upstream");
            h.f(fVar, "metadata");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, source, 0L, fVar, j6, null);
            randomAccessFile.setLength(0L);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1L, -1L);
            return relay;
        }

        @NotNull
        public final Relay read(@NotNull File file) {
            h.f(file, "file");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            h.e(channel, "getChannel(...)");
            FileOperator fileOperator = new FileOperator(channel);
            e eVar = new e();
            fileOperator.read(0L, eVar, Relay.FILE_HEADER_SIZE);
            if (h.a(eVar.i(r11.z()), Relay.PREFIX_CLEAN)) {
                long readLong = eVar.readLong();
                long readLong2 = eVar.readLong();
                e eVar2 = new e();
                fileOperator.read(Relay.FILE_HEADER_SIZE + readLong, eVar2, readLong2);
                return new Relay(randomAccessFile, null, readLong, eVar2.Q(), 0L, null);
            }
            throw new IOException("unreadable cache file");
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class RelaySource implements Source {

        @Nullable
        private FileOperator fileOperator;
        private long sourcePos;

        @NotNull
        private final w0 timeout = new w0();

        public RelaySource() {
            RandomAccessFile file = Relay.this.getFile();
            h.c(file);
            FileChannel channel = file.getChannel();
            h.e(channel, "getChannel(...)");
            this.fileOperator = new FileOperator(channel);
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.fileOperator != null) {
                RandomAccessFile randomAccessFile = null;
                this.fileOperator = null;
                Relay relay = Relay.this;
                synchronized (relay) {
                    try {
                        relay.setSourceCount(relay.getSourceCount() - 1);
                        if (relay.getSourceCount() == 0) {
                            RandomAccessFile file = relay.getFile();
                            relay.setFile(null);
                            randomAccessFile = file;
                        }
                        r rVar = r.f11914a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (randomAccessFile != null) {
                    _UtilCommonKt.closeQuietly(randomAccessFile);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
        
            if (r0 != 2) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        
            r6 = java.lang.Math.min(r21, r19.this$0.getUpstreamPos() - r19.sourcePos);
            r2 = r19.fileOperator;
            s5.h.c(r2);
            r2.read(r19.sourcePos + okhttp3.internal.cache2.Relay.FILE_HEADER_SIZE, r20, r6);
            r19.sourcePos += r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
        
            return r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            r0 = r19.this$0.getUpstream();
            s5.h.c(r0);
            r11 = r0.read(r19.this$0.getUpstreamBuffer(), r19.this$0.getBufferMaxSize());
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
        
            if (r11 != (-1)) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
        
            r0 = r19.this$0;
            r0.commit(r0.getUpstreamPos());
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x009d, code lost:
        
            r2 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
        
            r2.setUpstreamReader(null);
            s5.h.d(r2, "null cannot be cast to non-null type java.lang.Object");
            r2.notifyAll();
            r0 = g5.r.f11914a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ad, code lost:
        
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ae, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b5, code lost:
        
            r6 = java.lang.Math.min(r11, r21);
            r19.this$0.getUpstreamBuffer().y(r20, 0, r6);
            r19.sourcePos += r6;
            r13 = r19.fileOperator;
            s5.h.c(r13);
            r13.write(r19.this$0.getUpstreamPos() + okhttp3.internal.cache2.Relay.FILE_HEADER_SIZE, r19.this$0.getUpstreamBuffer().clone(), r11);
            r4 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00eb, code lost:
        
            monitor-enter(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00ec, code lost:
        
            r4.getBuffer().write(r4.getUpstreamBuffer(), r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0105, code lost:
        
            if (r4.getBuffer().size() <= r4.getBufferMaxSize()) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0107, code lost:
        
            r4.getBuffer().skip(r4.getBuffer().size() - r4.getBufferMaxSize());
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x011e, code lost:
        
            r4.setUpstreamPos(r4.getUpstreamPos() + r11);
            r0 = g5.r.f11914a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0128, code lost:
        
            monitor-exit(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0129, code lost:
        
            r2 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x012b, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x012c, code lost:
        
            r2.setUpstreamReader(null);
            s5.h.d(r2, "null cannot be cast to non-null type java.lang.Object");
            r2.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0137, code lost:
        
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0138, code lost:
        
            return r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x011c, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x013d, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00b2, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x013e, code lost:
        
            r2 = r19.this$0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0140, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0141, code lost:
        
            r2.setUpstreamReader(null);
            s5.h.d(r2, "null cannot be cast to non-null type java.lang.Object");
            r2.notifyAll();
            r3 = g5.r.f11914a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x014f, code lost:
        
            throw r0;
         */
        @Override // okio.Source
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public long read(@NotNull e eVar, long j6) {
            char c7;
            h.f(eVar, "sink");
            if (this.fileOperator != null) {
                Relay relay = Relay.this;
                synchronized (relay) {
                    while (true) {
                        try {
                            if (this.sourcePos == relay.getUpstreamPos()) {
                                if (relay.getComplete()) {
                                    return -1L;
                                }
                                if (relay.getUpstreamReader() != null) {
                                    this.timeout.waitUntilNotified(relay);
                                } else {
                                    relay.setUpstreamReader(Thread.currentThread());
                                    c7 = 1;
                                    break;
                                }
                            } else {
                                long upstreamPos = relay.getUpstreamPos() - relay.getBuffer().size();
                                if (this.sourcePos < upstreamPos) {
                                    c7 = 2;
                                } else {
                                    long min = Math.min(j6, relay.getUpstreamPos() - this.sourcePos);
                                    relay.getBuffer().y(eVar, this.sourcePos - upstreamPos, min);
                                    this.sourcePos += min;
                                    return min;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }

        @Override // okio.Source
        @NotNull
        public w0 timeout() {
            return this.timeout;
        }
    }

    static {
        f.a aVar = f.f14177g;
        PREFIX_CLEAN = aVar.d("OkHttp cache v1\n");
        PREFIX_DIRTY = aVar.d("OkHttp DIRTY :(\n");
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, Source source, long j6, f fVar, long j7, s5.f fVar2) {
        this(randomAccessFile, source, j6, fVar, j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeHeader(f fVar, long j6, long j7) {
        e eVar = new e();
        eVar.e0(fVar);
        eVar.J0(j6);
        eVar.J0(j7);
        if (eVar.size() == FILE_HEADER_SIZE) {
            RandomAccessFile randomAccessFile = this.file;
            h.c(randomAccessFile);
            FileChannel channel = randomAccessFile.getChannel();
            h.e(channel, "getChannel(...)");
            new FileOperator(channel).write(0L, eVar, FILE_HEADER_SIZE);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private final void writeMetadata(long j6) {
        e eVar = new e();
        eVar.e0(this.metadata);
        RandomAccessFile randomAccessFile = this.file;
        h.c(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        h.e(channel, "getChannel(...)");
        new FileOperator(channel).write(FILE_HEADER_SIZE + j6, eVar, this.metadata.z());
    }

    public final void commit(long j6) {
        writeMetadata(j6);
        RandomAccessFile randomAccessFile = this.file;
        h.c(randomAccessFile);
        randomAccessFile.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j6, this.metadata.z());
        RandomAccessFile randomAccessFile2 = this.file;
        h.c(randomAccessFile2);
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
            r rVar = r.f11914a;
        }
        Source source = this.upstream;
        if (source != null) {
            _UtilCommonKt.closeQuietly(source);
        }
        this.upstream = null;
    }

    @NotNull
    public final e getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    @Nullable
    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    @Nullable
    public final Source getUpstream() {
        return this.upstream;
    }

    @NotNull
    public final e getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    @Nullable
    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        if (this.file == null) {
            return true;
        }
        return false;
    }

    @NotNull
    public final f metadata() {
        return this.metadata;
    }

    @Nullable
    public final Source newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    public final void setComplete(boolean z6) {
        this.complete = z6;
    }

    public final void setFile(@Nullable RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    public final void setSourceCount(int i6) {
        this.sourceCount = i6;
    }

    public final void setUpstream(@Nullable Source source) {
        this.upstream = source;
    }

    public final void setUpstreamPos(long j6) {
        this.upstreamPos = j6;
    }

    public final void setUpstreamReader(@Nullable Thread thread) {
        this.upstreamReader = thread;
    }

    private Relay(RandomAccessFile randomAccessFile, Source source, long j6, f fVar, long j7) {
        this.file = randomAccessFile;
        this.upstream = source;
        this.upstreamPos = j6;
        this.metadata = fVar;
        this.bufferMaxSize = j7;
        this.upstreamBuffer = new e();
        this.complete = this.upstream == null;
        this.buffer = new e();
    }
}
