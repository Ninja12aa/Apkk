package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Gd.c;
import Id.j;
import Rd.h;
import Yd.b;
import org.jetbrains.annotations.NotNull;
import p046ce.A;
import p046ce.C1514m;
import p046ce.InterfaceC1513l;
import p046ce.InterfaceC1515n;
import p046ce.InterfaceC1522v;
import p046ce.y;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.checker.o;
import p394yd.B;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f31801b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1514m f31802a;

    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
        public static final class C0398a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final m f31803a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public final p f31804b;

            public C0398a(@NotNull m deserializationComponentsForJava, @NotNull p deserializedDescriptorResolver) {
                Intrinsics.checkNotNullParameter(deserializationComponentsForJava, "deserializationComponentsForJava");
                Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f31803a = deserializationComponentsForJava;
                this.f31804b = deserializedDescriptorResolver;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public m(@NotNull n storageManager, @NotNull InterfaceC3385x moduleDescriptor, @NotNull InterfaceC1515n configuration, @NotNull q classDataFinder, @NotNull j annotationAndConstantLoader, @NotNull j packageFragmentProvider, @NotNull B notFoundClasses, @NotNull InterfaceC1522v errorReporter, @NotNull c lookupTracker, @NotNull InterfaceC1513l contractDeserializer, @NotNull o kotlinTypeChecker, @NotNull p109ge.a typeAttributeTranslators) {
        Ad.c cVarK;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        p378xd.j jVarP = moduleDescriptor.p();
        JvmBuiltIns jvmBuiltIns = jVarP instanceof JvmBuiltIns ? (JvmBuiltIns) jVarP : null;
        A.a aVar = A.a.f16710a;
        r rVar = r.f31814a;
        EmptyList emptyList = EmptyList.f31207a;
        Ad.a aVarK = (jvmBuiltIns == null || (aVarK = jvmBuiltIns.K()) == null) ? Ad.a.C0007a.f182a : aVarK;
        Ad.c cVar = (jvmBuiltIns == null || (cVarK = jvmBuiltIns.K()) == null) ? Ad.c.b.f184a : cVarK;
        h.f6633a.getClass();
        this.f31802a = new C1514m(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, aVar, errorReporter, lookupTracker, rVar, emptyList, notFoundClasses, contractDeserializer, aVarK, cVar, h.f6634b, kotlinTypeChecker, new b(storageManager, emptyList), typeAttributeTranslators.f28566a, y.f16850a);
    }
}
