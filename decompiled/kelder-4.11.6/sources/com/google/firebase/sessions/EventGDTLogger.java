package com.google.firebase.sessions;

import a5.AbstractC0617a;
import android.util.Log;
import com.google.firebase.inject.Provider;
import j2.C1465a;
import j2.C1467c;
import j2.EnumC1468d;
import j2.InterfaceC1469e;
import j2.InterfaceC1471g;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import m2.o;

/* loaded from: classes.dex */
public final class EventGDTLogger implements EventGDTLoggerInterface {
    private static final String AQS_LOG_SOURCE = "FIREBASE_APPQUALITY_SESSION";
    public static final Companion Companion = new Companion(null);
    private final Provider<InterfaceC1471g> transportFactoryProvider;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public EventGDTLogger(Provider<InterfaceC1471g> transportFactoryProvider) {
        l.f(transportFactoryProvider, "transportFactoryProvider");
        this.transportFactoryProvider = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] encode(SessionEvent sessionEvent) {
        String encode = SessionEvents.INSTANCE.getSESSION_EVENT_ENCODER$com_google_firebase_firebase_sessions().encode(sessionEvent);
        l.e(encode, "encode(...)");
        Log.d(FirebaseSessions.TAG, "Session Event Type: " + sessionEvent.getEventType().name());
        byte[] bytes = encode.getBytes(AbstractC0617a.f5265a);
        l.e(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // com.google.firebase.sessions.EventGDTLoggerInterface
    public void log(SessionEvent sessionEvent) {
        l.f(sessionEvent, "sessionEvent");
        ((o) this.transportFactoryProvider.get()).a(AQS_LOG_SOURCE, new C1467c("json"), new InterfaceC1469e() { // from class: com.google.firebase.sessions.a
            @Override // j2.InterfaceC1469e
            public final Object apply(Object obj) {
                byte[] encode;
                encode = EventGDTLogger.this.encode((SessionEvent) obj);
                return encode;
            }
        }).a(new C1465a(sessionEvent, EnumC1468d.f10266S, null), new com.google.firebase.c(14));
    }
}
