package com.google.firebase.sessions;

import C0.InterfaceC0053j;
import I4.f;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import android.util.Log;
import c5.InterfaceC0765t;

@K4.e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1", f = "SharedSessionRepository.kt", l = {118}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SharedSessionRepositoryImpl$appBackground$1 extends h implements p {
    int label;
    final /* synthetic */ SharedSessionRepositoryImpl this$0;

    @K4.e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1$1", f = "SharedSessionRepository.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1$1, reason: invalid class name */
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
            TimeProvider timeProvider;
            J4.a aVar = J4.a.f2168S;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            SessionData sessionData = (SessionData) this.L$0;
            timeProvider = this.this$0.timeProvider;
            return SessionData.copy$default(sessionData, null, timeProvider.currentTime(), null, 5, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedSessionRepositoryImpl$appBackground$1(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, f fVar) {
        super(2, fVar);
        this.this$0 = sharedSessionRepositoryImpl;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new SharedSessionRepositoryImpl$appBackground$1(this.this$0, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((SharedSessionRepositoryImpl$appBackground$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        TimeProvider timeProvider;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.label;
        try {
            if (i5 == 0) {
                AbstractC0323t.b(obj);
                InterfaceC0053j interfaceC0053j = this.this$0.sessionDataStore;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (interfaceC0053j.a(anonymousClass1, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0323t.b(obj);
            }
        } catch (Exception e6) {
            Log.d(FirebaseSessions.TAG, "App backgrounded, failed to update data. Message: " + e6.getMessage());
            SharedSessionRepositoryImpl sharedSessionRepositoryImpl = this.this$0;
            SessionData localSessionData$com_google_firebase_firebase_sessions = sharedSessionRepositoryImpl.getLocalSessionData$com_google_firebase_firebase_sessions();
            timeProvider = this.this$0.timeProvider;
            sharedSessionRepositoryImpl.setLocalSessionData$com_google_firebase_firebase_sessions(SessionData.copy$default(localSessionData$com_google_firebase_firebase_sessions, null, timeProvider.currentTime(), null, 5, null));
        }
        return F4.p.f1660a;
    }
}
