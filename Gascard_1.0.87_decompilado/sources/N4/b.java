package N4;

import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: H, reason: collision with root package name */
    public final MethodChannel.Result f2254H;

    public b(MethodChannel.Result result) {
        this.f2254H = result;
    }

    @Override // N4.d
    public final void a(Object obj) {
        this.f2254H.a(obj);
    }

    @Override // N4.d
    public final void c(String str, Object obj) {
        this.f2254H.c("sqlite_error", str, obj);
    }
}
