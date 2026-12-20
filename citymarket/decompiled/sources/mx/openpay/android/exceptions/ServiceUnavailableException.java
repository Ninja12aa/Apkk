package mx.openpay.android.exceptions;

import android.annotation.TargetApi;
import com.google.android.gms.location.places.Place;
import java.io.IOException;

/* loaded from: classes3.dex */
public class ServiceUnavailableException extends IOException {
    private static final long serialVersionUID = -7388627000694002585L;

    public ServiceUnavailableException(String str) {
        super(str);
    }

    @TargetApi(Place.TYPE_CONVENIENCE_STORE)
    public ServiceUnavailableException(String str, Throwable th) {
        super(str, th);
    }

    @TargetApi(Place.TYPE_CONVENIENCE_STORE)
    public ServiceUnavailableException(Throwable th) {
        super(th);
    }
}
