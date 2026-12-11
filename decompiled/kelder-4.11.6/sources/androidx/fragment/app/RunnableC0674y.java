package androidx.fragment.app;

/* renamed from: androidx.fragment.app.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0674y implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6106S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ H f6107T;

    public /* synthetic */ RunnableC0674y(H h6, int i5) {
        this.f6106S = i5;
        this.f6107T = h6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6106S) {
            case 0:
                this.f6107T.startPostponedEnterTransition();
                break;
            default:
                this.f6107T.callStartTransitionListener(false);
                break;
        }
    }
}
