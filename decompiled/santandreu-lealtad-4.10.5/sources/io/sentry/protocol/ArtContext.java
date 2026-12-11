package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class ArtContext implements JsonUnknown, JsonSerializable {
    public static final String TYPE = "art";
    private Long freeMemory;
    private Long freeMemoryUntilGc;
    private Long freeMemoryUntilOome;
    private Long gcBlockingCount;
    private Double gcBlockingTime;
    private Long gcPreOomeCount;
    private Long gcTotalCount;
    private Double gcTotalTime;
    private Double gcWaitingTime;
    private Long maxMemory;
    private Long totalMemory;
    private Map<String, Object> unknown;

    public static final class JsonKeys {
        public static final String FREE_MEMORY = "memory.free";
        public static final String FREE_MEMORY_UNTIL_GC = "memory.free_until_gc";
        public static final String FREE_MEMORY_UNTIL_OOME = "memory.free_until_oome";
        public static final String GC_BLOCKING_COUNT = "gc.blocking_count";
        public static final String GC_BLOCKING_TIME = "gc.blocking_time";
        public static final String GC_PRE_OOME_COUNT = "gc.pre_oome_count";
        public static final String GC_TOTAL_COUNT = "gc.total_count";
        public static final String GC_TOTAL_TIME = "gc.total_time";
        public static final String GC_WAITING_TIME = "gc.waiting_time";
        public static final String MAX_MEMORY = "memory.max";
        public static final String TOTAL_MEMORY = "memory.total";
    }

    public ArtContext() {
    }

    ArtContext(ArtContext artContext) {
        this.gcTotalCount = artContext.gcTotalCount;
        this.gcTotalTime = artContext.gcTotalTime;
        this.gcBlockingCount = artContext.gcBlockingCount;
        this.gcBlockingTime = artContext.gcBlockingTime;
        this.gcPreOomeCount = artContext.gcPreOomeCount;
        this.gcWaitingTime = artContext.gcWaitingTime;
        this.freeMemory = artContext.freeMemory;
        this.freeMemoryUntilGc = artContext.freeMemoryUntilGc;
        this.freeMemoryUntilOome = artContext.freeMemoryUntilOome;
        this.totalMemory = artContext.totalMemory;
        this.maxMemory = artContext.maxMemory;
        this.unknown = CollectionUtils.newConcurrentHashMap(artContext.unknown);
    }

    public Long getGcTotalCount() {
        return this.gcTotalCount;
    }

    public void setGcTotalCount(Long l) {
        this.gcTotalCount = l;
    }

    public Double getGcTotalTime() {
        return this.gcTotalTime;
    }

    public void setGcTotalTime(Double d) {
        this.gcTotalTime = d;
    }

    public Long getGcBlockingCount() {
        return this.gcBlockingCount;
    }

    public void setGcBlockingCount(Long l) {
        this.gcBlockingCount = l;
    }

    public Double getGcBlockingTime() {
        return this.gcBlockingTime;
    }

    public void setGcBlockingTime(Double d) {
        this.gcBlockingTime = d;
    }

    public Long getGcPreOomeCount() {
        return this.gcPreOomeCount;
    }

    public void setGcPreOomeCount(Long l) {
        this.gcPreOomeCount = l;
    }

    public Double getGcWaitingTime() {
        return this.gcWaitingTime;
    }

    public void setGcWaitingTime(Double d) {
        this.gcWaitingTime = d;
    }

    public Long getFreeMemory() {
        return this.freeMemory;
    }

    public void setFreeMemory(Long l) {
        this.freeMemory = l;
    }

    public Long getFreeMemoryUntilGc() {
        return this.freeMemoryUntilGc;
    }

    public void setFreeMemoryUntilGc(Long l) {
        this.freeMemoryUntilGc = l;
    }

    public Long getFreeMemoryUntilOome() {
        return this.freeMemoryUntilOome;
    }

    public void setFreeMemoryUntilOome(Long l) {
        this.freeMemoryUntilOome = l;
    }

    public Long getTotalMemory() {
        return this.totalMemory;
    }

    public void setTotalMemory(Long l) {
        this.totalMemory = l;
    }

    public Long getMaxMemory() {
        return this.maxMemory;
    }

    public void setMaxMemory(Long l) {
        this.maxMemory = l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ArtContext artContext = (ArtContext) obj;
            if (Objects.equals(this.gcTotalCount, artContext.gcTotalCount) && Objects.equals(this.gcTotalTime, artContext.gcTotalTime) && Objects.equals(this.gcBlockingCount, artContext.gcBlockingCount) && Objects.equals(this.gcBlockingTime, artContext.gcBlockingTime) && Objects.equals(this.gcPreOomeCount, artContext.gcPreOomeCount) && Objects.equals(this.gcWaitingTime, artContext.gcWaitingTime) && Objects.equals(this.freeMemory, artContext.freeMemory) && Objects.equals(this.freeMemoryUntilGc, artContext.freeMemoryUntilGc) && Objects.equals(this.freeMemoryUntilOome, artContext.freeMemoryUntilOome) && Objects.equals(this.totalMemory, artContext.totalMemory) && Objects.equals(this.maxMemory, artContext.maxMemory)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.gcTotalCount, this.gcTotalTime, this.gcBlockingCount, this.gcBlockingTime, this.gcPreOomeCount, this.gcWaitingTime, this.freeMemory, this.freeMemoryUntilGc, this.freeMemoryUntilOome, this.totalMemory, this.maxMemory);
    }

    @Override // io.sentry.JsonSerializable
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.beginObject();
        if (this.gcTotalCount != null) {
            objectWriter.name(JsonKeys.GC_TOTAL_COUNT).value(this.gcTotalCount);
        }
        if (this.gcTotalTime != null) {
            objectWriter.name(JsonKeys.GC_TOTAL_TIME).value(this.gcTotalTime);
        }
        if (this.gcBlockingCount != null) {
            objectWriter.name(JsonKeys.GC_BLOCKING_COUNT).value(this.gcBlockingCount);
        }
        if (this.gcBlockingTime != null) {
            objectWriter.name(JsonKeys.GC_BLOCKING_TIME).value(this.gcBlockingTime);
        }
        if (this.gcPreOomeCount != null) {
            objectWriter.name(JsonKeys.GC_PRE_OOME_COUNT).value(this.gcPreOomeCount);
        }
        if (this.gcWaitingTime != null) {
            objectWriter.name(JsonKeys.GC_WAITING_TIME).value(this.gcWaitingTime);
        }
        if (this.freeMemory != null) {
            objectWriter.name(JsonKeys.FREE_MEMORY).value(this.freeMemory);
        }
        if (this.freeMemoryUntilGc != null) {
            objectWriter.name(JsonKeys.FREE_MEMORY_UNTIL_GC).value(this.freeMemoryUntilGc);
        }
        if (this.freeMemoryUntilOome != null) {
            objectWriter.name(JsonKeys.FREE_MEMORY_UNTIL_OOME).value(this.freeMemoryUntilOome);
        }
        if (this.totalMemory != null) {
            objectWriter.name(JsonKeys.TOTAL_MEMORY).value(this.totalMemory);
        }
        if (this.maxMemory != null) {
            objectWriter.name(JsonKeys.MAX_MEMORY).value(this.maxMemory);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.unknown.get(str);
                objectWriter.name(str);
                objectWriter.value(iLogger, obj);
            }
        }
        objectWriter.endObject();
    }

    @Override // io.sentry.JsonUnknown
    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    @Override // io.sentry.JsonUnknown
    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public static final class Deserializer implements JsonDeserializer<ArtContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.sentry.JsonDeserializer
        public ArtContext deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            String nextName;
            objectReader.beginObject();
            ArtContext artContext = new ArtContext();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader.peek() == JsonToken.NAME) {
                nextName = objectReader.nextName();
                nextName.hashCode();
                switch (nextName) {
                    case "gc.total_time":
                        artContext.gcTotalTime = objectReader.nextDoubleOrNull();
                        break;
                    case "memory.free_until_gc":
                        artContext.freeMemoryUntilGc = objectReader.nextLongOrNull();
                        break;
                    case "gc.blocking_time":
                        artContext.gcBlockingTime = objectReader.nextDoubleOrNull();
                        break;
                    case "gc.waiting_time":
                        artContext.gcWaitingTime = objectReader.nextDoubleOrNull();
                        break;
                    case "memory.free_until_oome":
                        artContext.freeMemoryUntilOome = objectReader.nextLongOrNull();
                        break;
                    case "memory.total":
                        artContext.totalMemory = objectReader.nextLongOrNull();
                        break;
                    case "gc.pre_oome_count":
                        artContext.gcPreOomeCount = objectReader.nextLongOrNull();
                        break;
                    case "memory.free":
                        artContext.freeMemory = objectReader.nextLongOrNull();
                        break;
                    case "gc.blocking_count":
                        artContext.gcBlockingCount = objectReader.nextLongOrNull();
                        break;
                    case "gc.total_count":
                        artContext.gcTotalCount = objectReader.nextLongOrNull();
                        break;
                    case "memory.max":
                        artContext.maxMemory = objectReader.nextLongOrNull();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.nextUnknown(iLogger, concurrentHashMap, nextName);
                        break;
                }
            }
            artContext.setUnknown(concurrentHashMap);
            objectReader.endObject();
            return artContext;
        }
    }
}
