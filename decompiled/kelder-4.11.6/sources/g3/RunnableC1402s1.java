package g3;

import java.util.Objects;

/* renamed from: g3.s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1402s1 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9760S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f9761T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1414w1 f9762U;

    public RunnableC1402s1(C1414w1 c1414w1, long j, int i5) {
        this.f9760S = i5;
        switch (i5) {
            case 1:
                this.f9761T = j;
                Objects.requireNonNull(c1414w1);
                this.f9762U = c1414w1;
                break;
            default:
                this.f9761T = j;
                Objects.requireNonNull(c1414w1);
                this.f9762U = c1414w1;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        if (r1.f9574k0.a() != false) goto L19;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.RunnableC1402s1.run():void");
    }
}
