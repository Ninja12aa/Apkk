package Tb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LoginUserFromSubscriptionOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.LoginUserFromSubscriptionOperationExecutor", f = "LoginUserFromSubscriptionOperationExecutor.kt", l = {55}, m = "loginUser")
public final class g extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f8078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.e f8079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f8080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f8081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, p045cd.b<? super g> bVar) {
        super(bVar);
        this.f8081d = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8080c = obj;
        this.f8082e |= Integer.MIN_VALUE;
        int i10 = f.f8072e;
        return this.f8081d.c(null, this);
    }
}
