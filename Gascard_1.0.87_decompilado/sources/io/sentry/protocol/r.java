package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryBaseEvent;
import io.sentry.T;
import io.sentry.f1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements T {

    /* renamed from: H, reason: collision with root package name */
    public List f10187H;

    /* renamed from: L, reason: collision with root package name */
    public List f10188L;

    /* renamed from: M, reason: collision with root package name */
    public Map f10189M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10190Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10191X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10192Y;

    /* renamed from: Z, reason: collision with root package name */
    public Integer f10193Z;

    /* renamed from: a0, reason: collision with root package name */
    public Integer f10194a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f10195b0;

    /* renamed from: c0, reason: collision with root package name */
    public String f10196c0;

    /* renamed from: d0, reason: collision with root package name */
    public Boolean f10197d0;

    /* renamed from: e0, reason: collision with root package name */
    public String f10198e0;

    /* renamed from: f0, reason: collision with root package name */
    public Boolean f10199f0;

    /* renamed from: g0, reason: collision with root package name */
    public String f10200g0;
    public String h0;

    /* renamed from: i0, reason: collision with root package name */
    public String f10201i0;

    /* renamed from: j0, reason: collision with root package name */
    public String f10202j0;

    /* renamed from: k0, reason: collision with root package name */
    public String f10203k0;

    /* renamed from: l0, reason: collision with root package name */
    public String f10204l0;

    /* renamed from: m0, reason: collision with root package name */
    public ConcurrentHashMap f10205m0;

    /* renamed from: n0, reason: collision with root package name */
    public String f10206n0;

    /* renamed from: o0, reason: collision with root package name */
    public f1 f10207o0;

    public final boolean equals(Object obj) {
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (Objects.equals(this.f10187H, rVar.f10187H) && Objects.equals(this.f10188L, rVar.f10188L) && Objects.equals(this.f10189M, rVar.f10189M) && Objects.equals(this.f10190Q, rVar.f10190Q) && Objects.equals(this.f10191X, rVar.f10191X) && Objects.equals(this.f10192Y, rVar.f10192Y) && Objects.equals(this.f10193Z, rVar.f10193Z) && Objects.equals(this.f10194a0, rVar.f10194a0) && Objects.equals(this.f10195b0, rVar.f10195b0) && Objects.equals(this.f10196c0, rVar.f10196c0) && Objects.equals(this.f10197d0, rVar.f10197d0) && Objects.equals(this.f10198e0, rVar.f10198e0) && Objects.equals(this.f10199f0, rVar.f10199f0) && Objects.equals(this.f10200g0, rVar.f10200g0) && Objects.equals(this.h0, rVar.h0) && Objects.equals(this.f10201i0, rVar.f10201i0) && Objects.equals(this.f10202j0, rVar.f10202j0) && Objects.equals(this.f10203k0, rVar.f10203k0) && Objects.equals(this.f10204l0, rVar.f10204l0) && Objects.equals(this.f10205m0, rVar.f10205m0) && Objects.equals(this.f10206n0, rVar.f10206n0) && Objects.equals(this.f10207o0, rVar.f10207o0)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f10187H, this.f10188L, this.f10189M, null, this.f10190Q, this.f10191X, this.f10192Y, this.f10193Z, this.f10194a0, this.f10195b0, this.f10196c0, this.f10197d0, this.f10198e0, this.f10199f0, this.f10200g0, this.h0, this.f10201i0, this.f10202j0, this.f10203k0, this.f10204l0, this.f10205m0, this.f10206n0, this.f10207o0);
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10190Q != null) {
            objectWriter.H("filename").q(this.f10190Q);
        }
        if (this.f10191X != null) {
            objectWriter.H("function").q(this.f10191X);
        }
        if (this.f10192Y != null) {
            objectWriter.H("module").q(this.f10192Y);
        }
        if (this.f10193Z != null) {
            objectWriter.H("lineno").k(this.f10193Z);
        }
        if (this.f10194a0 != null) {
            objectWriter.H("colno").k(this.f10194a0);
        }
        if (this.f10195b0 != null) {
            objectWriter.H("abs_path").q(this.f10195b0);
        }
        if (this.f10196c0 != null) {
            objectWriter.H("context_line").q(this.f10196c0);
        }
        if (this.f10197d0 != null) {
            objectWriter.H("in_app").A(this.f10197d0);
        }
        if (this.f10198e0 != null) {
            objectWriter.H("package").q(this.f10198e0);
        }
        if (this.f10199f0 != null) {
            objectWriter.H("native").A(this.f10199f0);
        }
        if (this.f10200g0 != null) {
            objectWriter.H(SentryBaseEvent.JsonKeys.PLATFORM).q(this.f10200g0);
        }
        if (this.h0 != null) {
            objectWriter.H("image_addr").q(this.h0);
        }
        if (this.f10201i0 != null) {
            objectWriter.H("symbol_addr").q(this.f10201i0);
        }
        if (this.f10202j0 != null) {
            objectWriter.H("instruction_addr").q(this.f10202j0);
        }
        if (this.f10203k0 != null) {
            objectWriter.H("addr_mode").q(this.f10203k0);
        }
        if (this.f10206n0 != null) {
            objectWriter.H("raw_function").q(this.f10206n0);
        }
        if (this.f10204l0 != null) {
            objectWriter.H("symbol").q(this.f10204l0);
        }
        if (this.f10207o0 != null) {
            objectWriter.H("lock").v(iLogger, this.f10207o0);
        }
        List list = this.f10187H;
        if (list != null && !list.isEmpty()) {
            objectWriter.H("pre_context").v(iLogger, this.f10187H);
        }
        List list2 = this.f10188L;
        if (list2 != null && !list2.isEmpty()) {
            objectWriter.H("post_context").v(iLogger, this.f10188L);
        }
        Map map = this.f10189M;
        if (map != null && !map.isEmpty()) {
            objectWriter.H("vars").v(iLogger, this.f10189M);
        }
        ConcurrentHashMap concurrentHashMap = this.f10205m0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10205m0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
