package p174kotlin.reflect.jvm.internal.impl.types;

import Wd.e;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p220ne.k;
import p378xd.j;
import p378xd.p;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractClassTypeConstructor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3037b extends AbstractC3056n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3037b(@NotNull n nVar) {
        super(nVar);
        if (nVar != null) {
        } else {
            j(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public static /* synthetic */ void j(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3061t
    public final boolean b(@NotNull InterfaceC3366d second) {
        boolean z10;
        if (!(second instanceof InterfaceC3364b)) {
            return false;
        }
        InterfaceC3364b first = q();
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (!Intrinsics.a(first.getName(), second.getName())) {
            z10 = false;
            break;
        }
        InterfaceC3369g interfaceC3369gE = first.e();
        InterfaceC3369g interfaceC3369gE2 = second.e();
        while (true) {
            if (interfaceC3369gE != null && interfaceC3369gE2 != null) {
                if (!(interfaceC3369gE instanceof InterfaceC3385x)) {
                    if (!(interfaceC3369gE2 instanceof InterfaceC3385x)) {
                        if (interfaceC3369gE instanceof C) {
                            if (!(interfaceC3369gE2 instanceof C) || !Intrinsics.a(((C) interfaceC3369gE).d(), ((C) interfaceC3369gE2).d())) {
                                break;
                            }
                        } else if (!(interfaceC3369gE2 instanceof C) && Intrinsics.a(interfaceC3369gE.getName(), interfaceC3369gE2.getName())) {
                            interfaceC3369gE = interfaceC3369gE.e();
                            interfaceC3369gE2 = interfaceC3369gE2.e();
                        }
                    }
                    z10 = false;
                    break;
                }
                z10 = interfaceC3369gE2 instanceof InterfaceC3385x;
                break;
            }
            z10 = true;
            break;
        }
        return z10;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
    @Nullable
    public final P d() {
        InterfaceC3364b interfaceC3364bQ = q();
        if (interfaceC3364bQ == null) {
            j.a(107);
            throw null;
        }
        f fVar = j.f37423e;
        if (j.b(interfaceC3364bQ, p.a.f37490b) || j.b(interfaceC3364bQ, p.a.f37492c)) {
            return null;
        }
        return p().e();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
    @NotNull
    public final Collection<P> e(boolean z10) {
        InterfaceC3369g interfaceC3369gE = q().e();
        if (!(interfaceC3369gE instanceof InterfaceC3364b)) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList != null) {
                return listEmptyList;
            }
            j(3);
            throw null;
        }
        k kVar = new k();
        InterfaceC3364b interfaceC3364b = (InterfaceC3364b) interfaceC3369gE;
        kVar.add(interfaceC3364b.u());
        InterfaceC3364b interfaceC3364bV = interfaceC3364b.V();
        if (z10 && interfaceC3364bV != null) {
            kVar.add(interfaceC3364bV.u());
        }
        return kVar;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    /* JADX INFO: renamed from: k */
    public abstract InterfaceC3364b q();

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final j p() {
        j jVarE = e.e(q());
        if (jVarE != null) {
            return jVarE;
        }
        j(1);
        throw null;
    }
}
