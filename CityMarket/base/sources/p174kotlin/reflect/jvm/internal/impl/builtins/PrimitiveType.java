package p174kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p092fd.b;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p378xd.p;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType, still in use, count: 1, list:
  (r4v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType) from 0x0074: FILLED_NEW_ARRAY (r0v11 'elements' kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType[]) = 
  (r4v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r5v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r6v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r7v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r8v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r9v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r10v0 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
 elemType: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: PrimitiveType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PrimitiveType {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    @NotNull
    public static final Set<PrimitiveType> NUMBER_TYPES;

    @NotNull
    private final l arrayTypeFqName$delegate;

    @NotNull
    private final f arrayTypeName;

    @NotNull
    private final l typeFqName$delegate;

    @NotNull
    private final f typeName;
    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        PrimitiveType[] elements = {new PrimitiveType("Char"), new PrimitiveType("Byte"), new PrimitiveType("Short"), new PrimitiveType("Int"), new PrimitiveType("Float"), new PrimitiveType("Long"), new PrimitiveType("Double")};
        Intrinsics.checkNotNullParameter(elements, "elements");
        NUMBER_TYPES = C2978n.I(elements);
    }

    private PrimitiveType(String str) {
        super(str, i);
        f fVarJ = f.j(str);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        this.typeName = fVarJ;
        f fVarJ2 = f.j(str.concat("Array"));
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        this.arrayTypeName = fVarJ2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.typeFqName$delegate = m.a(lazyThreadSafetyMode, new p378xd.l(this));
        this.arrayTypeFqName$delegate = m.a(lazyThreadSafetyMode, new p378xd.m(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c arrayTypeFqName_delegate$lambda$1(PrimitiveType primitiveType) {
        return p.f37456l.a(primitiveType.arrayTypeName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c typeFqName_delegate$lambda$0(PrimitiveType primitiveType) {
        return p.f37456l.a(primitiveType.typeName);
    }

    public static PrimitiveType valueOf(String str) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, str);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) $VALUES.clone();
    }

    @NotNull
    public final c getArrayTypeFqName() {
        return (c) this.arrayTypeFqName$delegate.getValue();
    }

    @NotNull
    public final f getArrayTypeName() {
        return this.arrayTypeName;
    }

    @NotNull
    public final c getTypeFqName() {
        return (c) this.typeFqName$delegate.getValue();
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
