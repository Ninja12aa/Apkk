package Y7;

import android.app.Application;
import android.content.Context;
import android.util.Log;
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

/* JADX INFO: renamed from: Y7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FirebaseSessions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\fB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"LY7/l;", "", "Ll7/f;", "firebaseApp", "Lb8/k;", "settings", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "LY7/O;", "sessionsActivityLifecycleCallbacks", "<init>", "(Ll7/f;Lb8/k;Lkotlin/coroutines/CoroutineContext;LY7/O;)V", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1290l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p183l7.f f10056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p024b8.k f10057b;

    /* JADX INFO: renamed from: Y7.l$a */
    /* JADX INFO: compiled from: FirebaseSessions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "com.google.firebase.sessions.FirebaseSessions$1", f = "FirebaseSessions.kt", l = {51, 55}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10058a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O f10060c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(O o10, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f10060c = o10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1290l.this.new a(this.f10060c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x006f  */
        /* JADX WARN: Code duplicated, block: B:29:0x0074  */
        /* JADX WARN: Code duplicated, block: B:31:0x007c  */
        /* JADX WARN: Code duplicated, block: B:33:0x0082  */
        /* JADX WARN: Code duplicated, block: B:34:0x008e  */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            p024b8.k kVar;
            Boolean boolA;
            Boolean boolA2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f10058a;
            boolean zBooleanValue = true;
            C1290l c1290l = C1290l.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                kVar = c1290l.f10057b;
                boolA = kVar.f16340a.a();
                if (boolA != null) {
                    zBooleanValue = boolA.booleanValue();
                } else {
                    boolA2 = kVar.f16341b.a();
                    if (boolA2 != null) {
                        zBooleanValue = boolA2.booleanValue();
                    }
                }
                if (zBooleanValue) {
                    final O o10 = this.f10060c;
                    p183l7.g gVar = new p183l7.g() { // from class: Y7.k
                        @Override // p183l7.g
                        public final void a() {
                            Log.w("FirebaseSessions", "FirebaseApp instance deleted. Sessions library will stop collecting data.");
                            o10.f9962b = false;
                        }
                    };
                    p183l7.f fVar = c1290l.f10056a;
                    fVar.a();
                    fVar.f33078j.add(gVar);
                    Unit unit = Unit.f31176a;
                } else {
                    new Integer(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.f22443a;
            this.f10058a = 1;
            obj = aVar.b(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            Collection collectionValues = ((Map) obj).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((SessionSubscriber) it.next()).a()) {
                            p024b8.k kVar2 = c1290l.f10057b;
                            this.f10058a = 2;
                            if (kVar2.b(this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            kVar = c1290l.f10057b;
                            boolA = kVar.f16340a.a();
                            if (boolA != null) {
                                zBooleanValue = boolA.booleanValue();
                            } else {
                                boolA2 = kVar.f16341b.a();
                                if (boolA2 != null) {
                                    zBooleanValue = boolA2.booleanValue();
                                }
                            }
                            if (zBooleanValue) {
                                new Integer(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                            } else {
                                final O o11 = this.f10060c;
                                p183l7.g gVar2 = new p183l7.g() { // from class: Y7.k
                                    @Override // p183l7.g
                                    public final void a() {
                                        Log.w("FirebaseSessions", "FirebaseApp instance deleted. Sessions library will stop collecting data.");
                                        o11.f9962b = false;
                                    }
                                };
                                p183l7.f fVar2 = c1290l.f10056a;
                                fVar2.a();
                                fVar2.f33078j.add(gVar2);
                                Unit unit2 = Unit.f31176a;
                            }
                            return Unit.f31176a;
                        }
                    }
                }
            }
            new Integer(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: Y7.l$b */
    /* JADX INFO: compiled from: FirebaseSessions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LY7/l$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
    }

    public C1290l(@NotNull p183l7.f firebaseApp, @NotNull p024b8.k settings, @p245p7.a @NotNull CoroutineContext backgroundDispatcher, @NotNull O sessionsActivityLifecycleCallbacks) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(sessionsActivityLifecycleCallbacks, "sessionsActivityLifecycleCallbacks");
        this.f10056a = firebaseApp;
        this.f10057b = settings;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 4.0.1.");
        firebaseApp.a();
        Context applicationContext = firebaseApp.f33069a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(sessionsActivityLifecycleCallbacks);
            C3279g.e(p316te.H.a(backgroundDispatcher), null, null, new a(sessionsActivityLifecycleCallbacks, null), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
