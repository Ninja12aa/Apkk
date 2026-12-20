package S5;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: S5.d6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1069d6 implements P2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f7269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p6 f7270c;

    public C1069d6(p6 p6Var, String str, List list) {
        this.f7268a = str;
        this.f7269b = list;
        Objects.requireNonNull(p6Var);
        this.f7270c = p6Var;
    }

    @Override // S5.P2
    public final void a(String str, int i10, Throwable th, byte[] bArr, Map map) throws Throwable {
        this.f7270c.y(true, i10, th, bArr, this.f7268a, this.f7269b, map);
    }
}
