package k0;

import O2.AbstractC0291n6;
import O2.RunnableC0225h0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import b3.o;
import io.flutter.plugins.googlemaps.r;
import java.util.concurrent.CountDownLatch;
import r2.C1634a;
import r2.m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11415H = 0;

    /* renamed from: L, reason: collision with root package name */
    public Object f11416L;

    /* renamed from: M, reason: collision with root package name */
    public Object f11417M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f11418Q;

    public /* synthetic */ i() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i6;
        o c6;
        switch (this.f11415H) {
            case 0:
                try {
                    obj = ((d) this.f11416L).call();
                } catch (Exception unused) {
                    obj = null;
                }
                ((Handler) this.f11418Q).post(new RunnableC0225h0((P.d) this.f11417M, 6, obj));
                return;
            default:
                C1634a c1634a = (C1634a) this.f11417M;
                Intent intent = c1634a.f12490H;
                String stringExtra = intent.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra("message_id");
                }
                boolean isEmpty = TextUtils.isEmpty(stringExtra);
                Integer num = null;
                if (isEmpty) {
                    c6 = AbstractC0291n6.e(null);
                } else {
                    Bundle bundle = new Bundle();
                    Intent intent2 = c1634a.f12490H;
                    String stringExtra2 = intent2.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra("message_id");
                    }
                    bundle.putString("google.message_id", stringExtra2);
                    Intent intent3 = c1634a.f12490H;
                    if (intent3.hasExtra("google.product_id")) {
                        num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
                    }
                    if (num != null) {
                        bundle.putInt("google.product_id", num.intValue());
                    }
                    Context context = (Context) this.f11416L;
                    bundle.putBoolean("supports_message_handled", true);
                    r2.o b6 = r2.o.b(context);
                    synchronized (b6) {
                        i6 = b6.f12531a;
                        b6.f12531a = i6 + 1;
                    }
                    c6 = b6.c(new m(i6, 2, bundle, 0));
                }
                c6.i(r2.h.f12507L, new r((CountDownLatch) this.f11418Q));
                return;
        }
    }

    public /* synthetic */ i(Context context, C1634a c1634a, CountDownLatch countDownLatch) {
        this.f11416L = context;
        this.f11417M = c1634a;
        this.f11418Q = countDownLatch;
    }
}
