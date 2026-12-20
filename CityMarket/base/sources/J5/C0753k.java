package J5;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: renamed from: J5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0753k implements H7.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0746j f3575d = C0746j.f3570a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f3576a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f3577b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0746j f3578c = f3575d;

    @Override // H7.b
    @NonNull
    public final /* bridge */ /* synthetic */ H7.b registerEncoder(@NonNull Class cls, @NonNull G7.d dVar) {
        this.f3576a.put(cls, dVar);
        this.f3577b.remove(cls);
        return this;
    }
}
