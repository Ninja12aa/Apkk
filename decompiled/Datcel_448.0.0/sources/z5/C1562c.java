package z5;

import android.content.Context;
import android.os.UserManager;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: z5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1562c implements InterfaceC1564e, InterfaceC1565f {

    /* renamed from: a, reason: collision with root package name */
    public final U4.d f18054a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f18055b;

    /* renamed from: c, reason: collision with root package name */
    public final B5.b f18056c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f18057d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f18058e;

    public C1562c(Context context, String str, Set set, B5.b bVar, Executor executor) {
        this.f18054a = new U4.d(1, context, str);
        this.f18057d = set;
        this.f18058e = executor;
        this.f18056c = bVar;
        this.f18055b = context;
    }

    public final void a() {
        if (this.f18057d.size() <= 0) {
            Tasks.forResult(null);
        } else if (!((UserManager) this.f18055b.getSystemService(UserManager.class)).isUserUnlocked()) {
            Tasks.forResult(null);
        } else {
            Tasks.call(this.f18058e, new CallableC1561b(this, 1));
        }
    }
}
