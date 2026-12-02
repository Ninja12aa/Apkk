package io.sentry.clientreport;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.B0;
import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.protocol.f;
import io.sentry.protocol.h;
import io.sentry.protocol.i;
import io.sentry.protocol.l;
import io.sentry.v1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements I {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9847a;

    public /* synthetic */ a(int i6) {
        this.f9847a = i6;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001d. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.protocol.a, java.lang.Object] */
    public static io.sentry.protocol.a a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        ?? obj = new Object();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -1950148125:
                    if (M6.equals("split_names")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -1898053579:
                    if (M6.equals("device_app_hash")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -1573129993:
                    if (M6.equals("start_type")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -1524619986:
                    if (M6.equals("view_names")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case -901870406:
                    if (M6.equals("app_version")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case -650544995:
                    if (M6.equals("in_foreground")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case -470395285:
                    if (M6.equals("build_type")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case 746297735:
                    if (M6.equals("app_identifier")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case 791585128:
                    if (M6.equals("app_start_time")) {
                        c6 = '\b';
                        break;
                    }
                    break;
                case 1133704324:
                    if (M6.equals("permissions")) {
                        c6 = '\t';
                        break;
                    }
                    break;
                case 1167648233:
                    if (M6.equals("app_name")) {
                        c6 = '\n';
                        break;
                    }
                    break;
                case 1826866896:
                    if (M6.equals("app_build")) {
                        c6 = 11;
                        break;
                    }
                    break;
                case 1965003281:
                    if (M6.equals("is_split_apks")) {
                        c6 = '\f';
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
                        obj.f10061f0 = list;
                        break;
                    }
                case 1:
                    obj.f10051M = objectReader.z();
                    break;
                case 2:
                    obj.f10058c0 = objectReader.z();
                    break;
                case 3:
                    List list2 = (List) objectReader.y();
                    if (list2 == null) {
                        break;
                    } else {
                        obj.f10057b0 = list2;
                        break;
                    }
                case 4:
                    obj.f10054Y = objectReader.z();
                    break;
                case 5:
                    obj.f10059d0 = objectReader.h();
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    obj.f10052Q = objectReader.z();
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    obj.f10049H = objectReader.z();
                    break;
                case '\b':
                    obj.f10050L = objectReader.O(iLogger);
                    break;
                case '\t':
                    obj.f10056a0 = io.sentry.util.a.p((Map) objectReader.y());
                    break;
                case '\n':
                    obj.f10053X = objectReader.z();
                    break;
                case 11:
                    obj.f10055Z = objectReader.z();
                    break;
                case '\f':
                    obj.f10060e0 = objectReader.h();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.s(iLogger, concurrentHashMap, M6);
                    break;
            }
        }
        obj.f10062g0 = concurrentHashMap;
        objectReader.f();
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17, types: [io.sentry.protocol.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [io.sentry.protocol.o, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, io.sentry.protocol.w] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, io.sentry.protocol.m] */
    /* JADX WARN: Type inference failed for: r3v9, types: [io.sentry.protocol.c, java.lang.Object] */
    public static Contexts b(ObjectReader objectReader, ILogger iLogger) {
        char c6;
        boolean z3;
        char c7;
        boolean z4;
        Contexts contexts = new Contexts();
        objectReader.d();
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            int i6 = 11;
            switch (M6.hashCode()) {
                case -1335157162:
                    if (M6.equals("device")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -895679987:
                    if (M6.equals("spring")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -340323263:
                    if (M6.equals("response")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -309425751:
                    if (M6.equals("profile")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case -191501435:
                    if (M6.equals("feedback")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 3556:
                    if (M6.equals("os")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 96801:
                    if (M6.equals("app")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case 96867:
                    if (M6.equals("art")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case 102572:
                    if (M6.equals("gpu")) {
                        c6 = '\b';
                        break;
                    }
                    break;
                case 97513095:
                    if (M6.equals("flags")) {
                        c6 = '\t';
                        break;
                    }
                    break;
                case 110620997:
                    if (M6.equals("trace")) {
                        c6 = '\n';
                        break;
                    }
                    break;
                case 150940456:
                    if (M6.equals("browser")) {
                        c6 = 11;
                        break;
                    }
                    break;
                case 1550962648:
                    if (M6.equals("runtime")) {
                        c6 = '\f';
                        break;
                    }
                    break;
            }
            c6 = 65535;
            ArrayList arrayList = null;
            switch (c6) {
                case 0:
                    contexts.q(c(objectReader, iLogger));
                    break;
                case 1:
                    objectReader.d();
                    ?? obj = new Object();
                    ConcurrentHashMap concurrentHashMap = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M7 = objectReader.M();
                        M7.getClass();
                        if (!M7.equals("active_profiles")) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap, M7);
                        } else {
                            List list = (List) objectReader.y();
                            if (list != null) {
                                String[] strArr = new String[list.size()];
                                list.toArray(strArr);
                                obj.f10224H = strArr;
                            }
                        }
                    }
                    obj.f10225L = concurrentHashMap;
                    objectReader.f();
                    contexts.w(obj);
                    break;
                case 2:
                    objectReader.d();
                    ?? obj2 = new Object();
                    ConcurrentHashMap concurrentHashMap2 = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M8 = objectReader.M();
                        M8.getClass();
                        switch (M8.hashCode()) {
                            case -891699686:
                                if (M8.equals("status_code")) {
                                    z3 = false;
                                    break;
                                }
                                break;
                            case 3076010:
                                if (M8.equals("data")) {
                                    z3 = true;
                                    break;
                                }
                                break;
                            case 795307910:
                                if (M8.equals("headers")) {
                                    z3 = 2;
                                    break;
                                }
                                break;
                            case 952189583:
                                if (M8.equals("cookies")) {
                                    z3 = 3;
                                    break;
                                }
                                break;
                            case 1252988030:
                                if (M8.equals("body_size")) {
                                    z3 = 4;
                                    break;
                                }
                                break;
                        }
                        z3 = -1;
                        switch (z3) {
                            case false:
                                obj2.f10148M = objectReader.n();
                                break;
                            case true:
                                obj2.f10150X = objectReader.y();
                                break;
                            case true:
                                Map map = (Map) objectReader.y();
                                if (map == null) {
                                    break;
                                } else {
                                    obj2.f10147L = io.sentry.util.a.p(map);
                                    break;
                                }
                            case true:
                                obj2.f10146H = objectReader.z();
                                break;
                            case true:
                                obj2.f10149Q = objectReader.u();
                                break;
                            default:
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                objectReader.s(iLogger, concurrentHashMap2, M8);
                                break;
                        }
                    }
                    obj2.f10151Y = concurrentHashMap2;
                    objectReader.f();
                    contexts.u(obj2);
                    break;
                case 3:
                    objectReader.d();
                    B0 b02 = new B0(SentryId.EMPTY_ID);
                    ConcurrentHashMap concurrentHashMap3 = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M9 = objectReader.M();
                        M9.getClass();
                        if (!M9.equals("profiler_id")) {
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap3, M9);
                        } else {
                            SentryId sentryId = (SentryId) objectReader.v(iLogger, new SentryId.Deserializer());
                            if (sentryId != null) {
                                b02.f8474H = sentryId;
                            }
                        }
                    }
                    b02.f8475L = concurrentHashMap3;
                    objectReader.f();
                    contexts.l("profile", b02);
                    break;
                case 4:
                    contexts.l("feedback", h.a(objectReader, iLogger));
                    break;
                case 5:
                    contexts.t(e(objectReader, iLogger));
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    contexts.o(a(objectReader, iLogger));
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    objectReader.d();
                    ?? obj3 = new Object();
                    ConcurrentHashMap concurrentHashMap4 = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M10 = objectReader.M();
                        M10.getClass();
                        switch (M10.hashCode()) {
                            case -2022225094:
                                if (M10.equals("gc.total_time")) {
                                    c7 = 0;
                                    break;
                                }
                                break;
                            case -1944681565:
                                if (M10.equals("memory.free_until_gc")) {
                                    c7 = 1;
                                    break;
                                }
                                break;
                            case -1339650299:
                                if (M10.equals("gc.blocking_time")) {
                                    c7 = 2;
                                    break;
                                }
                                break;
                            case -965590703:
                                if (M10.equals("gc.waiting_time")) {
                                    c7 = 3;
                                    break;
                                }
                                break;
                            case -527956865:
                                if (M10.equals("memory.free_until_oome")) {
                                    c7 = 4;
                                    break;
                                }
                                break;
                            case -369295337:
                                if (M10.equals("memory.total")) {
                                    c7 = 5;
                                    break;
                                }
                                break;
                            case 495010806:
                                if (M10.equals("gc.pre_oome_count")) {
                                    c7 = 6;
                                    break;
                                }
                                break;
                            case 1373145913:
                                if (M10.equals("memory.free")) {
                                    c7 = 7;
                                    break;
                                }
                                break;
                            case 1405000663:
                                if (M10.equals("gc.blocking_count")) {
                                    c7 = '\b';
                                    break;
                                }
                                break;
                            case 1720018498:
                                if (M10.equals("gc.total_count")) {
                                    c7 = '\t';
                                    break;
                                }
                                break;
                            case 1983963895:
                                if (M10.equals("memory.max")) {
                                    c7 = '\n';
                                    break;
                                }
                                break;
                        }
                        c7 = 65535;
                        switch (c7) {
                            case 0:
                                obj3.f10064L = objectReader.K();
                                break;
                            case 1:
                                obj3.f10070a0 = objectReader.u();
                                break;
                            case 2:
                                obj3.f10066Q = objectReader.K();
                                break;
                            case 3:
                                obj3.f10068Y = objectReader.K();
                                break;
                            case 4:
                                obj3.f10071b0 = objectReader.u();
                                break;
                            case 5:
                                obj3.f10072c0 = objectReader.u();
                                break;
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                obj3.f10067X = objectReader.u();
                                break;
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                obj3.f10069Z = objectReader.u();
                                break;
                            case '\b':
                                obj3.f10065M = objectReader.u();
                                break;
                            case '\t':
                                obj3.f10063H = objectReader.u();
                                break;
                            case '\n':
                                obj3.f10073d0 = objectReader.u();
                                break;
                            default:
                                if (concurrentHashMap4 == null) {
                                    concurrentHashMap4 = new ConcurrentHashMap();
                                }
                                objectReader.s(iLogger, concurrentHashMap4, M10);
                                break;
                        }
                    }
                    obj3.f10074e0 = concurrentHashMap4;
                    objectReader.f();
                    contexts.l("art", obj3);
                    break;
                case '\b':
                    contexts.s(d(objectReader, iLogger));
                    break;
                case '\t':
                    objectReader.d();
                    ConcurrentHashMap concurrentHashMap5 = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M11 = objectReader.M();
                        M11.getClass();
                        if (!M11.equals("values")) {
                            if (concurrentHashMap5 == null) {
                                concurrentHashMap5 = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap5, M11);
                        } else {
                            arrayList = objectReader.I(iLogger, new a(i6));
                        }
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    FeatureFlags featureFlags = new FeatureFlags(arrayList);
                    featureFlags.f10007L = concurrentHashMap5;
                    objectReader.f();
                    contexts.r(featureFlags);
                    break;
                case '\n':
                    contexts.x(v1.a(objectReader, iLogger));
                    break;
                case 11:
                    objectReader.d();
                    ?? obj4 = new Object();
                    ConcurrentHashMap concurrentHashMap6 = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M12 = objectReader.M();
                        M12.getClass();
                        if (!M12.equals("name")) {
                            if (!M12.equals("version")) {
                                if (concurrentHashMap6 == null) {
                                    concurrentHashMap6 = new ConcurrentHashMap();
                                }
                                objectReader.s(iLogger, concurrentHashMap6, M12);
                            } else {
                                obj4.f10076L = objectReader.z();
                            }
                        } else {
                            obj4.f10075H = objectReader.z();
                        }
                    }
                    obj4.f10077M = concurrentHashMap6;
                    objectReader.f();
                    contexts.p(obj4);
                    break;
                case '\f':
                    objectReader.d();
                    ?? obj5 = new Object();
                    ConcurrentHashMap concurrentHashMap7 = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M13 = objectReader.M();
                        M13.getClass();
                        switch (M13.hashCode()) {
                            case -339173787:
                                if (M13.equals("raw_description")) {
                                    z4 = false;
                                    break;
                                }
                                break;
                            case 3373707:
                                if (M13.equals("name")) {
                                    z4 = true;
                                    break;
                                }
                                break;
                            case 351608024:
                                if (M13.equals("version")) {
                                    z4 = 2;
                                    break;
                                }
                                break;
                        }
                        z4 = -1;
                        switch (z4) {
                            case false:
                                obj5.f10159M = objectReader.z();
                                break;
                            case true:
                                obj5.f10157H = objectReader.z();
                                break;
                            case true:
                                obj5.f10158L = objectReader.z();
                                break;
                            default:
                                if (concurrentHashMap7 == null) {
                                    concurrentHashMap7 = new ConcurrentHashMap();
                                }
                                objectReader.s(iLogger, concurrentHashMap7, M13);
                                break;
                        }
                    }
                    obj5.f10160Q = concurrentHashMap7;
                    objectReader.f();
                    contexts.v(obj5);
                    break;
                default:
                    Object y2 = objectReader.y();
                    if (y2 == null) {
                        break;
                    } else {
                        contexts.l(M6, y2);
                        break;
                    }
            }
        }
        objectReader.f();
        return contexts;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001f. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.protocol.f, java.lang.Object] */
    public static f c(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        ?? obj = new Object();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            int i6 = 10;
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -2076227591:
                    if (M6.equals("timezone")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -2012489734:
                    if (M6.equals("boot_time")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -1981332476:
                    if (M6.equals("simulator")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -1969347631:
                    if (M6.equals("manufacturer")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case -1608004830:
                    if (M6.equals("processor_count")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case -1439500848:
                    if (M6.equals("orientation")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case -1410521534:
                    if (M6.equals("battery_temperature")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case -1281860764:
                    if (M6.equals("family")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case -1097462182:
                    if (M6.equals("locale")) {
                        c6 = '\b';
                        break;
                    }
                    break;
                case -1012222381:
                    if (M6.equals("online")) {
                        c6 = '\t';
                        break;
                    }
                    break;
                case -877252910:
                    if (M6.equals("battery_level")) {
                        c6 = '\n';
                        break;
                    }
                    break;
                case -619038223:
                    if (M6.equals("model_id")) {
                        c6 = 11;
                        break;
                    }
                    break;
                case -568274923:
                    if (M6.equals("screen_density")) {
                        c6 = '\f';
                        break;
                    }
                    break;
                case -417046774:
                    if (M6.equals("screen_dpi")) {
                        c6 = '\r';
                        break;
                    }
                    break;
                case -136523212:
                    if (M6.equals("free_memory")) {
                        c6 = 14;
                        break;
                    }
                    break;
                case 3355:
                    if (M6.equals(User.JsonKeys.ID)) {
                        c6 = 15;
                        break;
                    }
                    break;
                case 3373707:
                    if (M6.equals("name")) {
                        c6 = 16;
                        break;
                    }
                    break;
                case 59142220:
                    if (M6.equals("low_memory")) {
                        c6 = 17;
                        break;
                    }
                    break;
                case 93076189:
                    if (M6.equals("archs")) {
                        c6 = 18;
                        break;
                    }
                    break;
                case 93997959:
                    if (M6.equals("brand")) {
                        c6 = 19;
                        break;
                    }
                    break;
                case 104069929:
                    if (M6.equals("model")) {
                        c6 = 20;
                        break;
                    }
                    break;
                case 115746789:
                    if (M6.equals("cpu_description")) {
                        c6 = 21;
                        break;
                    }
                    break;
                case 244497903:
                    if (M6.equals("processor_frequency")) {
                        c6 = 22;
                        break;
                    }
                    break;
                case 731866107:
                    if (M6.equals("connection_type")) {
                        c6 = 23;
                        break;
                    }
                    break;
                case 746402966:
                    if (M6.equals("chipset")) {
                        c6 = 24;
                        break;
                    }
                    break;
                case 817830969:
                    if (M6.equals("screen_width_pixels")) {
                        c6 = 25;
                        break;
                    }
                    break;
                case 823882553:
                    if (M6.equals("external_storage_size")) {
                        c6 = 26;
                        break;
                    }
                    break;
                case 897428293:
                    if (M6.equals("storage_size")) {
                        c6 = 27;
                        break;
                    }
                    break;
                case 1331465768:
                    if (M6.equals("usable_memory")) {
                        c6 = 28;
                        break;
                    }
                    break;
                case 1418777727:
                    if (M6.equals("memory_size")) {
                        c6 = 29;
                        break;
                    }
                    break;
                case 1436115569:
                    if (M6.equals("charging")) {
                        c6 = 30;
                        break;
                    }
                    break;
                case 1450613660:
                    if (M6.equals("external_free_storage")) {
                        c6 = 31;
                        break;
                    }
                    break;
                case 1524159400:
                    if (M6.equals("free_storage")) {
                        c6 = ' ';
                        break;
                    }
                    break;
                case 1556284978:
                    if (M6.equals("screen_height_pixels")) {
                        c6 = '!';
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    obj.f10104s0 = objectReader.x(iLogger);
                    break;
                case 1:
                    if (objectReader.peek() != io.sentry.vendor.gson.stream.b.STRING) {
                        break;
                    } else {
                        obj.f10103r0 = objectReader.O(iLogger);
                        break;
                    }
                case 2:
                    obj.f10091e0 = objectReader.h();
                    break;
                case 3:
                    obj.f10081L = objectReader.z();
                    break;
                case 4:
                    obj.f10108x0 = objectReader.n();
                    break;
                case 5:
                    obj.f10090d0 = (io.sentry.protocol.e) objectReader.v(iLogger, new a(i6));
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    obj.f10107w0 = objectReader.r();
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    obj.f10083Q = objectReader.z();
                    break;
                case '\b':
                    obj.f10105u0 = objectReader.z();
                    break;
                case '\t':
                    obj.f10089c0 = objectReader.h();
                    break;
                case '\n':
                    obj.f10087a0 = objectReader.r();
                    break;
                case 11:
                    obj.f10085Y = objectReader.z();
                    break;
                case '\f':
                    obj.f10101p0 = objectReader.r();
                    break;
                case '\r':
                    obj.f10102q0 = objectReader.n();
                    break;
                case 14:
                    obj.f10093g0 = objectReader.u();
                    break;
                case 15:
                    obj.t0 = objectReader.z();
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    obj.f10080H = objectReader.z();
                    break;
                case 17:
                    obj.f10094i0 = objectReader.h();
                    break;
                case 18:
                    List list = (List) objectReader.y();
                    if (list == null) {
                        break;
                    } else {
                        String[] strArr = new String[list.size()];
                        list.toArray(strArr);
                        obj.f10086Z = strArr;
                        break;
                    }
                case 19:
                    obj.f10082M = objectReader.z();
                    break;
                case 20:
                    obj.f10084X = objectReader.z();
                    break;
                case 21:
                    obj.f10110z0 = objectReader.z();
                    break;
                case 22:
                    obj.f10109y0 = objectReader.K();
                    break;
                case 23:
                    obj.f10106v0 = objectReader.z();
                    break;
                case 24:
                    obj.f10078A0 = objectReader.z();
                    break;
                case 25:
                    obj.f10099n0 = objectReader.n();
                    break;
                case 26:
                    obj.f10097l0 = objectReader.u();
                    break;
                case 27:
                    obj.f10095j0 = objectReader.u();
                    break;
                case 28:
                    obj.h0 = objectReader.u();
                    break;
                case 29:
                    obj.f10092f0 = objectReader.u();
                    break;
                case 30:
                    obj.f10088b0 = objectReader.h();
                    break;
                case 31:
                    obj.f10098m0 = objectReader.u();
                    break;
                case RecognitionOptions.EAN_13 /* 32 */:
                    obj.f10096k0 = objectReader.u();
                    break;
                case '!':
                    obj.f10100o0 = objectReader.n();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.s(iLogger, concurrentHashMap, M6);
                    break;
            }
        }
        obj.f10079B0 = concurrentHashMap;
        objectReader.f();
        return obj;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001d. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.protocol.i, java.lang.Object] */
    public static i d(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        ?? obj = new Object();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -1421884745:
                    if (M6.equals("npot_support")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -1085970574:
                    if (M6.equals("vendor_id")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -1009234244:
                    if (M6.equals("multi_threaded_rendering")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 3355:
                    if (M6.equals(User.JsonKeys.ID)) {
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
                case 59480866:
                    if (M6.equals("vendor_name")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 351608024:
                    if (M6.equals("version")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case 967446079:
                    if (M6.equals("api_type")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case 1418777727:
                    if (M6.equals("memory_size")) {
                        c6 = '\b';
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    obj.f10122b0 = objectReader.z();
                    break;
                case 1:
                    obj.f10116M = objectReader.z();
                    break;
                case 2:
                    obj.f10120Z = objectReader.h();
                    break;
                case 3:
                    obj.f10115L = objectReader.n();
                    break;
                case 4:
                    obj.f10114H = objectReader.z();
                    break;
                case 5:
                    obj.f10117Q = objectReader.z();
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    obj.f10121a0 = objectReader.z();
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    obj.f10119Y = objectReader.z();
                    break;
                case '\b':
                    obj.f10118X = objectReader.n();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.s(iLogger, concurrentHashMap, M6);
                    break;
            }
        }
        obj.f10123c0 = concurrentHashMap;
        objectReader.f();
        return obj;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001d. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, io.sentry.protocol.l] */
    public static l e(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        ?? obj = new Object();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -925311743:
                    if (M6.equals("rooted")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -339173787:
                    if (M6.equals("raw_description")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 3373707:
                    if (M6.equals("name")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 94094958:
                    if (M6.equals("build")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 351608024:
                    if (M6.equals("version")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 2015527638:
                    if (M6.equals("kernel_version")) {
                        c6 = 5;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    obj.f10144Y = objectReader.h();
                    break;
                case 1:
                    obj.f10141M = objectReader.z();
                    break;
                case 2:
                    obj.f10139H = objectReader.z();
                    break;
                case 3:
                    obj.f10142Q = objectReader.z();
                    break;
                case 4:
                    obj.f10140L = objectReader.z();
                    break;
                case 5:
                    obj.f10143X = objectReader.z();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.s(iLogger, concurrentHashMap, M6);
                    break;
            }
        }
        obj.f10145Z = concurrentHashMap;
        objectReader.f();
        return obj;
    }

    public static IllegalStateException f(String str, ILogger iLogger) {
        String D4 = AbstractC0025m0.D("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(D4);
        iLogger.E(SentryLevel.ERROR, D4, illegalStateException);
        return illegalStateException;
    }

    public static IllegalStateException g(String str, ILogger iLogger) {
        String D4 = AbstractC0025m0.D("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(D4);
        iLogger.E(SentryLevel.ERROR, D4, illegalStateException);
        return illegalStateException;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 1139
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:64)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // io.sentry.I
    public final java.lang.Object deserialize(io.sentry.ObjectReader r22, io.sentry.ILogger r23) {
        /*
            Method dump skipped, instructions count: 4620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.clientreport.a.deserialize(io.sentry.ObjectReader, io.sentry.ILogger):java.lang.Object");
    }
}
