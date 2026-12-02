package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10152H;

    /* renamed from: L, reason: collision with root package name */
    public Integer f10153L;

    /* renamed from: M, reason: collision with root package name */
    public Integer f10154M;

    /* renamed from: Q, reason: collision with root package name */
    public Integer f10155Q;

    /* renamed from: X, reason: collision with root package name */
    public HashMap f10156X;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10152H != null) {
            objectWriter.H("sdk_name").q(this.f10152H);
        }
        if (this.f10153L != null) {
            objectWriter.H("version_major").k(this.f10153L);
        }
        if (this.f10154M != null) {
            objectWriter.H("version_minor").k(this.f10154M);
        }
        if (this.f10155Q != null) {
            objectWriter.H("version_patchlevel").k(this.f10155Q);
        }
        HashMap hashMap = this.f10156X;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10156X.get(str));
            }
        }
        objectWriter.f();
    }
}
