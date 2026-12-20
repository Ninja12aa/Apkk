package p341v7;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: CrashlyticsWorkers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final /* synthetic */ class c extends C2986p implements Function0<Boolean> {
    public c(Object obj) {
        super(0, obj, f.a.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        ((f.a) this.receiver).getClass();
        String strA = f.a.a();
        Intrinsics.checkNotNullExpressionValue(strA, "<get-threadName>(...)");
        return Boolean.valueOf(StringsKt.B(strA, "Firebase Background Thread #", false));
    }
}
