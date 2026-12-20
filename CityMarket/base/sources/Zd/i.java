package Zd;

import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f10408a;

    public i(Function0 function0) {
        this.f10408a = function0;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        l lVar = (l) this.f10408a.invoke();
        return lVar instanceof a ? ((a) lVar).h() : lVar;
    }
}
