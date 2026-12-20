package p062de;

import Pd.b;
import Wd.e;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import p046ce.AbstractC1520t;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC1520t implements p378xd.c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final a f26607m = new a(null);

    /* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003a  */
        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static c a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull n storageManager, @NotNull InterfaceC3385x module, @NotNull InputStream inputStream, boolean z10) {
            f fVar;
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            Intrinsics.checkNotNullParameter(inputStream, "<this>");
            try {
                Pd.a.f6049f.getClass();
                Pd.a aVarA = Pd.a.C0087a.a(inputStream);
                Pd.a ourVersion = Pd.a.f6050g;
                Intrinsics.checkNotNullParameter(ourVersion, "ourVersion");
                int i10 = aVarA.f6359c;
                int i11 = aVarA.f6358b;
                boolean z11 = true;
                if (i11 == 0) {
                    if (ourVersion.f6358b != 0 || i10 != ourVersion.f6359c) {
                        z11 = false;
                    }
                } else if (i11 != ourVersion.f6358b || i10 > ourVersion.f6359c) {
                    z11 = false;
                }
                if (z11) {
                    p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar2 = new p174kotlin.reflect.jvm.internal.impl.protobuf.f();
                    b.a(fVar2);
                    f.a aVar = f.f32175k;
                    aVar.getClass();
                    d dVarC = d.c(inputStream);
                    p pVar = (p) aVar.a(dVarC, fVar2);
                    try {
                        dVarC.a(0);
                        p174kotlin.reflect.jvm.internal.impl.protobuf.b.b(pVar);
                        fVar = (f) pVar;
                    } catch (j e10) {
                        e10.f32485a = pVar;
                        throw e10;
                    }
                } else {
                    fVar = null;
                }
                Pair pair = new Pair(fVar, aVarA);
                p156jd.c.a(inputStream, null);
                f fVar3 = (f) pair.f31174a;
                Pd.a aVar2 = (Pd.a) pair.f31175b;
                if (fVar3 != null) {
                    return new c(fqName, storageManager, module, fVar3, aVar2, z10, null);
                }
                throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + aVar2 + ". Please update Kotlin");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p156jd.c.a(inputStream, th);
                    throw th2;
                }
            }
        }
    }

    private c(p174kotlin.reflect.jvm.internal.impl.name.c cVar, n nVar, InterfaceC3385x interfaceC3385x, f fVar, Pd.a aVar, boolean z10) {
        super(cVar, nVar, interfaceC3385x, fVar, aVar, null);
    }

    public /* synthetic */ c(p174kotlin.reflect.jvm.internal.impl.name.c cVar, n nVar, InterfaceC3385x interfaceC3385x, f fVar, Pd.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, nVar, interfaceC3385x, fVar, aVar, z10);
    }

    @Override // Bd.K, Bd.AbstractC0547o
    @NotNull
    public final String toString() {
        return "builtins package fragment for " + this.f660e + " from " + e.j(this);
    }
}
