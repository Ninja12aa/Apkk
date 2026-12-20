package K1;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements D0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4147c;

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f4145a = i10;
        this.f4146b = obj;
        this.f4147c = obj2;
    }

    @Override // D0.a
    public final void accept(Object obj) {
        Object obj2 = this.f4147c;
        Object obj3 = this.f4146b;
        switch (this.f4145a) {
            case 0:
                SidecarCompat.a aVar = SidecarCompat.f15994f;
                SidecarCompat this$0 = (SidecarCompat) obj3;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Activity activity = (Activity) obj2;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                SidecarCompat.b bVar = this$0.f15999e;
                if (bVar != null) {
                    bVar.a(activity, this$0.h(activity));
                }
                break;
            default:
                ((Surface) obj3).release();
                ((SurfaceTexture) obj2).release();
                break;
        }
    }
}
