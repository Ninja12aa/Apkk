package T9;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FileLogStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LEa/a;", "it", "", "invoke", "(LEa/a;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class i extends Lambda implements Function1<Ea.a, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f7994a = new i();

    public i() {
        super(1);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final CharSequence invoke(Ea.a aVar) {
        Ea.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.f1687a;
    }
}
