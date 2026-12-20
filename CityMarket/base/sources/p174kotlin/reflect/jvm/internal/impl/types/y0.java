package p174kotlin.reflect.jvm.internal.impl.types;

import com.medallia.digital.mobilesdk.S0;
import org.jetbrains.annotations.NotNull;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: compiled from: TypeProjectionImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class y0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Variance f32853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f32854b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y0(@NotNull P p10) {
        this(Variance.INVARIANT, p10);
        if (p10 != null) {
        } else {
            d(2);
            throw null;
        }
    }

    public y0(@NotNull Variance variance, @NotNull P p10) {
        if (variance == null) {
            d(0);
            throw null;
        }
        if (p10 == null) {
            d(1);
            throw null;
        }
        this.f32853a = variance;
        this.f32854b = p10;
    }

    public static /* synthetic */ void d(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = S0.f24292a;
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final Variance a() {
        Variance variance = this.f32853a;
        if (variance != null) {
            return variance;
        }
        d(4);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final w0 b(@NotNull g gVar) {
        if (gVar != null) {
            return new y0(this.f32853a, gVar.a(this.f32854b));
        }
        d(6);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    public final boolean c() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.w0
    @NotNull
    public final P getType() {
        P p10 = this.f32854b;
        if (p10 != null) {
            return p10;
        }
        d(5);
        throw null;
    }
}
