package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final /* synthetic */ class A6 implements Runnable {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ A6 f6740T = new A6(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ A6 f6741U = new A6(1);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6742S;

    public /* synthetic */ A6(int i5) {
        this.f6742S = i5;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f6742S) {
            case 0:
                return;
            default:
                throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
        }
    }

    private final /* synthetic */ void a() {
    }
}
