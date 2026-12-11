package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
class AndroidWebkitLibraryPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b2, ByteBuffer buffer) {
        kotlin.jvm.internal.l.f(buffer, "buffer");
        if (b2 == -127) {
            Long l6 = (Long) readValue(buffer);
            if (l6 == null) {
                return null;
            }
            return FileChooserMode.Companion.ofRaw((int) l6.longValue());
        }
        if (b2 == -126) {
            Long l7 = (Long) readValue(buffer);
            if (l7 == null) {
                return null;
            }
            return ConsoleMessageLevel.Companion.ofRaw((int) l7.longValue());
        }
        if (b2 == -125) {
            Long l8 = (Long) readValue(buffer);
            if (l8 == null) {
                return null;
            }
            return OverScrollMode.Companion.ofRaw((int) l8.longValue());
        }
        if (b2 == -124) {
            Long l9 = (Long) readValue(buffer);
            if (l9 == null) {
                return null;
            }
            return SslErrorType.Companion.ofRaw((int) l9.longValue());
        }
        if (b2 == -123) {
            Long l10 = (Long) readValue(buffer);
            if (l10 == null) {
                return null;
            }
            return MixedContentMode.Companion.ofRaw((int) l10.longValue());
        }
        if (b2 != -122) {
            return super.readValueOfType(b2, buffer);
        }
        Long l11 = (Long) readValue(buffer);
        if (l11 == null) {
            return null;
        }
        return WindowInsetsType.Companion.ofRaw((int) l11.longValue());
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        kotlin.jvm.internal.l.f(stream, "stream");
        if (obj instanceof FileChooserMode) {
            stream.write(129);
            writeValue(stream, Long.valueOf(((FileChooserMode) obj).getRaw()));
            return;
        }
        if (obj instanceof ConsoleMessageLevel) {
            stream.write(130);
            writeValue(stream, Long.valueOf(((ConsoleMessageLevel) obj).getRaw()));
            return;
        }
        if (obj instanceof OverScrollMode) {
            stream.write(131);
            writeValue(stream, Long.valueOf(((OverScrollMode) obj).getRaw()));
            return;
        }
        if (obj instanceof SslErrorType) {
            stream.write(132);
            writeValue(stream, Long.valueOf(((SslErrorType) obj).getRaw()));
        } else if (obj instanceof MixedContentMode) {
            stream.write(133);
            writeValue(stream, Long.valueOf(((MixedContentMode) obj).getRaw()));
        } else if (!(obj instanceof WindowInsetsType)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(134);
            writeValue(stream, Long.valueOf(((WindowInsetsType) obj).getRaw()));
        }
    }
}
