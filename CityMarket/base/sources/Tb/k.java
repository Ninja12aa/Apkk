package Tb;

import com.google.mlkit.common.MlKitException;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LoginUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.LoginUserOperationExecutor", f = "LoginUserOperationExecutor.kt", l = {99, MlKitException.MODEL_HASH_MISMATCH, 109, 155, 162}, m = "loginUser")
public final class k extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f8113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.f f8114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f8115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f8117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8118f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(h hVar, p045cd.b<? super k> bVar) {
        super(bVar);
        this.f8117e = hVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8116d = obj;
        this.f8118f |= Integer.MIN_VALUE;
        int i10 = h.f8083m;
        return this.f8117e.e(null, null, this);
    }
}
