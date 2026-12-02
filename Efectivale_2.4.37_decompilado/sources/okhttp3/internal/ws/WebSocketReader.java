package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http2.Settings;
import okio.BufferedSource;
import okio.e;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class WebSocketReader implements Closeable {
    private boolean closed;

    @NotNull
    private final e controlFrameBuffer;

    @NotNull
    private final FrameCallback frameCallback;
    private long frameLength;
    private final boolean isClient;
    private boolean isControlFrame;
    private boolean isFinalFrame;

    @Nullable
    private final e.a maskCursor;

    @Nullable
    private final byte[] maskKey;

    @NotNull
    private final e messageFrameBuffer;

    @Nullable
    private MessageInflater messageInflater;
    private final boolean noContextTakeover;
    private int opcode;
    private final boolean perMessageDeflate;
    private boolean readingCompressedMessage;

    @NotNull
    private final BufferedSource source;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface FrameCallback {
        void onReadClose(int i6, @NotNull String str);

        void onReadMessage(@NotNull String str);

        void onReadMessage(@NotNull f fVar);

        void onReadPing(@NotNull f fVar);

        void onReadPong(@NotNull f fVar);
    }

    public WebSocketReader(boolean z6, @NotNull BufferedSource bufferedSource, @NotNull FrameCallback frameCallback, boolean z7, boolean z8) {
        byte[] bArr;
        h.f(bufferedSource, "source");
        h.f(frameCallback, "frameCallback");
        this.isClient = z6;
        this.source = bufferedSource;
        this.frameCallback = frameCallback;
        this.perMessageDeflate = z7;
        this.noContextTakeover = z8;
        this.controlFrameBuffer = new e();
        this.messageFrameBuffer = new e();
        if (z6) {
            bArr = null;
        } else {
            bArr = new byte[4];
        }
        this.maskKey = bArr;
        this.maskCursor = z6 ? null : new e.a();
    }

    private final void readControlFrame() {
        short s6;
        String str;
        long j6 = this.frameLength;
        if (j6 > 0) {
            this.source.x(this.controlFrameBuffer, j6);
            if (!this.isClient) {
                e eVar = this.controlFrameBuffer;
                e.a aVar = this.maskCursor;
                h.c(aVar);
                eVar.m0(aVar);
                this.maskCursor.m(0L);
                WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                e.a aVar2 = this.maskCursor;
                byte[] bArr = this.maskKey;
                h.c(bArr);
                webSocketProtocol.toggleMask(aVar2, bArr);
                this.maskCursor.close();
            }
        }
        switch (this.opcode) {
            case 8:
                long size = this.controlFrameBuffer.size();
                if (size != 1) {
                    if (size != 0) {
                        s6 = this.controlFrameBuffer.readShort();
                        str = this.controlFrameBuffer.w0();
                        String closeCodeExceptionMessage = WebSocketProtocol.INSTANCE.closeCodeExceptionMessage(s6);
                        if (closeCodeExceptionMessage != null) {
                            throw new ProtocolException(closeCodeExceptionMessage);
                        }
                    } else {
                        s6 = 1005;
                        str = "";
                    }
                    this.frameCallback.onReadClose(s6, str);
                    this.closed = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.frameCallback.onReadPing(this.controlFrameBuffer.Q());
                return;
            case 10:
                this.frameCallback.onReadPong(this.controlFrameBuffer.Q());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + _UtilJvmKt.toHexString(this.opcode));
        }
    }

    private final void readHeader() {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        String str;
        if (!this.closed) {
            long timeoutNanos = this.source.timeout().timeoutNanos();
            this.source.timeout().clearTimeout();
            try {
                int and = _UtilCommonKt.and(this.source.readByte(), 255);
                this.source.timeout().timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                int i6 = and & 15;
                this.opcode = i6;
                boolean z10 = false;
                if ((and & 128) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.isFinalFrame = z6;
                if ((and & 8) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.isControlFrame = z7;
                if (z7 && !z6) {
                    throw new ProtocolException("Control frames must be final.");
                }
                if ((and & 64) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i6 != 1 && i6 != 2) {
                    if (z8) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                } else {
                    if (z8) {
                        if (this.perMessageDeflate) {
                            z9 = true;
                        } else {
                            throw new ProtocolException("Unexpected rsv1 flag");
                        }
                    } else {
                        z9 = false;
                    }
                    this.readingCompressedMessage = z9;
                }
                if ((and & 32) == 0) {
                    if ((and & 16) == 0) {
                        int and2 = _UtilCommonKt.and(this.source.readByte(), 255);
                        if ((and2 & 128) != 0) {
                            z10 = true;
                        }
                        if (z10 == this.isClient) {
                            if (this.isClient) {
                                str = "Server-sent frames must not be masked.";
                            } else {
                                str = "Client-sent frames must be masked.";
                            }
                            throw new ProtocolException(str);
                        }
                        long j6 = and2 & 127;
                        this.frameLength = j6;
                        if (j6 == 126) {
                            this.frameLength = _UtilCommonKt.and(this.source.readShort(), Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        } else if (j6 == 127) {
                            long readLong = this.source.readLong();
                            this.frameLength = readLong;
                            if (readLong < 0) {
                                throw new ProtocolException("Frame length 0x" + _UtilJvmKt.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                            }
                        }
                        if (this.isControlFrame && this.frameLength > 125) {
                            throw new ProtocolException("Control frame must be less than 125B.");
                        }
                        if (z10) {
                            BufferedSource bufferedSource = this.source;
                            byte[] bArr = this.maskKey;
                            h.c(bArr);
                            bufferedSource.readFully(bArr);
                            return;
                        }
                        return;
                    }
                    throw new ProtocolException("Unexpected rsv3 flag");
                }
                throw new ProtocolException("Unexpected rsv2 flag");
            } catch (Throwable th) {
                this.source.timeout().timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                throw th;
            }
        }
        throw new IOException("closed");
    }

    private final void readMessage() {
        while (!this.closed) {
            long j6 = this.frameLength;
            if (j6 > 0) {
                this.source.x(this.messageFrameBuffer, j6);
                if (!this.isClient) {
                    e eVar = this.messageFrameBuffer;
                    e.a aVar = this.maskCursor;
                    h.c(aVar);
                    eVar.m0(aVar);
                    this.maskCursor.m(this.messageFrameBuffer.size() - this.frameLength);
                    WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                    e.a aVar2 = this.maskCursor;
                    byte[] bArr = this.maskKey;
                    h.c(bArr);
                    webSocketProtocol.toggleMask(aVar2, bArr);
                    this.maskCursor.close();
                }
            }
            if (!this.isFinalFrame) {
                readUntilNonControlFrame();
                if (this.opcode != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + _UtilJvmKt.toHexString(this.opcode));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }

    private final void readMessageFrame() {
        int i6 = this.opcode;
        if (i6 != 1 && i6 != 2) {
            throw new ProtocolException("Unknown opcode: " + _UtilJvmKt.toHexString(i6));
        }
        readMessage();
        if (this.readingCompressedMessage) {
            MessageInflater messageInflater = this.messageInflater;
            if (messageInflater == null) {
                messageInflater = new MessageInflater(this.noContextTakeover);
                this.messageInflater = messageInflater;
            }
            messageInflater.inflate(this.messageFrameBuffer);
        }
        if (i6 == 1) {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.w0());
        } else {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.Q());
        }
    }

    private final void readUntilNonControlFrame() {
        while (!this.closed) {
            readHeader();
            if (this.isControlFrame) {
                readControlFrame();
            } else {
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        MessageInflater messageInflater = this.messageInflater;
        if (messageInflater != null) {
            _UtilCommonKt.closeQuietly(messageInflater);
        }
        _UtilCommonKt.closeQuietly(this.source);
    }

    @NotNull
    public final BufferedSource getSource() {
        return this.source;
    }

    public final void processNextFrame() {
        readHeader();
        if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }
}
