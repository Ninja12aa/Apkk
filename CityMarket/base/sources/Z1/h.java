package Z1;

import android.location.Address;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: MethodCallHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f10157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f10158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f10159c;

    public h(i iVar, MethodChannel.Result result, double d10, double d11) {
        this.f10157a = result;
        this.f10158b = d10;
        this.f10159c = d11;
    }

    @Override // Z1.a
    public final void onError(String str) {
        if (str == null) {
            str = "Unknown error occurred";
        }
        this.f10157a.error("IO_ERROR", str, null);
    }

    @Override // Z1.a
    public final void onGeocode(List<Address> list) {
        MethodChannel.Result result = this.f10157a;
        if (list == null || list.size() <= 0) {
            result.error("NOT_FOUND", String.format(Locale.ENGLISH, "No address information found for supplied coordinates (latitude: %f, longitude: %f).", Double.valueOf(this.f10158b), Double.valueOf(this.f10159c)), null);
        } else {
            result.success(p002a2.a.a(list));
        }
    }
}
