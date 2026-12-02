package io.sentry.android.replay.capture;

import io.sentry.protocol.SentryId;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f9523a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f9524b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f9525c;

    public b(d dVar, d dVar2, int i6) {
        switch (i6) {
            case 2:
                this.f9524b = dVar;
                this.f9525c = dVar2;
                this.f9523a = new AtomicReference(null);
                return;
            case 3:
                Boolean bool = Boolean.FALSE;
                this.f9524b = dVar;
                this.f9525c = dVar2;
                this.f9523a = new AtomicReference(bool);
                return;
            case 4:
                this.f9524b = dVar;
                this.f9525c = dVar2;
                this.f9523a = new AtomicReference(null);
                return;
            case 5:
                this.f9524b = dVar;
                this.f9525c = dVar2;
                this.f9523a = new AtomicReference(null);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f9524b = dVar;
                this.f9525c = dVar2;
                this.f9523a = new AtomicReference(null);
                return;
            default:
                this.f9524b = dVar;
                this.f9525c = dVar2;
                this.f9523a = new AtomicReference(-1);
                return;
        }
    }

    public b(SentryId sentryId, d dVar, d dVar2) {
        this.f9524b = dVar;
        this.f9525c = dVar2;
        this.f9523a = new AtomicReference(sentryId);
    }
}
