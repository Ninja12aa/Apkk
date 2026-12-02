package io.sentry.android.replay.gestures;

import G5.i;
import io.sentry.transport.ICurrentDateProvider;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ICurrentDateProvider f9607a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9608b;

    /* renamed from: c, reason: collision with root package name */
    public long f9609c;

    /* renamed from: d, reason: collision with root package name */
    public long f9610d;

    public b(ICurrentDateProvider iCurrentDateProvider) {
        i.f("dateProvider", iCurrentDateProvider);
        this.f9607a = iCurrentDateProvider;
        this.f9608b = new LinkedHashMap(10);
    }
}
