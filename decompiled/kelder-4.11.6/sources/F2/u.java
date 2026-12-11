package F2;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;

/* loaded from: classes.dex */
public final class u implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f1614b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1615c;

    public /* synthetic */ u(Intent intent, Object obj, int i5) {
        this.f1613a = i5;
        this.f1614b = intent;
        this.f1615c = obj;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [E2.f, java.lang.Object] */
    public final void a() {
        switch (this.f1613a) {
            case 0:
                Intent intent = this.f1614b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f1615c).startActivityForResult(intent, 2);
                    break;
                }
                break;
            default:
                Intent intent2 = this.f1614b;
                if (intent2 != null) {
                    this.f1615c.startActivityForResult(intent2, 2);
                    break;
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e6) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e6);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
