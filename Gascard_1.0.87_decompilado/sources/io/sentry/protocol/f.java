package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements T {

    /* renamed from: A0, reason: collision with root package name */
    public String f10078A0;

    /* renamed from: B0, reason: collision with root package name */
    public ConcurrentHashMap f10079B0;

    /* renamed from: H, reason: collision with root package name */
    public String f10080H;

    /* renamed from: L, reason: collision with root package name */
    public String f10081L;

    /* renamed from: M, reason: collision with root package name */
    public String f10082M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10083Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10084X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10085Y;

    /* renamed from: Z, reason: collision with root package name */
    public String[] f10086Z;

    /* renamed from: a0, reason: collision with root package name */
    public Float f10087a0;

    /* renamed from: b0, reason: collision with root package name */
    public Boolean f10088b0;

    /* renamed from: c0, reason: collision with root package name */
    public Boolean f10089c0;

    /* renamed from: d0, reason: collision with root package name */
    public e f10090d0;

    /* renamed from: e0, reason: collision with root package name */
    public Boolean f10091e0;

    /* renamed from: f0, reason: collision with root package name */
    public Long f10092f0;

    /* renamed from: g0, reason: collision with root package name */
    public Long f10093g0;
    public Long h0;

    /* renamed from: i0, reason: collision with root package name */
    public Boolean f10094i0;

    /* renamed from: j0, reason: collision with root package name */
    public Long f10095j0;

    /* renamed from: k0, reason: collision with root package name */
    public Long f10096k0;

    /* renamed from: l0, reason: collision with root package name */
    public Long f10097l0;

    /* renamed from: m0, reason: collision with root package name */
    public Long f10098m0;

    /* renamed from: n0, reason: collision with root package name */
    public Integer f10099n0;

    /* renamed from: o0, reason: collision with root package name */
    public Integer f10100o0;

    /* renamed from: p0, reason: collision with root package name */
    public Float f10101p0;

    /* renamed from: q0, reason: collision with root package name */
    public Integer f10102q0;

    /* renamed from: r0, reason: collision with root package name */
    public Date f10103r0;

    /* renamed from: s0, reason: collision with root package name */
    public TimeZone f10104s0;
    public String t0;

    /* renamed from: u0, reason: collision with root package name */
    public String f10105u0;

    /* renamed from: v0, reason: collision with root package name */
    public String f10106v0;

    /* renamed from: w0, reason: collision with root package name */
    public Float f10107w0;

    /* renamed from: x0, reason: collision with root package name */
    public Integer f10108x0;

    /* renamed from: y0, reason: collision with root package name */
    public Double f10109y0;

    /* renamed from: z0, reason: collision with root package name */
    public String f10110z0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (io.sentry.util.a.h(this.f10080H, fVar.f10080H) && io.sentry.util.a.h(this.f10081L, fVar.f10081L) && io.sentry.util.a.h(this.f10082M, fVar.f10082M) && io.sentry.util.a.h(this.f10083Q, fVar.f10083Q) && io.sentry.util.a.h(this.f10084X, fVar.f10084X) && io.sentry.util.a.h(this.f10085Y, fVar.f10085Y) && Arrays.equals(this.f10086Z, fVar.f10086Z) && io.sentry.util.a.h(this.f10087a0, fVar.f10087a0) && io.sentry.util.a.h(this.f10088b0, fVar.f10088b0) && io.sentry.util.a.h(this.f10089c0, fVar.f10089c0) && this.f10090d0 == fVar.f10090d0 && io.sentry.util.a.h(this.f10091e0, fVar.f10091e0) && io.sentry.util.a.h(this.f10092f0, fVar.f10092f0) && io.sentry.util.a.h(this.f10093g0, fVar.f10093g0) && io.sentry.util.a.h(this.h0, fVar.h0) && io.sentry.util.a.h(this.f10094i0, fVar.f10094i0) && io.sentry.util.a.h(this.f10095j0, fVar.f10095j0) && io.sentry.util.a.h(this.f10096k0, fVar.f10096k0) && io.sentry.util.a.h(this.f10097l0, fVar.f10097l0) && io.sentry.util.a.h(this.f10098m0, fVar.f10098m0) && io.sentry.util.a.h(this.f10099n0, fVar.f10099n0) && io.sentry.util.a.h(this.f10100o0, fVar.f10100o0) && io.sentry.util.a.h(this.f10101p0, fVar.f10101p0) && io.sentry.util.a.h(this.f10102q0, fVar.f10102q0) && io.sentry.util.a.h(this.f10103r0, fVar.f10103r0) && io.sentry.util.a.h(this.t0, fVar.t0) && io.sentry.util.a.h(this.f10105u0, fVar.f10105u0) && io.sentry.util.a.h(this.f10106v0, fVar.f10106v0) && io.sentry.util.a.h(this.f10107w0, fVar.f10107w0) && io.sentry.util.a.h(this.f10108x0, fVar.f10108x0) && io.sentry.util.a.h(this.f10109y0, fVar.f10109y0) && io.sentry.util.a.h(this.f10110z0, fVar.f10110z0) && io.sentry.util.a.h(this.f10078A0, fVar.f10078A0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(new Object[]{this.f10080H, this.f10081L, this.f10082M, this.f10083Q, this.f10084X, this.f10085Y, this.f10087a0, this.f10088b0, this.f10089c0, this.f10090d0, this.f10091e0, this.f10092f0, this.f10093g0, this.h0, this.f10094i0, this.f10095j0, this.f10096k0, this.f10097l0, this.f10098m0, this.f10099n0, this.f10100o0, this.f10101p0, this.f10102q0, this.f10103r0, this.f10104s0, this.t0, this.f10105u0, this.f10106v0, this.f10107w0, this.f10108x0, this.f10109y0, this.f10110z0, this.f10078A0}) * 31) + Arrays.hashCode(this.f10086Z);
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10080H != null) {
            objectWriter.H("name").q(this.f10080H);
        }
        if (this.f10081L != null) {
            objectWriter.H("manufacturer").q(this.f10081L);
        }
        if (this.f10082M != null) {
            objectWriter.H("brand").q(this.f10082M);
        }
        if (this.f10083Q != null) {
            objectWriter.H("family").q(this.f10083Q);
        }
        if (this.f10084X != null) {
            objectWriter.H("model").q(this.f10084X);
        }
        if (this.f10085Y != null) {
            objectWriter.H("model_id").q(this.f10085Y);
        }
        if (this.f10086Z != null) {
            objectWriter.H("archs").v(iLogger, this.f10086Z);
        }
        if (this.f10087a0 != null) {
            objectWriter.H("battery_level").k(this.f10087a0);
        }
        if (this.f10088b0 != null) {
            objectWriter.H("charging").A(this.f10088b0);
        }
        if (this.f10089c0 != null) {
            objectWriter.H("online").A(this.f10089c0);
        }
        if (this.f10090d0 != null) {
            objectWriter.H("orientation").v(iLogger, this.f10090d0);
        }
        if (this.f10091e0 != null) {
            objectWriter.H("simulator").A(this.f10091e0);
        }
        if (this.f10092f0 != null) {
            objectWriter.H("memory_size").k(this.f10092f0);
        }
        if (this.f10093g0 != null) {
            objectWriter.H("free_memory").k(this.f10093g0);
        }
        if (this.h0 != null) {
            objectWriter.H("usable_memory").k(this.h0);
        }
        if (this.f10094i0 != null) {
            objectWriter.H("low_memory").A(this.f10094i0);
        }
        if (this.f10095j0 != null) {
            objectWriter.H("storage_size").k(this.f10095j0);
        }
        if (this.f10096k0 != null) {
            objectWriter.H("free_storage").k(this.f10096k0);
        }
        if (this.f10097l0 != null) {
            objectWriter.H("external_storage_size").k(this.f10097l0);
        }
        if (this.f10098m0 != null) {
            objectWriter.H("external_free_storage").k(this.f10098m0);
        }
        if (this.f10099n0 != null) {
            objectWriter.H("screen_width_pixels").k(this.f10099n0);
        }
        if (this.f10100o0 != null) {
            objectWriter.H("screen_height_pixels").k(this.f10100o0);
        }
        if (this.f10101p0 != null) {
            objectWriter.H("screen_density").k(this.f10101p0);
        }
        if (this.f10102q0 != null) {
            objectWriter.H("screen_dpi").k(this.f10102q0);
        }
        if (this.f10103r0 != null) {
            objectWriter.H("boot_time").v(iLogger, this.f10103r0);
        }
        if (this.f10104s0 != null) {
            objectWriter.H("timezone").v(iLogger, this.f10104s0);
        }
        if (this.t0 != null) {
            objectWriter.H(User.JsonKeys.ID).q(this.t0);
        }
        if (this.f10106v0 != null) {
            objectWriter.H("connection_type").q(this.f10106v0);
        }
        if (this.f10107w0 != null) {
            objectWriter.H("battery_temperature").k(this.f10107w0);
        }
        if (this.f10105u0 != null) {
            objectWriter.H("locale").q(this.f10105u0);
        }
        if (this.f10108x0 != null) {
            objectWriter.H("processor_count").k(this.f10108x0);
        }
        if (this.f10109y0 != null) {
            objectWriter.H("processor_frequency").k(this.f10109y0);
        }
        if (this.f10110z0 != null) {
            objectWriter.H("cpu_description").q(this.f10110z0);
        }
        if (this.f10078A0 != null) {
            objectWriter.H("chipset").q(this.f10078A0);
        }
        ConcurrentHashMap concurrentHashMap = this.f10079B0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.f10079B0.get(k6));
            }
        }
        objectWriter.f();
    }
}
