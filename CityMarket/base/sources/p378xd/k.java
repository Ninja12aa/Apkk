package p378xd;

import Bd.I;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: KotlinBuiltIns.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements Function0<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f37434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f37435b;

    public k(j jVar, I i10) {
        this.f37435b = jVar;
        this.f37434a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Void invoke() {
        j jVar = this.f37435b;
        I i10 = jVar.f37424a;
        I i11 = this.f37434a;
        if (i10 == null) {
            jVar.f37424a = i11;
            return null;
        }
        throw new AssertionError("Built-ins module is already set: " + jVar.f37424a + " (attempting to reset to " + i11 + ")");
    }
}
