package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1176r0 implements ISpanFactory {

    /* renamed from: b, reason: collision with root package name */
    public static final C1176r0 f10246b = new C1176r0(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10247a;

    public /* synthetic */ C1176r0(int i6) {
        this.f10247a = i6;
    }

    @Override // io.sentry.ISpanFactory
    public final ITransaction a(TransactionContext transactionContext, H0 h0, TransactionOptions transactionOptions, CompositePerformanceCollector compositePerformanceCollector) {
        switch (this.f10247a) {
            case 0:
                return C1178s0.f10314a;
            default:
                return new s1(transactionContext, h0, transactionOptions, compositePerformanceCollector);
        }
    }
}
