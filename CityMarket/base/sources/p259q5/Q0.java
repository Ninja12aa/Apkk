package p259q5;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Objects;
import p227o5.C3125b;
import p227o5.C3128e;
import p275r5.B;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0 f34987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R0 f34988b;

    public Q0(R0 r10, O0 o10) {
        Objects.requireNonNull(r10);
        this.f34988b = r10;
        this.f34987a = o10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R0 r10 = this.f34988b;
        if (r10.f34989b) {
            O0 o10 = this.f34987a;
            C3125b c3125b = o10.f34982b;
            if (c3125b.t()) {
                InterfaceC3199j interfaceC3199j = r10.f35126a;
                Activity activityB = r10.b();
                PendingIntent pendingIntent = c3125b.f33889c;
                C3247p.h(pendingIntent);
                int i10 = o10.f34981a;
                int i11 = GoogleApiActivity.f17114b;
                Intent intent = new Intent(activityB, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i10);
                intent.putExtra("notify_manager", false);
                interfaceC3199j.startActivityForResult(intent, 1);
                return;
            }
            Activity activityB2 = r10.b();
            int i12 = c3125b.f33888b;
            C3128e c3128e = r10.f34992e;
            if (c3128e.b(activityB2, i12, null) != null) {
                c3128e.f(r10.b(), r10.f35126a, c3125b.f33888b, r10);
                return;
            }
            if (c3125b.f33888b != 18) {
                int i13 = o10.f34981a;
                r10.f34990c.set(null);
                r10.j(c3125b, i13);
                return;
            }
            Activity activityB3 = r10.b();
            ProgressBar progressBar = new ProgressBar(activityB3, null, R.attr.progressBarStyleLarge);
            progressBar.setIndeterminate(true);
            progressBar.setVisibility(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(activityB3);
            builder.setView(progressBar);
            builder.setMessage(B.b(activityB3, 18));
            builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
            AlertDialog alertDialogCreate = builder.create();
            C3128e.j(activityB3, alertDialogCreate, "GooglePlayServicesUpdatingDialog", r10);
            C3128e.i(r10.b().getApplicationContext(), new P0(this, alertDialogCreate));
        }
    }
}
