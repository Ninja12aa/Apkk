package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10229H;

    /* renamed from: L, reason: collision with root package name */
    public String f10230L;

    /* renamed from: M, reason: collision with root package name */
    public String f10231M;

    /* renamed from: Q, reason: collision with root package name */
    public String f10232Q;

    /* renamed from: X, reason: collision with root package name */
    public Double f10233X;

    /* renamed from: Y, reason: collision with root package name */
    public Double f10234Y;

    /* renamed from: Z, reason: collision with root package name */
    public Double f10235Z;

    /* renamed from: a0, reason: collision with root package name */
    public Double f10236a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f10237b0;

    /* renamed from: c0, reason: collision with root package name */
    public Double f10238c0;

    /* renamed from: d0, reason: collision with root package name */
    public List f10239d0;

    /* renamed from: e0, reason: collision with root package name */
    public HashMap f10240e0;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10229H != null) {
            objectWriter.H("rendering_system").q(this.f10229H);
        }
        if (this.f10230L != null) {
            objectWriter.H("type").q(this.f10230L);
        }
        if (this.f10231M != null) {
            objectWriter.H("identifier").q(this.f10231M);
        }
        if (this.f10232Q != null) {
            objectWriter.H(RRWebEvent.JsonKeys.TAG).q(this.f10232Q);
        }
        if (this.f10233X != null) {
            objectWriter.H("width").k(this.f10233X);
        }
        if (this.f10234Y != null) {
            objectWriter.H("height").k(this.f10234Y);
        }
        if (this.f10235Z != null) {
            objectWriter.H("x").k(this.f10235Z);
        }
        if (this.f10236a0 != null) {
            objectWriter.H("y").k(this.f10236a0);
        }
        if (this.f10237b0 != null) {
            objectWriter.H("visibility").q(this.f10237b0);
        }
        if (this.f10238c0 != null) {
            objectWriter.H("alpha").k(this.f10238c0);
        }
        List list = this.f10239d0;
        if (list != null && !list.isEmpty()) {
            objectWriter.H("children").v(iLogger, this.f10239d0);
        }
        HashMap hashMap = this.f10240e0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10240e0.get(str));
            }
        }
        objectWriter.f();
    }
}
