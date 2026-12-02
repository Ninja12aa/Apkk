package io.sentry.transport;

import O2.AbstractC0172b7;
import io.sentry.Hint;
import io.sentry.P0;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.clientreport.DiscardReason;
import java.io.IOException;
import java.util.Date;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final SentryEnvelope f10347H;

    /* renamed from: L, reason: collision with root package name */
    public final Hint f10348L;

    /* renamed from: M, reason: collision with root package name */
    public final IEnvelopeCache f10349M;

    /* renamed from: Q, reason: collision with root package name */
    public final o f10350Q = new o(-1);

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ c f10351X;

    public b(c cVar, SentryEnvelope sentryEnvelope, Hint hint, IEnvelopeCache iEnvelopeCache) {
        this.f10351X = cVar;
        io.sentry.util.a.s("Envelope is required.", sentryEnvelope);
        this.f10347H = sentryEnvelope;
        this.f10348L = hint;
        io.sentry.util.a.s("EnvelopeCache is required.", iEnvelopeCache);
        this.f10349M = iEnvelopeCache;
    }

    public static /* synthetic */ void a(b bVar, AbstractC0172b7 abstractC0172b7, io.sentry.hints.k kVar) {
        bVar.f10351X.f10354M.getLogger().r(SentryLevel.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(abstractC0172b7.b()));
        kVar.b(abstractC0172b7.b());
    }

    public final AbstractC0172b7 b() {
        Class cls;
        P0 a6;
        SentryEnvelope sentryEnvelope = this.f10347H;
        sentryEnvelope.f8665a.f8654Q = null;
        IEnvelopeCache iEnvelopeCache = this.f10349M;
        Hint hint = this.f10348L;
        boolean L3 = iEnvelopeCache.L(sentryEnvelope, hint);
        Object obj = hint.get("sentry:typeCheckHint");
        boolean isInstance = io.sentry.hints.c.class.isInstance(hint.get("sentry:typeCheckHint"));
        c cVar = this.f10351X;
        if (isInstance && obj != null) {
            io.sentry.hints.c cVar2 = (io.sentry.hints.c) obj;
            SentryOptions sentryOptions = cVar.f10354M;
            if (cVar2.e(sentryEnvelope.f8665a.f8651H)) {
                cVar2.f9917H.countDown();
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Disk flush envelope fired", new Object[0]);
            } else {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            }
        }
        SentryOptions sentryOptions2 = cVar.f10354M;
        if (cVar.f10356X.a()) {
            SentryEnvelope g6 = sentryOptions2.getClientReportRecorder().g(sentryEnvelope);
            try {
                a6 = sentryOptions2.getDateProvider().a();
                cls = io.sentry.hints.h.class;
            } catch (IOException e5) {
                e = e5;
                cls = io.sentry.hints.h.class;
            }
            try {
                g6.f8665a.f8654Q = new Date((long) (a6.e() / 1000000.0d));
                AbstractC0172b7 d6 = cVar.f10357Y.d(g6);
                if (d6.b()) {
                    iEnvelopeCache.c(sentryEnvelope);
                    return d6;
                }
                String str = "The transport failed to send the envelope with response code " + d6.a();
                sentryOptions2.getLogger().r(SentryLevel.ERROR, str, new Object[0]);
                if (d6.a() >= 400) {
                    iEnvelopeCache.c(sentryEnvelope);
                    if (d6.a() != 429) {
                        sentryOptions2.getClientReportRecorder().k(DiscardReason.SEND_ERROR, g6);
                    }
                }
                throw new IllegalStateException(str);
            } catch (IOException e6) {
                e = e6;
                Object obj2 = hint.get("sentry:typeCheckHint");
                Class cls2 = cls;
                if (cls2.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                    ((io.sentry.hints.h) obj2).e(true);
                } else if (!L3) {
                    io.sentry.util.a.o(cls2, obj2, sentryOptions2.getLogger());
                    sentryOptions2.getClientReportRecorder().k(DiscardReason.NETWORK_ERROR, g6);
                }
                throw new IllegalStateException("Sending the event failed.", e);
            }
        }
        Object obj3 = hint.get("sentry:typeCheckHint");
        boolean isInstance2 = io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint"));
        o oVar = this.f10350Q;
        if (isInstance2 && obj3 != null) {
            ((io.sentry.hints.h) obj3).e(true);
            return oVar;
        }
        if (!L3) {
            io.sentry.util.a.o(io.sentry.hints.h.class, obj3, sentryOptions2.getLogger());
            sentryOptions2.getClientReportRecorder().k(DiscardReason.NETWORK_ERROR, sentryEnvelope);
        }
        return oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10351X.f10358Z = this;
        AbstractC0172b7 abstractC0172b7 = this.f10350Q;
        try {
            abstractC0172b7 = b();
            this.f10351X.f10354M.getLogger().r(SentryLevel.DEBUG, "Envelope flushed", new Object[0]);
        } catch (Throwable th) {
            try {
                this.f10351X.f10354M.getLogger().C(SentryLevel.ERROR, th, "Envelope submission failed", new Object[0]);
                throw th;
            } finally {
                Hint hint = this.f10348L;
                Object obj = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.k.class.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                    a(this, abstractC0172b7, (io.sentry.hints.k) obj);
                }
                this.f10351X.f10358Z = null;
            }
        }
    }
}
