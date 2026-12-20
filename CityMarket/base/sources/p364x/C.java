package p364x;

import A.C0521f;
import C.j;
import D0.f;
import O.K;
import android.media.MediaCodec;
import android.util.Log;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.pipe.s;
import androidx.camera.core.UseCase;
import androidx.camera.core.h0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.d;
import androidx.camera.core.impl.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;
import p316te.H;
import p316te.X;

/* JADX INFO: compiled from: SessionConfigAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\tB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lx/C;", "", "", "Landroidx/camera/core/UseCase;", "useCases", "", "isPrimary", "<init>", "(Ljava/util/Collection;Z)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f37127h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Collection<UseCase> f37128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37134g;

    /* JADX INFO: compiled from: SessionConfigAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx/C$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static SessionConfig a(@NotNull UseCase useCase, boolean z10) {
            SessionConfig sessionConfig;
            String str;
            Intrinsics.checkNotNullParameter(useCase, "<this>");
            if (z10) {
                sessionConfig = useCase.f13583p;
                str = "getSessionConfig(...)";
            } else {
                sessionConfig = useCase.f13584q;
                str = "getSecondarySessionConfig(...)";
            }
            Intrinsics.checkNotNullExpressionValue(sessionConfig, str);
            return sessionConfig;
        }
    }

    /* JADX INFO: compiled from: SessionConfigAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "androidx.camera.camera2.adapter.SessionConfigAdapter$reportSurfaceInvalid$2", f = "SessionConfigAdapter.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SessionConfig f37135a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SessionConfig sessionConfig, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f37135a = sessionConfig;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(this.f37135a, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            SessionConfig.d dVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            SessionConfig sessionConfig = this.f37135a;
            if (sessionConfig != null && (dVar = sessionConfig.f13651f) != null) {
                dVar.a(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C(@NotNull Collection<? extends UseCase> useCases, boolean z10) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        this.f37128a = useCases;
        this.f37129b = z10;
        final int i10 = 0;
        this.f37130c = m.b(new Function0(this) { // from class: x.A

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C f37124b;

            {
                this.f37124b = this;
            }

            /* JADX WARN: Code duplicated, block: B:52:0x019e  */
            /* JADX WARN: Instruction removed from duplicated block: B:52:0x019e, please report this as an issue */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                C c10 = this.f37124b;
                switch (i10) {
                    case 0:
                        C.a aVar = C.f37127h;
                        ArrayList<SessionConfig> sessionConfigs = new ArrayList();
                        ArrayList useCaseConfigs = new ArrayList();
                        for (UseCase useCase : c10.f37128a) {
                            C.f37127h.getClass();
                            sessionConfigs.add(C.a.a(useCase, c10.f37129b));
                            v<?> vVar = useCase.f13575h;
                            Intrinsics.checkNotNullExpressionValue(vVar, "getCurrentConfig(...)");
                            useCaseConfigs.add(vVar);
                        }
                        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
                        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
                        if (!sessionConfigs.isEmpty()) {
                            Iterator it = sessionConfigs.iterator();
                            while (it.hasNext()) {
                                if (((SessionConfig) it.next()).f13652g.f13737c == 5) {
                                    String str = C1306c.f12063a;
                                    if (h0.e(6, "CXCP")) {
                                        Log.e(C1306c.f12063a, "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    return I.f();
                                }
                            }
                        }
                        LinkedHashMap streamUseCaseMap = new LinkedHashMap();
                        j.f904a.getClass();
                        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
                        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
                        Intrinsics.checkNotNullParameter(streamUseCaseMap, "streamUseCaseMap");
                        ArrayList arrayList = new ArrayList(useCaseConfigs);
                        for (SessionConfig sessionConfig : sessionConfigs) {
                            Config config = sessionConfig.f13652g.f13736b;
                            d dVar = j.f905b;
                            if (config.b(dVar) && sessionConfig.b().size() != 1) {
                                String str2 = C1306c.f12063a;
                                if (h0.e(6, "CXCP")) {
                                    Log.e(C1306c.f12063a, "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + sessionConfig.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                }
                            } else if (sessionConfig.f13652g.f13736b.b(dVar)) {
                                int i11 = 0;
                                for (SessionConfig sessionConfig2 : sessionConfigs) {
                                    if (((v) arrayList.get(i11)).D() == UseCaseConfigFactory.CaptureType.METERING_REPEATING) {
                                        List<K> listB = sessionConfig2.b();
                                        Intrinsics.checkNotNullExpressionValue(listB, "getSurfaces(...)");
                                        f.g("MeteringRepeating should contain a surface", !listB.isEmpty());
                                        streamUseCaseMap.put(sessionConfig2.b().get(0), 1L);
                                    } else if (sessionConfig2.f13652g.f13736b.b(dVar)) {
                                        List<K> listB2 = sessionConfig2.b();
                                        Intrinsics.checkNotNullExpressionValue(listB2, "getSurfaces(...)");
                                        if (!listB2.isEmpty()) {
                                            K k10 = sessionConfig2.b().get(0);
                                            Object objA = sessionConfig2.f13652g.f13736b.a(dVar);
                                            Intrinsics.c(objA);
                                            streamUseCaseMap.put(k10, objA);
                                        }
                                    }
                                    i11++;
                                }
                                String str3 = C1306c.f12063a;
                                if (h0.e(3, "CXCP")) {
                                    Log.d(C1306c.f12063a, "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + streamUseCaseMap);
                                }
                            }
                            return streamUseCaseMap;
                        }
                        String str4 = C1306c.f12063a;
                        if (h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + streamUseCaseMap);
                        }
                        return streamUseCaseMap;
                    default:
                        C.a aVar2 = C.f37127h;
                        if (!((SessionConfig.g) c10.f37132e.getValue()).c()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        SessionConfig sessionConfigB = ((SessionConfig.g) c10.f37132e.getValue()).b();
                        Intrinsics.checkNotNullExpressionValue(sessionConfigB, "build(...)");
                        return sessionConfigB;
                }
            }
        });
        this.f37131d = m.b(new Function0(this) { // from class: x.B

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C f37126b;

            {
                this.f37126b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                long j10;
                C c10 = this.f37126b;
                switch (i10) {
                    case 0:
                        Collection<UseCase> collection = c10.f37128a;
                        ArrayList<SessionConfig> sessionConfigs = new ArrayList(p174kotlin.collections.q.m(collection, 10));
                        for (UseCase useCase : collection) {
                            C.f37127h.getClass();
                            sessionConfigs.add(C.a.a(useCase, c10.f37129b));
                        }
                        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (SessionConfig sessionConfig : sessionConfigs) {
                            for (K k10 : sessionConfig.b()) {
                                androidx.camera.core.impl.i iVar = sessionConfig.f13652g;
                                Config config = iVar.f13736b;
                                d dVar = C1302a.f12032V;
                                if (config.b(dVar)) {
                                    Config config2 = iVar.f13736b;
                                    if (config2.a(dVar) != null) {
                                        Object objA = config2.a(dVar);
                                        Intrinsics.c(objA);
                                        linkedHashMap.put(k10, objA);
                                    }
                                }
                                if (Intrinsics.a(k10.f5303j, MediaCodec.class)) {
                                    s.g.f13395b.getClass();
                                    j10 = s.g.f13396c;
                                } else {
                                    s.g.f13395b.getClass();
                                    j10 = 0;
                                }
                                linkedHashMap.put(k10, Long.valueOf(j10));
                            }
                        }
                        return linkedHashMap;
                    default:
                        C.a aVar = C.f37127h;
                        if (!((SessionConfig.g) c10.f37132e.getValue()).c()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        SynchronizedLazyImpl synchronizedLazyImpl = c10.f37133f;
                        SessionConfig.f fVar = ((SessionConfig) synchronizedLazyImpl.getValue()).f13647b;
                        if (fVar != null) {
                            ArrayList arrayList = new ArrayList();
                            List<K> listB = ((SessionConfig) synchronizedLazyImpl.getValue()).b();
                            Intrinsics.checkNotNullExpressionValue(listB, "getSurfaces(...)");
                            arrayList.addAll(listB);
                            K kF = fVar.f();
                            Intrinsics.checkNotNullExpressionValue(kF, "getSurface(...)");
                            arrayList.add(kF);
                            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                            if (listUnmodifiableList != null) {
                                return listUnmodifiableList;
                            }
                        }
                        return ((SessionConfig) synchronizedLazyImpl.getValue()).b();
                }
            }
        });
        this.f37132e = m.b(new C0521f(this, 15));
        final int i11 = 1;
        this.f37133f = m.b(new Function0(this) { // from class: x.A

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C f37124b;

            {
                this.f37124b = this;
            }

            /* JADX WARN: Code duplicated, block: B:52:0x019e  */
            /* JADX WARN: Instruction removed from duplicated block: B:52:0x019e, please report this as an issue */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                C c10 = this.f37124b;
                switch (i11) {
                    case 0:
                        C.a aVar = C.f37127h;
                        ArrayList<SessionConfig> sessionConfigs = new ArrayList();
                        ArrayList useCaseConfigs = new ArrayList();
                        for (UseCase useCase : c10.f37128a) {
                            C.f37127h.getClass();
                            sessionConfigs.add(C.a.a(useCase, c10.f37129b));
                            v<?> vVar = useCase.f13575h;
                            Intrinsics.checkNotNullExpressionValue(vVar, "getCurrentConfig(...)");
                            useCaseConfigs.add(vVar);
                        }
                        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
                        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
                        if (!sessionConfigs.isEmpty()) {
                            Iterator it = sessionConfigs.iterator();
                            while (it.hasNext()) {
                                if (((SessionConfig) it.next()).f13652g.f13737c == 5) {
                                    String str = C1306c.f12063a;
                                    if (h0.e(6, "CXCP")) {
                                        Log.e(C1306c.f12063a, "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    return I.f();
                                }
                            }
                        }
                        LinkedHashMap streamUseCaseMap = new LinkedHashMap();
                        j.f904a.getClass();
                        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
                        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
                        Intrinsics.checkNotNullParameter(streamUseCaseMap, "streamUseCaseMap");
                        ArrayList arrayList = new ArrayList(useCaseConfigs);
                        for (SessionConfig sessionConfig : sessionConfigs) {
                            Config config = sessionConfig.f13652g.f13736b;
                            d dVar = j.f905b;
                            if (config.b(dVar) && sessionConfig.b().size() != 1) {
                                String str2 = C1306c.f12063a;
                                if (h0.e(6, "CXCP")) {
                                    Log.e(C1306c.f12063a, "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + sessionConfig.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                }
                            } else if (sessionConfig.f13652g.f13736b.b(dVar)) {
                                int i12 = 0;
                                for (SessionConfig sessionConfig2 : sessionConfigs) {
                                    if (((v) arrayList.get(i12)).D() == UseCaseConfigFactory.CaptureType.METERING_REPEATING) {
                                        List<K> listB = sessionConfig2.b();
                                        Intrinsics.checkNotNullExpressionValue(listB, "getSurfaces(...)");
                                        f.g("MeteringRepeating should contain a surface", !listB.isEmpty());
                                        streamUseCaseMap.put(sessionConfig2.b().get(0), 1L);
                                    } else if (sessionConfig2.f13652g.f13736b.b(dVar)) {
                                        List<K> listB2 = sessionConfig2.b();
                                        Intrinsics.checkNotNullExpressionValue(listB2, "getSurfaces(...)");
                                        if (!listB2.isEmpty()) {
                                            K k10 = sessionConfig2.b().get(0);
                                            Object objA = sessionConfig2.f13652g.f13736b.a(dVar);
                                            Intrinsics.c(objA);
                                            streamUseCaseMap.put(k10, objA);
                                        }
                                    }
                                    i12++;
                                }
                                String str4 = C1306c.f12063a;
                                if (h0.e(3, "CXCP")) {
                                    Log.d(C1306c.f12063a, "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + streamUseCaseMap);
                                }
                            }
                            return streamUseCaseMap;
                        }
                        String str5 = C1306c.f12063a;
                        if (h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + streamUseCaseMap);
                        }
                        return streamUseCaseMap;
                    default:
                        C.a aVar2 = C.f37127h;
                        if (!((SessionConfig.g) c10.f37132e.getValue()).c()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        SessionConfig sessionConfigB = ((SessionConfig.g) c10.f37132e.getValue()).b();
                        Intrinsics.checkNotNullExpressionValue(sessionConfigB, "build(...)");
                        return sessionConfigB;
                }
            }
        });
        this.f37134g = m.b(new Function0(this) { // from class: x.B

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C f37126b;

            {
                this.f37126b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                long j10;
                C c10 = this.f37126b;
                switch (i11) {
                    case 0:
                        Collection<UseCase> collection = c10.f37128a;
                        ArrayList<SessionConfig> sessionConfigs = new ArrayList(p174kotlin.collections.q.m(collection, 10));
                        for (UseCase useCase : collection) {
                            C.f37127h.getClass();
                            sessionConfigs.add(C.a.a(useCase, c10.f37129b));
                        }
                        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (SessionConfig sessionConfig : sessionConfigs) {
                            for (K k10 : sessionConfig.b()) {
                                androidx.camera.core.impl.i iVar = sessionConfig.f13652g;
                                Config config = iVar.f13736b;
                                d dVar = C1302a.f12032V;
                                if (config.b(dVar)) {
                                    Config config2 = iVar.f13736b;
                                    if (config2.a(dVar) != null) {
                                        Object objA = config2.a(dVar);
                                        Intrinsics.c(objA);
                                        linkedHashMap.put(k10, objA);
                                    }
                                }
                                if (Intrinsics.a(k10.f5303j, MediaCodec.class)) {
                                    s.g.f13395b.getClass();
                                    j10 = s.g.f13396c;
                                } else {
                                    s.g.f13395b.getClass();
                                    j10 = 0;
                                }
                                linkedHashMap.put(k10, Long.valueOf(j10));
                            }
                        }
                        return linkedHashMap;
                    default:
                        C.a aVar = C.f37127h;
                        if (!((SessionConfig.g) c10.f37132e.getValue()).c()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        SynchronizedLazyImpl synchronizedLazyImpl = c10.f37133f;
                        SessionConfig.f fVar = ((SessionConfig) synchronizedLazyImpl.getValue()).f13647b;
                        if (fVar != null) {
                            ArrayList arrayList = new ArrayList();
                            List<K> listB = ((SessionConfig) synchronizedLazyImpl.getValue()).b();
                            Intrinsics.checkNotNullExpressionValue(listB, "getSurfaces(...)");
                            arrayList.addAll(listB);
                            K kF = fVar.f();
                            Intrinsics.checkNotNullExpressionValue(kF, "getSurface(...)");
                            arrayList.add(kF);
                            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                            if (listUnmodifiableList != null) {
                                return listUnmodifiableList;
                            }
                        }
                        return ((SessionConfig) synchronizedLazyImpl.getValue()).b();
                }
            }
        });
    }

    public /* synthetic */ C(Collection collection, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(collection, (i10 & 2) != 0 ? true : z10);
    }

    public final void a(@NotNull K deferrableSurface) {
        Object next;
        Intrinsics.checkNotNullParameter(deferrableSurface, "deferrableSurface");
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Unavailable " + deferrableSurface + ", notify SessionConfig invalid");
        }
        Iterator<T> it = this.f37128a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                f37127h.getClass();
            }
        } while (!a.a((UseCase) next, this.f37129b).b().contains(deferrableSurface));
        UseCase useCase = (UseCase) next;
        SessionConfig sessionConfig = useCase != null ? useCase.f13583p : null;
        Ae.b bVar = X.f36277a;
        C3279g.e(H.a(p395ye.s.f38119a.d1()), null, null, new b(sessionConfig, null), 3);
    }
}
