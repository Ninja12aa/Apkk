package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p394yd.InterfaceC3369g;

/* JADX INFO: renamed from: Bd.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractLazyTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0535c extends AbstractC0541i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0535c(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar, @NotNull InterfaceC3369g interfaceC3369g, @NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Variance variance, boolean z10, int i10, @NotNull p394yd.T t10, @NotNull p394yd.W w10) {
        super(nVar, interfaceC3369g, gVar, fVar, variance, z10, i10, t10, w10);
        if (nVar == null) {
            H(0);
            throw null;
        }
        if (interfaceC3369g == null) {
            H(1);
            throw null;
        }
        if (gVar == null) {
            H(2);
            throw null;
        }
        if (fVar == null) {
            H(3);
            throw null;
        }
        if (variance == null) {
            H(4);
            throw null;
        }
        if (t10 == null) {
            H(5);
            throw null;
        }
        if (w10 != null) {
        } else {
            H(6);
            throw null;
        }
    }

    public static /* synthetic */ void H(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = Constants.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Bd.AbstractC0547o
    public final String toString() {
        String str = "";
        String str2 = this.f755f ? "reified " : "";
        if (o() != Variance.INVARIANT) {
            str = o() + " ";
        }
        return str2 + str + getName();
    }
}
