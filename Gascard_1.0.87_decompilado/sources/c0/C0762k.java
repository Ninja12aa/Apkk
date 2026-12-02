package c0;

import android.app.Notification;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0762k extends AbstractC0746E {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6355e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6356f;

    public C0762k(int i6) {
        this.f6355e = i6;
        switch (i6) {
            case 1:
                this.f6356f = new ArrayList();
                return;
            default:
                return;
        }
    }

    @Override // c0.AbstractC0746E
    public final void b(C0750I c0750i) {
        switch (this.f6355e) {
            case 0:
                Notification.BigTextStyle bigText = new Notification.BigTextStyle(c0750i.f6293b).setBigContentTitle(this.f6289b).bigText((CharSequence) this.f6356f);
                if (this.f6291d) {
                    bigText.setSummaryText(this.f6290c);
                    return;
                }
                return;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(c0750i.f6293b).setBigContentTitle(this.f6289b);
                if (this.f6291d) {
                    bigContentTitle.setSummaryText(this.f6290c);
                }
                Iterator it = ((ArrayList) this.f6356f).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                return;
        }
    }

    @Override // c0.AbstractC0746E
    public final String d() {
        switch (this.f6355e) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    @Override // c0.AbstractC0746E
    public final void e(Bundle bundle) {
        switch (this.f6355e) {
            case 0:
                super.e(bundle);
                this.f6356f = bundle.getCharSequence("android.bigText");
                return;
            default:
                super.e(bundle);
                ArrayList arrayList = (ArrayList) this.f6356f;
                arrayList.clear();
                if (bundle.containsKey("android.textLines")) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
                    return;
                }
                return;
        }
    }
}
