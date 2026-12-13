package s4;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class e extends p4.d {

    /* renamed from: b, reason: collision with root package name */
    public final p5.e f16031b;

    /* renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f16032c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f16033d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, TaskCompletionSource taskCompletionSource) {
        super(1);
        p5.e eVar = new p5.e("OnRequestInstallCallback", 1);
        this.f16033d = fVar;
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.f16031b = eVar;
        this.f16032c = taskCompletionSource;
    }
}
