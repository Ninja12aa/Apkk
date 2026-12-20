package Z1;

import android.content.Context;
import android.location.Geocoder;
import android.os.Build;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.BundleUtil;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: MethodCallHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MethodChannel f10161b;

    public i(d dVar) {
        this.f10160a = dVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, @NonNull MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        Locale locale = null;
        d dVar = this.f10160a;
        switch (str) {
            case "placemarkFromCoordinates":
                double dDoubleValue = ((Double) methodCall.argument("latitude")).doubleValue();
                double dDoubleValue2 = ((Double) methodCall.argument("longitude")).doubleValue();
                h hVar = new h(this, result, dDoubleValue, dDoubleValue2);
                Context context = dVar.f10150a;
                Locale locale2 = dVar.f10151b;
                Geocoder geocoder = locale2 != null ? new Geocoder(context, locale2) : new Geocoder(context);
                if (Build.VERSION.SDK_INT < 33) {
                    try {
                        hVar.onGeocode(geocoder.getFromLocation(dDoubleValue, dDoubleValue2, 5));
                    } catch (IOException e10) {
                        hVar.onError(e10.getMessage());
                    }
                    break;
                } else {
                    geocoder.getFromLocation(dDoubleValue, dDoubleValue2, 5, new c(dVar, hVar));
                    break;
                }
                break;
            case "isPresent":
                dVar.getClass();
                result.success(Boolean.valueOf(Geocoder.isPresent()));
                break;
            case "locationFromAddress":
                String str2 = (String) methodCall.argument("address");
                if (str2 == null || str2.isEmpty()) {
                    result.error("ARGUMENT_ERROR", "Supply a valid value for the 'address' parameter.", null);
                }
                dVar.a(str2, new f(this, result, str2));
                break;
            case "placemarkFromAddress":
                String str3 = (String) methodCall.argument("address");
                if (str3 == null || str3.isEmpty()) {
                    result.error("ARGUMENT_ERROR", "Supply a valid value for the 'address' parameter.", null);
                }
                dVar.a(str3, new g(this, result, str3));
                break;
            case "setLocaleIdentifier":
                String str4 = (String) methodCall.argument("localeIdentifier");
                if (str4 != null && !str4.isEmpty()) {
                    StringTokenizer stringTokenizer = new StringTokenizer(str4, BundleUtil.UNDERLINE_TAG, false);
                    String strNextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
                    String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
                    String strNextToken3 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
                    if (strNextToken != null && strNextToken2 != null && strNextToken3 != null) {
                        locale = new Locale(strNextToken, strNextToken2, strNextToken3);
                    } else if (strNextToken != null && strNextToken2 != null) {
                        locale = new Locale(strNextToken, strNextToken2);
                    } else if (strNextToken != null) {
                        locale = new Locale(strNextToken);
                    }
                }
                dVar.f10151b = locale;
                result.success(Boolean.TRUE);
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
