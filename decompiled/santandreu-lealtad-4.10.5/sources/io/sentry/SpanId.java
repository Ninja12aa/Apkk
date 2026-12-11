package io.sentry;

import io.sentry.util.StringUtils;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class SpanId implements JsonSerializable {
    public static final SpanId EMPTY_ID = new SpanId(StringUtils.PROPER_NIL_UUID.replace("-", "").substring(0, 16));
    private volatile String value;

    public SpanId(String str) {
        this.value = (String) Objects.requireNonNull(str, "value is required");
    }

    public SpanId() {
    }

    private String getValue() {
        String str;
        String str2 = this.value;
        if (str2 != null) {
            return str2;
        }
        synchronized (this) {
            str = this.value;
            if (str == null) {
                str = SentryUUID.generateSpanId();
                this.value = str;
            }
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return getValue().equals(((SpanId) obj).getValue());
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue();
    }

    @Override // io.sentry.JsonSerializable
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.value(getValue());
    }

    public static final class Deserializer implements JsonDeserializer<SpanId> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.sentry.JsonDeserializer
        public SpanId deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            return new SpanId(objectReader.nextString());
        }
    }
}
