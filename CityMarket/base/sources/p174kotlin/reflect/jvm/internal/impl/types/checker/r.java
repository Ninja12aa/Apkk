package p174kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.C3039c;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.J;
import p174kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import p174kotlin.reflect.jvm.internal.impl.types.Y;

/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r f32780a = new r();

    private r() {
    }

    public static boolean a(@NotNull F0 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C3039c c3039c = C3039c.f32750a;
        t tVar = t.f32781a;
        tVar.getClass();
        TypeCheckerState typeCheckerStateA = C3041a.a(false, true, tVar, null, null, 24);
        Y yB = J.b(type);
        TypeCheckerState.b.C0412b c0412b = TypeCheckerState.b.C0412b.f32729a;
        c3039c.getClass();
        return C3039c.a(typeCheckerStateA, yB, c0412b);
    }
}
