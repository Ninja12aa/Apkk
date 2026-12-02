package io.sentry;

import B.AbstractC0025m0;
import O2.S6;
import io.sentry.SentryBaseEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ProfilingTraceData implements T {

    /* renamed from: H, reason: collision with root package name */
    public final File f8618H;

    /* renamed from: L, reason: collision with root package name */
    public final Callable f8619L;

    /* renamed from: M, reason: collision with root package name */
    public int f8620M;

    /* renamed from: X, reason: collision with root package name */
    public String f8622X;

    /* renamed from: Y, reason: collision with root package name */
    public String f8623Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f8624Z;

    /* renamed from: a0, reason: collision with root package name */
    public String f8625a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f8626b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f8627c0;

    /* renamed from: d0, reason: collision with root package name */
    public String f8628d0;

    /* renamed from: f0, reason: collision with root package name */
    public String f8630f0;

    /* renamed from: g0, reason: collision with root package name */
    public String f8631g0;
    public String h0;

    /* renamed from: i0, reason: collision with root package name */
    public final ArrayList f8632i0;

    /* renamed from: j0, reason: collision with root package name */
    public String f8633j0;

    /* renamed from: k0, reason: collision with root package name */
    public String f8634k0;

    /* renamed from: l0, reason: collision with root package name */
    public String f8635l0;

    /* renamed from: m0, reason: collision with root package name */
    public String f8636m0;

    /* renamed from: n0, reason: collision with root package name */
    public String f8637n0;

    /* renamed from: o0, reason: collision with root package name */
    public String f8638o0;

    /* renamed from: p0, reason: collision with root package name */
    public String f8639p0;

    /* renamed from: q0, reason: collision with root package name */
    public String f8640q0;

    /* renamed from: r0, reason: collision with root package name */
    public String f8641r0;

    /* renamed from: s0, reason: collision with root package name */
    public Date f8642s0;
    public final Map t0;

    /* renamed from: v0, reason: collision with root package name */
    public ConcurrentHashMap f8644v0;

    /* renamed from: e0, reason: collision with root package name */
    public List f8629e0 = new ArrayList();

    /* renamed from: u0, reason: collision with root package name */
    public String f8643u0 = null;

    /* renamed from: Q, reason: collision with root package name */
    public String f8621Q = Locale.getDefault().toString();

    public ProfilingTraceData(File file, Date date, ArrayList arrayList, String str, String str2, String str3, String str4, int i6, String str5, Callable callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map map) {
        this.f8618H = file;
        this.f8642s0 = date;
        this.f8628d0 = str5;
        this.f8619L = callable;
        this.f8620M = i6;
        this.f8622X = str6 == null ? "" : str6;
        this.f8623Y = str7 == null ? "" : str7;
        this.f8626b0 = str8 != null ? str8 : "";
        this.f8627c0 = bool != null ? bool.booleanValue() : false;
        this.f8630f0 = str9 != null ? str9 : "0";
        this.f8624Z = "";
        this.f8625a0 = "android";
        this.f8631g0 = "android";
        this.h0 = str10 != null ? str10 : "";
        this.f8632i0 = arrayList;
        this.f8633j0 = str.isEmpty() ? "unknown" : str;
        this.f8634k0 = str4;
        this.f8635l0 = "";
        this.f8636m0 = str11 != null ? str11 : "";
        this.f8637n0 = str2;
        this.f8638o0 = str3;
        this.f8639p0 = S6.a();
        this.f8640q0 = str12 != null ? str12 : "production";
        this.f8641r0 = str13;
        if (!str13.equals("normal") && !this.f8641r0.equals("timeout") && !this.f8641r0.equals("backgrounded")) {
            this.f8641r0 = "normal";
        }
        this.t0 = map;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("android_api_level").v(iLogger, Integer.valueOf(this.f8620M));
        objectWriter.H("device_locale").v(iLogger, this.f8621Q);
        objectWriter.H("device_manufacturer").q(this.f8622X);
        objectWriter.H("device_model").q(this.f8623Y);
        objectWriter.H("device_os_build_number").q(this.f8624Z);
        objectWriter.H("device_os_name").q(this.f8625a0);
        objectWriter.H("device_os_version").q(this.f8626b0);
        objectWriter.H("device_is_emulator").I(this.f8627c0);
        objectWriter.H("architecture").v(iLogger, this.f8628d0);
        objectWriter.H("device_cpu_frequencies").v(iLogger, this.f8629e0);
        objectWriter.H("device_physical_memory_bytes").q(this.f8630f0);
        objectWriter.H(SentryBaseEvent.JsonKeys.PLATFORM).q(this.f8631g0);
        objectWriter.H("build_id").q(this.h0);
        objectWriter.H("transaction_name").q(this.f8633j0);
        objectWriter.H("duration_ns").q(this.f8634k0);
        objectWriter.H("version_name").q(this.f8636m0);
        objectWriter.H("version_code").q(this.f8635l0);
        ArrayList arrayList = this.f8632i0;
        if (!arrayList.isEmpty()) {
            objectWriter.H("transactions").v(iLogger, arrayList);
        }
        objectWriter.H("transaction_id").q(this.f8637n0);
        objectWriter.H("trace_id").q(this.f8638o0);
        objectWriter.H("profile_id").q(this.f8639p0);
        objectWriter.H(SentryBaseEvent.JsonKeys.ENVIRONMENT).q(this.f8640q0);
        objectWriter.H("truncation_reason").q(this.f8641r0);
        if (this.f8643u0 != null) {
            objectWriter.H("sampled_profile").q(this.f8643u0);
        }
        String D4 = objectWriter.D();
        objectWriter.O("");
        objectWriter.H("measurements").v(iLogger, this.t0);
        objectWriter.O(D4);
        objectWriter.H("timestamp").v(iLogger, this.f8642s0);
        ConcurrentHashMap concurrentHashMap = this.f8644v0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f8644v0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
