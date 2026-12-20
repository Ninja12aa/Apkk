package com.google.api.client.http;

import a9.b;
import c9.h;
import c9.j;
import c9.k;
import c9.l;
import c9.p;
import c9.t;
import c9.v;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import e9.a;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

@Beta
/* loaded from: classes2.dex */
public class OpenCensusUtils {

    @VisibleForTesting
    static volatile a propagationTextFormat;

    @VisibleForTesting
    static volatile a.c propagationTextFormatSetter;
    private static final Logger logger = Logger.getLogger(OpenCensusUtils.class.getName());
    public static final String SPAN_NAME_HTTP_REQUEST_EXECUTE = "Sent." + HttpRequest.class.getName() + ".execute";
    private static final t tracer = v.b();
    private static final AtomicLong idGenerator = new AtomicLong();
    private static volatile boolean isRecordEvent = true;

    static {
        propagationTextFormat = null;
        propagationTextFormatSetter = null;
        try {
            propagationTextFormat = b.a();
            propagationTextFormatSetter = new a.c() { // from class: com.google.api.client.http.OpenCensusUtils.1
                @Override // e9.a.c
                public void put(HttpHeaders httpHeaders, String str, String str2) {
                    httpHeaders.set(str, (Object) str2);
                }
            };
        } catch (Exception e10) {
            logger.log(Level.WARNING, "Cannot initialize default OpenCensus HTTP propagation text format.", (Throwable) e10);
        }
        try {
            v.a().a().b(ImmutableList.of(SPAN_NAME_HTTP_REQUEST_EXECUTE));
        } catch (Exception e11) {
            logger.log(Level.WARNING, "Cannot register default OpenCensus span names for collection.", (Throwable) e11);
        }
    }

    private OpenCensusUtils() {
    }

    public static j getEndSpanOptions(Integer num) {
        p pVar;
        j.a a10 = j.a();
        if (num != null) {
            if (HttpStatusCodes.isSuccess(num.intValue())) {
                pVar = p.f5835d;
            } else {
                int intValue = num.intValue();
                if (intValue == 400) {
                    pVar = p.f5838g;
                } else if (intValue == 401) {
                    pVar = p.f5843l;
                } else if (intValue == 403) {
                    pVar = p.f5842k;
                } else if (intValue == 404) {
                    pVar = p.f5840i;
                } else if (intValue == 412) {
                    pVar = p.f5845n;
                } else if (intValue == 500) {
                    pVar = p.f5850s;
                }
            }
            a10.b(pVar);
            return a10.a();
        }
        pVar = p.f5837f;
        a10.b(pVar);
        return a10.a();
    }

    public static t getTracer() {
        return tracer;
    }

    public static boolean isRecordEvent() {
        return isRecordEvent;
    }

    public static void propagateTracingContext(l lVar, HttpHeaders httpHeaders) {
        Preconditions.checkArgument(lVar != null, "span should not be null.");
        Preconditions.checkArgument(httpHeaders != null, "headers should not be null.");
        if (propagationTextFormat == null || propagationTextFormatSetter == null || lVar.equals(h.f5812e)) {
            return;
        }
        propagationTextFormat.a(lVar.f(), httpHeaders, propagationTextFormatSetter);
    }

    @VisibleForTesting
    static void recordMessageEvent(l lVar, long j10, k.b bVar) {
        Preconditions.checkArgument(lVar != null, "span should not be null.");
        if (j10 < 0) {
            j10 = 0;
        }
        lVar.c(k.a(bVar, idGenerator.getAndIncrement()).d(j10).a());
    }

    public static void recordReceivedMessageEvent(l lVar, long j10) {
        recordMessageEvent(lVar, j10, k.b.RECEIVED);
    }

    public static void recordSentMessageEvent(l lVar, long j10) {
        recordMessageEvent(lVar, j10, k.b.SENT);
    }

    public static void setIsRecordEvent(boolean z10) {
        isRecordEvent = z10;
    }

    public static void setPropagationTextFormat(a aVar) {
        propagationTextFormat = aVar;
    }

    public static void setPropagationTextFormatSetter(a.c cVar) {
        propagationTextFormatSetter = cVar;
    }
}
