package p238p0;

import android.app.Notification;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class z extends B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<CharSequence> f34351e = new ArrayList<>();

    public z() {
    }

    public z(w wVar) {
        g(wVar);
    }

    @Override // p238p0.B
    public final void b(C c10) {
        Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(c10.f34179b).setBigContentTitle(this.f34175b);
        if (this.f34177d) {
            bigContentTitle.setSummaryText(this.f34176c);
        }
        Iterator<CharSequence> it = this.f34351e.iterator();
        while (it.hasNext()) {
            bigContentTitle.addLine(it.next());
        }
    }

    @Override // p238p0.B
    public final void c(@NonNull Bundle bundle) {
        super.c(bundle);
        bundle.remove("android.textLines");
    }

    @Override // p238p0.B
    @NonNull
    public final String e() {
        return "androidx.core.app.NotificationCompat$InboxStyle";
    }

    @Override // p238p0.B
    public final void f(@NonNull Bundle bundle) {
        super.f(bundle);
        ArrayList<CharSequence> arrayList = this.f34351e;
        arrayList.clear();
        if (bundle.containsKey("android.textLines")) {
            Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
        }
    }
}
