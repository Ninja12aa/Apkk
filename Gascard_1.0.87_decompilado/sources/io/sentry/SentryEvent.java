package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryEvent extends SentryBaseEvent implements T {
    private SentryValues exception;
    private List<String> fingerprint;
    private SentryLevel level;
    private String logger;
    private Message message;
    private Map<String, String> modules;
    private SentryValues threads;
    private Date timestamp;
    private String transaction;
    private Map<String, Object> unknown;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0022. Please report as an issue. */
        @Override // io.sentry.I
        public SentryEvent deserialize(ObjectReader objectReader, ILogger iLogger) {
            objectReader.d();
            SentryEvent sentryEvent = new SentryEvent();
            SentryBaseEvent.Deserializer deserializer = new SentryBaseEvent.Deserializer();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                char c6 = 65535;
                switch (M6.hashCode()) {
                    case -1375934236:
                        if (M6.equals(JsonKeys.FINGERPRINT)) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case -1337936983:
                        if (M6.equals(JsonKeys.THREADS)) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case -1097337456:
                        if (M6.equals(JsonKeys.LOGGER)) {
                            c6 = 2;
                            break;
                        }
                        break;
                    case 55126294:
                        if (M6.equals("timestamp")) {
                            c6 = 3;
                            break;
                        }
                        break;
                    case 102865796:
                        if (M6.equals("level")) {
                            c6 = 4;
                            break;
                        }
                        break;
                    case 954925063:
                        if (M6.equals("message")) {
                            c6 = 5;
                            break;
                        }
                        break;
                    case 1227433863:
                        if (M6.equals(JsonKeys.MODULES)) {
                            c6 = 6;
                            break;
                        }
                        break;
                    case 1481625679:
                        if (M6.equals(JsonKeys.EXCEPTION)) {
                            c6 = 7;
                            break;
                        }
                        break;
                    case 2141246174:
                        if (M6.equals(JsonKeys.TRANSACTION)) {
                            c6 = '\b';
                            break;
                        }
                        break;
                }
                switch (c6) {
                    case 0:
                        List list = (List) objectReader.y();
                        if (list == null) {
                            break;
                        } else {
                            sentryEvent.fingerprint = list;
                            break;
                        }
                    case 1:
                        objectReader.d();
                        objectReader.M();
                        sentryEvent.threads = new SentryValues(objectReader.I(iLogger, new io.sentry.clientreport.a(25)));
                        objectReader.f();
                        break;
                    case 2:
                        sentryEvent.logger = objectReader.z();
                        break;
                    case 3:
                        Date O6 = objectReader.O(iLogger);
                        if (O6 == null) {
                            break;
                        } else {
                            sentryEvent.timestamp = O6;
                            break;
                        }
                    case 4:
                        sentryEvent.level = (SentryLevel) objectReader.v(iLogger, new SentryLevel.Deserializer());
                        break;
                    case 5:
                        sentryEvent.message = (Message) objectReader.v(iLogger, new io.sentry.clientreport.a(16));
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        sentryEvent.modules = io.sentry.util.a.p((Map) objectReader.y());
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        objectReader.d();
                        objectReader.M();
                        sentryEvent.exception = new SentryValues(objectReader.I(iLogger, new io.sentry.clientreport.a(20)));
                        objectReader.f();
                        break;
                    case '\b':
                        sentryEvent.transaction = objectReader.z();
                        break;
                    default:
                        if (!deserializer.deserializeValue(sentryEvent, M6, objectReader, iLogger)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap, M6);
                            break;
                        } else {
                            break;
                        }
                }
            }
            sentryEvent.setUnknown(concurrentHashMap);
            objectReader.f();
            return sentryEvent;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String EXCEPTION = "exception";
        public static final String FINGERPRINT = "fingerprint";
        public static final String LEVEL = "level";
        public static final String LOGGER = "logger";
        public static final String MESSAGE = "message";
        public static final String MODULES = "modules";
        public static final String THREADS = "threads";
        public static final String TIMESTAMP = "timestamp";
        public static final String TRANSACTION = "transaction";
    }

    public SentryEvent(SentryId sentryId, Date date) {
        super(sentryId);
        this.timestamp = date;
    }

    public List<SentryException> getExceptions() {
        SentryValues sentryValues = this.exception;
        if (sentryValues == null) {
            return null;
        }
        return sentryValues.f8708a;
    }

    public List<String> getFingerprints() {
        return this.fingerprint;
    }

    public SentryLevel getLevel() {
        return this.level;
    }

    public String getLogger() {
        return this.logger;
    }

    public Message getMessage() {
        return this.message;
    }

    public String getModule(String str) {
        Map<String, String> map = this.modules;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public Map<String, String> getModules() {
        return this.modules;
    }

    public List<io.sentry.protocol.u> getThreads() {
        SentryValues sentryValues = this.threads;
        if (sentryValues != null) {
            return sentryValues.f8708a;
        }
        return null;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public String getTransaction() {
        return this.transaction;
    }

    public SentryException getUnhandledException() {
        Boolean bool;
        SentryValues sentryValues = this.exception;
        if (sentryValues != null) {
            Iterator it = sentryValues.f8708a.iterator();
            while (it.hasNext()) {
                SentryException sentryException = (SentryException) it.next();
                io.sentry.protocol.k kVar = sentryException.f10040Y;
                if (kVar != null && (bool = kVar.f10131Q) != null && !bool.booleanValue()) {
                    return sentryException;
                }
            }
            return null;
        }
        return null;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public boolean isCrashed() {
        if (getUnhandledException() != null) {
            return true;
        }
        return false;
    }

    public boolean isErrored() {
        SentryValues sentryValues = this.exception;
        if (sentryValues != null && !sentryValues.f8708a.isEmpty()) {
            return true;
        }
        return false;
    }

    public void removeModule(String str) {
        Map<String, String> map = this.modules;
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("timestamp").v(iLogger, this.timestamp);
        if (this.message != null) {
            objectWriter.H("message").v(iLogger, this.message);
        }
        if (this.logger != null) {
            objectWriter.H(JsonKeys.LOGGER).q(this.logger);
        }
        SentryValues sentryValues = this.threads;
        if (sentryValues != null && !sentryValues.f8708a.isEmpty()) {
            objectWriter.H(JsonKeys.THREADS);
            objectWriter.d();
            objectWriter.H("values").v(iLogger, this.threads.f8708a);
            objectWriter.f();
        }
        SentryValues sentryValues2 = this.exception;
        if (sentryValues2 != null && !sentryValues2.f8708a.isEmpty()) {
            objectWriter.H(JsonKeys.EXCEPTION);
            objectWriter.d();
            objectWriter.H("values").v(iLogger, this.exception.f8708a);
            objectWriter.f();
        }
        if (this.level != null) {
            objectWriter.H("level").v(iLogger, this.level);
        }
        if (this.transaction != null) {
            objectWriter.H(JsonKeys.TRANSACTION).q(this.transaction);
        }
        if (this.fingerprint != null) {
            objectWriter.H(JsonKeys.FINGERPRINT).v(iLogger, this.fingerprint);
        }
        if (this.modules != null) {
            objectWriter.H(JsonKeys.MODULES).v(iLogger, this.modules);
        }
        new SentryBaseEvent.Serializer().serialize(this, objectWriter, iLogger);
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

    public void setExceptions(List<SentryException> list) {
        this.exception = new SentryValues(list);
    }

    public void setFingerprints(List<String> list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        this.fingerprint = arrayList;
    }

    public void setLevel(SentryLevel sentryLevel) {
        this.level = sentryLevel;
    }

    public void setLogger(String str) {
        this.logger = str;
    }

    public void setMessage(Message message) {
        this.message = message;
    }

    public void setModule(String str, String str2) {
        if (this.modules == null) {
            this.modules = new HashMap();
        }
        this.modules.put(str, str2);
    }

    public void setModules(Map<String, String> map) {
        HashMap hashMap;
        if (map != null) {
            hashMap = new HashMap(map);
        } else {
            hashMap = null;
        }
        this.modules = hashMap;
    }

    public void setThreads(List<io.sentry.protocol.u> list) {
        this.threads = new SentryValues(list);
    }

    public void setTimestamp(Date date) {
        this.timestamp = date;
    }

    public void setTransaction(String str) {
        this.transaction = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public SentryEvent(Throwable th) {
        this();
        this.throwable = th;
    }

    public SentryEvent() {
        this(new SentryId(), new Date());
    }

    public SentryEvent(Date date) {
        this(new SentryId(), date);
    }
}
