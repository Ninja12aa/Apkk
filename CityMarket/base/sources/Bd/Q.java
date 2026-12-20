package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: ReceiverParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class Q extends AbstractC0536d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3369g f708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p014ae.g f709d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Q(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p014ae.g gVar, @NotNull p409zd.g gVar2) {
        this(interfaceC3369g, gVar, gVar2, p174kotlin.reflect.jvm.internal.impl.name.h.f32407e);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (gVar2 != null) {
        } else {
            H(2);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p014ae.g gVar, @NotNull p409zd.g gVar2, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar) {
        super(gVar2, fVar);
        if (interfaceC3369g == null) {
            H(3);
            throw null;
        }
        if (gVar == null) {
            H(4);
            throw null;
        }
        if (gVar2 == null) {
            H(5);
            throw null;
        }
        if (fVar == null) {
            H(6);
            throw null;
        }
        this.f708c = interfaceC3369g;
        this.f709d = gVar;
    }

    public static /* synthetic */ void H(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = Constants.NAME;
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p394yd.InterfaceC3369g
    @NotNull
    public final InterfaceC3369g e() {
        InterfaceC3369g interfaceC3369g = this.f708c;
        if (interfaceC3369g != null) {
            return interfaceC3369g;
        }
        H(8);
        throw null;
    }

    @Override // p394yd.P
    @NotNull
    public final p014ae.g getValue() {
        p014ae.g gVar = this.f709d;
        if (gVar != null) {
            return gVar;
        }
        H(7);
        throw null;
    }
}
