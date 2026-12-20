package com.squareup.moshi;

import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes3.dex */
final class JsonValueSource implements Source {
    private final Buffer buffer;
    private boolean closed;
    private long limit;
    private final Buffer prefix;
    private final BufferedSource source;
    private int stackSize;
    private ByteString state;
    static final ByteString STATE_JSON = ByteString.encodeUtf8("[]{}\"'/#");
    static final ByteString STATE_SINGLE_QUOTED = ByteString.encodeUtf8("'\\");
    static final ByteString STATE_DOUBLE_QUOTED = ByteString.encodeUtf8("\"\\");
    static final ByteString STATE_END_OF_LINE_COMMENT = ByteString.encodeUtf8("\r\n");
    static final ByteString STATE_C_STYLE_COMMENT = ByteString.encodeUtf8("*");
    static final ByteString STATE_END_OF_JSON = ByteString.EMPTY;

    public JsonValueSource(BufferedSource bufferedSource) {
        this(bufferedSource, new Buffer(), STATE_JSON, 0);
    }

    public JsonValueSource(BufferedSource bufferedSource, Buffer buffer, ByteString byteString, int i10) {
        this.limit = 0L;
        this.closed = false;
        this.source = bufferedSource;
        this.buffer = bufferedSource.getBuffer();
        this.prefix = buffer;
        this.state = byteString;
        this.stackSize = i10;
    }

    private void advanceLimit(long j10) {
        while (true) {
            long j11 = this.limit;
            if (j11 >= j10) {
                return;
            }
            ByteString byteString = this.state;
            ByteString byteString2 = STATE_END_OF_JSON;
            if (byteString == byteString2) {
                return;
            }
            if (j11 == this.buffer.size()) {
                if (this.limit > 0) {
                    return;
                } else {
                    this.source.require(1L);
                }
            }
            long jIndexOfElement = this.buffer.indexOfElement(this.state, this.limit);
            if (jIndexOfElement == -1) {
                this.limit = this.buffer.size();
            } else {
                byte b10 = this.buffer.getByte(jIndexOfElement);
                ByteString byteString3 = this.state;
                ByteString byteString4 = STATE_JSON;
                if (byteString3 == byteString4) {
                    if (b10 == 34) {
                        this.state = STATE_DOUBLE_QUOTED;
                        this.limit = jIndexOfElement + 1;
                    } else if (b10 == 35) {
                        this.state = STATE_END_OF_LINE_COMMENT;
                        this.limit = jIndexOfElement + 1;
                    } else if (b10 == 39) {
                        this.state = STATE_SINGLE_QUOTED;
                        this.limit = jIndexOfElement + 1;
                    } else if (b10 != 47) {
                        if (b10 != 91) {
                            if (b10 != 93) {
                                if (b10 != 123) {
                                    if (b10 != 125) {
                                    }
                                }
                            }
                            int i10 = this.stackSize - 1;
                            this.stackSize = i10;
                            if (i10 == 0) {
                                this.state = byteString2;
                            }
                            this.limit = jIndexOfElement + 1;
                        }
                        this.stackSize++;
                        this.limit = jIndexOfElement + 1;
                    } else {
                        long j12 = 2 + jIndexOfElement;
                        this.source.require(j12);
                        long j13 = jIndexOfElement + 1;
                        byte b11 = this.buffer.getByte(j13);
                        if (b11 == 47) {
                            this.state = STATE_END_OF_LINE_COMMENT;
                            this.limit = j12;
                        } else if (b11 == 42) {
                            this.state = STATE_C_STYLE_COMMENT;
                            this.limit = j12;
                        } else {
                            this.limit = j13;
                        }
                    }
                } else if (byteString3 == STATE_SINGLE_QUOTED || byteString3 == STATE_DOUBLE_QUOTED) {
                    if (b10 == 92) {
                        long j14 = jIndexOfElement + 2;
                        this.source.require(j14);
                        this.limit = j14;
                    } else {
                        if (this.stackSize > 0) {
                            byteString2 = byteString4;
                        }
                        this.state = byteString2;
                        this.limit = jIndexOfElement + 1;
                    }
                } else if (byteString3 == STATE_C_STYLE_COMMENT) {
                    long j15 = 2 + jIndexOfElement;
                    this.source.require(j15);
                    long j16 = jIndexOfElement + 1;
                    if (this.buffer.getByte(j16) == 47) {
                        this.limit = j15;
                        this.state = byteString4;
                    } else {
                        this.limit = j16;
                    }
                } else {
                    if (byteString3 != STATE_END_OF_LINE_COMMENT) {
                        throw new AssertionError();
                    }
                    this.limit = jIndexOfElement + 1;
                    this.state = byteString4;
                }
            }
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
    }

    public void discard() {
        this.closed = true;
        while (this.state != STATE_END_OF_JSON) {
            advanceLimit(8192L);
            this.source.skip(this.limit);
        }
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j10) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        if (!this.prefix.exhausted()) {
            long j11 = this.prefix.read(buffer, j10);
            long j12 = j10 - j11;
            if (this.buffer.exhausted()) {
                return j11;
            }
            long j13 = read(buffer, j12);
            return j13 != -1 ? j11 + j13 : j11;
        }
        advanceLimit(j10);
        long j14 = this.limit;
        if (j14 == 0) {
            if (this.state == STATE_END_OF_JSON) {
                return -1L;
            }
            throw new AssertionError();
        }
        long jMin = Math.min(j10, j14);
        buffer.write(this.buffer, jMin);
        this.limit -= jMin;
        return jMin;
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public Timeout getTimeout() {
        return this.source.getTimeout();
    }
}
