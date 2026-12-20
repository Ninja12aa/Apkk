package Z1;

import android.location.Address;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;

/* JADX INFO: compiled from: MethodCallHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f10155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10156b;

    public g(i iVar, MethodChannel.Result result, String str) {
        this.f10155a = result;
        this.f10156b = str;
    }

    @Override // Z1.a
    public final void onError(String str) {
        if (str == null) {
            str = "Unknown error occurred";
        }
        this.f10155a.error("IO_ERROR", str, null);
    }

    @Override // Z1.a
    public final void onGeocode(List<Address> list) {
        MethodChannel.Result result = this.f10155a;
        if (list != null && list.size() > 0) {
            result.success(p002a2.a.a(list));
        } else {
            result.error("NOT_FOUND", p246p8.a.h(this.f10156b, "'", new StringBuilder("No coordinates found for '")), null);
        }
    }
}
