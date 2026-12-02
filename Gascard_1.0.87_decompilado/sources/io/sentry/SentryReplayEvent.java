package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryReplayEvent extends SentryBaseEvent implements T {
    public static final String REPLAY_EVENT_TYPE = "replay_event";
    public static final long REPLAY_VIDEO_MAX_SIZE = 10485760;
    private Date replayStartTimestamp;
    private int segmentId;
    private Map<String, Object> unknown;
    private File videoFile;
    private SentryId replayId = new SentryId();
    private String type = REPLAY_EVENT_TYPE;
    private ReplayType replayType = ReplayType.SESSION;
    private List<String> errorIds = new ArrayList();
    private List<String> traceIds = new ArrayList();
    private List<String> segmentNames = new ArrayList();
    private List<String> urls = new ArrayList();
    private Date timestamp = new Date();

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ca A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00b6 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00d0 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00dc A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00e4 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00ec A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00f2 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00fa A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00ff A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0105 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0112 A[SYNTHETIC] */
        @Override // io.sentry.I
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public SentryReplayEvent deserialize(ObjectReader objectReader, ILogger iLogger) {
            SentryBaseEvent.Deserializer deserializer = new SentryBaseEvent.Deserializer();
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            objectReader.d();
            String str = null;
            ReplayType replayType = null;
            Integer num = null;
            Date date = null;
            HashMap hashMap = null;
            SentryId sentryId = null;
            Date date2 = null;
            List<String> list = null;
            List<String> list2 = null;
            List<String> list3 = null;
            List<String> list4 = null;
            while (true) {
                Integer num2 = num;
                if (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M6 = objectReader.M();
                    M6.getClass();
                    char c6 = 65535;
                    switch (M6.hashCode()) {
                        case -609786052:
                            if (M6.equals(JsonKeys.SEGMENT_NAMES)) {
                                c6 = 0;
                            }
                            switch (c6) {
                                case 0:
                                    list4 = (List) objectReader.y();
                                    break;
                                case 1:
                                    sentryId = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                                    break;
                                case 2:
                                    date2 = objectReader.O(iLogger);
                                    break;
                                case 3:
                                    str = objectReader.z();
                                    break;
                                case 4:
                                    list = (List) objectReader.y();
                                    break;
                                case 5:
                                    date = objectReader.O(iLogger);
                                    break;
                                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                    list2 = (List) objectReader.y();
                                    break;
                                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                    list3 = (List) objectReader.y();
                                    break;
                                case '\b':
                                    replayType = (ReplayType) objectReader.v(iLogger, new ReplayType.Deserializer());
                                    break;
                                case '\t':
                                    num = objectReader.n();
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                    continue;
                                default:
                                    if (!deserializer.deserializeValue(sentryReplayEvent, M6, objectReader, iLogger)) {
                                        if (hashMap == null) {
                                            hashMap = new HashMap();
                                        }
                                        objectReader.s(iLogger, hashMap, M6);
                                        break;
                                    }
                                    break;
                            }
                            num = num2;
                        case -454767501:
                            if (M6.equals(JsonKeys.REPLAY_ID)) {
                                c6 = 1;
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case -264026847:
                            if (M6.equals(JsonKeys.REPLAY_START_TIMESTAMP)) {
                                c6 = 2;
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case 3575610:
                            if (M6.equals("type")) {
                                c6 = 3;
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case 3598564:
                            if (M6.equals(JsonKeys.URLS)) {
                                c6 = 4;
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case 55126294:
                            if (M6.equals("timestamp")) {
                                c6 = 5;
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case 329864193:
                            if (M6.equals(JsonKeys.ERROR_IDS)) {
                                c6 = 6;
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case 724602046:
                            if (M6.equals(JsonKeys.TRACE_IDS)) {
                                c6 = 7;
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case 1055447186:
                            if (M6.equals(JsonKeys.REPLAY_TYPE)) {
                                c6 = '\b';
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        case 1077649831:
                            if (M6.equals("segment_id")) {
                                c6 = '\t';
                            }
                            switch (c6) {
                            }
                            num = num2;
                            break;
                        default:
                            switch (c6) {
                            }
                            num = num2;
                            break;
                    }
                } else {
                    objectReader.f();
                    if (str != null) {
                        sentryReplayEvent.setType(str);
                    }
                    if (replayType != null) {
                        sentryReplayEvent.setReplayType(replayType);
                    }
                    if (num2 != null) {
                        sentryReplayEvent.setSegmentId(num2.intValue());
                    }
                    if (date != null) {
                        sentryReplayEvent.setTimestamp(date);
                    }
                    sentryReplayEvent.setReplayId(sentryId);
                    sentryReplayEvent.setReplayStartTimestamp(date2);
                    sentryReplayEvent.setUrls(list);
                    sentryReplayEvent.setErrorIds(list2);
                    sentryReplayEvent.setTraceIds(list3);
                    sentryReplayEvent.setSegmentNames(list4);
                    sentryReplayEvent.setUnknown(hashMap);
                    return sentryReplayEvent;
                }
            }
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String ERROR_IDS = "error_ids";
        public static final String REPLAY_ID = "replay_id";
        public static final String REPLAY_START_TIMESTAMP = "replay_start_timestamp";
        public static final String REPLAY_TYPE = "replay_type";
        public static final String SEGMENT_ID = "segment_id";
        public static final String SEGMENT_NAMES = "segment_names";
        public static final String TIMESTAMP = "timestamp";
        public static final String TRACE_IDS = "trace_ids";
        public static final String TYPE = "type";
        public static final String URLS = "urls";
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public enum ReplayType implements T {
        SESSION,
        BUFFER;

        /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
        /* loaded from: classes.dex */
        public static final class Deserializer implements I {
            @Override // io.sentry.I
            public ReplayType deserialize(ObjectReader objectReader, ILogger iLogger) {
                return ReplayType.valueOf(objectReader.j().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.T
        public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
            objectWriter.q(name().toLowerCase(Locale.ROOT));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SentryReplayEvent.class == obj.getClass()) {
            SentryReplayEvent sentryReplayEvent = (SentryReplayEvent) obj;
            if (this.segmentId == sentryReplayEvent.segmentId && io.sentry.util.a.h(this.type, sentryReplayEvent.type) && this.replayType == sentryReplayEvent.replayType && io.sentry.util.a.h(this.replayId, sentryReplayEvent.replayId) && io.sentry.util.a.h(this.urls, sentryReplayEvent.urls) && io.sentry.util.a.h(this.errorIds, sentryReplayEvent.errorIds) && io.sentry.util.a.h(this.traceIds, sentryReplayEvent.traceIds) && io.sentry.util.a.h(this.segmentNames, sentryReplayEvent.segmentNames)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getErrorIds() {
        return this.errorIds;
    }

    public SentryId getReplayId() {
        return this.replayId;
    }

    public Date getReplayStartTimestamp() {
        return this.replayStartTimestamp;
    }

    public ReplayType getReplayType() {
        return this.replayType;
    }

    public int getSegmentId() {
        return this.segmentId;
    }

    public List<String> getSegmentNames() {
        return this.segmentNames;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public List<String> getTraceIds() {
        return this.traceIds;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public List<String> getUrls() {
        return this.urls;
    }

    public File getVideoFile() {
        return this.videoFile;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.type, this.replayType, this.replayId, Integer.valueOf(this.segmentId), this.urls, this.errorIds, this.traceIds, this.segmentNames});
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("type").q(this.type);
        objectWriter.H(JsonKeys.REPLAY_TYPE).v(iLogger, this.replayType);
        objectWriter.H("segment_id").h(this.segmentId);
        objectWriter.H("timestamp").v(iLogger, this.timestamp);
        if (this.replayId != null) {
            objectWriter.H(JsonKeys.REPLAY_ID).v(iLogger, this.replayId);
        }
        if (this.replayStartTimestamp != null) {
            objectWriter.H(JsonKeys.REPLAY_START_TIMESTAMP).v(iLogger, this.replayStartTimestamp);
        }
        if (this.urls != null) {
            objectWriter.H(JsonKeys.URLS).v(iLogger, this.urls);
        }
        if (this.errorIds != null) {
            objectWriter.H(JsonKeys.ERROR_IDS).v(iLogger, this.errorIds);
        }
        if (this.traceIds != null) {
            objectWriter.H(JsonKeys.TRACE_IDS).v(iLogger, this.traceIds);
        }
        if (this.segmentNames != null) {
            objectWriter.H(JsonKeys.SEGMENT_NAMES).v(iLogger, this.segmentNames);
        }
        new SentryBaseEvent.Serializer().serialize(this, objectWriter, iLogger);
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter.H(str).v(iLogger, this.unknown.get(str));
            }
        }
        objectWriter.f();
    }

    public void setErrorIds(List<String> list) {
        this.errorIds = list;
    }

    public void setReplayId(SentryId sentryId) {
        this.replayId = sentryId;
    }

    public void setReplayStartTimestamp(Date date) {
        this.replayStartTimestamp = date;
    }

    public void setReplayType(ReplayType replayType) {
        this.replayType = replayType;
    }

    public void setSegmentId(int i6) {
        this.segmentId = i6;
    }

    public void setSegmentNames(List<String> list) {
        this.segmentNames = list;
    }

    public void setTimestamp(Date date) {
        this.timestamp = date;
    }

    public void setTraceIds(List<String> list) {
        this.traceIds = list;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUrls(List<String> list) {
        this.urls = list;
    }

    public void setVideoFile(File file) {
        this.videoFile = file;
    }
}
