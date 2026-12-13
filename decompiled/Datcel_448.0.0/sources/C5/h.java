package C5;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class h implements k {

    /* renamed from: a, reason: collision with root package name */
    public final l f1136a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f1137b;

    public h(l lVar, TaskCompletionSource taskCompletionSource) {
        this.f1136a = lVar;
        this.f1137b = taskCompletionSource;
    }

    @Override // C5.k
    public final boolean a(D5.b bVar) {
        if (bVar.f1519b != 4 || this.f1136a.a(bVar)) {
            return false;
        }
        String str = bVar.f1520c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f1137b.setResult(new a(bVar.f1522e, bVar.f1523f, str));
        return true;
    }

    @Override // C5.k
    public final boolean b(Exception exc) {
        this.f1137b.trySetException(exc);
        return true;
    }
}
