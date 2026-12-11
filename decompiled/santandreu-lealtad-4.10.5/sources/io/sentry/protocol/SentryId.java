package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonSerializable;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.SentryUUID;
import io.sentry.util.StringUtils;
import io.sentry.util.UUIDStringUtils;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes4.dex */
public final class SentryId implements JsonSerializable {
    public static final SentryId EMPTY_ID = new SentryId(StringUtils.PROPER_NIL_UUID.replace("-", ""));
    private final UUID uuid;
    private volatile String value;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SentryId() {
        this((UUID) null);
    }

    public SentryId(UUID uuid) {
        this.uuid = uuid;
    }

    public SentryId(String str) {
        String normalizeUUID = StringUtils.normalizeUUID(str);
        if (normalizeUUID.length() != 32 && normalizeUUID.length() != 36) {
            throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: " + str);
        }
        this.uuid = null;
        this.value = normalizeUUID.length() == 36 ? normalizeUUID.replace("-", "") : normalizeUUID;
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
                UUID uuid = this.uuid;
                if (uuid != null) {
                    str = normalize(UUIDStringUtils.toSentryIdString(uuid));
                } else {
                    str = SentryUUID.generateSentryId();
                }
                this.value = str;
            }
        }
        return str;
    }

    public String toString() {
        return getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return getValue().equals(((SentryId) obj).getValue());
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    private String normalize(String str) {
        return StringUtils.normalizeUUID(str).replace("-", "");
    }

    @Override // io.sentry.JsonSerializable
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.value(toString());
    }

    public static final class Deserializer implements JsonDeserializer<SentryId> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.sentry.JsonDeserializer
        public SentryId deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            return new SentryId(objectReader.nextString());
        }
    }
}
