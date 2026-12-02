package io.sentry.clientreport;

import io.sentry.C1174q;
import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.W0;
import io.sentry.X0;
import io.sentry.e1;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.LazyEvaluator;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements IClientReportRecorder {

    /* renamed from: H, reason: collision with root package name */
    public final C1174q f9853H = new C1174q(4);

    /* renamed from: L, reason: collision with root package name */
    public final SentryOptions f9854L;

    public d(SentryOptions sentryOptions) {
        this.f9854L = sentryOptions;
    }

    public static DataCategory a(e1 e1Var) {
        if (e1.Event.equals(e1Var)) {
            return DataCategory.Error;
        }
        if (e1.Session.equals(e1Var)) {
            return DataCategory.Session;
        }
        if (e1.Transaction.equals(e1Var)) {
            return DataCategory.Transaction;
        }
        if (e1.UserFeedback.equals(e1Var)) {
            return DataCategory.UserReport;
        }
        if (e1.Feedback.equals(e1Var)) {
            return DataCategory.Feedback;
        }
        if (e1.Profile.equals(e1Var)) {
            return DataCategory.Profile;
        }
        if (e1.ProfileChunk.equals(e1Var)) {
            return DataCategory.ProfileChunkUi;
        }
        if (e1.Attachment.equals(e1Var)) {
            return DataCategory.Attachment;
        }
        if (e1.CheckIn.equals(e1Var)) {
            return DataCategory.Monitor;
        }
        if (e1.ReplayVideo.equals(e1Var)) {
            return DataCategory.Replay;
        }
        if (e1.Log.equals(e1Var)) {
            return DataCategory.LogItem;
        }
        if (e1.Span.equals(e1Var)) {
            return DataCategory.Span;
        }
        if (e1.TraceMetric.equals(e1Var)) {
            return DataCategory.TraceMetric;
        }
        return DataCategory.Default;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void b(DiscardReason discardReason, DataCategory dataCategory) {
        d(discardReason, dataCategory, 1L);
    }

    public final void c(DiscardReason discardReason, DataCategory dataCategory, Long l4) {
        SentryOptions sentryOptions = this.f9854L;
        if (sentryOptions.getOnDiscard() != null) {
            try {
                sentryOptions.getOnDiscard().execute(discardReason, dataCategory, l4);
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "The onDiscard callback threw an exception.", th);
            }
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void d(DiscardReason discardReason, DataCategory dataCategory, long j) {
        try {
            e(discardReason.getReason(), dataCategory.getCategory(), Long.valueOf(j));
            c(discardReason, dataCategory, Long.valueOf(j));
        } catch (Throwable th) {
            this.f9854L.getLogger().C(SentryLevel.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    public final void e(String str, String str2, Long l4) {
        AtomicLong atomicLong = (AtomicLong) ((Map) ((LazyEvaluator) this.f9853H.f10241H).a()).get(new c(str, str2));
        if (atomicLong != null) {
            atomicLong.addAndGet(l4.longValue());
        }
    }

    public final void f(b bVar) {
        if (bVar != null) {
            Iterator it = bVar.f9849L.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                e(eVar.f9855H, eVar.f9856L, eVar.f9857M);
            }
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final SentryEnvelope g(SentryEnvelope sentryEnvelope) {
        b bVar;
        SentryOptions sentryOptions = this.f9854L;
        Date date = new Date();
        C1174q c1174q = this.f9853H;
        c1174q.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) ((LazyEvaluator) c1174q.f10241H).a()).entrySet()) {
            long andSet = ((AtomicLong) entry.getValue()).getAndSet(0L);
            Long valueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new e(((c) entry.getKey()).f9851a, ((c) entry.getKey()).f9852b, valueOf));
            }
        }
        if (arrayList.isEmpty()) {
            bVar = null;
        } else {
            bVar = new b(date, arrayList);
        }
        if (bVar == null) {
            return sentryEnvelope;
        }
        try {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = sentryEnvelope.f8666b.iterator();
            while (it.hasNext()) {
                arrayList2.add((W0) it.next());
            }
            arrayList2.add(W0.b(sentryOptions.getSerializer(), bVar));
            return new SentryEnvelope(sentryEnvelope.f8665a, arrayList2);
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return sentryEnvelope;
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void h(DiscardReason discardReason, W0 w02) {
        SentryOptions sentryOptions = this.f9854L;
        long j = 1;
        if (w02 != null) {
            try {
                X0 x02 = w02.f8789a;
                e1 e1Var = x02.f8796X;
                if (e1.ClientReport.equals(e1Var)) {
                    try {
                        f(w02.f(sentryOptions.getSerializer()));
                        return;
                    } catch (Exception unused) {
                        sentryOptions.getLogger().r(SentryLevel.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                        return;
                    }
                }
                DataCategory a6 = a(e1Var);
                if (a6.equals(DataCategory.Transaction)) {
                    SentryTransaction h6 = w02.h(sentryOptions.getSerializer());
                    if (h6 != null) {
                        ArrayList arrayList = h6.f10045Q;
                        String reason = discardReason.getReason();
                        DataCategory dataCategory = DataCategory.Span;
                        e(reason, dataCategory.getCategory(), Long.valueOf(arrayList.size() + 1));
                        c(discardReason, dataCategory, Long.valueOf(arrayList.size() + 1));
                    }
                    e(discardReason.getReason(), a6.getCategory(), 1L);
                    c(discardReason, a6, 1L);
                    return;
                }
                if (a6.equals(DataCategory.LogItem)) {
                    Integer num = x02.f8793L;
                    if (num != null) {
                        j = num.intValue();
                    }
                    e(discardReason.getReason(), a6.getCategory(), Long.valueOf(j));
                    e(discardReason.getReason(), DataCategory.LogByte.getCategory(), Long.valueOf(w02.g().length));
                    c(discardReason, a6, Long.valueOf(j));
                    return;
                }
                if (a6.equals(DataCategory.TraceMetric)) {
                    Integer num2 = x02.f8793L;
                    if (num2 != null) {
                        j = num2.intValue();
                    }
                    e(discardReason.getReason(), a6.getCategory(), Long.valueOf(j));
                    e(discardReason.getReason(), DataCategory.TraceMetricByte.getCategory(), Long.valueOf(w02.g().length));
                    c(discardReason, a6, Long.valueOf(j));
                    return;
                }
                e(discardReason.getReason(), a6.getCategory(), 1L);
                c(discardReason, a6, 1L);
            } catch (Throwable th) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Unable to record lost envelope item.", new Object[0]);
            }
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void k(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
        if (sentryEnvelope != null) {
            try {
                Iterator it = sentryEnvelope.f8666b.iterator();
                while (it.hasNext()) {
                    h(discardReason, (W0) it.next());
                }
            } catch (Throwable th) {
                this.f9854L.getLogger().C(SentryLevel.ERROR, th, "Unable to record lost envelope.", new Object[0]);
            }
        }
    }
}
