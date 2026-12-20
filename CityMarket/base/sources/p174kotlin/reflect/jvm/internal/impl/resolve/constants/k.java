package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import Td.i;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends g<Pair<? extends b, ? extends f>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f32645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final f f32646c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull b enumClassId, @NotNull f enumEntryName) {
        super(new Pair(enumClassId, enumEntryName));
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        this.f32645b = enumClassId;
        this.f32646c = enumEntryName;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final P a(@NotNull InterfaceC3385x module) {
        Y yU;
        Intrinsics.checkNotNullParameter(module, "module");
        b bVar = this.f32645b;
        InterfaceC3364b interfaceC3364bA = C3379q.a(module, bVar);
        if (interfaceC3364bA != null) {
            int i10 = i.f8218a;
            if (!i.n(interfaceC3364bA, ClassKind.ENUM_CLASS)) {
                interfaceC3364bA = null;
            }
            if (interfaceC3364bA != null && (yU = interfaceC3364bA.u()) != null) {
                return yU;
            }
        }
        return p093fe.i.c(ErrorTypeKind.ERROR_ENUM_TYPE, bVar.toString(), this.f32646c.f32399a);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f32645b.f());
        sb2.append('.');
        sb2.append(this.f32646c);
        return sb2.toString();
    }
}
