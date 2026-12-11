package B2;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Executor {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ i f342T = new i(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ i f343U = new i(1);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f344S;

    public /* synthetic */ i(int i5) {
        this.f344S = i5;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f344S) {
            case 0:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
