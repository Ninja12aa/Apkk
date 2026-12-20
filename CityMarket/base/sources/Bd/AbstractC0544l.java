package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p394yd.InterfaceC3369g;

/* JADX INFO: renamed from: Bd.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassDescriptorBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0544l extends AbstractC0534b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC3369g f769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p394yd.T f770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f771h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0544l(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n nVar, @NotNull InterfaceC3369g interfaceC3369g, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull p394yd.T t10, boolean z10) {
        super(nVar, fVar);
        if (nVar == null) {
            A0(0);
            throw null;
        }
        if (interfaceC3369g == null) {
            A0(1);
            throw null;
        }
        if (fVar == null) {
            A0(2);
            throw null;
        }
        if (t10 == null) {
            A0(3);
            throw null;
        }
        this.f769f = interfaceC3369g;
        this.f770g = t10;
        this.f771h = z10;
    }

    public static /* synthetic */ void A0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = Constants.NAME;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3369g e() {
        InterfaceC3369g interfaceC3369g = this.f769f;
        if (interfaceC3369g != null) {
            return interfaceC3369g;
        }
        A0(4);
        throw null;
    }

    @Override // p394yd.InterfaceC3383v
    public boolean isExternal() {
        return this.f771h;
    }

    @Override // p394yd.InterfaceC3372j
    @NotNull
    public final p394yd.T j() {
        p394yd.T t10 = this.f770g;
        if (t10 != null) {
            return t10;
        }
        A0(5);
        throw null;
    }
}
