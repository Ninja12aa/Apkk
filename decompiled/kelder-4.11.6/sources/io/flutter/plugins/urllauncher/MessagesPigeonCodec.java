package io.flutter.plugins.urllauncher;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MessagesPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b2, ByteBuffer buffer) {
        l.f(buffer, "buffer");
        if (b2 == -127) {
            Object readValue = readValue(buffer);
            List<? extends Object> list = readValue instanceof List ? (List) readValue : null;
            if (list != null) {
                return WebViewOptions.Companion.fromList(list);
            }
            return null;
        }
        if (b2 != -126) {
            return super.readValueOfType(b2, buffer);
        }
        Object readValue2 = readValue(buffer);
        List<? extends Object> list2 = readValue2 instanceof List ? (List) readValue2 : null;
        if (list2 != null) {
            return BrowserOptions.Companion.fromList(list2);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        l.f(stream, "stream");
        if (obj instanceof WebViewOptions) {
            stream.write(129);
            writeValue(stream, ((WebViewOptions) obj).toList());
        } else if (!(obj instanceof BrowserOptions)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(130);
            writeValue(stream, ((BrowserOptions) obj).toList());
        }
    }
}
