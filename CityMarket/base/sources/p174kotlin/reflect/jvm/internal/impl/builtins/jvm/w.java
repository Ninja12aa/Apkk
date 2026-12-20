package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Ad.c;
import java.io.InputStream;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.A;
import p046ce.AbstractC1504c;
import p046ce.C1506e;
import p046ce.C1514m;
import p046ce.C1517p;
import p046ce.InterfaceC1513l;
import p046ce.InterfaceC1515n;
import p046ce.InterfaceC1522v;
import p046ce.InterfaceC1523w;
import p046ce.y;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.v;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.checker.o;
import p394yd.B;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w extends AbstractC1504c {

    /* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull n storageManager, @NotNull v finder, @NotNull InterfaceC3385x moduleDescriptor, @NotNull B notFoundClasses, @NotNull Ad.a additionalClassPartsProvider, @NotNull c platformDependentDeclarationFilter, @NotNull InterfaceC1515n deserializationConfiguration, @NotNull o kotlinTypeChecker, @NotNull Yd.a samConversionResolver) {
        super(storageManager, finder, moduleDescriptor);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(deserializationConfiguration, "deserializationConfiguration");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        C1517p c1517p = new C1517p(this);
        p062de.a aVar = p062de.a.f26605q;
        C1506e c1506e = new C1506e(moduleDescriptor, notFoundClasses, aVar);
        A.a aVar2 = A.a.f16710a;
        InterfaceC1522v.a DO_NOTHING = InterfaceC1522v.f16842a;
        Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
        Gd.c.a aVar3 = Gd.c.a.f2466a;
        InterfaceC1523w.a aVar4 = InterfaceC1523w.a.f16843a;
        List listG = p.g(new p174kotlin.reflect.jvm.internal.impl.builtins.functions.a(storageManager, moduleDescriptor), new g(storageManager, moduleDescriptor, null, 4, null));
        InterfaceC1513l.f16799a.getClass();
        C1514m c1514m = new C1514m(storageManager, moduleDescriptor, deserializationConfiguration, c1517p, c1506e, this, aVar2, DO_NOTHING, aVar3, aVar4, listG, notFoundClasses, InterfaceC1513l.a.f16801b, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f16393a, kotlinTypeChecker, samConversionResolver, null, y.f16850a, 262144, null);
        Intrinsics.checkNotNullParameter(c1514m, "<set-?>");
        this.f16782d = c1514m;
    }

    @Override // p046ce.AbstractC1504c
    @Nullable
    public final p062de.c d(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        InputStream inputStreamB = this.f16780b.b(fqName);
        if (inputStreamB == null) {
            return null;
        }
        p062de.c.f26607m.getClass();
        return de.c.a.a(fqName, this.f16779a, this.f16781c, inputStreamB, false);
    }
}
