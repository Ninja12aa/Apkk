package com.google.firebase.sessions;

import P0.InterfaceC0992l;
import Y7.B;
import Y7.C1299v;
import Y7.E;
import Y7.H;
import Y7.InterfaceC1300w;
import Y7.L;
import Y7.Q;
import Y7.T;
import Y7.U;
import android.util.Log;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p024b8.k;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.time.Duration;
import p174kotlin.time.DurationUnit;
import p203md.n;
import p316te.C3279g;
import p316te.G;
import p363we.C3334n;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: SharedSessionRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/google/firebase/sessions/SharedSessionRepositoryImpl;", "LY7/Q;", "Lb8/k;", "sessionsSettings", "LY7/L;", "sessionGenerator", "LY7/H;", "sessionFirelogPublisher", "LY7/U;", "timeProvider", "LP0/l;", "LY7/B;", "sessionDataStore", "LY7/w;", "processDataManager", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "<init>", "(Lb8/k;LY7/L;LY7/H;LY7/U;LP0/l;LY7/w;Lkotlin/coroutines/CoroutineContext;)V", "NotificationType", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedSessionRepositoryImpl implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f22409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final L f22410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final H f22411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final U f22412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final InterfaceC0992l<B> f22413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final InterfaceC1300w f22414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f22415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B f22416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public String f22419l;

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/firebase/sessions/SharedSessionRepositoryImpl$NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "GENERAL", "FALLBACK", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum NotificationType {
        GENERAL,
        FALLBACK;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<NotificationType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1", f = "SharedSessionRepository.kt", l = {96}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22420a;

        /* JADX INFO: renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lwe/f;", "LY7/B;", "", "it", "", "<anonymous>", "(Lwe/f;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1$1", f = "SharedSessionRepository.kt", l = {94}, m = "invokeSuspend", v = 1)
        public static final class C0276a extends i implements n<InterfaceC3326f<? super B>, Throwable, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22422a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ InterfaceC3326f f22423b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Throwable f22424c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ SharedSessionRepositoryImpl f22425d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0276a(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, p045cd.b<? super C0276a> bVar) {
                super(3, bVar);
                this.f22425d = sharedSessionRepositoryImpl;
            }

            @Override // p203md.n
            public final Object a(InterfaceC3326f<? super B> interfaceC3326f, Throwable th, p045cd.b<? super Unit> bVar) {
                C0276a c0276a = new C0276a(this.f22425d, bVar);
                c0276a.f22423b = interfaceC3326f;
                c0276a.f22424c = th;
                return c0276a.invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f22422a;
                if (i10 == 0) {
                    q.b(obj);
                    InterfaceC3326f interfaceC3326f = this.f22423b;
                    Throwable th = this.f22424c;
                    B b10 = new B(this.f22425d.f22410c.a(null), (T) null, (Map) null, 4, (DefaultConstructorMarker) null);
                    StringBuilder sb2 = new StringBuilder("Init session datastore failed with exception message: ");
                    sb2.append(th.getMessage());
                    sb2.append(". Emit fallback session ");
                    p246p8.a.l(b10.f9910a.f9916a, "FirebaseSessions", sb2);
                    this.f22423b = null;
                    this.f22422a = 1;
                    if (interfaceC3326f.emit(b10, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.f31176a;
            }
        }

        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b<T> implements InterfaceC3326f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SharedSessionRepositoryImpl f22426a;

            public b(SharedSessionRepositoryImpl sharedSessionRepositoryImpl) {
                this.f22426a = sharedSessionRepositoryImpl;
            }

            @Override // p363we.InterfaceC3326f
            public final Object emit(Object obj, p045cd.b bVar) {
                B b10 = (B) obj;
                SharedSessionRepositoryImpl sharedSessionRepositoryImpl = this.f22426a;
                sharedSessionRepositoryImpl.getClass();
                Intrinsics.checkNotNullParameter(b10, "<set-?>");
                sharedSessionRepositoryImpl.f22416i = b10;
                if (sharedSessionRepositoryImpl.f22418k) {
                    sharedSessionRepositoryImpl.f22418k = false;
                    sharedSessionRepositoryImpl.c();
                }
                Object objD = SharedSessionRepositoryImpl.d(sharedSessionRepositoryImpl, b10.f9910a.f9916a, NotificationType.GENERAL, bVar);
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f31176a;
            }
        }

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedSessionRepositoryImpl.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22420a;
            if (i10 == 0) {
                q.b(obj);
                SharedSessionRepositoryImpl sharedSessionRepositoryImpl = SharedSessionRepositoryImpl.this;
                C3334n c3334n = new C3334n(sharedSessionRepositoryImpl.f22413f.getData(), new C0276a(sharedSessionRepositoryImpl, null));
                b bVar = new b(sharedSessionRepositoryImpl);
                this.f22420a = 1;
                if (c3334n.collect(bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22427a;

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
            f22427a = iArr;
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1", f = "SharedSessionRepository.kt", l = {118}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22428a;

        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LY7/B;", "sessionData", "<anonymous>", "(LY7/B;)LY7/B;"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1$1", f = "SharedSessionRepository.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends i implements Function2<B, p045cd.b<? super B>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f22430a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SharedSessionRepositoryImpl f22431b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, p045cd.b<? super a> bVar) {
                super(2, bVar);
                this.f22431b = sharedSessionRepositoryImpl;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                a aVar = new a(this.f22431b, bVar);
                aVar.f22430a = obj;
                return aVar;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(B b10, p045cd.b<? super B> bVar) {
                return ((a) create(b10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                q.b(obj);
                return B.a((B) this.f22430a, null, this.f22431b.f22412e.a(), null, 5);
            }
        }

        public c(p045cd.b<? super c> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedSessionRepositoryImpl.this.new c(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22428a;
            SharedSessionRepositoryImpl sharedSessionRepositoryImpl = SharedSessionRepositoryImpl.this;
            try {
                if (i10 == 0) {
                    q.b(obj);
                    InterfaceC0992l<B> interfaceC0992l = sharedSessionRepositoryImpl.f22413f;
                    a aVar = new a(sharedSessionRepositoryImpl, null);
                    this.f22428a = 1;
                    if (interfaceC0992l.a(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
            } catch (Exception e10) {
                Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e10.getMessage());
                B b10 = sharedSessionRepositoryImpl.f22416i;
                if (b10 == null) {
                    Intrinsics.l("localSessionData");
                    throw null;
                }
                B bA = B.a(b10, null, sharedSessionRepositoryImpl.f22412e.a(), null, 5);
                Intrinsics.checkNotNullParameter(bA, "<set-?>");
                sharedSessionRepositoryImpl.f22416i = bA;
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SharedSessionRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1", f = "SharedSessionRepository.kt", l = {142, 193}, m = "invokeSuspend", v = 1)
    public static final class d extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22432a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B f22434c;

        /* JADX INFO: compiled from: SharedSessionRepository.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LY7/B;", "currentSessionData", "<anonymous>", "(LY7/B;)LY7/B;"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1", f = "SharedSessionRepository.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends i implements Function2<B, p045cd.b<? super B>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f22435a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SharedSessionRepositoryImpl f22436b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, p045cd.b<? super a> bVar) {
                super(2, bVar);
                this.f22436b = sharedSessionRepositoryImpl;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                a aVar = new a(this.f22436b, bVar);
                aVar.f22435a = obj;
                return aVar;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(B b10, p045cd.b<? super B> bVar) {
                return ((a) create(b10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                boolean zB;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                q.b(obj);
                B b10 = (B) this.f22435a;
                SharedSessionRepositoryImpl sharedSessionRepositoryImpl = this.f22436b;
                boolean zF = sharedSessionRepositoryImpl.f(b10);
                InterfaceC1300w interfaceC1300w = sharedSessionRepositoryImpl.f22414g;
                Map<String, C1299v> mapF = b10.f9912c;
                if (mapF != null) {
                    zB = interfaceC1300w.b(mapF);
                    if (zB) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    zB = true;
                }
                boolean zE = sharedSessionRepositoryImpl.e(b10);
                if (zB) {
                    mapF = interfaceC1300w.e();
                } else if (zE) {
                    mapF = interfaceC1300w.f(mapF);
                }
                E e10 = zB ? null : b10.f9910a;
                if (!zF && !zB) {
                    return zE ? B.a(b10, null, null, interfaceC1300w.f(mapF), 3) : b10;
                }
                E sessionDetails = sharedSessionRepositoryImpl.f22410c.a(e10);
                sharedSessionRepositoryImpl.f22411d.a(sessionDetails);
                interfaceC1300w.a();
                Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
                return new B(sessionDetails, null, mapF);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(B b10, p045cd.b<? super d> bVar) {
            super(2, bVar);
            this.f22434c = b10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedSessionRepositoryImpl.this.new d(this.f22434c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((d) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22432a;
            SharedSessionRepositoryImpl sharedSessionRepositoryImpl = SharedSessionRepositoryImpl.this;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        q.b(obj);
                    }
                    return Unit.f31176a;
                }
                q.b(obj);
                InterfaceC0992l<B> interfaceC0992l = sharedSessionRepositoryImpl.f22413f;
                a aVar = new a(sharedSessionRepositoryImpl, null);
                this.f22432a = 1;
                if (interfaceC0992l.a(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Exception e10) {
                Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e10.getMessage());
                B b10 = this.f22434c;
                if (sharedSessionRepositoryImpl.f(b10)) {
                    E eA = sharedSessionRepositoryImpl.f22410c.a(b10.f9910a);
                    B bA = B.a(b10, eA, null, null, 4);
                    Intrinsics.checkNotNullParameter(bA, "<set-?>");
                    sharedSessionRepositoryImpl.f22416i = bA;
                    sharedSessionRepositoryImpl.f22411d.a(eA);
                    NotificationType notificationType = NotificationType.FALLBACK;
                    this.f22432a = 2;
                    if (SharedSessionRepositoryImpl.d(sharedSessionRepositoryImpl, eA.f9916a, notificationType, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f31176a;
        }
    }

    public SharedSessionRepositoryImpl(@NotNull k sessionsSettings, @NotNull L sessionGenerator, @NotNull H sessionFirelogPublisher, @NotNull U timeProvider, @NotNull InterfaceC0992l<B> sessionDataStore, @NotNull InterfaceC1300w processDataManager, @p245p7.a @NotNull CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
        Intrinsics.checkNotNullParameter(sessionGenerator, "sessionGenerator");
        Intrinsics.checkNotNullParameter(sessionFirelogPublisher, "sessionFirelogPublisher");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(sessionDataStore, "sessionDataStore");
        Intrinsics.checkNotNullParameter(processDataManager, "processDataManager");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f22409b = sessionsSettings;
        this.f22410c = sessionGenerator;
        this.f22411d = sessionFirelogPublisher;
        this.f22412e = timeProvider;
        this.f22413f = sessionDataStore;
        this.f22414g = processDataManager;
        this.f22415h = backgroundDispatcher;
        NotificationType notificationType = NotificationType.GENERAL;
        this.f22419l = "";
        C3279g.e(p316te.H.a(backgroundDispatcher), null, null, new a(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, String str, NotificationType notificationType, p045cd.b bVar) {
        com.google.firebase.sessions.a aVar;
        String str2;
        sharedSessionRepositoryImpl.getClass();
        if (bVar instanceof com.google.firebase.sessions.a) {
            aVar = (com.google.firebase.sessions.a) bVar;
            int i10 = aVar.f22441e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f22441e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new com.google.firebase.sessions.a(sharedSessionRepositoryImpl, bVar);
            }
        } else {
            aVar = new com.google.firebase.sessions.a(sharedSessionRepositoryImpl, bVar);
        }
        Object objB = aVar.f22439c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f22441e;
        if (i11 == 0) {
            q.b(objB);
            if (Intrinsics.a(sharedSessionRepositoryImpl.f22419l, str)) {
                return Unit.f31176a;
            }
            sharedSessionRepositoryImpl.f22419l = str;
            com.google.firebase.sessions.api.a aVar2 = com.google.firebase.sessions.api.a.f22443a;
            aVar.f22437a = str;
            aVar.f22438b = notificationType;
            aVar.f22441e = 1;
            objB = aVar2.b(aVar);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            notificationType = aVar.f22438b;
            str = aVar.f22437a;
            q.b(objB);
        }
        for (SessionSubscriber sessionSubscriber : ((Map) objB).values()) {
            sessionSubscriber.c(new SessionSubscriber.a(str));
            int i12 = b.f22427a[notificationType.ordinal()];
            if (i12 == 1) {
                str2 = "Notified " + sessionSubscriber.b() + " of new session " + str;
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str2 = "Notified " + sessionSubscriber.b() + " of new fallback session " + str;
            }
            Log.d("FirebaseSessions", str2);
        }
        return Unit.f31176a;
    }

    @Override // Y7.Q
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF22417j() {
        return this.f22417j;
    }

    @Override // Y7.Q
    public final void b() {
        this.f22417j = false;
        if (this.f22416i == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f22414g.c());
        C3279g.e(p316te.H.a(this.f22415h), null, null, new c(null), 3);
    }

    @Override // Y7.Q
    public final void c() {
        this.f22417j = true;
        B b10 = this.f22416i;
        if (b10 == null) {
            this.f22418k = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else {
            if (b10 == null) {
                Intrinsics.l("localSessionData");
                throw null;
            }
            Log.d("FirebaseSessions", "App foregrounded on " + this.f22414g.c());
            if (f(b10) || e(b10)) {
                C3279g.e(p316te.H.a(this.f22415h), null, null, new d(b10, null), 3);
            }
        }
    }

    public final boolean e(B b10) {
        Map<String, C1299v> map = b10.f9912c;
        InterfaceC1300w interfaceC1300w = this.f22414g;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + interfaceC1300w.c());
            return true;
        }
        boolean zD = interfaceC1300w.d(map);
        if (zD) {
            Log.d("FirebaseSessions", "Process " + interfaceC1300w.c() + " is stale");
        }
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    public final boolean f(B b10) {
        Duration durationB;
        long jE;
        T time = b10.f9911b;
        E e10 = b10.f9910a;
        if (time == null) {
            Log.d("FirebaseSessions", "Session " + e10.f9916a + " has not backgrounded yet");
            return false;
        }
        T tA = this.f22412e.a();
        Intrinsics.checkNotNullParameter(time, "time");
        Duration.a aVar = Duration.f32970b;
        long jF = p174kotlin.time.b.f(tA.f9973a - time.f9973a, DurationUnit.MILLISECONDS);
        k kVar = this.f22409b;
        Duration durationB2 = kVar.f16340a.b();
        if (durationB2 != null) {
            jE = durationB2.f32974a;
            if (jE <= 0 || Duration.k(jE)) {
                durationB = kVar.f16341b.b();
                if (durationB != null) {
                    jE = durationB.f32974a;
                    if (jE > 0 || Duration.k(jE)) {
                        jE = p174kotlin.time.b.e(30, DurationUnit.MINUTES);
                    }
                } else {
                    jE = p174kotlin.time.b.e(30, DurationUnit.MINUTES);
                }
            }
        } else {
            durationB = kVar.f16341b.b();
            if (durationB != null) {
                jE = durationB.f32974a;
                if (jE > 0) {
                    jE = p174kotlin.time.b.e(30, DurationUnit.MINUTES);
                } else {
                    jE = p174kotlin.time.b.e(30, DurationUnit.MINUTES);
                }
            } else {
                jE = p174kotlin.time.b.e(30, DurationUnit.MINUTES);
            }
        }
        boolean z10 = Duration.f(jF, jE) > 0;
        if (z10) {
            Log.d("FirebaseSessions", "Session " + e10.f9916a + " is expired");
        }
        return z10;
    }
}
