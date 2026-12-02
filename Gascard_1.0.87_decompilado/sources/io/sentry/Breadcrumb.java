package io.sentry;

import O2.R6;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import j$.util.concurrent.ConcurrentHashMap;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Breadcrumb implements T, Comparable<Breadcrumb> {
    private static final Map<String, Object> EMPTY_DATA = Collections.EMPTY_MAP;
    private String category;
    private volatile Map<String, Object> data;
    private SentryLevel level;
    private String message;
    private final Long nanos;
    private String origin;
    private Date timestamp;
    private final Long timestampMs;
    private String type;
    private Map<String, Object> unknown;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        /* JADX WARN: Removed duplicated region for block: B:28:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009e A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00a7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00ad A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00b3 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00c8 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0077 A[SYNTHETIC] */
        @Override // io.sentry.I
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Breadcrumb deserialize(ObjectReader objectReader, ILogger iLogger) {
            objectReader.d();
            Date date = new Date();
            String str = null;
            String str2 = null;
            ConcurrentHashMap concurrentHashMap = null;
            String str3 = null;
            String str4 = null;
            SentryLevel sentryLevel = null;
            ConcurrentHashMap concurrentHashMap2 = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                char c6 = 65535;
                switch (M6.hashCode()) {
                    case -1008619738:
                        if (M6.equals(JsonKeys.ORIGIN)) {
                            c6 = 0;
                        }
                        switch (c6) {
                            case 0:
                                str4 = objectReader.z();
                                break;
                            case 1:
                                ConcurrentHashMap p6 = io.sentry.util.a.p((Map) objectReader.y());
                                if (p6 != null && !p6.isEmpty()) {
                                    concurrentHashMap = p6;
                                    break;
                                }
                                break;
                            case 2:
                                str2 = objectReader.z();
                                break;
                            case 3:
                                str3 = objectReader.z();
                                break;
                            case 4:
                                Date O6 = objectReader.O(iLogger);
                                if (O6 == null) {
                                    break;
                                } else {
                                    date = O6;
                                    break;
                                }
                            case 5:
                                try {
                                    sentryLevel = new SentryLevel.Deserializer().deserialize(objectReader, iLogger);
                                    break;
                                } catch (Exception e5) {
                                    iLogger.C(SentryLevel.ERROR, e5, "Error when deserializing SentryLevel", new Object[0]);
                                    break;
                                }
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                str = objectReader.z();
                                break;
                            default:
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                objectReader.s(iLogger, concurrentHashMap2, M6);
                                break;
                        }
                        break;
                    case 3076010:
                        if (M6.equals("data")) {
                            c6 = 1;
                        }
                        switch (c6) {
                        }
                        break;
                    case 3575610:
                        if (M6.equals("type")) {
                            c6 = 2;
                        }
                        switch (c6) {
                        }
                        break;
                    case 50511102:
                        if (M6.equals(JsonKeys.CATEGORY)) {
                            c6 = 3;
                        }
                        switch (c6) {
                        }
                        break;
                    case 55126294:
                        if (M6.equals("timestamp")) {
                            c6 = 4;
                        }
                        switch (c6) {
                        }
                        break;
                    case 102865796:
                        if (M6.equals("level")) {
                            c6 = 5;
                        }
                        switch (c6) {
                        }
                        break;
                    case 954925063:
                        if (M6.equals("message")) {
                            c6 = 6;
                        }
                        switch (c6) {
                        }
                        break;
                    default:
                        switch (c6) {
                        }
                        break;
                }
            }
            Breadcrumb breadcrumb = new Breadcrumb(date);
            breadcrumb.message = str;
            breadcrumb.type = str2;
            if (concurrentHashMap != null) {
                breadcrumb.data = concurrentHashMap;
            }
            breadcrumb.category = str3;
            breadcrumb.origin = str4;
            breadcrumb.level = sentryLevel;
            breadcrumb.setUnknown(concurrentHashMap2);
            objectReader.f();
            return breadcrumb;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String CATEGORY = "category";
        public static final String DATA = "data";
        public static final String LEVEL = "level";
        public static final String MESSAGE = "message";
        public static final String ORIGIN = "origin";
        public static final String TIMESTAMP = "timestamp";
        public static final String TYPE = "type";
    }

    public Breadcrumb(Date date) {
        this.data = EMPTY_DATA;
        this.nanos = Long.valueOf(System.nanoTime());
        this.timestamp = date;
        this.timestampMs = null;
    }

    private static boolean breadcrumbEquals(Breadcrumb breadcrumb, Breadcrumb breadcrumb2) {
        if (breadcrumb.getTimestamp().getTime() == breadcrumb2.getTimestamp().getTime() && io.sentry.util.a.h(breadcrumb.message, breadcrumb2.message) && io.sentry.util.a.h(breadcrumb.type, breadcrumb2.type) && io.sentry.util.a.h(breadcrumb.category, breadcrumb2.category) && io.sentry.util.a.h(breadcrumb.origin, breadcrumb2.origin) && breadcrumb.level == breadcrumb2.level) {
            return true;
        }
        return false;
    }

    private static int breadcrumbHashCode(Breadcrumb breadcrumb) {
        return Arrays.hashCode(new Object[]{Long.valueOf(breadcrumb.getTimestamp().getTime()), breadcrumb.message, breadcrumb.type, breadcrumb.category, breadcrumb.origin, breadcrumb.level});
    }

    public static Breadcrumb debug(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("debug");
        breadcrumb.setMessage(str);
        breadcrumb.setLevel(SentryLevel.DEBUG);
        return breadcrumb;
    }

    public static Breadcrumb error(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("error");
        breadcrumb.setMessage(str);
        breadcrumb.setLevel(SentryLevel.ERROR);
        return breadcrumb;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Breadcrumb fromMap(Map<String, Object> map, SentryOptions sentryOptions) {
        Map map2;
        Date G4;
        String str;
        Date date = new Date();
        String str2 = null;
        String str3 = null;
        ConcurrentHashMap concurrentHashMap = null;
        String str4 = null;
        String str5 = null;
        SentryLevel sentryLevel = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            key.getClass();
            char c6 = 65535;
            switch (key.hashCode()) {
                case -1008619738:
                    if (key.equals(JsonKeys.ORIGIN)) {
                        c6 = 0;
                    }
                    switch (c6) {
                        case 0:
                            if (value instanceof String) {
                                str5 = (String) value;
                                break;
                            } else {
                                str5 = null;
                                break;
                            }
                        case 1:
                            if (value instanceof Map) {
                                map2 = (Map) value;
                            } else {
                                map2 = null;
                            }
                            if (map2 != null) {
                                for (Map.Entry entry2 : map2.entrySet()) {
                                    if ((entry2.getKey() instanceof String) && entry2.getValue() != null) {
                                        if (concurrentHashMap == null) {
                                            concurrentHashMap = new ConcurrentHashMap();
                                        }
                                        concurrentHashMap.put((String) entry2.getKey(), entry2.getValue());
                                    } else {
                                        sentryOptions.getLogger().r(SentryLevel.WARNING, "Invalid key or null value in data map.", new Object[0]);
                                    }
                                }
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 2:
                            if (value instanceof String) {
                                str3 = (String) value;
                                break;
                            } else {
                                str3 = null;
                                break;
                            }
                        case 3:
                            if (value instanceof String) {
                                str4 = (String) value;
                                break;
                            } else {
                                str4 = null;
                                break;
                            }
                        case 4:
                            if ((value instanceof String) && (G4 = ObjectReader.G((String) value, sentryOptions.getLogger())) != null) {
                                date = G4;
                                break;
                            }
                            break;
                        case 5:
                            if (value instanceof String) {
                                str = (String) value;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                try {
                                    sentryLevel = SentryLevel.valueOf(str.toUpperCase(Locale.ROOT));
                                    break;
                                } catch (Exception unused) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (value instanceof String) {
                                str2 = (String) value;
                                break;
                            } else {
                                str2 = null;
                                break;
                            }
                        default:
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            concurrentHashMap2.put(entry.getKey(), entry.getValue());
                            break;
                    }
                    break;
                case 3076010:
                    if (key.equals("data")) {
                        c6 = 1;
                    }
                    switch (c6) {
                    }
                    break;
                case 3575610:
                    if (key.equals("type")) {
                        c6 = 2;
                    }
                    switch (c6) {
                    }
                    break;
                case 50511102:
                    if (key.equals(JsonKeys.CATEGORY)) {
                        c6 = 3;
                    }
                    switch (c6) {
                    }
                    break;
                case 55126294:
                    if (key.equals("timestamp")) {
                        c6 = 4;
                    }
                    switch (c6) {
                    }
                    break;
                case 102865796:
                    if (key.equals("level")) {
                        c6 = 5;
                    }
                    switch (c6) {
                    }
                    break;
                case 954925063:
                    if (key.equals("message")) {
                        c6 = 6;
                    }
                    switch (c6) {
                    }
                    break;
                default:
                    switch (c6) {
                    }
                    break;
            }
        }
        Breadcrumb breadcrumb = new Breadcrumb(date);
        breadcrumb.message = str2;
        breadcrumb.type = str3;
        if (concurrentHashMap != null) {
            breadcrumb.data = concurrentHashMap;
        }
        breadcrumb.category = str4;
        breadcrumb.origin = str5;
        breadcrumb.level = sentryLevel;
        breadcrumb.setUnknown(concurrentHashMap2);
        return breadcrumb;
    }

    private Map<String, Object> getOrCreateData() {
        Map<String, Object> map;
        Map<String, Object> map2 = this.data;
        Map<String, Object> map3 = EMPTY_DATA;
        if (map2 == map3) {
            synchronized (this) {
                try {
                    map = this.data;
                    if (map == map3) {
                        map = new ConcurrentHashMap<>();
                        this.data = map;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        }
        return map2;
    }

    public static Breadcrumb graphqlDataFetcher(String str, String str2, String str3, String str4) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("graphql");
        breadcrumb.setCategory("graphql.fetcher");
        if (str != null) {
            breadcrumb.setData("path", str);
        }
        if (str2 != null) {
            breadcrumb.setData("field", str2);
        }
        if (str3 != null) {
            breadcrumb.setData("type", str3);
        }
        if (str4 != null) {
            breadcrumb.setData("object_type", str4);
        }
        return breadcrumb;
    }

    public static Breadcrumb graphqlDataLoader(Iterable<?> iterable, Class<?> cls, Class<?> cls2, String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("graphql");
        breadcrumb.setCategory("graphql.data_loader");
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        breadcrumb.setData("keys", arrayList);
        if (cls != null) {
            breadcrumb.setData("key_type", cls.getName());
        }
        if (cls2 != null) {
            breadcrumb.setData("value_type", cls2.getName());
        }
        if (str != null) {
            breadcrumb.setData("name", str);
        }
        return breadcrumb;
    }

    public static Breadcrumb graphqlOperation(String str, String str2, String str3) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("graphql");
        if (str != null) {
            breadcrumb.setData("operation_name", str);
        }
        if (str2 != null) {
            breadcrumb.setData("operation_type", str2);
            breadcrumb.setCategory(str2);
        } else {
            breadcrumb.setCategory("graphql.operation");
        }
        if (str3 != null) {
            breadcrumb.setData("operation_id", str3);
        }
        return breadcrumb;
    }

    public static Breadcrumb http(String str, String str2) {
        e3.m mVar;
        String str3;
        Breadcrumb breadcrumb = new Breadcrumb();
        Object obj = null;
        try {
            URI uri = new URI(str);
            if (uri.isAbsolute()) {
                try {
                    uri.toURL();
                } catch (Exception unused) {
                    mVar = new e3.m(obj, obj, obj, 15);
                }
            }
            String str4 = "";
            if (uri.getScheme() == null) {
                str3 = "";
            } else {
                str3 = uri.getScheme() + "://";
            }
            String rawAuthority = uri.getRawAuthority() == null ? "" : uri.getRawAuthority();
            if (uri.getRawPath() != null) {
                str4 = uri.getRawPath();
            }
            mVar = new e3.m(str3 + io.sentry.util.a.i(rawAuthority) + str4, uri.getRawQuery(), uri.getRawFragment(), 15);
        } catch (Exception unused2) {
            mVar = new e3.m(obj, obj, obj, 15);
        }
        breadcrumb.setType("http");
        breadcrumb.setCategory("http");
        String str5 = (String) mVar.f7337M;
        if (str5 != null) {
            breadcrumb.setData("url", str5);
        }
        breadcrumb.setData("method", str2.toUpperCase(Locale.ROOT));
        String str6 = (String) mVar.f7338Q;
        if (str6 != null) {
            breadcrumb.setData("http.query", str6);
        }
        String str7 = (String) mVar.f7336L;
        if (str7 != null) {
            breadcrumb.setData("http.fragment", str7);
        }
        return breadcrumb;
    }

    private static boolean httpBreadcrumbEquals(Breadcrumb breadcrumb, Breadcrumb breadcrumb2) {
        if (breadcrumbEquals(breadcrumb, breadcrumb2) && io.sentry.util.a.h(breadcrumb.getData("status_code"), breadcrumb2.getData("status_code")) && io.sentry.util.a.h(breadcrumb.getData("url"), breadcrumb2.getData("url")) && io.sentry.util.a.h(breadcrumb.getData("method"), breadcrumb2.getData("method")) && io.sentry.util.a.h(breadcrumb.getData("http.fragment"), breadcrumb2.getData("http.fragment")) && io.sentry.util.a.h(breadcrumb.getData("http.query"), breadcrumb2.getData("http.query"))) {
            return true;
        }
        return false;
    }

    private static int httpBreadcrumbHashCode(Breadcrumb breadcrumb) {
        return Arrays.hashCode(new Object[]{Long.valueOf(breadcrumb.getTimestamp().getTime()), breadcrumb.message, breadcrumb.type, breadcrumb.category, breadcrumb.origin, breadcrumb.level, breadcrumb.getData("status_code"), breadcrumb.getData("url"), breadcrumb.getData("method"), breadcrumb.getData("http.fragment"), breadcrumb.getData("http.query")});
    }

    public static Breadcrumb info(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("info");
        breadcrumb.setMessage(str);
        breadcrumb.setLevel(SentryLevel.INFO);
        return breadcrumb;
    }

    private static SentryLevel levelFromHttpStatusCode(Integer num) {
        int intValue = num.intValue();
        J4.c cVar = io.sentry.util.c.f10396a;
        if (intValue >= cVar.f1584b && intValue <= cVar.f1585c) {
            return SentryLevel.WARNING;
        }
        int intValue2 = num.intValue();
        J4.c cVar2 = io.sentry.util.c.f10397b;
        if (intValue2 >= cVar2.f1584b && intValue2 <= cVar2.f1585c) {
            return SentryLevel.ERROR;
        }
        return null;
    }

    public static Breadcrumb navigation(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setCategory("navigation");
        breadcrumb.setType("navigation");
        breadcrumb.setData("from", str);
        breadcrumb.setData("to", str2);
        return breadcrumb;
    }

    public static Breadcrumb query(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("query");
        breadcrumb.setMessage(str);
        return breadcrumb;
    }

    public static Breadcrumb transaction(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("default");
        breadcrumb.setCategory("sentry.transaction");
        breadcrumb.setMessage(str);
        return breadcrumb;
    }

    public static Breadcrumb ui(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("default");
        breadcrumb.setCategory("ui." + str);
        breadcrumb.setMessage(str2);
        return breadcrumb;
    }

    public static Breadcrumb user(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType(SentryBaseEvent.JsonKeys.USER);
        breadcrumb.setCategory(str);
        breadcrumb.setMessage(str2);
        return breadcrumb;
    }

    public static Breadcrumb userInteraction(String str, String str2, String str3) {
        return userInteraction(str, str2, str3, Collections.EMPTY_MAP);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Breadcrumb.class == obj.getClass()) {
            Breadcrumb breadcrumb = (Breadcrumb) obj;
            if ("http".equals(this.type)) {
                return httpBreadcrumbEquals(this, breadcrumb);
            }
            return breadcrumbEquals(this, breadcrumb);
        }
        return false;
    }

    public String getCategory() {
        return this.category;
    }

    public Map<String, Object> getData() {
        return getOrCreateData();
    }

    public SentryLevel getLevel() {
        return this.level;
    }

    public String getMessage() {
        return this.message;
    }

    public String getOrigin() {
        return this.origin;
    }

    public Date getTimestamp() {
        Date date = this.timestamp;
        if (date != null) {
            return date;
        }
        Long l4 = this.timestampMs;
        if (l4 != null) {
            Date date2 = new Date(l4.longValue());
            this.timestamp = date2;
            return date2;
        }
        throw new IllegalStateException("No timestamp set for breadcrumb");
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public int hashCode() {
        if ("http".equals(this.type)) {
            return httpBreadcrumbHashCode(this);
        }
        return breadcrumbHashCode(this);
    }

    public void removeData(String str) {
        Map<String, Object> map;
        if (str != null && (map = this.data) != EMPTY_DATA) {
            map.remove(str);
        }
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        String c6;
        objectWriter.d();
        ObjectWriter H6 = objectWriter.H("timestamp");
        Long l4 = this.timestampMs;
        if (l4 != null) {
            c6 = R6.d(l4.longValue());
        } else {
            c6 = R6.c(getTimestamp());
        }
        H6.q(c6);
        if (this.message != null) {
            objectWriter.H("message").q(this.message);
        }
        if (this.type != null) {
            objectWriter.H("type").q(this.type);
        }
        objectWriter.H("data").v(iLogger, this.data);
        if (this.category != null) {
            objectWriter.H(JsonKeys.CATEGORY).q(this.category);
        }
        if (this.origin != null) {
            objectWriter.H(JsonKeys.ORIGIN).q(this.origin);
        }
        if (this.level != null) {
            objectWriter.H("level").v(iLogger, this.level);
        }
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

    public void setCategory(String str) {
        this.category = str;
    }

    public void setData(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            removeData(str);
        } else {
            getOrCreateData().put(str, obj);
        }
    }

    public void setLevel(SentryLevel sentryLevel) {
        this.level = sentryLevel;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setOrigin(String str) {
        this.origin = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public static Breadcrumb userInteraction(String str, String str2, String str3, String str4, Map<String, Object> map) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType(SentryBaseEvent.JsonKeys.USER);
        breadcrumb.setCategory("ui." + str);
        if (str2 != null) {
            breadcrumb.setData("view.id", str2);
        }
        if (str3 != null) {
            breadcrumb.setData("view.class", str3);
        }
        if (str4 != null) {
            breadcrumb.setData("view.tag", str4);
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            breadcrumb.setData(entry.getKey(), entry.getValue());
        }
        breadcrumb.setLevel(SentryLevel.INFO);
        return breadcrumb;
    }

    @Override // java.lang.Comparable
    public int compareTo(Breadcrumb breadcrumb) {
        return this.nanos.compareTo(breadcrumb.nanos);
    }

    public Object getData(String str) {
        if (str == null) {
            return null;
        }
        return this.data.get(str);
    }

    public Breadcrumb(long j) {
        this.data = EMPTY_DATA;
        this.nanos = Long.valueOf(System.nanoTime());
        this.timestampMs = Long.valueOf(j);
        this.timestamp = null;
    }

    public Breadcrumb(Breadcrumb breadcrumb) {
        ConcurrentHashMap p6;
        this.data = EMPTY_DATA;
        this.nanos = Long.valueOf(System.nanoTime());
        this.timestamp = breadcrumb.timestamp;
        this.timestampMs = breadcrumb.timestampMs;
        this.message = breadcrumb.message;
        this.type = breadcrumb.type;
        this.category = breadcrumb.category;
        this.origin = breadcrumb.origin;
        if (!breadcrumb.data.isEmpty() && (p6 = io.sentry.util.a.p(breadcrumb.data)) != null) {
            this.data = p6;
        }
        this.unknown = io.sentry.util.a.p(breadcrumb.unknown);
        this.level = breadcrumb.level;
    }

    public static Breadcrumb userInteraction(String str, String str2, String str3, Map<String, Object> map) {
        return userInteraction(str, str2, str3, null, map);
    }

    public static Breadcrumb http(String str, String str2, Integer num) {
        Breadcrumb http = http(str, str2);
        if (num != null) {
            http.setData("status_code", num);
            http.setLevel(levelFromHttpStatusCode(num));
        }
        return http;
    }

    public Breadcrumb() {
        this(System.currentTimeMillis());
    }

    public Breadcrumb(String str) {
        this();
        this.message = str;
    }
}
