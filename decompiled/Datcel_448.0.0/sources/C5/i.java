package C5;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class i implements k {

    /* renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource f1138a;

    public i(TaskCompletionSource taskCompletionSource) {
        this.f1138a = taskCompletionSource;
    }

    @Override // C5.k
    public final boolean a(D5.b bVar) {
        int i9 = bVar.f1519b;
        if (i9 != 3 && i9 != 4 && i9 != 5) {
            return false;
        }
        this.f1138a.trySetResult(bVar.f1518a);
        return true;
    }

    @Override // C5.k
    public final boolean b(Exception exc) {
        return false;
    }
}
