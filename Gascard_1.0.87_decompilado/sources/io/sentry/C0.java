package io.sentry;

import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C0 implements I {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8486a;

    public /* synthetic */ C0(int i6) {
        this.f8486a = i6;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x003b. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.K0, java.lang.Object] */
    public static K0 a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        ?? obj = new Object();
        obj.f8578M = false;
        ConcurrentHashMap concurrentHashMap = null;
        obj.f8579Q = null;
        obj.f8576H = false;
        obj.f8577L = null;
        obj.f8584b0 = false;
        obj.f8580X = null;
        obj.f8581Y = false;
        obj.f8582Z = false;
        obj.f8588f0 = ProfileLifecycle.MANUAL;
        obj.f8583a0 = 0;
        obj.f8585c0 = true;
        obj.f8586d0 = false;
        obj.f8587e0 = true;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -801141276:
                    if (M6.equals("is_enable_app_start_profiling")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -566246656:
                    if (M6.equals("trace_sampled")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -450071601:
                    if (M6.equals("profiling_traces_dir_path")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -436975123:
                    if (M6.equals("is_continuous_profiling_enabled")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case -116896685:
                    if (M6.equals("is_profiling_enabled")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case -104146616:
                    if (M6.equals("is_start_profiler_on_app_start")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case -69617820:
                    if (M6.equals("profile_sampled")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case 401419348:
                    if (M6.equals("profile_lifecycle")) {
                        c6 = 7;
                        break;
                    }
                    break;
                case 1401020980:
                    if (M6.equals("continuous_profile_sampled")) {
                        c6 = '\b';
                        break;
                    }
                    break;
                case 1583866442:
                    if (M6.equals("profiling_traces_hz")) {
                        c6 = '\t';
                        break;
                    }
                    break;
                case 1653938779:
                    if (M6.equals("trace_sample_rate")) {
                        c6 = '\n';
                        break;
                    }
                    break;
                case 1736768108:
                    if (M6.equals("enable_legacy_profiling")) {
                        c6 = 11;
                        break;
                    }
                    break;
                case 2140552383:
                    if (M6.equals("profile_sample_rate")) {
                        c6 = '\f';
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    Boolean h6 = objectReader.h();
                    if (h6 == null) {
                        break;
                    } else {
                        obj.f8585c0 = h6.booleanValue();
                        break;
                    }
                case 1:
                    Boolean h7 = objectReader.h();
                    if (h7 == null) {
                        break;
                    } else {
                        obj.f8578M = h7.booleanValue();
                        break;
                    }
                case 2:
                    String z3 = objectReader.z();
                    if (z3 == null) {
                        break;
                    } else {
                        obj.f8580X = z3;
                        break;
                    }
                case 3:
                    Boolean h8 = objectReader.h();
                    if (h8 == null) {
                        break;
                    } else {
                        obj.f8582Z = h8.booleanValue();
                        break;
                    }
                case 4:
                    Boolean h9 = objectReader.h();
                    if (h9 == null) {
                        break;
                    } else {
                        obj.f8581Y = h9.booleanValue();
                        break;
                    }
                case 5:
                    Boolean h10 = objectReader.h();
                    if (h10 == null) {
                        break;
                    } else {
                        obj.f8586d0 = h10.booleanValue();
                        break;
                    }
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    Boolean h11 = objectReader.h();
                    if (h11 == null) {
                        break;
                    } else {
                        obj.f8576H = h11.booleanValue();
                        break;
                    }
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    String z4 = objectReader.z();
                    if (z4 == null) {
                        break;
                    } else {
                        try {
                            obj.f8588f0 = ProfileLifecycle.valueOf(z4);
                            break;
                        } catch (IllegalArgumentException unused) {
                            iLogger.r(SentryLevel.ERROR, "Error when deserializing ProfileLifecycle: ".concat(z4), new Object[0]);
                            break;
                        }
                    }
                case '\b':
                    Boolean h12 = objectReader.h();
                    if (h12 == null) {
                        break;
                    } else {
                        obj.f8584b0 = h12.booleanValue();
                        break;
                    }
                case '\t':
                    Integer n6 = objectReader.n();
                    if (n6 == null) {
                        break;
                    } else {
                        obj.f8583a0 = n6.intValue();
                        break;
                    }
                case '\n':
                    Double K6 = objectReader.K();
                    if (K6 == null) {
                        break;
                    } else {
                        obj.f8579Q = K6;
                        break;
                    }
                case 11:
                    Boolean h13 = objectReader.h();
                    if (h13 == null) {
                        break;
                    } else {
                        obj.f8587e0 = h13.booleanValue();
                        break;
                    }
                case '\f':
                    Double K7 = objectReader.K();
                    if (K7 == null) {
                        break;
                    } else {
                        obj.f8577L = K7;
                        break;
                    }
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.s(iLogger, concurrentHashMap, M6);
                    break;
            }
        }
        obj.f8589g0 = concurrentHashMap;
        objectReader.f();
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [io.sentry.f1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [io.sentry.I, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23, types: [io.sentry.I, java.lang.Object] */
    @Override // io.sentry.I
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        char c6;
        char c7;
        B b6;
        char c8;
        char c9;
        switch (this.f8486a) {
            case 0:
                objectReader.d();
                File file = new File("dummy");
                Date date = new Date();
                ArrayList arrayList = new ArrayList();
                SentryId sentryId = SentryId.EMPTY_ID;
                int i6 = 1;
                ProfilingTraceData profilingTraceData = new ProfilingTraceData(file, date, arrayList, "", sentryId.toString(), new w1(sentryId, SpanId.f8727L, "op", null).f10461H.toString(), "0", 0, "", new A(1), null, null, null, null, null, null, null, null, "normal", new HashMap());
                ConcurrentHashMap concurrentHashMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M6 = objectReader.M();
                    M6.getClass();
                    switch (M6.hashCode()) {
                        case -2133529830:
                            if (M6.equals("device_manufacturer")) {
                                c6 = 0;
                                break;
                            }
                            break;
                        case -1981468849:
                            if (M6.equals("android_api_level")) {
                                c6 = 1;
                                break;
                            }
                            break;
                        case -1430655860:
                            if (M6.equals("build_id")) {
                                c6 = 2;
                                break;
                            }
                            break;
                        case -1172160413:
                            if (M6.equals("device_locale")) {
                                c6 = 3;
                                break;
                            }
                            break;
                        case -1102636175:
                            if (M6.equals("profile_id")) {
                                c6 = 4;
                                break;
                            }
                            break;
                        case -716656436:
                            if (M6.equals("device_os_build_number")) {
                                c6 = 5;
                                break;
                            }
                            break;
                        case -591076352:
                            if (M6.equals("device_model")) {
                                c6 = 6;
                                break;
                            }
                            break;
                        case -512511455:
                            if (M6.equals("device_is_emulator")) {
                                c6 = 7;
                                break;
                            }
                            break;
                        case -478065584:
                            if (M6.equals("duration_ns")) {
                                c6 = '\b';
                                break;
                            }
                            break;
                        case -362243017:
                            if (M6.equals("measurements")) {
                                c6 = '\t';
                                break;
                            }
                            break;
                        case -332426004:
                            if (M6.equals("device_physical_memory_bytes")) {
                                c6 = '\n';
                                break;
                            }
                            break;
                        case -212264198:
                            if (M6.equals("device_cpu_frequencies")) {
                                c6 = 11;
                                break;
                            }
                            break;
                        case -102985484:
                            if (M6.equals("version_code")) {
                                c6 = '\f';
                                break;
                            }
                            break;
                        case -102670958:
                            if (M6.equals("version_name")) {
                                c6 = '\r';
                                break;
                            }
                            break;
                        case -85904877:
                            if (M6.equals(SentryBaseEvent.JsonKeys.ENVIRONMENT)) {
                                c6 = 14;
                                break;
                            }
                            break;
                        case 55126294:
                            if (M6.equals("timestamp")) {
                                c6 = 15;
                                break;
                            }
                            break;
                        case 508853068:
                            if (M6.equals("transaction_name")) {
                                c6 = 16;
                                break;
                            }
                            break;
                        case 796476189:
                            if (M6.equals("device_os_name")) {
                                c6 = 17;
                                break;
                            }
                            break;
                        case 839674195:
                            if (M6.equals("architecture")) {
                                c6 = 18;
                                break;
                            }
                            break;
                        case 1010584092:
                            if (M6.equals("transaction_id")) {
                                c6 = 19;
                                break;
                            }
                            break;
                        case 1052553990:
                            if (M6.equals("device_os_version")) {
                                c6 = 20;
                                break;
                            }
                            break;
                        case 1163928186:
                            if (M6.equals("truncation_reason")) {
                                c6 = 21;
                                break;
                            }
                            break;
                        case 1270300245:
                            if (M6.equals("trace_id")) {
                                c6 = 22;
                                break;
                            }
                            break;
                        case 1874684019:
                            if (M6.equals(SentryBaseEvent.JsonKeys.PLATFORM)) {
                                c6 = 23;
                                break;
                            }
                            break;
                        case 1953158756:
                            if (M6.equals("sampled_profile")) {
                                c6 = 24;
                                break;
                            }
                            break;
                        case 1954122069:
                            if (M6.equals("transactions")) {
                                c6 = 25;
                                break;
                            }
                            break;
                    }
                    c6 = 65535;
                    switch (c6) {
                        case 0:
                            String z3 = objectReader.z();
                            if (z3 != null) {
                                profilingTraceData.f8622X = z3;
                                break;
                            } else {
                                continue;
                            }
                        case 1:
                            Integer n6 = objectReader.n();
                            if (n6 != null) {
                                profilingTraceData.f8620M = n6.intValue();
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            String z4 = objectReader.z();
                            if (z4 != null) {
                                profilingTraceData.h0 = z4;
                                break;
                            } else {
                                continue;
                            }
                        case 3:
                            String z6 = objectReader.z();
                            if (z6 != null) {
                                profilingTraceData.f8621Q = z6;
                                break;
                            } else {
                                continue;
                            }
                        case 4:
                            String z7 = objectReader.z();
                            if (z7 != null) {
                                profilingTraceData.f8639p0 = z7;
                                break;
                            } else {
                                continue;
                            }
                        case 5:
                            String z8 = objectReader.z();
                            if (z8 != null) {
                                profilingTraceData.f8624Z = z8;
                                break;
                            } else {
                                continue;
                            }
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            String z9 = objectReader.z();
                            if (z9 != null) {
                                profilingTraceData.f8623Y = z9;
                                break;
                            } else {
                                continue;
                            }
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            Boolean h6 = objectReader.h();
                            if (h6 != null) {
                                profilingTraceData.f8627c0 = h6.booleanValue();
                                break;
                            } else {
                                continue;
                            }
                        case '\b':
                            String z10 = objectReader.z();
                            if (z10 != null) {
                                profilingTraceData.f8634k0 = z10;
                                break;
                            } else {
                                continue;
                            }
                        case '\t':
                            HashMap D4 = objectReader.D(iLogger, new io.sentry.clientreport.a(2));
                            if (D4 != null) {
                                profilingTraceData.t0.putAll(D4);
                                break;
                            } else {
                                continue;
                            }
                        case '\n':
                            String z11 = objectReader.z();
                            if (z11 != null) {
                                profilingTraceData.f8630f0 = z11;
                                break;
                            }
                            break;
                        case 11:
                            List list = (List) objectReader.y();
                            if (list != null) {
                                profilingTraceData.f8629e0 = list;
                                break;
                            }
                            break;
                        case '\f':
                            String z12 = objectReader.z();
                            if (z12 != null) {
                                profilingTraceData.f8635l0 = z12;
                                break;
                            }
                            break;
                        case '\r':
                            String z13 = objectReader.z();
                            if (z13 != null) {
                                profilingTraceData.f8636m0 = z13;
                                break;
                            }
                            break;
                        case 14:
                            String z14 = objectReader.z();
                            if (z14 != null) {
                                profilingTraceData.f8640q0 = z14;
                                break;
                            }
                            break;
                        case 15:
                            Date O6 = objectReader.O(iLogger);
                            if (O6 != null) {
                                profilingTraceData.f8642s0 = O6;
                                break;
                            }
                            break;
                        case RecognitionOptions.DATA_MATRIX /* 16 */:
                            String z15 = objectReader.z();
                            if (z15 != null) {
                                profilingTraceData.f8633j0 = z15;
                                break;
                            }
                            break;
                        case 17:
                            String z16 = objectReader.z();
                            if (z16 != null) {
                                profilingTraceData.f8625a0 = z16;
                                break;
                            }
                            break;
                        case 18:
                            String z17 = objectReader.z();
                            if (z17 != null) {
                                profilingTraceData.f8628d0 = z17;
                                break;
                            }
                            break;
                        case 19:
                            String z18 = objectReader.z();
                            if (z18 != null) {
                                profilingTraceData.f8637n0 = z18;
                                break;
                            }
                            break;
                        case 20:
                            String z19 = objectReader.z();
                            if (z19 != null) {
                                profilingTraceData.f8626b0 = z19;
                                break;
                            }
                            break;
                        case 21:
                            String z20 = objectReader.z();
                            if (z20 != null) {
                                profilingTraceData.f8641r0 = z20;
                                break;
                            }
                            break;
                        case 22:
                            String z21 = objectReader.z();
                            if (z21 != null) {
                                profilingTraceData.f8638o0 = z21;
                                break;
                            }
                            break;
                        case 23:
                            String z22 = objectReader.z();
                            if (z22 != null) {
                                profilingTraceData.f8631g0 = z22;
                                break;
                            }
                            break;
                        case 24:
                            String z23 = objectReader.z();
                            if (z23 != null) {
                                profilingTraceData.f8643u0 = z23;
                                break;
                            }
                            break;
                        case 25:
                            ArrayList I4 = objectReader.I(iLogger, new C0(i6));
                            if (I4 != null) {
                                profilingTraceData.f8632i0.addAll(I4);
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap, M6);
                            break;
                    }
                }
                profilingTraceData.f8644v0 = concurrentHashMap;
                objectReader.f();
                return profilingTraceData;
            case 1:
                objectReader.d();
                D0 d02 = new D0(C1178s0.f10314a, 0L, 0L);
                ConcurrentHashMap concurrentHashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M7 = objectReader.M();
                    M7.getClass();
                    switch (M7.hashCode()) {
                        case -112372011:
                            if (M7.equals("relative_start_ns")) {
                                c7 = 0;
                                break;
                            }
                            break;
                        case -84607876:
                            if (M7.equals("relative_end_ns")) {
                                c7 = 1;
                                break;
                            }
                            break;
                        case 3355:
                            if (M7.equals(User.JsonKeys.ID)) {
                                c7 = 2;
                                break;
                            }
                            break;
                        case 3373707:
                            if (M7.equals("name")) {
                                c7 = 3;
                                break;
                            }
                            break;
                        case 1270300245:
                            if (M7.equals("trace_id")) {
                                c7 = 4;
                                break;
                            }
                            break;
                        case 1566648660:
                            if (M7.equals("relative_cpu_end_ms")) {
                                c7 = 5;
                                break;
                            }
                            break;
                        case 1902256621:
                            if (M7.equals("relative_cpu_start_ms")) {
                                c7 = 6;
                                break;
                            }
                            break;
                    }
                    c7 = 65535;
                    switch (c7) {
                        case 0:
                            Long u6 = objectReader.u();
                            if (u6 == null) {
                                break;
                            } else {
                                d02.f8494Q = u6;
                                break;
                            }
                        case 1:
                            Long u7 = objectReader.u();
                            if (u7 == null) {
                                break;
                            } else {
                                d02.f8495X = u7;
                                break;
                            }
                        case 2:
                            String z24 = objectReader.z();
                            if (z24 == null) {
                                break;
                            } else {
                                d02.f8491H = z24;
                                break;
                            }
                        case 3:
                            String z25 = objectReader.z();
                            if (z25 == null) {
                                break;
                            } else {
                                d02.f8493M = z25;
                                break;
                            }
                        case 4:
                            String z26 = objectReader.z();
                            if (z26 == null) {
                                break;
                            } else {
                                d02.f8492L = z26;
                                break;
                            }
                        case 5:
                            Long u8 = objectReader.u();
                            if (u8 == null) {
                                break;
                            } else {
                                d02.f8497Z = u8;
                                break;
                            }
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            Long u9 = objectReader.u();
                            if (u9 == null) {
                                break;
                            } else {
                                d02.f8496Y = u9;
                                break;
                            }
                        default:
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap2, M7);
                            break;
                    }
                }
                d02.f8498a0 = concurrentHashMap2;
                objectReader.f();
                return d02;
            case 2:
                return a(objectReader, iLogger);
            case 3:
                objectReader.d();
                int i7 = 0;
                e1 e1Var = null;
                String str = null;
                String str2 = null;
                String str3 = null;
                Integer num = null;
                Integer num2 = null;
                HashMap hashMap = null;
                String str4 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M8 = objectReader.M();
                    M8.getClass();
                    switch (M8.hashCode()) {
                        case -1966910237:
                            if (M8.equals("item_count")) {
                                c8 = 0;
                                break;
                            }
                            break;
                        case -1322499488:
                            if (M8.equals("meta_length")) {
                                c8 = 1;
                                break;
                            }
                            break;
                        case -1106363674:
                            if (M8.equals("length")) {
                                c8 = 2;
                                break;
                            }
                            break;
                        case -734768633:
                            if (M8.equals("filename")) {
                                c8 = 3;
                                break;
                            }
                            break;
                        case -672977706:
                            if (M8.equals("attachment_type")) {
                                c8 = 4;
                                break;
                            }
                            break;
                        case 3575610:
                            if (M8.equals("type")) {
                                c8 = 5;
                                break;
                            }
                            break;
                        case 831846208:
                            if (M8.equals("content_type")) {
                                c8 = 6;
                                break;
                            }
                            break;
                        case 1874684019:
                            if (M8.equals(SentryBaseEvent.JsonKeys.PLATFORM)) {
                                c8 = 7;
                                break;
                            }
                            break;
                    }
                    c8 = 65535;
                    switch (c8) {
                        case 0:
                            num = objectReader.n();
                            continue;
                        case 1:
                            num2 = objectReader.n();
                            continue;
                        case 2:
                            i7 = objectReader.nextInt();
                            continue;
                        case 3:
                            str = objectReader.z();
                            continue;
                        case 4:
                            str3 = objectReader.z();
                            continue;
                        case 5:
                            e1Var = (e1) objectReader.v(iLogger, new C0(4));
                            continue;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            str2 = objectReader.z();
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            str4 = objectReader.z();
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M8);
                            break;
                    }
                }
                if (e1Var != null) {
                    if (num2 != null) {
                        b6 = new B(2, num2);
                    } else {
                        b6 = null;
                    }
                    X0 x02 = new X0(e1Var, i7, null, str2, str, str3, str4, num, b6);
                    x02.f8801c0 = hashMap;
                    objectReader.f();
                    return x02;
                }
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"type\"");
                iLogger.E(SentryLevel.ERROR, "Missing required field \"type\"", illegalStateException);
                throw illegalStateException;
            case 4:
                return e1.valueOfLabel(objectReader.j().toLowerCase(Locale.ROOT));
            case 5:
                ?? obj = new Object();
                objectReader.d();
                ConcurrentHashMap concurrentHashMap3 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M9 = objectReader.M();
                    M9.getClass();
                    switch (M9.hashCode()) {
                        case -1877165340:
                            if (M9.equals("package_name")) {
                                c9 = 0;
                                break;
                            }
                            break;
                        case -1562235024:
                            if (M9.equals("thread_id")) {
                                c9 = 1;
                                break;
                            }
                            break;
                        case -1147692044:
                            if (M9.equals("address")) {
                                c9 = 2;
                                break;
                            }
                            break;
                        case -290474766:
                            if (M9.equals("class_name")) {
                                c9 = 3;
                                break;
                            }
                            break;
                        case 3575610:
                            if (M9.equals("type")) {
                                c9 = 4;
                                break;
                            }
                            break;
                    }
                    c9 = 65535;
                    switch (c9) {
                        case 0:
                            obj.f9888M = objectReader.z();
                            break;
                        case 1:
                            obj.f9890X = objectReader.u();
                            break;
                        case 2:
                            obj.f9887L = objectReader.z();
                            break;
                        case 3:
                            obj.f9889Q = objectReader.z();
                            break;
                        case 4:
                            obj.f9886H = objectReader.nextInt();
                            break;
                        default:
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap3, M9);
                            break;
                    }
                }
                obj.f9891Y = concurrentHashMap3;
                objectReader.f();
                return obj;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                objectReader.d();
                Object obj2 = null;
                HashMap hashMap2 = null;
                String str5 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M10 = objectReader.M();
                    M10.getClass();
                    if (!M10.equals("type")) {
                        if (!M10.equals("value")) {
                            if (hashMap2 == null) {
                                hashMap2 = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap2, M10);
                        } else {
                            obj2 = objectReader.y();
                        }
                    } else {
                        str5 = objectReader.z();
                    }
                }
                objectReader.f();
                if (str5 != null) {
                    io.sentry.protocol.j jVar = new io.sentry.protocol.j();
                    jVar.f10125L = str5;
                    if (obj2 != null && str5.equals("string")) {
                        jVar.f10126M = obj2.toString();
                    } else {
                        jVar.f10126M = obj2;
                    }
                    jVar.f10127Q = hashMap2;
                    return jVar;
                }
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"type\"");
                iLogger.E(SentryLevel.ERROR, "Missing required field \"type\"", illegalStateException2);
                throw illegalStateException2;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                objectReader.d();
                HashMap hashMap3 = null;
                ArrayList arrayList2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M11 = objectReader.M();
                    M11.getClass();
                    if (!M11.equals("items")) {
                        if (hashMap3 == null) {
                            hashMap3 = new HashMap();
                        }
                        objectReader.s(iLogger, hashMap3, M11);
                    } else {
                        arrayList2 = objectReader.I(iLogger, new Object());
                    }
                }
                objectReader.f();
                if (arrayList2 != null) {
                    h1 h1Var = new h1(0, arrayList2);
                    h1Var.f9916M = hashMap3;
                    return h1Var;
                }
                IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"items\"");
                iLogger.E(SentryLevel.ERROR, "Missing required field \"items\"", illegalStateException3);
                throw illegalStateException3;
            case 8:
                return i1.valueOf(objectReader.j().toUpperCase(Locale.ROOT));
            case 9:
                objectReader.d();
                HashMap hashMap4 = null;
                ArrayList arrayList3 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M12 = objectReader.M();
                    M12.getClass();
                    if (!M12.equals("items")) {
                        if (hashMap4 == null) {
                            hashMap4 = new HashMap();
                        }
                        objectReader.s(iLogger, hashMap4, M12);
                    } else {
                        arrayList3 = objectReader.I(iLogger, new Object());
                    }
                }
                objectReader.f();
                if (arrayList3 != null) {
                    m1 m1Var = new m1(arrayList3);
                    m1Var.f9972L = hashMap4;
                    return m1Var;
                }
                IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"items\"");
                iLogger.E(SentryLevel.ERROR, "Missing required field \"items\"", illegalStateException4);
                throw illegalStateException4;
            case 10:
                return new SpanId(objectReader.j());
            default:
                return y1.valueOf(objectReader.j().toUpperCase(Locale.ROOT));
        }
    }
}
