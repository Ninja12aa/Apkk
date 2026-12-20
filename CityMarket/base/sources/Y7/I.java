package Y7;

import android.util.Log;
import com.google.firebase.sessions.DataCollectionState;
import com.google.firebase.sessions.EventType;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: compiled from: SessionFirelogPublisher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000eB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"LY7/I;", "LY7/H;", "Ll7/f;", "firebaseApp", "LO7/e;", "firebaseInstallations", "Lb8/k;", "sessionSettings", "LY7/i;", "eventGDTLogger", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "<init>", "(Ll7/f;LO7/e;Lb8/k;LY7/i;Lkotlin/coroutines/CoroutineContext;)V", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I implements H {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f9926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f9927g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p183l7.f f9928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final O7.e f9929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p024b8.k f9930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final InterfaceC1287i f9931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f9932e;

    /* JADX INFO: compiled from: SessionFirelogPublisher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LY7/I$a;", "", "<init>", "()V", "", "randomValueForSampling", "D", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SessionFirelogPublisher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$mayLogSession$1", f = "SessionFirelogPublisher.kt", l = {70, 71, 77}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C1298u f9933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public I f9934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public G f9935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p183l7.f f9936d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public E f9937e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p024b8.k f9938f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9939g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ E f9941i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(E e10, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f9941i = e10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return I.this.new b(this.f9941i, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x007f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0080  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:30:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objA;
            C1298u c1298u;
            G g10;
            p183l7.f fVar;
            E e10;
            p024b8.k kVar;
            Object objB2;
            I i10;
            p024b8.k sessionsSettings;
            C1298u c1298u2;
            G g11;
            p183l7.f firebaseApp;
            E sessionDetails;
            SessionSubscriber sessionSubscriber;
            DataCollectionState dataCollectionState;
            SessionSubscriber sessionSubscriber2;
            DataCollectionState dataCollectionState2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f9939g;
            I i12 = I.this;
            if (i11 != 0) {
                if (i11 == 1) {
                    kotlin.q.b(obj);
                    objB = obj;
                } else if (i11 == 2) {
                    kotlin.q.b(obj);
                    objA = obj;
                    c1298u = (C1298u) objA;
                    g10 = G.f9924a;
                    fVar = i12.f9928a;
                    com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.f22443a;
                    this.f9933a = c1298u;
                    this.f9934b = i12;
                    this.f9935c = g10;
                    this.f9936d = fVar;
                    e10 = this.f9941i;
                    this.f9937e = e10;
                    kVar = i12.f9930c;
                    this.f9938f = kVar;
                    this.f9939g = 3;
                    objB2 = aVar.b(this);
                    if (objB2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i10 = i12;
                    sessionsSettings = kVar;
                    c1298u2 = c1298u;
                    g11 = g10;
                    firebaseApp = fVar;
                    sessionDetails = e10;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sessionsSettings = this.f9938f;
                    sessionDetails = this.f9937e;
                    p183l7.f fVar2 = this.f9936d;
                    G g12 = this.f9935c;
                    I i13 = this.f9934b;
                    C1298u c1298u3 = this.f9933a;
                    kotlin.q.b(obj);
                    i10 = i13;
                    c1298u2 = c1298u3;
                    g11 = g12;
                    firebaseApp = fVar2;
                    objB2 = obj;
                }
                Map subscribers = (Map) objB2;
                String firebaseInstallationId = c1298u2.f10080a;
                g11.getClass();
                Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
                Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
                Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
                Intrinsics.checkNotNullParameter(subscribers, "subscribers");
                Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
                String firebaseAuthenticationToken = c1298u2.f10081b;
                Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
                EventType eventType = EventType.SESSION_START;
                String str = sessionDetails.f9916a;
                sessionSubscriber = (SessionSubscriber) subscribers.get(SessionSubscriber.Name.PERFORMANCE);
                if (sessionSubscriber == null) {
                    dataCollectionState = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
                } else if (sessionSubscriber.a()) {
                    dataCollectionState = DataCollectionState.COLLECTION_ENABLED;
                } else {
                    dataCollectionState = DataCollectionState.COLLECTION_DISABLED;
                }
                sessionSubscriber2 = (SessionSubscriber) subscribers.get(SessionSubscriber.Name.CRASHLYTICS);
                if (sessionSubscriber2 == null) {
                    dataCollectionState2 = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
                } else if (sessionSubscriber2.a()) {
                    dataCollectionState2 = DataCollectionState.COLLECTION_ENABLED;
                } else {
                    dataCollectionState2 = DataCollectionState.COLLECTION_DISABLED;
                }
                C1285g c1285g = new C1285g(dataCollectionState, dataCollectionState2, sessionsSettings.a());
                F f10 = new F(eventType, new N(str, sessionDetails.f9917b, sessionDetails.f9918c, sessionDetails.f9919d, c1285g, firebaseInstallationId, firebaseAuthenticationToken), G.a(firebaseApp));
                int i14 = I.f9927g;
                i10.getClass();
                try {
                    i10.f9931d.a(f10);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e11) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e11);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            this.f9939g = 1;
            objB = I.b(i12, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (((Boolean) objB).booleanValue()) {
                C1298u.a aVar2 = C1298u.f10079c;
                O7.e eVar = i12.f9929b;
                this.f9939g = 2;
                objA = aVar2.a(eVar, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c1298u = (C1298u) objA;
                g10 = G.f9924a;
                fVar = i12.f9928a;
                com.google.firebase.sessions.api.a aVar3 = com.google.firebase.sessions.api.a.f22443a;
                this.f9933a = c1298u;
                this.f9934b = i12;
                this.f9935c = g10;
                this.f9936d = fVar;
                e10 = this.f9941i;
                this.f9937e = e10;
                kVar = i12.f9930c;
                this.f9938f = kVar;
                this.f9939g = 3;
                objB2 = aVar3.b(this);
                if (objB2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i12;
                sessionsSettings = kVar;
                c1298u2 = c1298u;
                g11 = g10;
                firebaseApp = fVar;
                sessionDetails = e10;
                Map subscribers2 = (Map) objB2;
                String firebaseInstallationId2 = c1298u2.f10080a;
                g11.getClass();
                Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
                Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
                Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
                Intrinsics.checkNotNullParameter(subscribers2, "subscribers");
                Intrinsics.checkNotNullParameter(firebaseInstallationId2, "firebaseInstallationId");
                String firebaseAuthenticationToken2 = c1298u2.f10081b;
                Intrinsics.checkNotNullParameter(firebaseAuthenticationToken2, "firebaseAuthenticationToken");
                EventType eventType2 = EventType.SESSION_START;
                String str2 = sessionDetails.f9916a;
                sessionSubscriber = (SessionSubscriber) subscribers2.get(SessionSubscriber.Name.PERFORMANCE);
                if (sessionSubscriber == null) {
                    dataCollectionState = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
                } else if (sessionSubscriber.a()) {
                    dataCollectionState = DataCollectionState.COLLECTION_ENABLED;
                } else {
                    dataCollectionState = DataCollectionState.COLLECTION_DISABLED;
                }
                sessionSubscriber2 = (SessionSubscriber) subscribers2.get(SessionSubscriber.Name.CRASHLYTICS);
                if (sessionSubscriber2 == null) {
                    dataCollectionState2 = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
                } else if (sessionSubscriber2.a()) {
                    dataCollectionState2 = DataCollectionState.COLLECTION_ENABLED;
                } else {
                    dataCollectionState2 = DataCollectionState.COLLECTION_DISABLED;
                }
                C1285g c1285g2 = new C1285g(dataCollectionState, dataCollectionState2, sessionsSettings.a());
                F f11 = new F(eventType2, new N(str2, sessionDetails.f9917b, sessionDetails.f9918c, sessionDetails.f9919d, c1285g2, firebaseInstallationId2, firebaseAuthenticationToken2), G.a(firebaseApp));
                int i15 = I.f9927g;
                i10.getClass();
                i10.f9931d.a(f11);
                Log.d("FirebaseSessions", "Successfully logged Session Start event.");
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
        f9926f = Math.random();
    }

    public I(@NotNull p183l7.f firebaseApp, @NotNull O7.e firebaseInstallations, @NotNull p024b8.k sessionSettings, @NotNull InterfaceC1287i eventGDTLogger, @p245p7.a @NotNull CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(firebaseInstallations, "firebaseInstallations");
        Intrinsics.checkNotNullParameter(sessionSettings, "sessionSettings");
        Intrinsics.checkNotNullParameter(eventGDTLogger, "eventGDTLogger");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f9928a = firebaseApp;
        this.f9929b = firebaseInstallations;
        this.f9930c = sessionSettings;
        this.f9931d = eventGDTLogger;
        this.f9932e = backgroundDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089 A[PHI: r7
      0x0089: PHI (r7v14 java.lang.Boolean) = (r7v11 java.lang.Boolean), (r7v13 java.lang.Boolean) binds: [B:33:0x0087, B:36:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(I i10, p077ed.c cVar) {
        J j10;
        Boolean boolA;
        i10.getClass();
        if (cVar instanceof J) {
            j10 = (J) cVar;
            int i11 = j10.f9944c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                j10.f9944c = i11 - Integer.MIN_VALUE;
            } else {
                j10 = new J(i10, cVar);
            }
        } else {
            j10 = new J(i10, cVar);
        }
        Object objB = j10.f9942a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = j10.f9944c;
        p024b8.k kVar = i10.f9930c;
        if (i12 != 0) {
            if (i12 == 1) {
                kotlin.q.b(objB);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(objB);
            }
            boolA = kVar.f16340a.a();
            if (!((boolA == null || (boolA = kVar.f16341b.a()) != null) ? boolA.booleanValue() : true)) {
                Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                return Boolean.FALSE;
            }
            if (f9926f <= kVar.a()) {
                return Boolean.TRUE;
            }
            Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
            return Boolean.FALSE;
        }
        kotlin.q.b(objB);
        com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.f22443a;
        j10.f9944c = 1;
        objB = aVar.b(j10);
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        Collection collectionValues = ((Map) objB).values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (!((SessionSubscriber) it.next()).a());
            j10.f9944c = 2;
            if (kVar.b(j10) == coroutineSingletons) {
                return coroutineSingletons;
            }
            boolA = kVar.f16340a.a();
            if (!((boolA == null || (boolA = kVar.f16341b.a()) != null) ? boolA.booleanValue() : true)) {
                Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                return Boolean.FALSE;
            }
            if (f9926f <= kVar.a()) {
                return Boolean.TRUE;
            }
            Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
            return Boolean.FALSE;
        }
        Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
        return Boolean.FALSE;
    }

    @Override // Y7.H
    public final void a(@NotNull E sessionDetails) {
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        C3279g.e(p316te.H.a(this.f9932e), null, null, new b(sessionDetails, null), 3);
    }
}
