package Tb;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LoginUserOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.LoginUserOperationExecutor", f = "LoginUserOperationExecutor.kt", l = {223, 297}, m = "createUser")
public final class i extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f8099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.f f8100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f8102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashMap f8104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f8107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f8108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h f8109k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8110l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h hVar, p045cd.b<? super i> bVar) {
        super(bVar);
        this.f8109k = hVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8108j = obj;
        this.f8110l |= Integer.MIN_VALUE;
        int i10 = h.f8083m;
        return this.f8109k.d(null, null, null, this);
    }
}
