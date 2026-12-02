package io.sentry.clientreport;

import O2.R6;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements T {

    /* renamed from: H, reason: collision with root package name */
    public final Date f9848H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayList f9849L;

    /* renamed from: M, reason: collision with root package name */
    public HashMap f9850M;

    public b(Date date, ArrayList arrayList) {
        this.f9848H = date;
        this.f9849L = arrayList;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("timestamp").q(R6.d(this.f9848H.getTime()));
        objectWriter.H("discarded_events").v(iLogger, this.f9849L);
        HashMap hashMap = this.f9850M;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f9850M.get(str));
            }
        }
        objectWriter.f();
    }
}
