package J1;

import androidx.window.extensions.layout.WindowLayoutInfo;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionWindowBackendApi1.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final /* synthetic */ class c extends C2986p implements Function1<WindowLayoutInfo, Unit> {
    public c(Object obj) {
        super(1, obj, g.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(WindowLayoutInfo windowLayoutInfo) {
        WindowLayoutInfo p10 = windowLayoutInfo;
        Intrinsics.checkNotNullParameter(p10, "p0");
        ((g) this.receiver).accept(p10);
        return Unit.f31176a;
    }
}
