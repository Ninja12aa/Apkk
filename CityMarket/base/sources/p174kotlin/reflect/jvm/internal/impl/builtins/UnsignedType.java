package p174kotlin.reflect.jvm.internal.impl.builtins;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum UnsignedType {
    UBYTE(b.a.a("kotlin/UByte", false)),
    USHORT(b.a.a("kotlin/UShort", false)),
    UINT(b.a.a("kotlin/UInt", false)),
    ULONG(b.a.a("kotlin/ULong", false));

    private static final /* synthetic */ a $ENTRIES;

    @NotNull
    private final b arrayClassId;

    @NotNull
    private final b classId;

    @NotNull
    private final f typeName;

    static {
        b.f32384d.getClass();
        $ENTRIES = p092fd.b.a(values());
    }

    UnsignedType(b bVar) {
        this.classId = bVar;
        f fVarF = bVar.f();
        this.typeName = fVarF;
        c cVar = bVar.f32385a;
        f fVarJ = f.j(fVarF.c() + "Array");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        this.arrayClassId = new b(cVar, fVarJ);
    }

    @NotNull
    public final b getArrayClassId() {
        return this.arrayClassId;
    }

    @NotNull
    public final b getClassId() {
        return this.classId;
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
