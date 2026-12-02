package io.sentry;

import java.io.File;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1179t {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f10332a;

    /* renamed from: b, reason: collision with root package name */
    public final ILogger f10333b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10334c;

    /* renamed from: d, reason: collision with root package name */
    public final z1 f10335d;

    public AbstractC1179t(IScopes iScopes, ILogger iLogger, long j, int i6) {
        this.f10332a = iScopes;
        this.f10333b = iLogger;
        this.f10334c = j;
        this.f10335d = new z1(new C1150e(i6));
    }

    public abstract boolean a(String str);

    public abstract void b(File file, Hint hint);
}
