package com.google.firebase.sessions;

import I4.f;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import c5.InterfaceC0765t;
import java.util.Map;

@K4.e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1", f = "SharedSessionRepository.kt", l = {142, 193}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SharedSessionRepositoryImpl$appForeground$1 extends h implements p {
    final /* synthetic */ SessionData $sessionData;
    int label;
    final /* synthetic */ SharedSessionRepositoryImpl this$0;

    @K4.e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1", f = "SharedSessionRepository.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends h implements p {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SharedSessionRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, f fVar) {
            super(2, fVar);
            this.this$0 = sharedSessionRepositoryImpl;
        }

        @Override // K4.a
        public final f create(Object obj, f fVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, fVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // R4.p
        public final Object invoke(SessionData sessionData, f fVar) {
            return ((AnonymousClass1) create(sessionData, fVar)).invokeSuspend(F4.p.f1660a);
        }

        @Override // K4.a
        public final Object invokeSuspend(Object obj) {
            boolean isSessionExpired;
            boolean isColdStart;
            boolean isMyProcessStale;
            Map<String, ProcessData> processDataMap;
            ProcessDataManager processDataManager;
            SessionFirelogPublisher sessionFirelogPublisher;
            ProcessDataManager processDataManager2;
            ProcessDataManager processDataManager3;
            ProcessDataManager processDataManager4;
            J4.a aVar = J4.a.f2168S;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            SessionData sessionData = (SessionData) this.L$0;
            isSessionExpired = this.this$0.isSessionExpired(sessionData);
            isColdStart = this.this$0.isColdStart(sessionData);
            isMyProcessStale = this.this$0.isMyProcessStale(sessionData);
            if (isColdStart) {
                processDataManager4 = this.this$0.processDataManager;
                processDataMap = processDataManager4.generateProcessDataMap();
            } else if (isMyProcessStale) {
                processDataManager = this.this$0.processDataManager;
                processDataMap = processDataManager.updateProcessDataMap(sessionData.getProcessDataMap());
            } else {
                processDataMap = sessionData.getProcessDataMap();
            }
            SessionDetails sessionDetails = isColdStart ? null : sessionData.getSessionDetails();
            if (!isSessionExpired && !isColdStart) {
                if (!isMyProcessStale) {
                    return sessionData;
                }
                processDataManager3 = this.this$0.processDataManager;
                return SessionData.copy$default(sessionData, null, null, processDataManager3.updateProcessDataMap(processDataMap), 3, null);
            }
            SessionDetails generateNewSession = this.this$0.sessionGenerator.generateNewSession(sessionDetails);
            sessionFirelogPublisher = this.this$0.sessionFirelogPublisher;
            sessionFirelogPublisher.mayLogSession(generateNewSession);
            processDataManager2 = this.this$0.processDataManager;
            processDataManager2.onSessionGenerated();
            return sessionData.copy(generateNewSession, null, processDataMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedSessionRepositoryImpl$appForeground$1(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, SessionData sessionData, f fVar) {
        super(2, fVar);
        this.this$0 = sharedSessionRepositoryImpl;
        this.$sessionData = sessionData;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new SharedSessionRepositoryImpl$appForeground$1(this.this$0, this.$sessionData, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((SharedSessionRepositoryImpl$appForeground$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (r10.a(r0, r9) == r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
    
        if (r10.notifySubscribers(r0, r3, r9) == r1) goto L21;
     */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            J4.a r1 = J4.a.f2168S
            int r0 = r9.label
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto L19
            if (r0 != r2) goto L11
            X2.AbstractC0323t.b(r10)
            goto L95
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L19:
            X2.AbstractC0323t.b(r10)     // Catch: java.lang.Exception -> L1e
            goto L95
        L1e:
            r0 = move-exception
            r10 = r0
            goto L3b
        L21:
            X2.AbstractC0323t.b(r10)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0     // Catch: java.lang.Exception -> L1e
            C0.j r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$getSessionDataStore$p(r10)     // Catch: java.lang.Exception -> L1e
            com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1 r0 = new com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1     // Catch: java.lang.Exception -> L1e
            com.google.firebase.sessions.SharedSessionRepositoryImpl r4 = r9.this$0     // Catch: java.lang.Exception -> L1e
            r5 = 0
            r0.<init>(r4, r5)     // Catch: java.lang.Exception -> L1e
            r9.label = r3     // Catch: java.lang.Exception -> L1e
            java.lang.Object r10 = r10.a(r0, r9)     // Catch: java.lang.Exception -> L1e
            if (r10 != r1) goto L95
            goto L94
        L3b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "App foregrounded, failed to update data. Message: "
            r0.<init>(r3)
            java.lang.String r10 = r10.getMessage()
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            java.lang.String r0 = "FirebaseSessions"
            android.util.Log.d(r0, r10)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionData r0 = r9.$sessionData
            boolean r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$isSessionExpired(r10, r0)
            if (r10 == 0) goto L95
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionGenerator r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$getSessionGenerator$p(r10)
            com.google.firebase.sessions.SessionData r0 = r9.$sessionData
            com.google.firebase.sessions.SessionDetails r0 = r0.getSessionDetails()
            com.google.firebase.sessions.SessionDetails r4 = r10.generateNewSession(r0)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionData r3 = r9.$sessionData
            r7 = 4
            r8 = 0
            r5 = 0
            r6 = 0
            com.google.firebase.sessions.SessionData r0 = com.google.firebase.sessions.SessionData.copy$default(r3, r4, r5, r6, r7, r8)
            r10.setLocalSessionData$com_google_firebase_firebase_sessions(r0)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionFirelogPublisher r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$getSessionFirelogPublisher$p(r10)
            r10.mayLogSession(r4)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            java.lang.String r0 = r4.getSessionId()
            com.google.firebase.sessions.SharedSessionRepositoryImpl$NotificationType r3 = com.google.firebase.sessions.SharedSessionRepositoryImpl.NotificationType.FALLBACK
            r9.label = r2
            java.lang.Object r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$notifySubscribers(r10, r0, r3, r9)
            if (r10 != r1) goto L95
        L94:
            return r1
        L95:
            F4.p r10 = F4.p.f1660a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
