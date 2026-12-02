package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements T {

    /* renamed from: H, reason: collision with root package name */
    public Long f10213H;

    /* renamed from: L, reason: collision with root package name */
    public Integer f10214L;

    /* renamed from: M, reason: collision with root package name */
    public String f10215M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10216Q;

    /* renamed from: X, reason: collision with root package name */
    public Boolean f10217X;

    /* renamed from: Y, reason: collision with root package name */
    public Boolean f10218Y;

    /* renamed from: Z, reason: collision with root package name */
    public Boolean f10219Z;

    /* renamed from: a0, reason: collision with root package name */
    public Boolean f10220a0;

    /* renamed from: b0, reason: collision with root package name */
    public t f10221b0;

    /* renamed from: c0, reason: collision with root package name */
    public Map f10222c0;

    /* renamed from: d0, reason: collision with root package name */
    public ConcurrentHashMap f10223d0;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10213H != null) {
            objectWriter.H(User.JsonKeys.ID).k(this.f10213H);
        }
        if (this.f10214L != null) {
            objectWriter.H("priority").k(this.f10214L);
        }
        if (this.f10215M != null) {
            objectWriter.H("name").q(this.f10215M);
        }
        if (this.f10216Q != null) {
            objectWriter.H("state").q(this.f10216Q);
        }
        if (this.f10217X != null) {
            objectWriter.H("crashed").A(this.f10217X);
        }
        if (this.f10218Y != null) {
            objectWriter.H("current").A(this.f10218Y);
        }
        if (this.f10219Z != null) {
            objectWriter.H("daemon").A(this.f10219Z);
        }
        if (this.f10220a0 != null) {
            objectWriter.H("main").A(this.f10220a0);
        }
        if (this.f10221b0 != null) {
            objectWriter.H("stacktrace").v(iLogger, this.f10221b0);
        }
        if (this.f10222c0 != null) {
            objectWriter.H("held_locks").v(iLogger, this.f10222c0);
        }
        ConcurrentHashMap concurrentHashMap = this.f10223d0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10223d0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
