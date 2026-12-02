package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okio.BufferedSink;
import okio.e;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class WebSocketWriter implements Closeable {
    private final boolean isClient;

    @Nullable
    private final e.a maskCursor;

    @Nullable
    private final byte[] maskKey;

    @NotNull
    private final e messageBuffer;

    @Nullable
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;

    @NotNull
    private final Random random;

    @NotNull
    private final BufferedSink sink;

    @NotNull
    private final e sinkBuffer;
    private boolean writerClosed;

    public WebSocketWriter(boolean z6, @NotNull BufferedSink bufferedSink, @NotNull Random random, boolean z7, boolean z8, long j6) {
        byte[] bArr;
        h.f(bufferedSink, "sink");
        h.f(random, "random");
        this.isClient = z6;
        this.sink = bufferedSink;
        this.random = random;
        this.perMessageDeflate = z7;
        this.noContextTakeover = z8;
        this.minimumDeflateSize = j6;
        this.messageBuffer = new e();
        this.sinkBuffer = bufferedSink.a();
        if (z6) {
            bArr = new byte[4];
        } else {
            bArr = null;
        }
        this.maskKey = bArr;
        this.maskCursor = z6 ? new e.a() : null;
    }

    private final void writeControlFrame(int i6, f fVar) {
        if (!this.writerClosed) {
            int z6 = fVar.z();
            if (z6 <= 125) {
                this.sinkBuffer.writeByte(i6 | 128);
                if (this.isClient) {
                    this.sinkBuffer.writeByte(z6 | 128);
                    Random random = this.random;
                    byte[] bArr = this.maskKey;
                    h.c(bArr);
                    random.nextBytes(bArr);
                    this.sinkBuffer.write(this.maskKey);
                    if (z6 > 0) {
                        long size = this.sinkBuffer.size();
                        this.sinkBuffer.e0(fVar);
                        e eVar = this.sinkBuffer;
                        e.a aVar = this.maskCursor;
                        h.c(aVar);
                        eVar.m0(aVar);
                        this.maskCursor.m(size);
                        WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                        this.maskCursor.close();
                    }
                } else {
                    this.sinkBuffer.writeByte(z6);
                    this.sinkBuffer.e0(fVar);
                }
                this.sink.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        MessageDeflater messageDeflater = this.messageDeflater;
        if (messageDeflater != null) {
            _UtilCommonKt.closeQuietly(messageDeflater);
        }
        _UtilCommonKt.closeQuietly(this.sink);
    }

    @NotNull
    public final Random getRandom() {
        return this.random;
    }

    @NotNull
    public final BufferedSink getSink() {
        return this.sink;
    }

    public final void writeClose(int i6, @Nullable f fVar) {
        f fVar2 = f.f14178h;
        if (i6 != 0 || fVar != null) {
            if (i6 != 0) {
                WebSocketProtocol.INSTANCE.validateCloseCode(i6);
            }
            e eVar = new e();
            eVar.writeShort(i6);
            if (fVar != null) {
                eVar.e0(fVar);
            }
            fVar2 = eVar.Q();
        }
        try {
            writeControlFrame(8, fVar2);
        } finally {
            this.writerClosed = true;
        }
    }

    public final void writeMessageFrame(int i6, @NotNull f fVar) {
        int i7;
        h.f(fVar, "data");
        if (!this.writerClosed) {
            this.messageBuffer.e0(fVar);
            int i8 = i6 | 128;
            if (this.perMessageDeflate && fVar.z() >= this.minimumDeflateSize) {
                MessageDeflater messageDeflater = this.messageDeflater;
                if (messageDeflater == null) {
                    messageDeflater = new MessageDeflater(this.noContextTakeover);
                    this.messageDeflater = messageDeflater;
                }
                messageDeflater.deflate(this.messageBuffer);
                i8 = i6 | 192;
            }
            long size = this.messageBuffer.size();
            this.sinkBuffer.writeByte(i8);
            if (this.isClient) {
                i7 = 128;
            } else {
                i7 = 0;
            }
            if (size <= 125) {
                this.sinkBuffer.writeByte(i7 | ((int) size));
            } else if (size <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                this.sinkBuffer.writeByte(i7 | 126);
                this.sinkBuffer.writeShort((int) size);
            } else {
                this.sinkBuffer.writeByte(i7 | 127);
                this.sinkBuffer.J0(size);
            }
            if (this.isClient) {
                Random random = this.random;
                byte[] bArr = this.maskKey;
                h.c(bArr);
                random.nextBytes(bArr);
                this.sinkBuffer.write(this.maskKey);
                if (size > 0) {
                    e eVar = this.messageBuffer;
                    e.a aVar = this.maskCursor;
                    h.c(aVar);
                    eVar.m0(aVar);
                    this.maskCursor.m(0L);
                    WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                    this.maskCursor.close();
                }
            }
            this.sinkBuffer.write(this.messageBuffer, size);
            this.sink.flush();
            return;
        }
        throw new IOException("closed");
    }

    public final void writePing(@NotNull f fVar) {
        h.f(fVar, "payload");
        writeControlFrame(9, fVar);
    }

    public final void writePong(@NotNull f fVar) {
        h.f(fVar, "payload");
        writeControlFrame(10, fVar);
    }
}
