package p314tc;

import android.util.Base64;
import com.huawei.hms.framework.common.ContainerUtils;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt__StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: RequestInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ltc/a;", "Lokhttp3/Interceptor;", "Luc/a;", "preferencesHelper", "Lvc/a;", "configMemoryHolder", "<init>", "(Luc/a;Lvc/a;)V", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p330uc.a f36240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p346vc.a f36241b;

    public a(@NotNull p330uc.a preferencesHelper, @NotNull p346vc.a configMemoryHolder) {
        Intrinsics.checkNotNullParameter(preferencesHelper, "preferencesHelper");
        Intrinsics.checkNotNullParameter(configMemoryHolder, "configMemoryHolder");
        this.f36240a = preferencesHelper;
        this.f36241b = configMemoryHolder;
    }

    public static String a(String str) {
        Regex regex = new Regex("[\\w\\-+\\\\.]+@([\\w-]+\\.)+[\\w-]{2,4}");
        Regex regex2 = new Regex("^(?:\\+\\d{11,12}|\\+\\d{1,3}\\s\\d{3}\\s\\d{3}\\s\\d{3,4}|\\(\\d{3}\\)\\d{7}|\\(\\d{3}\\)\\s\\d{3}\\s\\d{4}|\\(\\d{3}\\)\\d{3}-\\d{4}|\\(\\d{3}\\)\\s\\d{3}-\\d{4})$");
        Regex regex3 = new Regex("^(?:4[0-9]{15}|(?:5[1-5][0-9]{2}|222[1-9]|22[3-9][0-9]|2[3-6][0-9]{2}|27[01][0-9]|2720)[0-9]{12}|3[47][0-9]{13}|3(?:0[0-5]|[68][0-9])[0-9]{11}|6(?:011|5[0-9]{2})[0-9]{12}|(?:2131|1800|35\\d{3})\\d{11})$");
        if (regex.a(str)) {
            return regex.replace(str, "<email_omitted>");
        }
        if (regex2.a(str)) {
            return regex2.replace(str, "<phone_omitted>");
        }
        return regex3.a(str) ? regex3.replace(str, "<credit_omitted>") : str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ba A[LOOP:0: B:16:0x00b4->B:18:0x00ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:25:0x0105  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        ArrayList arrayList;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(chain, "chain");
        List listG = p.g("browse/groups", "browse/facets", "browse/facet_options");
        List listG2 = p.g("/behavior", "/v2/behavioral_action", "/v2/ad_behavioral_action");
        Regex regex = new Regex("/autocomplete/.*/(search|select|click_through)$");
        Request request = chain.request();
        HttpUrl.Builder builderNewBuilder = request.url().newBuilder();
        Request.Builder builderNewBuilder2 = request.newBuilder();
        String strEncodedPath = request.url().encodedPath();
        List list = listG2;
        int i10 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (n.q(strEncodedPath, (String) it2.next(), false)) {
                    }
                } else if (regex.c(strEncodedPath)) {
                }
                HttpUrl.Builder builderHost = new HttpUrl.Builder().scheme(request.url().scheme()).port(request.url().port()).host(request.url().host());
                List<String> listPathSegments = request.url().pathSegments();
                arrayList = new ArrayList(q.m(listPathSegments, 10));
                it = listPathSegments.iterator();
                while (it.hasNext()) {
                    arrayList.add(a((String) it.next()));
                }
                builderNewBuilder = builderHost.addPathSegments(CollectionsKt.N(arrayList, W0.f24417c, null, null, 0, null, 62));
                for (String str : request.url().queryParameterNames()) {
                    for (String str2 : request.url().queryParameterValues(str)) {
                        if (str2 != null) {
                            builderNewBuilder.addQueryParameter(str, a(str2));
                        }
                    }
                }
            }
        } else if (regex.c(strEncodedPath)) {
            HttpUrl.Builder builderHost2 = new HttpUrl.Builder().scheme(request.url().scheme()).port(request.url().port()).host(request.url().host());
            List<String> listPathSegments2 = request.url().pathSegments();
            arrayList = new ArrayList(q.m(listPathSegments2, 10));
            it = listPathSegments2.iterator();
            while (it.hasNext()) {
                arrayList.add(a((String) it.next()));
            }
            builderNewBuilder = builderHost2.addPathSegments(CollectionsKt.N(arrayList, W0.f24417c, null, null, 0, null, 62));
            while (r3.hasNext()) {
                while (r8.hasNext()) {
                    if (str2 != null) {
                        builderNewBuilder.addQueryParameter(str, a(str2));
                    }
                }
            }
        }
        p330uc.a aVar = this.f36240a;
        builderNewBuilder.port(aVar.f36573a.getInt("service_port", 443)).addQueryParameter(Constants.KEY, aVar.a()).addQueryParameter("i", aVar.c());
        p346vc.a aVar2 = this.f36241b;
        String str3 = aVar2.f36703d;
        if (str3 != null) {
            builderNewBuilder.addQueryParameter("ui", str3);
        }
        builderNewBuilder.addQueryParameter("s", String.valueOf(p330uc.a.d(aVar, null, 3)));
        ArrayList<Pair> arrayList2 = new ArrayList();
        String str4 = aVar2.f36700a;
        if (str4.length() > 0) {
            int i11 = 6;
            Iterator it3 = StringsKt__StringsKt.split$default(str4, new String[]{";"}, false, 0, 6, null).iterator();
            while (it3.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((String) it3.next(), new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, i10, i11, null);
                String str5 = (String) listSplit$default.get(i10);
                Intrinsics.checkNotNullParameter(str5, "<this>");
                byte[] bArrDecode = Base64.decode(str5, 3);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(this, Base64.NO_WRAP or Base64.NO_PADDING)");
                Charset charset = Charsets.UTF_8;
                String str6 = new String(bArrDecode, charset);
                String str7 = (String) listSplit$default.get(1);
                Intrinsics.checkNotNullParameter(str7, "<this>");
                byte[] bArrDecode2 = Base64.decode(str7, 3);
                Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(this, Base64.NO_WRAP or Base64.NO_PADDING)");
                Dc.a.p(str6, new String(bArrDecode2, charset), arrayList2);
                i10 = 0;
                i11 = 6;
            }
        }
        for (Pair pair : arrayList2) {
            if (pair != null) {
                builderNewBuilder.addQueryParameter("ef-" + pair.f31174a, (String) pair.f31175b);
            }
        }
        for (String str8 : aVar2.f36701b) {
            if (str8 != null) {
                builderNewBuilder.addQueryParameter("us", str8);
            }
        }
        builderNewBuilder.addQueryParameter("c", "cioand-2.46.0");
        List list2 = listG;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            builderNewBuilder.addQueryParameter("_dt", String.valueOf(System.currentTimeMillis()));
        } else {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                if (n.i(request.url().encodedPath(), (String) it4.next(), false)) {
                }
            }
            builderNewBuilder.addQueryParameter("_dt", String.valueOf(System.currentTimeMillis()));
        }
        return chain.proceed(builderNewBuilder2.url(builderNewBuilder.build()).build());
    }
}
