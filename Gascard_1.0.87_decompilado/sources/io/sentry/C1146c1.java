package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1146c1 implements SentryDateProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9801a;

    @Override // io.sentry.SentryDateProvider
    public final P0 a() {
        switch (this.f9801a) {
            case 0:
                return new C1143b1();
            default:
                return new n1();
        }
    }
}
