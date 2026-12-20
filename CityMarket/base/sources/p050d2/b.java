package p050d2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import p238p0.E;
import p238p0.w;

/* JADX INFO: compiled from: BackgroundNotification.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f26381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Integer f26382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f26383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public w f26384d;

    public b(@NonNull Context context, @NonNull String str, @NonNull Integer num, d dVar) {
        this.f26381a = context;
        this.f26382b = num;
        this.f26383c = str;
        w wVar = new w(context, str);
        wVar.f34326l = 1;
        this.f26384d = wVar;
        a(dVar, false);
    }

    public final void a(d dVar, boolean z10) {
        PendingIntent activity;
        a aVar = dVar.f26389d;
        String str = aVar.f26379a;
        Context context = this.f26381a;
        int identifier = context.getResources().getIdentifier(str, aVar.f26380b, context.getPackageName());
        if (identifier == 0) {
            context.getResources().getIdentifier("ic_launcher.png", "mipmap", context.getPackageName());
        }
        w wVar = this.f26384d;
        wVar.getClass();
        wVar.f34319e = w.b(dVar.f26386a);
        wVar.f34311N.icon = identifier;
        wVar.f34320f = w.b(dVar.f26387b);
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setPackage(null);
            launchIntentForPackage.setFlags(270532608);
            activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, 201326592);
        } else {
            activity = null;
        }
        wVar.f34321g = activity;
        wVar.d(2, dVar.f26392g);
        this.f26384d = wVar;
        Integer num = dVar.f26393h;
        if (num != null) {
            wVar.f34300C = num.intValue();
            this.f26384d = wVar;
        }
        if (z10) {
            E.b(context).c(null, this.f26382b.intValue(), this.f26384d.a());
        }
    }
}
