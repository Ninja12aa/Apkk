package Bd;

import org.jetbrains.annotations.NotNull;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;

/* JADX INFO: renamed from: Bd.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyClassReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0556y extends AbstractC0536d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3364b f849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p014ae.e f850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0556y(@NotNull InterfaceC3364b interfaceC3364b) {
        super(zd.g.a.f38361b);
        if (interfaceC3364b == null) {
            H(0);
            throw null;
        }
        p409zd.g.f38359k3.getClass();
        this.f849c = interfaceC3364b;
        this.f850d = new p014ae.e(interfaceC3364b, null);
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3369g e() {
        InterfaceC3364b interfaceC3364b = this.f849c;
        if (interfaceC3364b != null) {
            return interfaceC3364b;
        }
        H(2);
        throw null;
    }

    @Override // p394yd.P
    @NotNull
    public final p014ae.g getValue() {
        p014ae.e eVar = this.f850d;
        if (eVar != null) {
            return eVar;
        }
        H(1);
        throw null;
    }

    @Override // Bd.AbstractC0547o
    public final String toString() {
        return "class " + this.f849c.getName() + "::this";
    }
}
