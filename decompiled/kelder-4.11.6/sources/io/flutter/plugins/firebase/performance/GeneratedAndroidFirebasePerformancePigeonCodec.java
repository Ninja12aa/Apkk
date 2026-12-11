package io.flutter.plugins.firebase.performance;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class GeneratedAndroidFirebasePerformancePigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b2, ByteBuffer buffer) {
        l.f(buffer, "buffer");
        if (b2 == -127) {
            Long l6 = (Long) readValue(buffer);
            if (l6 != null) {
                return HttpMethod.Companion.ofRaw((int) l6.longValue());
            }
            return null;
        }
        if (b2 == -126) {
            Object readValue = readValue(buffer);
            List<? extends Object> list = readValue instanceof List ? (List) readValue : null;
            if (list != null) {
                return HttpMetricOptions.Companion.fromList(list);
            }
            return null;
        }
        if (b2 == -125) {
            Object readValue2 = readValue(buffer);
            List<? extends Object> list2 = readValue2 instanceof List ? (List) readValue2 : null;
            if (list2 != null) {
                return HttpMetricAttributes.Companion.fromList(list2);
            }
            return null;
        }
        if (b2 != -124) {
            return super.readValueOfType(b2, buffer);
        }
        Object readValue3 = readValue(buffer);
        List<? extends Object> list3 = readValue3 instanceof List ? (List) readValue3 : null;
        if (list3 != null) {
            return TraceAttributes.Companion.fromList(list3);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        l.f(stream, "stream");
        if (obj instanceof HttpMethod) {
            stream.write(129);
            writeValue(stream, Long.valueOf(((HttpMethod) obj).getRaw()));
            return;
        }
        if (obj instanceof HttpMetricOptions) {
            stream.write(130);
            writeValue(stream, ((HttpMetricOptions) obj).toList());
        } else if (obj instanceof HttpMetricAttributes) {
            stream.write(131);
            writeValue(stream, ((HttpMetricAttributes) obj).toList());
        } else if (!(obj instanceof TraceAttributes)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(132);
            writeValue(stream, ((TraceAttributes) obj).toList());
        }
    }
}
