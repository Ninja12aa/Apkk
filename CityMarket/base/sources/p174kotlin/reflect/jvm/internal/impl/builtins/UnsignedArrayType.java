package p174kotlin.reflect.jvm.internal.impl.builtins;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum UnsignedArrayType {
    UBYTEARRAY(b.a.a("kotlin/UByteArray", false)),
    USHORTARRAY(b.a.a("kotlin/UShortArray", false)),
    UINTARRAY(b.a.a("kotlin/UIntArray", false)),
    ULONGARRAY(b.a.a("kotlin/ULongArray", false));

    private static final /* synthetic */ a $ENTRIES;

    @NotNull
    private final b classId;

    @NotNull
    private final f typeName;

    static {
        b.f32384d.getClass();
        $ENTRIES = p092fd.b.a(values());
    }

    UnsignedArrayType(b bVar) {
        this.classId = bVar;
        this.typeName = bVar.f();
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
