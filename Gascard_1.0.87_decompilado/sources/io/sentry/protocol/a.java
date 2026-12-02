package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10049H;

    /* renamed from: L, reason: collision with root package name */
    public Date f10050L;

    /* renamed from: M, reason: collision with root package name */
    public String f10051M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10052Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10053X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10054Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f10055Z;

    /* renamed from: a0, reason: collision with root package name */
    public AbstractMap f10056a0;

    /* renamed from: b0, reason: collision with root package name */
    public List f10057b0;

    /* renamed from: c0, reason: collision with root package name */
    public String f10058c0;

    /* renamed from: d0, reason: collision with root package name */
    public Boolean f10059d0;

    /* renamed from: e0, reason: collision with root package name */
    public Boolean f10060e0;

    /* renamed from: f0, reason: collision with root package name */
    public List f10061f0;

    /* renamed from: g0, reason: collision with root package name */
    public ConcurrentHashMap f10062g0;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (io.sentry.util.a.h(this.f10049H, aVar.f10049H) && io.sentry.util.a.h(this.f10050L, aVar.f10050L) && io.sentry.util.a.h(this.f10051M, aVar.f10051M) && io.sentry.util.a.h(this.f10052Q, aVar.f10052Q) && io.sentry.util.a.h(this.f10053X, aVar.f10053X) && io.sentry.util.a.h(this.f10054Y, aVar.f10054Y) && io.sentry.util.a.h(this.f10055Z, aVar.f10055Z) && io.sentry.util.a.h(this.f10056a0, aVar.f10056a0) && io.sentry.util.a.h(this.f10059d0, aVar.f10059d0) && io.sentry.util.a.h(this.f10057b0, aVar.f10057b0) && io.sentry.util.a.h(this.f10058c0, aVar.f10058c0) && io.sentry.util.a.h(this.f10060e0, aVar.f10060e0) && io.sentry.util.a.h(this.f10061f0, aVar.f10061f0)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10049H, this.f10050L, this.f10051M, this.f10052Q, this.f10053X, this.f10054Y, this.f10055Z, this.f10056a0, this.f10059d0, this.f10057b0, this.f10058c0, this.f10060e0, this.f10061f0});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10049H != null) {
            objectWriter.H("app_identifier").q(this.f10049H);
        }
        if (this.f10050L != null) {
            objectWriter.H("app_start_time").v(iLogger, this.f10050L);
        }
        if (this.f10051M != null) {
            objectWriter.H("device_app_hash").q(this.f10051M);
        }
        if (this.f10052Q != null) {
            objectWriter.H("build_type").q(this.f10052Q);
        }
        if (this.f10053X != null) {
            objectWriter.H("app_name").q(this.f10053X);
        }
        if (this.f10054Y != null) {
            objectWriter.H("app_version").q(this.f10054Y);
        }
        if (this.f10055Z != null) {
            objectWriter.H("app_build").q(this.f10055Z);
        }
        AbstractMap abstractMap = this.f10056a0;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            objectWriter.H("permissions").v(iLogger, this.f10056a0);
        }
        if (this.f10059d0 != null) {
            objectWriter.H("in_foreground").A(this.f10059d0);
        }
        if (this.f10057b0 != null) {
            objectWriter.H("view_names").v(iLogger, this.f10057b0);
        }
        if (this.f10058c0 != null) {
            objectWriter.H("start_type").q(this.f10058c0);
        }
        if (this.f10060e0 != null) {
            objectWriter.H("is_split_apks").A(this.f10060e0);
        }
        List list = this.f10061f0;
        if (list != null && !list.isEmpty()) {
            objectWriter.H("split_names").v(iLogger, this.f10061f0);
        }
        ConcurrentHashMap concurrentHashMap = this.f10062g0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.f10062g0.get(k6));
            }
        }
        objectWriter.f();
    }
}
