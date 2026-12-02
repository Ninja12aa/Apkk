package u4;

import android.text.TextUtils;
import company.codeman.efectivale.connection.beans.ErrorEfectivale;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleUnauthorizedException;
import java.io.IOException;
import retrofit2.Response;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {
    public static Exception a(Response response) {
        try {
            if (response.code() == 500) {
                return new EfectivaleHttpException(response.message());
            }
            if (response.code() == 401) {
                return new EfectivaleUnauthorizedException();
            }
            String string = response.errorBody().string();
            if (TextUtils.isEmpty(string)) {
                if (response.code() == 504) {
                    return new EfectivaleNetworkException("Network error");
                }
                return new EfectivaleHttpException(response.message(), response.code());
            }
            ErrorEfectivale errorEfectivale = (ErrorEfectivale) new j4.c().h(string, ErrorEfectivale.class);
            return new EfectivaleException(errorEfectivale.getBody().getMessage(), errorEfectivale);
        } catch (IOException e6) {
            return new EfectivaleHttpException("Error parsing message", e6, response.code());
        }
    }
}
