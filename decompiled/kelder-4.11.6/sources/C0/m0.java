package C0;

import java.io.FileInputStream;
import java.nio.channels.FileLock;

/* loaded from: classes.dex */
public final class m0 extends K4.c {

    /* renamed from: S, reason: collision with root package name */
    public k5.d f675S;

    /* renamed from: T, reason: collision with root package name */
    public FileInputStream f676T;

    /* renamed from: U, reason: collision with root package name */
    public FileLock f677U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f678V;

    /* renamed from: W, reason: collision with root package name */
    public /* synthetic */ Object f679W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ n0 f680X;

    /* renamed from: Y, reason: collision with root package name */
    public int f681Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, K4.c cVar) {
        super(cVar);
        this.f680X = n0Var;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.f679W = obj;
        this.f681Y |= Integer.MIN_VALUE;
        return this.f680X.e(null, this);
    }
}
