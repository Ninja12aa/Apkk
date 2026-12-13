package I;

import android.app.Notification;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: I.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0066o extends J {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2969e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2970f;

    public C0066o(int i9) {
        this.f2969e = i9;
        switch (i9) {
            case 1:
                this.f2970f = new ArrayList();
                break;
        }
    }

    @Override // I.J
    public final void b(H1.E e9) {
        switch (this.f2969e) {
            case 0:
                Notification.BigTextStyle bigText = new Notification.BigTextStyle((Notification.Builder) e9.f2521d).setBigContentTitle(this.f2892b).bigText((CharSequence) this.f2970f);
                if (this.f2894d) {
                    bigText.setSummaryText(this.f2893c);
                    break;
                }
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) e9.f2521d).setBigContentTitle(this.f2892b);
                if (this.f2894d) {
                    bigContentTitle.setSummaryText(this.f2893c);
                }
                Iterator it = ((ArrayList) this.f2970f).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                break;
        }
    }

    @Override // I.J
    public final String c() {
        switch (this.f2969e) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    @Override // I.J
    public final void d(Bundle bundle) {
        switch (this.f2969e) {
            case 0:
                super.d(bundle);
                this.f2970f = bundle.getCharSequence("android.bigText");
                break;
            default:
                super.d(bundle);
                ArrayList arrayList = (ArrayList) this.f2970f;
                arrayList.clear();
                if (bundle.containsKey("android.textLines")) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
                    break;
                }
                break;
        }
    }
}
