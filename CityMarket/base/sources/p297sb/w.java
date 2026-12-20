package p297sb;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;
import p183l7.f;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsb/f$b;", "invoke", "()Lsb/f$b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class w extends Lambda implements Function0<f.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f35950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f35951b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f fVar, s sVar) {
        super(0);
        this.f35950a = fVar;
        this.f35951b = sVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final f.b invoke() {
        f fVar = this.f35950a;
        if (fVar == null) {
            return null;
        }
        int i10 = s.f35937m;
        s sVar = this.f35951b;
        sVar.getClass();
        return new f.b(s.i(fVar), new x(fVar), new y(fVar), new z(sVar));
    }
}
