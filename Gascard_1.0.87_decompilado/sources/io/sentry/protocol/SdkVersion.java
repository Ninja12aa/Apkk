package io.sentry.protocol;

import io.sentry.C1149d1;
import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.SentryLevel;
import io.sentry.T;
import io.sentry.protocol.SentryPackage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SdkVersion implements T {
    private Set<String> deserializedIntegrations;
    private Set<SentryPackage> deserializedPackages;
    private String name;
    private Map<String, Object> unknown;
    private String version;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Deserializer implements I {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0056 A[SYNTHETIC] */
        @Override // io.sentry.I
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public SdkVersion deserialize(ObjectReader objectReader, ILogger iLogger) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            objectReader.d();
            String str = null;
            String str2 = null;
            HashMap hashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                char c6 = 65535;
                switch (M6.hashCode()) {
                    case 3373707:
                        if (M6.equals("name")) {
                            c6 = 0;
                        }
                        switch (c6) {
                            case 0:
                                str = objectReader.j();
                                break;
                            case 1:
                                str2 = objectReader.j();
                                break;
                            case 2:
                                ArrayList I4 = objectReader.I(iLogger, new SentryPackage.Deserializer());
                                if (I4 == null) {
                                    break;
                                } else {
                                    arrayList.addAll(I4);
                                    break;
                                }
                            case 3:
                                List list = (List) objectReader.y();
                                if (list == null) {
                                    break;
                                } else {
                                    arrayList2.addAll(list);
                                    break;
                                }
                            default:
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                }
                                objectReader.s(iLogger, hashMap, M6);
                                break;
                        }
                    case 351608024:
                        if (M6.equals("version")) {
                            c6 = 1;
                        }
                        switch (c6) {
                        }
                        break;
                    case 750867693:
                        if (M6.equals(JsonKeys.PACKAGES)) {
                            c6 = 2;
                        }
                        switch (c6) {
                        }
                        break;
                    case 1487029535:
                        if (M6.equals(JsonKeys.INTEGRATIONS)) {
                            c6 = 3;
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
            objectReader.f();
            if (str == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.E(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (str2 != null) {
                SdkVersion sdkVersion = new SdkVersion(str, str2);
                sdkVersion.deserializedPackages = new CopyOnWriteArraySet(arrayList);
                sdkVersion.deserializedIntegrations = new CopyOnWriteArraySet(arrayList2);
                sdkVersion.setUnknown(hashMap);
                return sdkVersion;
            }
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
            iLogger.E(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
            throw illegalStateException2;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class JsonKeys {
        public static final String INTEGRATIONS = "integrations";
        public static final String NAME = "name";
        public static final String PACKAGES = "packages";
        public static final String VERSION = "version";
    }

    public SdkVersion(String str, String str2) {
        io.sentry.util.a.s("name is required.", str);
        this.name = str;
        io.sentry.util.a.s("version is required.", str2);
        this.version = str2;
    }

    public static SdkVersion updateSdkVersion(SdkVersion sdkVersion, String str, String str2) {
        io.sentry.util.a.s("name is required.", str);
        io.sentry.util.a.s("version is required.", str2);
        if (sdkVersion == null) {
            return new SdkVersion(str, str2);
        }
        sdkVersion.setName(str);
        sdkVersion.setVersion(str2);
        return sdkVersion;
    }

    public void addIntegration(String str) {
        C1149d1.d().a(str);
    }

    public void addPackage(String str, String str2) {
        C1149d1.d().b(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SdkVersion.class == obj.getClass()) {
            SdkVersion sdkVersion = (SdkVersion) obj;
            if (this.name.equals(sdkVersion.name) && this.version.equals(sdkVersion.version)) {
                return true;
            }
        }
        return false;
    }

    public Set<String> getIntegrationSet() {
        Set<String> set = this.deserializedIntegrations;
        if (set != null) {
            return set;
        }
        return C1149d1.d().f9871a;
    }

    public String getName() {
        return this.name;
    }

    public Set<SentryPackage> getPackageSet() {
        Set<SentryPackage> set = this.deserializedPackages;
        if (set != null) {
            return set;
        }
        return C1149d1.d().f9872b;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.version});
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("name").q(this.name);
        objectWriter.H("version").q(this.version);
        Set<SentryPackage> packageSet = getPackageSet();
        Set<String> integrationSet = getIntegrationSet();
        if (!packageSet.isEmpty()) {
            objectWriter.H(JsonKeys.PACKAGES).v(iLogger, packageSet);
        }
        if (!integrationSet.isEmpty()) {
            objectWriter.H(JsonKeys.INTEGRATIONS).v(iLogger, integrationSet);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter.H(str).v(iLogger, this.unknown.get(str));
            }
        }
        objectWriter.f();
    }

    public void setName(String str) {
        io.sentry.util.a.s("name is required.", str);
        this.name = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setVersion(String str) {
        io.sentry.util.a.s("version is required.", str);
        this.version = str;
    }
}
