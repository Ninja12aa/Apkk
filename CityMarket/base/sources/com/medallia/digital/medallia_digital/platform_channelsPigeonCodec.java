package com.medallia.digital.medallia_digital;

import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: platform_channels.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0014J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0014¨\u0006\u000f"}, d2 = {"Lcom/medallia/digital/medallia_digital/platform_channelsPigeonCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "<init>", "()V", "readValueOfType", "", S0.f24292a, "", "buffer", "Ljava/nio/ByteBuffer;", "writeValue", "", "stream", "Ljava/io/ByteArrayOutputStream;", "value", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class platform_channelsPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    @Nullable
    public Object readValueOfType(byte type, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (type == -127) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return MedalliaError.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -126) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return CustomParameterData.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -125) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return CustomParametersData.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type != -124) {
            return super.readValueOfType(type, buffer);
        }
        Object value4 = readValue(buffer);
        List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
        if (list4 != null) {
            return CustomInterceptTriggerData.INSTANCE.fromList(list4);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(@NotNull ByteArrayOutputStream stream, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        if (value instanceof MedalliaError) {
            stream.write(129);
            writeValue(stream, ((MedalliaError) value).toList());
            return;
        }
        if (value instanceof CustomParameterData) {
            stream.write(130);
            writeValue(stream, ((CustomParameterData) value).toList());
        } else if (value instanceof CustomParametersData) {
            stream.write(131);
            writeValue(stream, ((CustomParametersData) value).toList());
        } else if (!(value instanceof CustomInterceptTriggerData)) {
            super.writeValue(stream, value);
        } else {
            stream.write(132);
            writeValue(stream, ((CustomInterceptTriggerData) value).toList());
        }
    }
}
