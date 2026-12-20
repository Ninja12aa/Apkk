package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import androidx.datastore.preferences.protobuf.C1443e;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends q<Character> {
    public e(char c10) {
        super(Character.valueOf(c10));
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final P a(InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        j jVarP = module.p();
        jVarP.getClass();
        Y yT = jVarP.t(PrimitiveType.CHAR);
        if (yT != null) {
            Intrinsics.checkNotNullExpressionValue(yT, "getCharType(...)");
            return yT;
        }
        j.a(63);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final String toString() {
        String strValueOf;
        T t10 = this.f32642a;
        Integer numValueOf = Integer.valueOf(((Character) t10).charValue());
        char cCharValue = ((Character) t10).charValue();
        switch (cCharValue) {
            case '\b':
                strValueOf = "\\b";
                break;
            case '\t':
                strValueOf = "\\t";
                break;
            case '\n':
                strValueOf = "\\n";
                break;
            case 11:
            default:
                byte type = (byte) Character.getType(cCharValue);
                strValueOf = (type != 0 && type != 13 && type != 14 && type != 15 && type != 16 && type != 18 && type != 19) ? String.valueOf(cCharValue) : "?";
                break;
            case '\f':
                strValueOf = "\\f";
                break;
            case '\r':
                strValueOf = "\\r";
                break;
        }
        return C1443e.m(2, "\\u%04X ('%s')", "format(...)", new Object[]{numValueOf, strValueOf});
    }
}
