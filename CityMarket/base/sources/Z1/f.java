package Z1;

import android.location.Address;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: compiled from: MethodCallHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f10153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10154b;

    public f(i iVar, MethodChannel.Result result, String str) {
        this.f10153a = result;
        this.f10154b = str;
    }

    @Override // Z1.a
    public final void onError(String str) {
        if (str == null) {
            str = "Unknown error occurred";
        }
        this.f10153a.error("IO_ERROR", str, null);
    }

    @Override // Z1.a
    public final void onGeocode(List<Address> list) {
        MethodChannel.Result result = this.f10153a;
        if (list == null || list.size() <= 0) {
            result.error("NOT_FOUND", p246p8.a.h(this.f10154b, "'", new StringBuilder("No coordinates found for '")), null);
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (Address address : list) {
            HashMap map = new HashMap();
            map.put("latitude", Double.valueOf(address.getLatitude()));
            map.put("longitude", Double.valueOf(address.getLongitude()));
            map.put(Constants.TIMESTAMP, Long.valueOf(Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis()));
            arrayList.add(map);
        }
        result.success(arrayList);
    }
}
