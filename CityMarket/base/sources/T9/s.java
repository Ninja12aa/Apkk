package T9;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.text.Charsets;
import p316te.G;

/* JADX INFO: compiled from: OneSignalLogHttpSender.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "LCa/n;", "<anonymous>", "(Lte/G;)LCa/n;"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.debug.internal.logging.logger.android.OneSignalLogHttpSender$send$2", f = "OneSignalLogHttpSender.kt", l = {}, m = "invokeSuspend")
public final class s extends p077ed.i implements Function2<G, p045cd.b<? super Ca.n>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ca.m f8040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f8041b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Ca.m mVar, r rVar, p045cd.b<? super s> bVar) {
        super(2, bVar);
        this.f8040a = mVar;
        this.f8041b = rVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new s(this.f8040a, this.f8041b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Ca.n> bVar) {
        return ((s) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        r rVar = this.f8041b;
        Ca.m mVar = this.f8040a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        HttpURLConnection httpURLConnection = null;
        try {
            String str2 = mVar.f1010a;
            String str3 = mVar.f1012c;
            byte[] bArr = mVar.f1013d;
            URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
            Intrinsics.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setRequestMethod("POST");
            httpURLConnection2.setConnectTimeout(10000);
            httpURLConnection2.setReadTimeout(10000);
            httpURLConnection2.setDoOutput(true);
            httpURLConnection2.setRequestProperty("Content-Type", str3);
            for (Map.Entry<String, String> entry : mVar.f1011b.entrySet()) {
                httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
            }
            try {
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(bArr);
                    Unit unit = Unit.f31176a;
                    p156jd.c.a(outputStream, null);
                    int responseCode = httpURLConnection2.getResponseCode();
                    boolean z10 = 200 <= responseCode && responseCode < 300;
                    String str4 = mVar.f1010a;
                    if (!z10) {
                        InputStream errorStream = httpURLConnection2.getErrorStream();
                        if (errorStream != null) {
                            try {
                                str = new String(p156jd.b.b(errorStream), Charsets.UTF_8);
                                p156jd.c.a(errorStream, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    p156jd.c.a(errorStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            str = null;
                        }
                        if (rVar.f8038b.invoke().booleanValue()) {
                            Ca.j jVar = rVar.f8037a;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("OneSignalLogHttpSender: POST ");
                            sb2.append(str4);
                            sb2.append(" -> ");
                            sb2.append(responseCode);
                            sb2.append(" (ct=");
                            sb2.append(str3);
                            sb2.append(", ");
                            sb2.append(bArr.length);
                            sb2.append("B) body=");
                            sb2.append(str != null ? p174kotlin.text.s.A(500, str) : null);
                            jVar.d(sb2.toString());
                        }
                    } else if (rVar.f8038b.invoke().booleanValue()) {
                        rVar.f8037a.b("OneSignalLogHttpSender: POST " + str4 + " -> " + responseCode + " OK (" + bArr.length + "B)");
                    }
                    Ca.n nVar = new Ca.n(z10, responseCode, null, 4, null);
                    httpURLConnection2.disconnect();
                    return nVar;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        p156jd.c.a(outputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnection2;
                try {
                    if (rVar.f8038b.invoke().booleanValue()) {
                        rVar.f8037a.d("OneSignalLogHttpSender: POST " + mVar.f1010a + " failed: " + J.f31221a.b(th.getClass()).q() + ": " + th.getMessage());
                    }
                    return new Ca.n(false, -1, th.getMessage());
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
