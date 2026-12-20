package U2;

import com.emarsys.core.request.model.RequestMethod;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpCookie;
import java.net.ProtocolException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.jetbrains.annotations.NotNull;
import p051d3.g;
import p051d3.i;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: RequestTask.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0012J$\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0012J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0012J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0012J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0012J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/emarsys/core/request/RequestTask;", "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "connectionProvider", "Lcom/emarsys/core/connection/ConnectionProvider;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "<init>", "(Lcom/emarsys/core/request/model/RequestModel;Lcom/emarsys/core/connection/ConnectionProvider;Lcom/emarsys/core/provider/timestamp/TimestampProvider;)V", "execute", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/core/response/ResponseModel;", "initializeConnection", "", "connection", "Ljavax/net/ssl/HttpsURLConnection;", "model", "setHeaders", "headers", "", "", "sendBody", "readResponse", "readBody", "isStatusCodeOK", "", "responseCode", "", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final W2.b f8290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p352w2.a f8291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Q2.a f8292c;

    /* JADX INFO: compiled from: RequestTask.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/core/request/RequestTask$Companion;", "", "<init>", "()V", "TIMEOUT", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public c(@NotNull W2.b requestModel, @NotNull p352w2.a connectionProvider, @NotNull Q2.a timestampProvider) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(connectionProvider, "connectionProvider");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        this.f8290a = requestModel;
        this.f8291b = connectionProvider;
        this.f8292c = timestampProvider;
    }

    public static void a(HttpsURLConnection httpsURLConnection, W2.b bVar) throws ProtocolException {
        httpsURLConnection.setRequestMethod(bVar.f8812a.name());
        for (Map.Entry<String, String> entry : bVar.f8814c.entrySet()) {
            httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        httpsURLConnection.setConnectTimeout(30000);
        if (bVar.f8812a == RequestMethod.GET || bVar.f8813b == null) {
            return;
        }
        httpsURLConnection.setDoOutput(true);
    }

    public static void c(HttpsURLConnection httpsURLConnection, W2.b bVar) throws IOException {
        Map<String, Object> map = bVar.f8813b;
        if (map != null) {
            String string = g.b(i.a(map)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = string.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpsURLConnection.getOutputStream());
            bufferedOutputStream.write(bytes);
            bufferedOutputStream.close();
        }
    }

    public final Z2.c b(HttpsURLConnection httpsURLConnection) throws IOException {
        InputStream errorStream;
        int responseCode = httpsURLConnection.getResponseCode();
        String responseMessage = httpsURLConnection.getResponseMessage();
        Map<String, List<String>> headers = httpsURLConnection.getHeaderFields();
        int responseCode2 = httpsURLConnection.getResponseCode();
        if (200 > responseCode2 || responseCode2 >= 300) {
            errorStream = httpsURLConnection.getErrorStream();
            Intrinsics.c(errorStream);
        } else {
            errorStream = httpsURLConnection.getInputStream();
            Intrinsics.c(errorStream);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line);
        }
        bufferedReader.close();
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Z2.c.a aVar = new Z2.c.a(this.f8292c);
        aVar.f10171b = Integer.valueOf(responseCode);
        aVar.f10172c = responseMessage;
        Intrinsics.c(headers);
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(headers, "headers");
        HashMap map = new HashMap();
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            map.put(entry.getKey(), CollectionsKt.N(entry.getValue(), ", ", null, null, 0, null, 62));
        }
        aVar.f10173d = map;
        HashMap map2 = new HashMap();
        Iterator<T> it = headers.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            if (n.j((String) entry2.getKey(), "set-cookie", true)) {
                Iterator it2 = ((Iterable) entry2.getValue()).iterator();
                while (it2.hasNext()) {
                    for (HttpCookie httpCookie : HttpCookie.parse((String) it2.next())) {
                        map2.put(httpCookie.getName(), httpCookie);
                    }
                }
            }
        }
        aVar.f10174e = map2;
        aVar.f10175f = string;
        aVar.f10176g = this.f8290a;
        Integer num = aVar.f10171b;
        Intrinsics.c(num);
        int iIntValue = num.intValue();
        String str = aVar.f10172c;
        Intrinsics.c(str);
        HashMap map3 = aVar.f10173d;
        HashMap map4 = aVar.f10174e;
        String str2 = aVar.f10175f;
        aVar.f10170a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        W2.b bVar = aVar.f10176g;
        Intrinsics.c(bVar);
        return new Z2.c(iIntValue, str, map3, map4, str2, jCurrentTimeMillis, bVar);
    }
}
