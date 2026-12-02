package io.sentry.protocol;

import O2.S6;
import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.nio.charset.Charset;
import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryId implements T {
    public static final SentryId EMPTY_ID = new SentryId("00000000-0000-0000-0000-000000000000".replace("-", ""));
    private final UUID uuid;
    private volatile String value;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        @Override // io.sentry.I
        public SentryId deserialize(ObjectReader objectReader, ILogger iLogger) {
            return new SentryId(objectReader.j());
        }
    }

    public SentryId() {
        this((UUID) null);
    }

    private String getValue() {
        String str;
        String str2 = this.value;
        if (str2 == null) {
            synchronized (this) {
                try {
                    str = this.value;
                    if (str == null) {
                        UUID uuid = this.uuid;
                        if (uuid != null) {
                            str = normalize(io.sentry.util.s.b(uuid));
                        } else {
                            str = S6.a();
                        }
                        this.value = str;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }
        return str2;
    }

    private String normalize(String str) {
        Charset charset = io.sentry.util.p.f10414a;
        if (str.equals("0000-0000")) {
            str = "00000000-0000-0000-0000-000000000000";
        }
        return str.replace("-", "");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SentryId.class == obj.getClass()) {
            return getValue().equals(((SentryId) obj).getValue());
        }
        return false;
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.q(toString());
    }

    public String toString() {
        return getValue();
    }

    public SentryId(UUID uuid) {
        this.uuid = uuid;
    }

    public SentryId(String str) {
        Charset charset = io.sentry.util.p.f10414a;
        String str2 = str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
        if (str2.length() != 32 && str2.length() != 36) {
            throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ".concat(str));
        }
        this.uuid = null;
        this.value = str2.length() == 36 ? str2.replace("-", "") : str2;
    }
}
