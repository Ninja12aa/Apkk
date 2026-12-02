package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class RRWebEvent {
    private long timestamp;
    private RRWebEventType type;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer {
        public boolean deserializeValue(RRWebEvent rRWebEvent, String str, ObjectReader objectReader, ILogger iLogger) {
            str.getClass();
            if (!str.equals("type")) {
                if (str.equals("timestamp")) {
                    rRWebEvent.timestamp = objectReader.nextLong();
                    return true;
                }
                return false;
            }
            RRWebEventType rRWebEventType = (RRWebEventType) objectReader.v(iLogger, new io.sentry.protocol.profiling.b(2));
            io.sentry.util.a.s("", rRWebEventType);
            rRWebEvent.type = rRWebEventType;
            return true;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String TAG = "tag";
        public static final String TIMESTAMP = "timestamp";
        public static final String TYPE = "type";
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Serializer {
        public void serialize(RRWebEvent rRWebEvent, ObjectWriter objectWriter, ILogger iLogger) {
            objectWriter.H("type").v(iLogger, rRWebEvent.type);
            objectWriter.H("timestamp").h(rRWebEvent.timestamp);
        }
    }

    public RRWebEvent(RRWebEventType rRWebEventType) {
        this.type = rRWebEventType;
        this.timestamp = System.currentTimeMillis();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RRWebEvent)) {
            return false;
        }
        RRWebEvent rRWebEvent = (RRWebEvent) obj;
        if (this.timestamp == rRWebEvent.timestamp && this.type == rRWebEvent.type) {
            return true;
        }
        return false;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public RRWebEventType getType() {
        return this.type;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.type, Long.valueOf(this.timestamp)});
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setType(RRWebEventType rRWebEventType) {
        this.type = rRWebEventType;
    }

    public RRWebEvent() {
        this(RRWebEventType.Custom);
    }
}
