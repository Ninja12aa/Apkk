package com.onesignal.logger.otlp;

import com.facebook.react.uimanager.ViewProps;
import io.sentry.SentryBaseEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ProtoWriter.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0006\u0010\n\u001a\u00020\u0004J\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004J\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/onesignal/logger/otlp/ProtoWriter;", "", "()V", "buffer", "", ViewProps.POSITION, "", "ensureCapacity", "", SentryBaseEvent.JsonKeys.EXTRA, "toByteArray", "writeFixed64", "fieldNumber", "value", "", "writeLengthDelimited", "writeString", "", "writeTag", "wireType", "writeVarint", "writeVarintField", "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ProtoWriter {
    private static final int INITIAL_CAPACITY = 64;
    private static final int VARINT_MAX_BYTES = 10;
    public static final int WIRE_TYPE_FIXED64 = 1;
    public static final int WIRE_TYPE_LENGTH_DELIMITED = 2;
    public static final int WIRE_TYPE_VARINT = 0;
    private byte[] buffer = new byte[64];
    private int position;

    private final void ensureCapacity(int extra) {
        int i = this.position + extra;
        byte[] bArr = this.buffer;
        if (i <= bArr.length) {
            return;
        }
        int length = bArr.length;
        do {
            length *= 2;
        } while (length < this.position + extra);
        byte[] copyOf = Arrays.copyOf(this.buffer, length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        this.buffer = copyOf;
    }

    private final void writeVarint(long value) {
        ensureCapacity(10);
        while (true) {
            int i = (int) (127 & value);
            value >>>= 7;
            if (value != 0) {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                bArr[i2] = (byte) (i | 128);
            } else {
                byte[] bArr2 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                bArr2[i3] = (byte) i;
                return;
            }
        }
    }

    private final void writeTag(int fieldNumber, int wireType) {
        writeVarint((fieldNumber << 3) | wireType);
    }

    public final void writeFixed64(int fieldNumber, long value) {
        writeTag(fieldNumber, 1);
        ensureCapacity(8);
        for (int i = 0; i < 8; i++) {
            byte[] bArr = this.buffer;
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) (255 & value);
            value >>>= 8;
        }
    }

    public final void writeVarintField(int fieldNumber, long value) {
        writeTag(fieldNumber, 0);
        writeVarint(value);
    }

    public final void writeLengthDelimited(int fieldNumber, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        writeTag(fieldNumber, 2);
        writeVarint(value.length);
        ensureCapacity(value.length);
        ArraysKt.copyInto$default(value, this.buffer, this.position, 0, 0, 12, (Object) null);
        this.position += value.length;
    }

    public final void writeString(int fieldNumber, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        writeLengthDelimited(fieldNumber, StringsKt.encodeToByteArray(value));
    }

    public final byte[] toByteArray() {
        byte[] copyOf = Arrays.copyOf(this.buffer, this.position);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return copyOf;
    }
}
