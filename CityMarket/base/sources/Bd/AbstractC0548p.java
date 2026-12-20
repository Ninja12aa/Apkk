package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3370h;
import p394yd.InterfaceC3372j;

/* JADX INFO: renamed from: Bd.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeclarationDescriptorNonRootImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0548p extends AbstractC0547o implements InterfaceC3370h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC3369g f781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p394yd.T f782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0548p(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull p394yd.T t10) {
        super(gVar, fVar);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (fVar == null) {
            H(2);
            throw null;
        }
        if (t10 == null) {
            H(3);
            throw null;
        }
        this.f781c = interfaceC3369g;
        this.f782d = t10;
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = Constants.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Bd.AbstractC0547o, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    /* JADX INFO: renamed from: A0 */
    public InterfaceC3372j G0() {
        return this;
    }

    @NotNull
    public InterfaceC3369g e() {
        InterfaceC3369g interfaceC3369g = this.f781c;
        if (interfaceC3369g != null) {
            return interfaceC3369g;
        }
        H(5);
        throw null;
    }

    @NotNull
    public p394yd.T j() {
        p394yd.T t10 = this.f782d;
        if (t10 != null) {
            return t10;
        }
        H(6);
        throw null;
    }
}
