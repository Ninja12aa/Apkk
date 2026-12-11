package k2;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.net.MalformedURLException;
import java.net.URL;
import l2.l;
import n2.h;
import u.AbstractC1781v;
import v2.InterfaceC1810a;

/* loaded from: classes.dex */
public final class c implements h {

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f10488b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f10489c;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1810a f10491e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1810a f10492f;

    /* renamed from: a, reason: collision with root package name */
    public final DataEncoder f10487a = new JsonDataEncoderBuilder().configureWith(l.f10658S).ignoreNullValues(true).build();

    /* renamed from: d, reason: collision with root package name */
    public final URL f10490d = b(C1487a.f10479c);

    /* renamed from: g, reason: collision with root package name */
    public final int f10493g = 130000;

    public c(Context context, InterfaceC1810a interfaceC1810a, InterfaceC1810a interfaceC1810a2) {
        this.f10489c = context;
        this.f10488b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f10491e = interfaceC1810a2;
        this.f10492f = interfaceC1810a;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e6) {
            throw new IllegalArgumentException(AbstractC1781v.d("Invalid url: ", str), e6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (((l2.H) l2.H.f10605S.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final m2.i a(m2.i r7) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.c.a(m2.i):m2.i");
    }
}
