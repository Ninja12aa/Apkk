package io.sentry.transport;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements ICurrentDateProvider {

    /* renamed from: H, reason: collision with root package name */
    public static final d f10359H = new Object();

    @Override // io.sentry.transport.ICurrentDateProvider
    public final long b() {
        return System.currentTimeMillis();
    }
}
