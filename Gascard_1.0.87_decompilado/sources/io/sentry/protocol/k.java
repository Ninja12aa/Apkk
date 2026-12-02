package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10128H;

    /* renamed from: L, reason: collision with root package name */
    public String f10129L;

    /* renamed from: M, reason: collision with root package name */
    public String f10130M;

    /* renamed from: Q, reason: collision with root package name */
    public Boolean f10131Q;

    /* renamed from: X, reason: collision with root package name */
    public AbstractMap f10132X;

    /* renamed from: Y, reason: collision with root package name */
    public ConcurrentHashMap f10133Y;

    /* renamed from: Z, reason: collision with root package name */
    public Boolean f10134Z;

    /* renamed from: a0, reason: collision with root package name */
    public Integer f10135a0;

    /* renamed from: b0, reason: collision with root package name */
    public Integer f10136b0;

    /* renamed from: c0, reason: collision with root package name */
    public Boolean f10137c0;

    /* renamed from: d0, reason: collision with root package name */
    public HashMap f10138d0;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10128H != null) {
            objectWriter.H("type").q(this.f10128H);
        }
        if (this.f10129L != null) {
            objectWriter.H("description").q(this.f10129L);
        }
        if (this.f10130M != null) {
            objectWriter.H("help_link").q(this.f10130M);
        }
        if (this.f10131Q != null) {
            objectWriter.H("handled").A(this.f10131Q);
        }
        if (this.f10132X != null) {
            objectWriter.H("meta").v(iLogger, this.f10132X);
        }
        if (this.f10133Y != null) {
            objectWriter.H("data").v(iLogger, this.f10133Y);
        }
        if (this.f10134Z != null) {
            objectWriter.H("synthetic").A(this.f10134Z);
        }
        if (this.f10135a0 != null) {
            objectWriter.H("exception_id").v(iLogger, this.f10135a0);
        }
        if (this.f10136b0 != null) {
            objectWriter.H("parent_id").v(iLogger, this.f10136b0);
        }
        if (this.f10137c0 != null) {
            objectWriter.H("is_exception_group").A(this.f10137c0);
        }
        HashMap hashMap = this.f10138d0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10138d0.get(str));
            }
        }
        objectWriter.f();
    }
}
