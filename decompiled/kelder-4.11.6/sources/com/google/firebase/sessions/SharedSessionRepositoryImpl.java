package com.google.firebase.sessions;

import C0.InterfaceC0053j;
import I4.f;
import I4.k;
import K4.h;
import R4.p;
import R4.q;
import X2.AbstractC0323t;
import X2.E2;
import android.util.Log;
import b5.C0704a;
import c5.AbstractC0767v;
import c5.InterfaceC0765t;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.SessionsSettings;
import f5.l;
import java.util.Map;

/* loaded from: classes.dex */
public final class SharedSessionRepositoryImpl implements SharedSessionRepository {
    private final k backgroundDispatcher;
    private boolean isInForeground;
    public SessionData localSessionData;
    private boolean pendingForegroundCheck;
    private NotificationType previousNotificationType;
    private String previousSessionId;
    private final ProcessDataManager processDataManager;
    private final InterfaceC0053j sessionDataStore;
    private final SessionFirelogPublisher sessionFirelogPublisher;
    private final SessionGenerator sessionGenerator;
    private final SessionsSettings sessionsSettings;
    private final TimeProvider timeProvider;

    @K4.e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1", f = "SharedSessionRepository.kt", l = {96}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$1, reason: invalid class name */
    public static final class AnonymousClass1 extends h implements p {
        int label;

