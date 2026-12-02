package io.sentry.android.core;

import android.content.Context;
import java.util.function.Supplier;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f9398b;

    public /* synthetic */ r(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f9397a = context;
        this.f9398b = sentryAndroidOptions;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        SentryAndroidOptions sentryAndroidOptions = this.f9398b;
        return new s0(this.f9397a, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getExecutorService());
    }
}
