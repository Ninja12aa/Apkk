package io.sentry;

import io.sentry.vendor.gson.stream.JsonReader;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public final class JsonObjectReader implements ObjectReader {
    private final JsonReader jsonReader;
    private final Deque<RecoveryState> recoveryStates = new ArrayDeque();
    private int depth = 0;

    public JsonObjectReader(Reader reader) {
        this.jsonReader = new JsonReader(reader);
    }

    @Override // io.sentry.ObjectReader
    public String nextStringOrNull() throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return nextString();
    }

    @Override // io.sentry.ObjectReader
    public Double nextDoubleOrNull() throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return Double.valueOf(nextDouble());
    }

    @Override // io.sentry.ObjectReader
    public Float nextFloatOrNull() throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return Float.valueOf(nextFloat());
    }

    @Override // io.sentry.ObjectReader
    public float nextFloat() throws IOException {
        double nextDouble = this.jsonReader.nextDouble();
        markValueConsumed();
        return (float) nextDouble;
    }

    @Override // io.sentry.ObjectReader
    public Long nextLongOrNull() throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return Long.valueOf(nextLong());
    }

    @Override // io.sentry.ObjectReader
    public Integer nextIntegerOrNull() throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return Integer.valueOf(nextInt());
    }

    @Override // io.sentry.ObjectReader
    public Boolean nextBooleanOrNull() throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return Boolean.valueOf(nextBoolean());
    }

    @Override // io.sentry.ObjectReader
    public void nextUnknown(ILogger iLogger, Map<String, Object> map, String str) {
        RecoveryState recoveryState = null;
        try {
            try {
                recoveryState = beginRecovery(peek());
                map.put(str, nextObjectOrNull());
                endRecovery(recoveryState);
            } catch (Exception e) {
                iLogger.log(SentryLevel.ERROR, e, "Error deserializing unknown key: %s", str);
                if (recoveryState != null) {
                    try {
                        recoverValue(recoveryState);
                    } catch (Exception e2) {
                        iLogger.log(SentryLevel.ERROR, "Stream unrecoverable after unknown key deserialization failure.", e2);
                    }
                }
                endRecovery(recoveryState);
            }
        } catch (Throwable th) {
            endRecovery(recoveryState);
            throw th;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // io.sentry.ObjectReader
    public <T> List<T> nextListOrNull(ILogger iLogger, JsonDeserializer<T> jsonDeserializer) throws IOException {
        Throwable th;
        ILogger iLogger2;
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        beginArray();
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (!this.jsonReader.hasNext()) {
                break;
            }
            RecoveryState beginRecovery = beginRecovery(peek());
            try {
                arrayList.add(jsonDeserializer.deserialize(this, iLogger));
                endRecovery(beginRecovery);
                iLogger2 = iLogger;
            } catch (Exception e) {
                iLogger2 = iLogger;
                try {
                    if (!recoverAfterValueFailure(iLogger2, e, "Failed to deserialize object in list.", "Stream unrecoverable, aborting list deserialization.", beginRecovery)) {
                        endRecovery(beginRecovery);
                        break;
                    }
                    endRecovery(beginRecovery);
                } catch (Throwable th2) {
                    th = th2;
                    endRecovery(beginRecovery);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                endRecovery(beginRecovery);
                throw th;
            }
            iLogger = iLogger2;
        }
        endArray();
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // io.sentry.ObjectReader
    public <T> Map<String, T> nextMapOrNull(ILogger iLogger, JsonDeserializer<T> jsonDeserializer) throws IOException {
        Throwable th;
        JsonObjectReader jsonObjectReader;
        ILogger iLogger2;
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        beginObject();
        HashMap hashMap = new HashMap();
        if (this.jsonReader.hasNext()) {
            while (true) {
                String nextName = this.jsonReader.nextName();
                RecoveryState beginRecovery = beginRecovery(peek());
                try {
                    hashMap.put(nextName, jsonDeserializer.deserialize(this, iLogger));
                    endRecovery(beginRecovery);
                    jsonObjectReader = this;
                    iLogger2 = iLogger;
                } catch (Exception e) {
                    jsonObjectReader = this;
                    iLogger2 = iLogger;
                    try {
                        if (!jsonObjectReader.recoverAfterValueFailure(iLogger2, e, "Failed to deserialize object in map.", "Stream unrecoverable, aborting map deserialization.", beginRecovery)) {
                            endRecovery(beginRecovery);
                            break;
                        }
                        endRecovery(beginRecovery);
                    } catch (Throwable th2) {
                        th = th2;
                        endRecovery(beginRecovery);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    endRecovery(beginRecovery);
                    throw th;
                }
                if (jsonObjectReader.jsonReader.peek() != JsonToken.BEGIN_OBJECT && jsonObjectReader.jsonReader.peek() != JsonToken.NAME) {
                    break;
                }
                iLogger = iLogger2;
            }
        }
        endObject();
        return hashMap;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // io.sentry.ObjectReader
    public <T> Map<String, List<T>> nextMapOfListOrNull(ILogger iLogger, JsonDeserializer<T> jsonDeserializer) throws IOException {
        Throwable th;
        ILogger iLogger2;
        if (peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        HashMap hashMap = new HashMap();
        beginObject();
        if (hasNext()) {
            while (true) {
                String nextName = nextName();
                RecoveryState beginRecovery = beginRecovery(peek());
                try {
                    List<T> nextListOrNull = nextListOrNull(iLogger, jsonDeserializer);
                    if (nextListOrNull != null) {
                        hashMap.put(nextName, nextListOrNull);
                    }
                    endRecovery(beginRecovery);
                    iLogger2 = iLogger;
                } catch (Exception e) {
                    iLogger2 = iLogger;
                    try {
                        if (!recoverAfterValueFailure(iLogger2, e, "Failed to deserialize list in map.", "Stream unrecoverable, aborting map-of-lists deserialization.", beginRecovery)) {
                            endRecovery(beginRecovery);
                            break;
                        }
                        endRecovery(beginRecovery);
                    } catch (Throwable th2) {
                        th = th2;
                        endRecovery(beginRecovery);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    endRecovery(beginRecovery);
                    throw th;
                }
                if (peek() != JsonToken.BEGIN_OBJECT && peek() != JsonToken.NAME) {
                    break;
                }
                iLogger = iLogger2;
            }
        }
        endObject();
        return hashMap;
    }

    @Override // io.sentry.ObjectReader
    public <T> T nextOrNull(ILogger iLogger, JsonDeserializer<T> jsonDeserializer) throws Exception {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return jsonDeserializer.deserialize(this, iLogger);
    }

    @Override // io.sentry.ObjectReader
    public Date nextDateOrNull(ILogger iLogger) throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        return ObjectReader.dateOrNull(nextString(), iLogger);
    }

    @Override // io.sentry.ObjectReader
    public TimeZone nextTimeZoneOrNull(ILogger iLogger) throws IOException {
        if (this.jsonReader.peek() == JsonToken.NULL) {
            nextNull();
            return null;
        }
        try {
            return TimeZone.getTimeZone(nextString());
        } catch (Exception e) {
            iLogger.log(SentryLevel.ERROR, "Error when deserializing TimeZone", e);
            return null;
        }
    }

    @Override // io.sentry.ObjectReader
    public Object nextObjectOrNull() throws IOException {
        return new JsonObjectDeserializer().deserialize(this);
    }

    @Override // io.sentry.ObjectReader
    public JsonToken peek() throws IOException {
        return this.jsonReader.peek();
    }

    @Override // io.sentry.ObjectReader
    public String nextName() throws IOException {
        return this.jsonReader.nextName();
    }

    @Override // io.sentry.ObjectReader
    public void beginObject() throws IOException {
        this.jsonReader.beginObject();
        markValueConsumed();
        this.depth++;
    }

    @Override // io.sentry.ObjectReader
    public void endObject() throws IOException {
        this.jsonReader.endObject();
        this.depth--;
    }

    @Override // io.sentry.ObjectReader
    public void beginArray() throws IOException {
        this.jsonReader.beginArray();
        markValueConsumed();
        this.depth++;
    }

    @Override // io.sentry.ObjectReader
    public void endArray() throws IOException {
        this.jsonReader.endArray();
        this.depth--;
    }

    @Override // io.sentry.ObjectReader
    public boolean hasNext() throws IOException {
        return this.jsonReader.hasNext();
    }

    @Override // io.sentry.ObjectReader
    public int nextInt() throws IOException {
        int nextInt = this.jsonReader.nextInt();
        markValueConsumed();
        return nextInt;
    }

    @Override // io.sentry.ObjectReader
    public long nextLong() throws IOException {
        long nextLong = this.jsonReader.nextLong();
        markValueConsumed();
        return nextLong;
    }

    @Override // io.sentry.ObjectReader
    public String nextString() throws IOException {
        String nextString = this.jsonReader.nextString();
        markValueConsumed();
        return nextString;
    }

    @Override // io.sentry.ObjectReader
    public boolean nextBoolean() throws IOException {
        boolean nextBoolean = this.jsonReader.nextBoolean();
        markValueConsumed();
        return nextBoolean;
    }

    @Override // io.sentry.ObjectReader
    public double nextDouble() throws IOException {
        double nextDouble = this.jsonReader.nextDouble();
        markValueConsumed();
        return nextDouble;
    }

    @Override // io.sentry.ObjectReader
    public void nextNull() throws IOException {
        this.jsonReader.nextNull();
        markValueConsumed();
    }

    @Override // io.sentry.ObjectReader
    public void setLenient(boolean z) {
        this.jsonReader.setLenient(z);
    }

    @Override // io.sentry.ObjectReader
    public void skipValue() throws IOException {
        this.jsonReader.skipValue();
        markValueConsumed();
    }

    private boolean recoverAfterValueFailure(ILogger iLogger, Exception exc, String str, String str2, RecoveryState recoveryState) {
        iLogger.log(SentryLevel.WARNING, str, exc);
        try {
            recoverValue(recoveryState);
            return true;
        } catch (Exception e) {
            iLogger.log(SentryLevel.ERROR, str2, e);
            return false;
        }
    }

    private RecoveryState beginRecovery(JsonToken jsonToken) {
        RecoveryState recoveryState = new RecoveryState(this.depth, jsonToken);
        this.recoveryStates.addLast(recoveryState);
        return recoveryState;
    }

    private void endRecovery(RecoveryState recoveryState) {
        if (recoveryState == null) {
            return;
        }
        if (!this.recoveryStates.isEmpty() && this.recoveryStates.peekLast() == recoveryState) {
            this.recoveryStates.removeLast();
        } else {
            this.recoveryStates.remove(recoveryState);
        }
    }

    private void markValueConsumed() {
        RecoveryState peekLast = this.recoveryStates.peekLast();
        if (peekLast != null) {
            peekLast.valueConsumed = true;
        }
    }

    private void recoverValue(RecoveryState recoveryState) throws IOException {
        while (this.depth > recoveryState.startDepth) {
            JsonToken peek = peek();
            if (peek == JsonToken.END_OBJECT) {
                endObject();
            } else if (peek == JsonToken.END_ARRAY) {
                endArray();
            } else {
                skipValue();
            }
        }
        if (recoveryState.valueConsumed || peek() != recoveryState.startToken) {
            return;
        }
        skipValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.jsonReader.close();
    }

    private static final class RecoveryState {
        private final int startDepth;
        private final JsonToken startToken;
        private boolean valueConsumed;

        private RecoveryState(int i, JsonToken jsonToken) {
            this.startDepth = i;
            this.startToken = jsonToken;
        }
    }
}
