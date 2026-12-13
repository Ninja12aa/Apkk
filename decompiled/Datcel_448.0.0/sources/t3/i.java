package t3;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ i f16275b = new i(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i f16276c = new i(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16277a;

    public /* synthetic */ i(int i9) {
        this.f16277a = i9;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f16277a) {
            case 0:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
