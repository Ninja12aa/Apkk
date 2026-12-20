package H1;

import android.graphics.Rect;
import java.lang.reflect.Method;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SafeWindowLayoutComponentProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class e extends Lambda implements Function0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f2751a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(0);
        this.f2751a = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006e  */
    @Override // p174kotlin.jvm.functions.Function0
    public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z10;
        Class<?> clsLoadClass = this.f2751a.f2755a.loadClass("androidx.window.extensions.layout.FoldingFeature");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
        Method getBoundsMethod = clsLoadClass.getMethod("getBounds", null);
        Method getTypeMethod = clsLoadClass.getMethod("getType", null);
        Method getStateMethod = clsLoadClass.getMethod("getState", null);
        M1.a aVar = M1.a.f4649a;
        Intrinsics.checkNotNullExpressionValue(getBoundsMethod, "getBoundsMethod");
        K k10 = J.f31221a;
        p174kotlin.reflect.c cVarB = k10.b(Rect.class);
        aVar.getClass();
        if (M1.a.b(getBoundsMethod, cVarB) && M1.a.c(getBoundsMethod)) {
            Intrinsics.checkNotNullExpressionValue(getTypeMethod, "getTypeMethod");
            Class cls = Integer.TYPE;
            if (M1.a.b(getTypeMethod, k10.b(cls)) && M1.a.c(getTypeMethod)) {
                Intrinsics.checkNotNullExpressionValue(getStateMethod, "getStateMethod");
                if (M1.a.b(getStateMethod, k10.b(cls)) && M1.a.c(getStateMethod)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
