package I8;

import android.os.Build;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: I8.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0647o implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<C0637e> f3062f;

    public C0647o(byte[] bArr, String str, String str2, String str3, String str4, List<C0637e> list) {
        this.f3057a = (byte[]) bArr.clone();
        this.f3058b = str;
        this.f3059c = str2;
        this.f3061e = str3;
        this.f3060d = str4;
        this.f3062f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W.a("send data running");
        HashMap map = new HashMap();
        map.put("App-Id", AbstractC0635c.q());
        map.put("App-Ver", Q.a().f3002a.f3069d);
        map.put("Sdk-Name", "hianalytics");
        map.put("Sdk-Ver", "2.2.0.315");
        map.put("Device-Type", Build.MODEL);
        String str = this.f3059c;
        map.put("servicetag", str);
        StringBuilder sb2 = new StringBuilder("sendData RequestId : ");
        String str2 = this.f3060d;
        sb2.append(str2);
        W.a(sb2.toString());
        map.put("Request-Id", str2);
        String str3 = this.f3061e;
        AbstractC0635c.r(str, str3);
        int i10 = X.a(this.f3058b, this.f3057a, map).f2974a;
        if (i10 == 200) {
            W.d(String.format(B.l.k("events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:", str2), str3, str, Integer.valueOf(i10)));
        } else {
            C0636d.f3031b.a(new C0641i(this.f3062f, str, str2, str3));
        }
    }
}
