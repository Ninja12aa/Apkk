package H1;

import android.app.Activity;
import java.lang.reflect.Method;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SafeWindowLayoutComponentProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class f extends Lambda implements Function0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f2752a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar) {
        super(0);
        this.f2752a = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    @Override // p174kotlin.jvm.functions.Function0
    public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsB;
        boolean z10;
        i iVar = this.f2752a;
        E1.d dVar = iVar.f2756b;
        dVar.getClass();
        try {
            clsB = dVar.b();
        } catch (ClassNotFoundException unused) {
            clsB = null;
        }
        if (clsB == null) {
            return Boolean.FALSE;
        }
        Class<?> clsLoadClass = iVar.f2755a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
        Method addListenerMethod = clsLoadClass.getMethod("addWindowLayoutInfoListener", Activity.class, clsB);
        Method removeListenerMethod = clsLoadClass.getMethod("removeWindowLayoutInfoListener", clsB);
        M1.a aVar = M1.a.f4649a;
        Intrinsics.checkNotNullExpressionValue(addListenerMethod, "addListenerMethod");
        aVar.getClass();
        if (M1.a.c(addListenerMethod)) {
            Intrinsics.checkNotNullExpressionValue(removeListenerMethod, "removeListenerMethod");
            if (M1.a.c(removeListenerMethod)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
