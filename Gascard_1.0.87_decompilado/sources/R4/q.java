package R4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f3975a;

    public q(io.flutter.plugin.common.a aVar) {
        this.f3975a = aVar;
    }

    public final void a(String str) {
        io.flutter.plugin.common.a aVar = this.f3975a;
        if (str == null) {
            aVar.a(Boolean.TRUE);
            return;
        }
        if (str.equals("MOBILE_SCANNER_CAMERA_PERMISSION_DENIED")) {
            aVar.a(Boolean.FALSE);
        } else if (str.equals("MOBILE_SCANNER_CAMERA_PERMISSION_REQUEST_PENDING")) {
            aVar.c("MOBILE_SCANNER_CAMERA_PERMISSION_REQUEST_PENDING", "Another request is ongoing and multiple requests cannot be handled at once.", null);
        } else {
            aVar.c("MOBILE_SCANNER_GENERIC_ERROR", "An unknown error occurred.", null);
        }
    }
}
