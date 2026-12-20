package p046ce;

import Ad.a;
import Ad.b;
import Qd.h;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.u;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.C3063v;
import p174kotlin.reflect.jvm.internal.impl.types.checker.o;
import p174kotlin.reflect.jvm.internal.impl.types.n0;
import p394yd.B;
import p394yd.C;
import p394yd.D;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;
import p409zd.c;

/* JADX INFO: renamed from: ce.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1514m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final n f16802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f16803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC1515n f16804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final InterfaceC1510i f16805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final InterfaceC1505d<c, g<?>> f16806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final D f16807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final A f16808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final InterfaceC1522v f16809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Gd.c f16810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final InterfaceC1523w f16811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final Iterable<b> f16812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final B f16813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final InterfaceC1513l f16814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final a f16815n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final Ad.c f16816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final f f16817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final o f16818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final List<n0> f16819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final InterfaceC1521u f16820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final C1512k f16821t;

    /* JADX WARN: Multi-variable type inference failed */
    public C1514m(@NotNull n storageManager, @NotNull InterfaceC3385x moduleDescriptor, @NotNull InterfaceC1515n configuration, @NotNull InterfaceC1510i classDataFinder, @NotNull InterfaceC1505d<? extends c, ? extends g<?>> annotationAndConstantLoader, @NotNull D packageFragmentProvider, @NotNull A localClassifierTypeSettings, @NotNull InterfaceC1522v errorReporter, @NotNull Gd.c lookupTracker, @NotNull InterfaceC1523w flexibleTypeDeserializer, @NotNull Iterable<? extends b> fictitiousClassDescriptorFactories, @NotNull B notFoundClasses, @NotNull InterfaceC1513l contractDeserializer, @NotNull a additionalClassPartsProvider, @NotNull Ad.c platformDependentDeclarationFilter, @NotNull f extensionRegistryLite, @NotNull o kotlinTypeChecker, @NotNull Yd.a samConversionResolver, @NotNull List<? extends n0> typeAttributeTranslators, @NotNull InterfaceC1521u enumEntriesDeserializationSupport) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics.checkNotNullParameter(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        Intrinsics.checkNotNullParameter(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f16802a = storageManager;
        this.f16803b = moduleDescriptor;
        this.f16804c = configuration;
        this.f16805d = classDataFinder;
        this.f16806e = annotationAndConstantLoader;
        this.f16807f = packageFragmentProvider;
        this.f16808g = localClassifierTypeSettings;
        this.f16809h = errorReporter;
        this.f16810i = lookupTracker;
        this.f16811j = flexibleTypeDeserializer;
        this.f16812k = fictitiousClassDescriptorFactories;
        this.f16813l = notFoundClasses;
        this.f16814m = contractDeserializer;
        this.f16815n = additionalClassPartsProvider;
        this.f16816o = platformDependentDeclarationFilter;
        this.f16817p = extensionRegistryLite;
        this.f16818q = kotlinTypeChecker;
        this.f16819r = typeAttributeTranslators;
        this.f16820s = enumEntriesDeserializationSupport;
        this.f16821t = new C1512k(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1514m(n nVar, InterfaceC3385x interfaceC3385x, InterfaceC1515n interfaceC1515n, InterfaceC1510i interfaceC1510i, InterfaceC1505d interfaceC1505d, D d10, A a10, InterfaceC1522v interfaceC1522v, Gd.c cVar, InterfaceC1523w interfaceC1523w, Iterable iterable, B b10, InterfaceC1513l interfaceC1513l, a aVar, Ad.c cVar2, f fVar, o oVar, Yd.a aVar2, List list, InterfaceC1521u interfaceC1521u, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        o oVar2;
        a aVar3 = (i10 & Segment.SIZE) != 0 ? a.C0007a.f182a : aVar;
        Ad.c cVar3 = (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? Ad.c.a.f183a : cVar2;
        if ((65536 & i10) != 0) {
            o.f32774b.getClass();
            oVar2 = o.a.f32776b;
        } else {
            oVar2 = oVar;
        }
        this(nVar, interfaceC3385x, interfaceC1515n, interfaceC1510i, interfaceC1505d, d10, a10, interfaceC1522v, cVar, interfaceC1523w, iterable, b10, interfaceC1513l, aVar3, cVar3, fVar, oVar2, aVar2, (262144 & i10) != 0 ? C2979o.c(C3063v.f32841a) : list, (i10 & 524288) != 0 ? InterfaceC1521u.a.f16841a : interfaceC1521u);
    }

    @NotNull
    public final C1516o a(@NotNull C descriptor, @NotNull Qd.c nameResolver, @NotNull Qd.g typeTable, @NotNull h versionRequirementTable, @NotNull Qd.a metadataVersion, @Nullable u uVar) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new C1516o(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, uVar, null, EmptyList.f31207a);
    }

    @Nullable
    public final InterfaceC3364b b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        C1512k.b bVar = C1512k.f16793c;
        return this.f16821t.a(classId, null);
    }
}
