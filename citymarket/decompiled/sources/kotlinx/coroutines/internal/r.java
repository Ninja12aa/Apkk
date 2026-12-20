package kotlinx.coroutines.internal;

import ia.p0;
import ia.t1;

/* loaded from: classes3.dex */
final class r extends t1 implements p0 {

    /* renamed from: c, reason: collision with root package name */
    private final Throwable f30376c;

    /* renamed from: d, reason: collision with root package name */
    private final String f30377d;

    public r(Throwable th, String str) {
        this.f30376c = th;
        this.f30377d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r1 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Void J() {
        String str;
        if (this.f30376c == null) {
            q.d();
            throw new n9.d();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.f30377d;
        if (str2 != null) {
            str = ". " + str2;
        }
        str = "";
        sb2.append(str);
        throw new IllegalStateException(sb2.toString(), this.f30376c);
    }

    @Override // ia.d0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public Void g(r9.g gVar, Runnable runnable) {
        J();
        throw new n9.d();
    }

    @Override // ia.d0
    public boolean i(r9.g gVar) {
        J();
        throw new n9.d();
    }

    @Override // ia.d0
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dispatchers.Main[missing");
        if (this.f30376c != null) {
            str = ", cause=" + this.f30376c;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // ia.t1
    public t1 v() {
        return this;
    }
}
