package io.sentry.rrweb;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.ScreenshotStrategyType;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.T;
import io.sentry.k1;
import io.sentry.protocol.SdkVersion;
import io.sentry.rrweb.RRWebEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class RRWebOptionsEvent extends RRWebEvent implements T {
    public static final String EVENT_TAG = "options";
    private Map<String, Object> dataUnknown;
    private Map<String, Object> optionsPayload;
    private String tag;
    private Map<String, Object> unknown;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        private void deserializeData(RRWebOptionsEvent rRWebOptionsEvent, ObjectReader objectReader, ILogger iLogger) {
            objectReader.d();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                if (!M6.equals(JsonKeys.PAYLOAD)) {
                    if (!M6.equals(RRWebEvent.JsonKeys.TAG)) {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.s(iLogger, concurrentHashMap, M6);
                    } else {
                        String z3 = objectReader.z();
                        if (z3 == null) {
                            z3 = "";
                        }
                        rRWebOptionsEvent.tag = z3;
                    }
                } else {
                    deserializePayload(rRWebOptionsEvent, objectReader, iLogger);
                }
            }
            rRWebOptionsEvent.setDataUnknown(concurrentHashMap);
            objectReader.f();
        }

        private void deserializePayload(RRWebOptionsEvent rRWebOptionsEvent, ObjectReader objectReader, ILogger iLogger) {
            objectReader.d();
            HashMap hashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.s(iLogger, hashMap, M6);
            }
            if (hashMap != null) {
                rRWebOptionsEvent.setOptionsPayload(hashMap);
            }
            objectReader.f();
        }

        @Override // io.sentry.I
        public RRWebOptionsEvent deserialize(ObjectReader objectReader, ILogger iLogger) {
            objectReader.d();
            RRWebOptionsEvent rRWebOptionsEvent = new RRWebOptionsEvent();
            RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
            HashMap hashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                if (!M6.equals("data")) {
                    if (!deserializer.deserializeValue(rRWebOptionsEvent, M6, objectReader, iLogger)) {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        objectReader.s(iLogger, hashMap, M6);
                    }
                } else {
                    deserializeData(rRWebOptionsEvent, objectReader, iLogger);
                }
            }
            rRWebOptionsEvent.setUnknown(hashMap);
            objectReader.f();
            return rRWebOptionsEvent;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String DATA = "data";
        public static final String PAYLOAD = "payload";
    }

    public RRWebOptionsEvent() {
        super(RRWebEventType.Custom);
        this.optionsPayload = new HashMap();
        this.tag = EVENT_TAG;
    }

    private void serializeData(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H(RRWebEvent.JsonKeys.TAG).q(this.tag);
        objectWriter.H(JsonKeys.PAYLOAD);
        serializePayload(objectWriter, iLogger);
        Map<String, Object> map = this.dataUnknown;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.dataUnknown.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }

    private void serializePayload(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        Map<String, Object> map = this.optionsPayload;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.optionsPayload.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }

    public Map<String, Object> getDataUnknown() {
        return this.dataUnknown;
    }

    public Map<String, Object> getOptionsPayload() {
        return this.optionsPayload;
    }

    public String getTag() {
        return this.tag;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.H("data");
        serializeData(objectWriter, iLogger);
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.unknown.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }

    public void setDataUnknown(Map<String, Object> map) {
        this.dataUnknown = map;
    }

    public void setOptionsPayload(Map<String, Object> map) {
        this.optionsPayload = map;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public RRWebOptionsEvent(SentryOptions sentryOptions) {
        this();
        String str;
        SdkVersion sdkVersion = sentryOptions.getSdkVersion();
        if (sdkVersion != null) {
            this.optionsPayload.put("nativeSdkName", sdkVersion.getName());
            this.optionsPayload.put("nativeSdkVersion", sdkVersion.getVersion());
        }
        SentryReplayOptions sessionReplay = sentryOptions.getSessionReplay();
        this.optionsPayload.put("errorSampleRate", sessionReplay.getOnErrorSampleRate());
        this.optionsPayload.put("sessionSampleRate", sessionReplay.getSessionSampleRate());
        this.optionsPayload.put("maskAllImages", Boolean.valueOf(sessionReplay.getMaskViewClasses().contains(k1.IMAGE_VIEW_CLASS_NAME)));
        this.optionsPayload.put("maskAllText", Boolean.valueOf(sessionReplay.getMaskViewClasses().contains(k1.TEXT_VIEW_CLASS_NAME)));
        this.optionsPayload.put("quality", sessionReplay.getQuality().serializedName());
        this.optionsPayload.put("maskedViewClasses", sessionReplay.getMaskViewClasses());
        this.optionsPayload.put("unmaskedViewClasses", sessionReplay.getUnmaskViewClasses());
        if (sessionReplay.getScreenshotStrategy() == ScreenshotStrategyType.PIXEL_COPY) {
            str = "pixelCopy";
        } else {
            str = "canvas";
        }
        this.optionsPayload.put("screenshotStrategy", str);
        this.optionsPayload.put("networkDetailHasUrls", Boolean.valueOf(!sessionReplay.getNetworkDetailAllowUrls().isEmpty()));
        if (sessionReplay.getNetworkDetailAllowUrls().isEmpty()) {
            return;
        }
        this.optionsPayload.put("networkDetailAllowUrls", sessionReplay.getNetworkDetailAllowUrls());
        this.optionsPayload.put("networkRequestHeaders", sessionReplay.getNetworkRequestHeaders());
        this.optionsPayload.put("networkResponseHeaders", sessionReplay.getNetworkResponseHeaders());
        this.optionsPayload.put("networkCaptureBodies", Boolean.valueOf(sessionReplay.isNetworkCaptureBodies()));
        if (sessionReplay.getNetworkDetailDenyUrls().isEmpty()) {
            return;
        }
        this.optionsPayload.put("networkDetailDenyUrls", sessionReplay.getNetworkDetailDenyUrls());
    }
}
