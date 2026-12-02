package io.sentry.protocol;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class User implements T {
    private Map<String, String> data;
    private String email;
    private Geo geo;
    private String id;
    private String ipAddress;

    @Deprecated
    private String name;
    private Map<String, Object> unknown;
    private String username;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        /* JADX WARN: Type inference failed for: r3v4, types: [io.sentry.protocol.Geo, java.lang.Object] */
        @Override // io.sentry.I
        public User deserialize(ObjectReader objectReader, ILogger iLogger) {
            char c6;
            boolean z3;
            objectReader.d();
            User user = new User();
            AbstractMap abstractMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                switch (M6.hashCode()) {
                    case -265713450:
                        if (M6.equals(JsonKeys.USERNAME)) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case 3355:
                        if (M6.equals(JsonKeys.ID)) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case 102225:
                        if (M6.equals(JsonKeys.GEO)) {
                            c6 = 2;
                            break;
                        }
                        break;
                    case 3076010:
                        if (M6.equals("data")) {
                            c6 = 3;
                            break;
                        }
                        break;
                    case 3373707:
                        if (M6.equals("name")) {
                            c6 = 4;
                            break;
                        }
                        break;
                    case 96619420:
                        if (M6.equals(JsonKeys.EMAIL)) {
                            c6 = 5;
                            break;
                        }
                        break;
                    case 1480014044:
                        if (M6.equals(JsonKeys.IP_ADDRESS)) {
                            c6 = 6;
                            break;
                        }
                        break;
                }
                c6 = 65535;
                switch (c6) {
                    case 0:
                        user.username = objectReader.z();
                        break;
                    case 1:
                        user.id = objectReader.z();
                        break;
                    case 2:
                        objectReader.d();
                        ?? obj = new Object();
                        ConcurrentHashMap concurrentHashMap = null;
                        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String M7 = objectReader.M();
                            M7.getClass();
                            switch (M7.hashCode()) {
                                case -934795532:
                                    if (M7.equals("region")) {
                                        z3 = false;
                                        break;
                                    }
                                    break;
                                case 3053931:
                                    if (M7.equals("city")) {
                                        z3 = true;
                                        break;
                                    }
                                    break;
                                case 1481071862:
                                    if (M7.equals("country_code")) {
                                        z3 = 2;
                                        break;
                                    }
                                    break;
                            }
                            z3 = -1;
                            switch (z3) {
                                case false:
                                    obj.f10017M = objectReader.z();
                                    break;
                                case true:
                                    obj.f10015H = objectReader.z();
                                    break;
                                case true:
                                    obj.f10016L = objectReader.z();
                                    break;
                                default:
                                    if (concurrentHashMap == null) {
                                        concurrentHashMap = new ConcurrentHashMap();
                                    }
                                    objectReader.s(iLogger, concurrentHashMap, M7);
                                    break;
                            }
                        }
                        obj.f10018Q = concurrentHashMap;
                        objectReader.f();
                        user.geo = obj;
                        break;
                    case 3:
                        user.data = io.sentry.util.a.p((Map) objectReader.y());
                        break;
                    case 4:
                        user.name = objectReader.z();
                        break;
                    case 5:
                        user.email = objectReader.z();
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        user.ipAddress = objectReader.z();
                        break;
                    default:
                        if (abstractMap == null) {
                            abstractMap = new ConcurrentHashMap();
                        }
                        objectReader.s(iLogger, abstractMap, M6);
                        break;
                }
            }
            user.setUnknown(abstractMap);
            objectReader.f();
            return user;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String DATA = "data";
        public static final String EMAIL = "email";
        public static final String GEO = "geo";
        public static final String ID = "id";
        public static final String IP_ADDRESS = "ip_address";
        public static final String NAME = "name";
        public static final String USERNAME = "username";
    }

    public User() {
    }

    /* JADX WARN: Type inference failed for: r4v13, types: [io.sentry.protocol.Geo, java.lang.Object] */
    public static User fromMap(Map<String, Object> map, SentryOptions sentryOptions) {
        char c6;
        String str;
        String str2;
        Map map2;
        boolean z3;
        String str3;
        String str4;
        String str5;
        Map map3;
        String str6;
        String str7;
        String str8;
        User user = new User();
        ConcurrentHashMap concurrentHashMap = null;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            key.getClass();
            switch (key.hashCode()) {
                case -265713450:
                    if (key.equals(JsonKeys.USERNAME)) {
                        c6 = 0;
                        break;
                    }
                    break;
                case 3355:
                    if (key.equals(JsonKeys.ID)) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 102225:
                    if (key.equals(JsonKeys.GEO)) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 3076010:
                    if (key.equals("data")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 3373707:
                    if (key.equals("name")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 96619420:
                    if (key.equals(JsonKeys.EMAIL)) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 1480014044:
                    if (key.equals(JsonKeys.IP_ADDRESS)) {
                        c6 = 6;
                        break;
                    }
                    break;
            }
            c6 = 65535;
            switch (c6) {
                case 0:
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    user.username = str;
                    break;
                case 1:
                    if (value instanceof String) {
                        str2 = (String) value;
                    } else {
                        str2 = null;
                    }
                    user.id = str2;
                    break;
                case 2:
                    if (value instanceof Map) {
                        map2 = (Map) value;
                    } else {
                        map2 = null;
                    }
                    if (map2 != null) {
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if ((entry2.getKey() instanceof String) && entry2.getValue() != null) {
                                concurrentHashMap2.put((String) entry2.getKey(), entry2.getValue());
                            } else {
                                sentryOptions.getLogger().r(SentryLevel.WARNING, "Invalid key type in gep map.", new Object[0]);
                            }
                        }
                        ?? obj = new Object();
                        for (Map.Entry entry3 : concurrentHashMap2.entrySet()) {
                            Object value2 = entry3.getValue();
                            String str9 = (String) entry3.getKey();
                            str9.getClass();
                            switch (str9.hashCode()) {
                                case -934795532:
                                    if (str9.equals("region")) {
                                        z3 = false;
                                        break;
                                    }
                                    break;
                                case 3053931:
                                    if (str9.equals("city")) {
                                        z3 = true;
                                        break;
                                    }
                                    break;
                                case 1481071862:
                                    if (str9.equals("country_code")) {
                                        z3 = 2;
                                        break;
                                    }
                                    break;
                            }
                            z3 = -1;
                            switch (z3) {
                                case false:
                                    if (value2 instanceof String) {
                                        str3 = (String) value2;
                                    } else {
                                        str3 = null;
                                    }
                                    obj.f10017M = str3;
                                    break;
                                case true:
                                    if (value2 instanceof String) {
                                        str4 = (String) value2;
                                    } else {
                                        str4 = null;
                                    }
                                    obj.f10015H = str4;
                                    break;
                                case true:
                                    if (value2 instanceof String) {
                                        str5 = (String) value2;
                                    } else {
                                        str5 = null;
                                    }
                                    obj.f10016L = str5;
                                    break;
                            }
                        }
                        user.geo = obj;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (value instanceof Map) {
                        map3 = (Map) value;
                    } else {
                        map3 = null;
                    }
                    if (map3 != null) {
                        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                        for (Map.Entry entry4 : map3.entrySet()) {
                            if ((entry4.getKey() instanceof String) && entry4.getValue() != null) {
                                concurrentHashMap3.put((String) entry4.getKey(), entry4.getValue().toString());
                            } else {
                                sentryOptions.getLogger().r(SentryLevel.WARNING, "Invalid key or null value in data map.", new Object[0]);
                            }
                        }
                        user.data = concurrentHashMap3;
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    if (value instanceof String) {
                        str6 = (String) value;
                    } else {
                        str6 = null;
                    }
                    user.name = str6;
                    break;
                case 5:
                    if (value instanceof String) {
                        str7 = (String) value;
                    } else {
                        str7 = null;
                    }
                    user.email = str7;
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (value instanceof String) {
                        str8 = (String) value;
                    } else {
                        str8 = null;
                    }
                    user.ipAddress = str8;
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                    break;
            }
        }
        user.unknown = concurrentHashMap;
        return user;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && User.class == obj.getClass()) {
            User user = (User) obj;
            if (io.sentry.util.a.h(this.email, user.email) && io.sentry.util.a.h(this.id, user.id) && io.sentry.util.a.h(this.username, user.username) && io.sentry.util.a.h(this.ipAddress, user.ipAddress)) {
                return true;
            }
        }
        return false;
    }

    public Map<String, String> getData() {
        return this.data;
    }

    public String getEmail() {
        return this.email;
    }

    public Geo getGeo() {
        return this.geo;
    }

    public String getId() {
        return this.id;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    @Deprecated
    public String getName() {
        return this.name;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.email, this.id, this.username, this.ipAddress});
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.email != null) {
            objectWriter.H(JsonKeys.EMAIL).q(this.email);
        }
        if (this.id != null) {
            objectWriter.H(JsonKeys.ID).q(this.id);
        }
        if (this.username != null) {
            objectWriter.H(JsonKeys.USERNAME).q(this.username);
        }
        if (this.ipAddress != null) {
            objectWriter.H(JsonKeys.IP_ADDRESS).q(this.ipAddress);
        }
        if (this.name != null) {
            objectWriter.H("name").q(this.name);
        }
        if (this.geo != null) {
            objectWriter.H(JsonKeys.GEO);
            this.geo.serialize(objectWriter, iLogger);
        }
        if (this.data != null) {
            objectWriter.H("data").v(iLogger, this.data);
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

    public void setData(Map<String, String> map) {
        this.data = io.sentry.util.a.p(map);
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setGeo(Geo geo) {
        this.geo = geo;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIpAddress(String str) {
        this.ipAddress = str;
    }

    @Deprecated
    public void setName(String str) {
        this.name = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public User(User user) {
        this.email = user.email;
        this.username = user.username;
        this.id = user.id;
        this.ipAddress = user.ipAddress;
        this.name = user.name;
        this.geo = user.geo;
        this.data = io.sentry.util.a.p(user.data);
        this.unknown = io.sentry.util.a.p(user.unknown);
    }
}