        @K4.e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1$1", f = "SharedSessionRepository.kt", l = {94}, m = "invokeSuspend")
        /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00011 extends h implements q {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ SharedSessionRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00011(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, f fVar) {
                super(3, fVar);
                this.this$0 = sharedSessionRepositoryImpl;
            }

            @Override // R4.q
            public final Object invoke(f5.f fVar, Throwable th, f fVar2) {
                C00011 c00011 = new C00011(this.this$0, fVar2);
                c00011.L$0 = fVar;
                c00011.L$1 = th;
                return c00011.invokeSuspend(F4.p.f1660a);
            }

            @Override // K4.a
            public final Object invokeSuspend(Object obj) {
                J4.a aVar = J4.a.f2168S;
                int i5 = this.label;
                if (i5 == 0) {
                    AbstractC0323t.b(obj);
                    f5.f fVar = (f5.f) this.L$0;
                    Throwable th = (Throwable) this.L$1;
                    SessionData sessionData = new SessionData(this.this$0.sessionGenerator.generateNewSession(null), (Time) null, (Map) null, 4, (kotlin.jvm.internal.f) null);
                    Log.d(FirebaseSessions.TAG, "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + sessionData.getSessionDetails().getSessionId());
                    this.L$0 = null;
                    this.label = 1;
                    if (fVar.emit(sessionData, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0323t.b(obj);
                }
                return F4.p.f1660a;
            }
        }

        public AnonymousClass1(f fVar) {
            super(2, fVar);
        }

        @Override // K4.a
        public final f create(Object obj, f fVar) {
            return SharedSessionRepositoryImpl.this.new AnonymousClass1(fVar);
        }

        @Override // R4.p
        public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
            return ((AnonymousClass1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
        }

        @Override // K4.a
        public final Object invokeSuspend(Object obj) {
            J4.a aVar = J4.a.f2168S;
            int i5 = this.label;
            if (i5 == 0) {
                AbstractC0323t.b(obj);
                l lVar = new l(1, SharedSessionRepositoryImpl.this.sessionDataStore.getData(), new C00011(SharedSessionRepositoryImpl.this, null));
                final SharedSessionRepositoryImpl sharedSessionRepositoryImpl = SharedSessionRepositoryImpl.this;
                f5.f fVar = new f5.f() { // from class: com.google.firebase.sessions.SharedSessionRepositoryImpl.1.2
                    @Override // f5.f
                    public final Object emit(SessionData sessionData, f fVar2) {
                        SharedSessionRepositoryImpl.this.setLocalSessionData$com_google_firebase_firebase_sessions(sessionData);
                        if (SharedSessionRepositoryImpl.this.pendingForegroundCheck) {
                            SharedSessionRepositoryImpl.this.pendingForegroundCheck = false;
                            SharedSessionRepositoryImpl.this.appForeground();
                        }
                        Object notifySubscribers = SharedSessionRepositoryImpl.this.notifySubscribers(sessionData.getSessionDetails().getSessionId(), NotificationType.GENERAL, fVar2);
                        return notifySubscribers == J4.a.f2168S ? notifySubscribers : F4.p.f1660a;
                    }
                };
                this.label = 1;
                if (lVar.collect(fVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0323t.b(obj);
            }
            return F4.p.f1660a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NotificationType {
        private static final /* synthetic */ L4.a $ENTRIES;
        private static final /* synthetic */ NotificationType[] $VALUES;
        public static final NotificationType GENERAL = new NotificationType("GENERAL", 0);
        public static final NotificationType FALLBACK = new NotificationType("FALLBACK", 1);

        private static final /* synthetic */ NotificationType[] $values() {
            return new NotificationType[]{GENERAL, FALLBACK};
        }

        static {
            NotificationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = E2.a($values);
        }

        private NotificationType(String str, int i5) {
        }

        public static L4.a getEntries() {
            return $ENTRIES;
        }

        public static NotificationType valueOf(String str) {
            return (NotificationType) Enum.valueOf(NotificationType.class, str);
        }

        public static NotificationType[] values() {
            return (NotificationType[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NotificationType.values().length];
            try {
                iArr[NotificationType.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationType.FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SharedSessionRepositoryImpl(SessionsSettings sessionsSettings, SessionGenerator sessionGenerator, SessionFirelogPublisher sessionFirelogPublisher, TimeProvider timeProvider, InterfaceC0053j sessionDataStore, ProcessDataManager processDataManager, @Background k backgroundDispatcher) {
        kotlin.jvm.internal.l.f(sessionsSettings, "sessionsSettings");
        kotlin.jvm.internal.l.f(sessionGenerator, "sessionGenerator");
        kotlin.jvm.internal.l.f(sessionFirelogPublisher, "sessionFirelogPublisher");
        kotlin.jvm.internal.l.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.l.f(sessionDataStore, "sessionDataStore");
        kotlin.jvm.internal.l.f(processDataManager, "processDataManager");
        kotlin.jvm.internal.l.f(backgroundDispatcher, "backgroundDispatcher");
        this.sessionsSettings = sessionsSettings;
        this.sessionGenerator = sessionGenerator;
        this.sessionFirelogPublisher = sessionFirelogPublisher;
        this.timeProvider = timeProvider;
        this.sessionDataStore = sessionDataStore;
        this.processDataManager = processDataManager;
        this.backgroundDispatcher = backgroundDispatcher;
        this.previousNotificationType = NotificationType.GENERAL;
        this.previousSessionId = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        AbstractC0767v.k(AbstractC0767v.a(backgroundDispatcher), new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isColdStart(SessionData sessionData) {
        Map<String, ProcessData> processDataMap = sessionData.getProcessDataMap();
        if (processDataMap == null) {
            Log.d(FirebaseSessions.TAG, "No process data map");
            return true;
        }
        boolean isColdStart = this.processDataManager.isColdStart(processDataMap);
        if (isColdStart) {
            Log.d(FirebaseSessions.TAG, "Cold app start detected");
        }
        return isColdStart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMyProcessStale(SessionData sessionData) {
        Map<String, ProcessData> processDataMap = sessionData.getProcessDataMap();
        if (processDataMap == null) {
            Log.d(FirebaseSessions.TAG, "No process data for " + this.processDataManager.getMyProcessName());
            return true;
        }
        boolean isMyProcessStale = this.processDataManager.isMyProcessStale(processDataMap);
        if (isMyProcessStale) {
            Log.d(FirebaseSessions.TAG, "Process " + this.processDataManager.getMyProcessName() + " is stale");
        }
        return isMyProcessStale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSessionExpired(SessionData sessionData) {
        Time backgroundTime = sessionData.getBackgroundTime();
        if (backgroundTime == null) {
            Log.d(FirebaseSessions.TAG, "Session " + sessionData.getSessionDetails().getSessionId() + " has not backgrounded yet");
            return false;
        }
        boolean z2 = C0704a.b(this.timeProvider.currentTime().m7minus5sfh64U(backgroundTime), this.sessionsSettings.m11getSessionRestartTimeoutUwyO8pc()) > 0;
        if (z2) {
            Log.d(FirebaseSessions.TAG, "Session " + sessionData.getSessionDetails().getSessionId() + " is expired");
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object notifySubscribers(java.lang.String r7, com.google.firebase.sessions.SharedSessionRepositoryImpl.NotificationType r8, I4.f r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.google.firebase.sessions.SharedSessionRepositoryImpl$notifySubscribers$1
            if (r0 == 0) goto L13
            r0 = r9
            com.google.firebase.sessions.SharedSessionRepositoryImpl$notifySubscribers$1 r0 = (com.google.firebase.sessions.SharedSessionRepositoryImpl$notifySubscribers$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.SharedSessionRepositoryImpl$notifySubscribers$1 r0 = new com.google.firebase.sessions.SharedSessionRepositoryImpl$notifySubscribers$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            J4.a r1 = J4.a.f2168S
            int r2 = r0.label
            F4.p r3 = F4.p.f1660a
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.google.firebase.sessions.SharedSessionRepositoryImpl$NotificationType r8 = (com.google.firebase.sessions.SharedSessionRepositoryImpl.NotificationType) r8
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            X2.AbstractC0323t.b(r9)
            goto L59
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            X2.AbstractC0323t.b(r9)
            r6.previousNotificationType = r8
            java.lang.String r9 = r6.previousSessionId
            boolean r9 = kotlin.jvm.internal.l.a(r9, r7)
            if (r9 == 0) goto L48
            return r3
        L48:
            r6.previousSessionId = r7
            com.google.firebase.sessions.api.FirebaseSessionsDependencies r9 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.INSTANCE
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r9 = r9.getRegisteredSubscribers$com_google_firebase_firebase_sessions(r0)
            if (r9 != r1) goto L59
            return r1
        L59:
            java.util.Map r9 = (java.util.Map) r9
            java.util.Collection r9 = r9.values()
            java.util.Iterator r9 = r9.iterator()
        L63:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r9.next()
            com.google.firebase.sessions.api.SessionSubscriber r0 = (com.google.firebase.sessions.api.SessionSubscriber) r0
            com.google.firebase.sessions.api.SessionSubscriber$SessionDetails r1 = new com.google.firebase.sessions.api.SessionSubscriber$SessionDetails
            r1.<init>(r7)
            r0.onSessionChanged(r1)
            int[] r1 = com.google.firebase.sessions.SharedSessionRepositoryImpl.WhenMappings.$EnumSwitchMapping$0
            int r2 = r8.ordinal()
            r1 = r1[r2]
            java.lang.String r2 = "Notified "
            if (r1 == r4) goto La5
            r5 = 2
            if (r1 != r5) goto L9f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            com.google.firebase.sessions.api.SessionSubscriber$Name r0 = r0.getSessionSubscriberName()
            r1.append(r0)
            java.lang.String r0 = " of new fallback session "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
            goto Lbd
        L9f:
            F4.f r7 = new F4.f
            r7.<init>()
            throw r7
        La5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            com.google.firebase.sessions.api.SessionSubscriber$Name r0 = r0.getSessionSubscriberName()
            r1.append(r0)
            java.lang.String r0 = " of new session "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
        Lbd:
            java.lang.String r1 = "FirebaseSessions"
            android.util.Log.d(r1, r0)
            goto L63
        Lc3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SharedSessionRepositoryImpl.notifySubscribers(java.lang.String, com.google.firebase.sessions.SharedSessionRepositoryImpl$NotificationType, I4.f):java.lang.Object");
    }

    @Override // com.google.firebase.sessions.SharedSessionRepository
    public void appBackground() {
        this.isInForeground = false;
        if (this.localSessionData == null) {
            Log.d(FirebaseSessions.TAG, "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d(FirebaseSessions.TAG, "App backgrounded on " + this.processDataManager.getMyProcessName());
        AbstractC0767v.k(AbstractC0767v.a(this.backgroundDispatcher), new SharedSessionRepositoryImpl$appBackground$1(this, null));
    }

    @Override // com.google.firebase.sessions.SharedSessionRepository
    public void appForeground() {
        this.isInForeground = true;
        if (this.localSessionData == null) {
            this.pendingForegroundCheck = true;
            Log.d(FirebaseSessions.TAG, "App foregrounded, but local SessionData not initialized");
            return;
        }
        SessionData localSessionData$com_google_firebase_firebase_sessions = getLocalSessionData$com_google_firebase_firebase_sessions();
        Log.d(FirebaseSessions.TAG, "App foregrounded on " + this.processDataManager.getMyProcessName());
        if (isSessionExpired(localSessionData$com_google_firebase_firebase_sessions) || isMyProcessStale(localSessionData$com_google_firebase_firebase_sessions)) {
            AbstractC0767v.k(AbstractC0767v.a(this.backgroundDispatcher), new SharedSessionRepositoryImpl$appForeground$1(this, localSessionData$com_google_firebase_firebase_sessions, null));
        }
    }

    public final SessionData getLocalSessionData$com_google_firebase_firebase_sessions() {
        SessionData sessionData = this.localSessionData;
        if (sessionData != null) {
            return sessionData;
        }
        kotlin.jvm.internal.l.k("localSessionData");
        throw null;
    }

    public final NotificationType getPreviousNotificationType$com_google_firebase_firebase_sessions() {
        return this.previousNotificationType;
    }

    @Override // com.google.firebase.sessions.SharedSessionRepository
    public boolean isInForeground() {
        return this.isInForeground;
    }

    public final void setLocalSessionData$com_google_firebase_firebase_sessions(SessionData sessionData) {
        kotlin.jvm.internal.l.f(sessionData, "<set-?>");
        this.localSessionData = sessionData;
    }

    public final void setPreviousNotificationType$com_google_firebase_firebase_sessions(NotificationType notificationType) {
        kotlin.jvm.internal.l.f(notificationType, "<set-?>");
        this.previousNotificationType = notificationType;
    }
}
