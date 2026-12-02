package io.sentry;

import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebEventType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayRecording implements T {
    private List<? extends RRWebEvent> payload;
    private Integer segmentId;
    private Map<String, Object> unknown;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* renamed from: io.sentry.ReplayRecording$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$sentry$rrweb$RRWebEventType;
        static final /* synthetic */ int[] $SwitchMap$io$sentry$rrweb$RRWebIncrementalSnapshotEvent$IncrementalSource;

        static {
            int[] iArr = new int[RRWebEventType.values().length];
            $SwitchMap$io$sentry$rrweb$RRWebEventType = iArr;
            try {
                iArr[RRWebEventType.IncrementalSnapshot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$sentry$rrweb$RRWebEventType[RRWebEventType.Meta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$sentry$rrweb$RRWebEventType[RRWebEventType.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[io.sentry.rrweb.c.values().length];
            $SwitchMap$io$sentry$rrweb$RRWebIncrementalSnapshotEvent$IncrementalSource = iArr2;
            try {
                iArr2[io.sentry.rrweb.c.MouseInteraction.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$sentry$rrweb$RRWebIncrementalSnapshotEvent$IncrementalSource[io.sentry.rrweb.c.TouchMove.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
        
            if (r12.equals("breadcrumb") == false) goto L36;
         */
        @Override // io.sentry.I
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ReplayRecording deserialize(ObjectReader objectReader, ILogger iLogger) {
            ReplayRecording replayRecording = new ReplayRecording();
            objectReader.d();
            ArrayList arrayList = null;
            HashMap hashMap = null;
            Integer num = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                if (!M6.equals("segment_id")) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.s(iLogger, hashMap, M6);
                } else {
                    num = objectReader.n();
                }
            }
            objectReader.f();
            objectReader.e(true);
            List list = (List) objectReader.y();
            objectReader.e(false);
            if (list != null) {
                arrayList = new ArrayList(list.size());
                for (Object obj : list) {
                    if (obj instanceof Map) {
                        Map map = (Map) obj;
                        io.sentry.util.h hVar = new io.sentry.util.h(map);
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (str.equals("type")) {
                                RRWebEventType rRWebEventType = RRWebEventType.values()[((Integer) value).intValue()];
                                int i6 = AnonymousClass1.$SwitchMap$io$sentry$rrweb$RRWebEventType[rRWebEventType.ordinal()];
                                char c6 = 2;
                                if (i6 == 1) {
                                    Map map2 = (Map) map.get("data");
                                    if (map2 == null) {
                                        map2 = Collections.EMPTY_MAP;
                                    }
                                    Integer num2 = (Integer) map2.get("source");
                                    if (num2 != null) {
                                        io.sentry.rrweb.c cVar = io.sentry.rrweb.c.values()[num2.intValue()];
                                        int i7 = AnonymousClass1.$SwitchMap$io$sentry$rrweb$RRWebIncrementalSnapshotEvent$IncrementalSource[cVar.ordinal()];
                                        if (i7 == 1) {
                                            arrayList.add(io.sentry.rrweb.e.a(hVar, iLogger));
                                        } else if (i7 != 2) {
                                            iLogger.r(SentryLevel.DEBUG, "Unsupported rrweb incremental snapshot type %s", cVar);
                                        } else {
                                            arrayList.add(io.sentry.rrweb.h.a(hVar, iLogger));
                                        }
                                    }
                                } else if (i6 == 2) {
                                    arrayList.add(io.sentry.rrweb.k.a(hVar, iLogger));
                                } else if (i6 != 3) {
                                    iLogger.r(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                } else {
                                    Map map3 = (Map) map.get("data");
                                    if (map3 == null) {
                                        map3 = Collections.EMPTY_MAP;
                                    }
                                    String str2 = (String) map3.get(RRWebEvent.JsonKeys.TAG);
                                    if (str2 != null) {
                                        switch (str2.hashCode()) {
                                            case -226040934:
                                                if (str2.equals("performanceSpan")) {
                                                    c6 = 0;
                                                    break;
                                                }
                                                break;
                                            case 112202875:
                                                if (str2.equals("video")) {
                                                    c6 = 1;
                                                    break;
                                                }
                                                break;
                                            case 1106718723:
                                                break;
                                        }
                                        c6 = 65535;
                                        switch (c6) {
                                            case 0:
                                                arrayList.add(io.sentry.rrweb.m.a(hVar, iLogger));
                                                break;
                                            case 1:
                                                arrayList.add(io.sentry.rrweb.o.a(hVar, iLogger));
                                                break;
                                            case 2:
                                                arrayList.add(io.sentry.rrweb.a.a(hVar, iLogger));
                                                break;
                                            default:
                                                iLogger.r(SentryLevel.DEBUG, "Unsupported rrweb event type %s", rRWebEventType);
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            replayRecording.setSegmentId(num);
            replayRecording.setPayload(arrayList);
            replayRecording.setUnknown(hashMap);
            return replayRecording;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String SEGMENT_ID = "segment_id";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ReplayRecording.class == obj.getClass()) {
            ReplayRecording replayRecording = (ReplayRecording) obj;
            if (io.sentry.util.a.h(this.segmentId, replayRecording.segmentId) && io.sentry.util.a.h(this.payload, replayRecording.payload)) {
                return true;
            }
        }
        return false;
    }

    public List<? extends RRWebEvent> getPayload() {
        return this.payload;
    }

    public Integer getSegmentId() {
        return this.segmentId;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.segmentId, this.payload});
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.segmentId != null) {
            objectWriter.H("segment_id").k(this.segmentId);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter.H(str).v(iLogger, this.unknown.get(str));
            }
        }
        objectWriter.f();
        objectWriter.e(true);
        if (this.segmentId != null) {
            objectWriter.p();
        }
        List<? extends RRWebEvent> list = this.payload;
        if (list != null) {
            objectWriter.v(iLogger, list);
        }
        objectWriter.e(false);
    }

    public void setPayload(List<? extends RRWebEvent> list) {
        this.payload = list;
    }

    public void setSegmentId(Integer num) {
        this.segmentId = num;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }
}
