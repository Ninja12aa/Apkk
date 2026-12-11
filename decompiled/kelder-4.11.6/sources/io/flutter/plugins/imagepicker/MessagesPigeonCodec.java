package io.flutter.plugins.imagepicker;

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
            Long l6 = (Long) readValue(buffer);
            if (l6 != null) {
                return SourceCamera.Companion.ofRaw((int) l6.longValue());
            }
            return null;
        }
        if (b2 == -126) {
            Long l7 = (Long) readValue(buffer);
            if (l7 != null) {
                return SourceType.Companion.ofRaw((int) l7.longValue());
            }
            return null;
        }
        if (b2 == -125) {
            Long l8 = (Long) readValue(buffer);
            if (l8 != null) {
                return CacheRetrievalType.Companion.ofRaw((int) l8.longValue());
            }
            return null;
        }
        if (b2 == -124) {
            Object readValue = readValue(buffer);
            List<? extends Object> list = readValue instanceof List ? (List) readValue : null;
            if (list != null) {
                return GeneralOptions.Companion.fromList(list);
            }
            return null;
        }
        if (b2 == -123) {
            Object readValue2 = readValue(buffer);
            List<? extends Object> list2 = readValue2 instanceof List ? (List) readValue2 : null;
            if (list2 != null) {
                return ImageSelectionOptions.Companion.fromList(list2);
            }
            return null;
        }
        if (b2 == -122) {
            Object readValue3 = readValue(buffer);
            List<? extends Object> list3 = readValue3 instanceof List ? (List) readValue3 : null;
            if (list3 != null) {
                return MediaSelectionOptions.Companion.fromList(list3);
            }
            return null;
        }
        if (b2 == -121) {
            Object readValue4 = readValue(buffer);
            List<? extends Object> list4 = readValue4 instanceof List ? (List) readValue4 : null;
            if (list4 != null) {
                return VideoSelectionOptions.Companion.fromList(list4);
            }
            return null;
        }
        if (b2 == -120) {
            Object readValue5 = readValue(buffer);
            List<? extends Object> list5 = readValue5 instanceof List ? (List) readValue5 : null;
            if (list5 != null) {
                return SourceSpecification.Companion.fromList(list5);
            }
            return null;
        }
        if (b2 == -119) {
            Object readValue6 = readValue(buffer);
            List<? extends Object> list6 = readValue6 instanceof List ? (List) readValue6 : null;
            if (list6 != null) {
                return CacheRetrievalError.Companion.fromList(list6);
            }
            return null;
        }
        if (b2 != -118) {
            return super.readValueOfType(b2, buffer);
        }
        Object readValue7 = readValue(buffer);
        List<? extends Object> list7 = readValue7 instanceof List ? (List) readValue7 : null;
        if (list7 != null) {
            return CacheRetrievalResult.Companion.fromList(list7);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        l.f(stream, "stream");
        if (obj instanceof SourceCamera) {
            stream.write(129);
            writeValue(stream, Long.valueOf(((SourceCamera) obj).getRaw()));
            return;
        }
        if (obj instanceof SourceType) {
            stream.write(130);
            writeValue(stream, Long.valueOf(((SourceType) obj).getRaw()));
            return;
        }
        if (obj instanceof CacheRetrievalType) {
            stream.write(131);
            writeValue(stream, Long.valueOf(((CacheRetrievalType) obj).getRaw()));
            return;
        }
        if (obj instanceof GeneralOptions) {
            stream.write(132);
            writeValue(stream, ((GeneralOptions) obj).toList());
            return;
        }
        if (obj instanceof ImageSelectionOptions) {
            stream.write(133);
            writeValue(stream, ((ImageSelectionOptions) obj).toList());
            return;
        }
        if (obj instanceof MediaSelectionOptions) {
            stream.write(134);
            writeValue(stream, ((MediaSelectionOptions) obj).toList());
            return;
        }
        if (obj instanceof VideoSelectionOptions) {
            stream.write(135);
            writeValue(stream, ((VideoSelectionOptions) obj).toList());
            return;
        }
        if (obj instanceof SourceSpecification) {
            stream.write(136);
            writeValue(stream, ((SourceSpecification) obj).toList());
        } else if (obj instanceof CacheRetrievalError) {
            stream.write(137);
            writeValue(stream, ((CacheRetrievalError) obj).toList());
        } else if (!(obj instanceof CacheRetrievalResult)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(138);
            writeValue(stream, ((CacheRetrievalResult) obj).toList());
        }
    }
}
