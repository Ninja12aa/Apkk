package p352w2;

import B.l;
import W2.b;
import android.webkit.URLUtil;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/emarsys/core/connection/ConnectionProvider;", "", "<init>", "()V", "provideConnection", "Ljavax/net/ssl/HttpsURLConnection;", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {
    @NotNull
    public static HttpsURLConnection a(@NotNull b requestModel) throws IOException {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        URL url = requestModel.f8818g;
        if (URLUtil.isHttpsUrl(url.toString())) {
            URLConnection uRLConnectionOpenConnection = requestModel.f8818g.openConnection();
            Intrinsics.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            return (HttpsURLConnection) uRLConnectionOpenConnection;
        }
        String protocol = url.getProtocol();
        Intrinsics.checkNotNullExpressionValue(protocol, "getProtocol(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = protocol.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        throw new IllegalArgumentException(l.k("Expected HTTPS request model, but got: ", upperCase).toString());
    }
}
