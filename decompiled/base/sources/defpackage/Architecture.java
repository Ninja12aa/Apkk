package defpackage;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Architecture.kt */
/* loaded from: classes.dex */
public final class Architecture implements WireEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Architecture[] $VALUES;
    public static final ProtoAdapter ADAPTER;
    public static final Architecture ARM32;
    public static final Architecture ARM64;
    public static final Companion Companion;
    public static final Architecture NONE;
    public static final Architecture RISCV64;
    public static final Architecture X86;
    public static final Architecture X86_64;
    private final int value;

    private static final /* synthetic */ Architecture[] $values() {
        return new Architecture[]{ARM32, ARM64, X86, X86_64, RISCV64, NONE};
    }

    private Architecture(String str, int i, int i2) {
        this.value = i2;
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    static {
        final Architecture architecture = new Architecture("ARM32", 0, 0);
        ARM32 = architecture;
        ARM64 = new Architecture("ARM64", 1, 1);
        X86 = new Architecture("X86", 2, 2);
        X86_64 = new Architecture("X86_64", 3, 3);
        RISCV64 = new Architecture("RISCV64", 4, 4);
        NONE = new Architecture("NONE", 5, 5);
        Architecture[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Architecture.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new EnumAdapter(orCreateKotlinClass, syntax, architecture) { // from class: Architecture$Companion$ADAPTER$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.squareup.wire.EnumAdapter
            public Architecture fromValue(int i) {
                return Architecture.Companion.fromValue(i);
            }
        };
    }

    /* compiled from: Architecture.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Architecture fromValue(int i) {
            if (i == 0) {
                return Architecture.ARM32;
            }
            if (i == 1) {
                return Architecture.ARM64;
            }
            if (i == 2) {
                return Architecture.X86;
            }
            if (i == 3) {
                return Architecture.X86_64;
            }
            if (i == 4) {
                return Architecture.RISCV64;
            }
            if (i != 5) {
                return null;
            }
            return Architecture.NONE;
        }
    }

    public static Architecture valueOf(String str) {
        return (Architecture) Enum.valueOf(Architecture.class, str);
    }

    public static Architecture[] values() {
        return (Architecture[]) $VALUES.clone();
    }
}
