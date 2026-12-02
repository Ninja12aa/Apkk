package v2;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p implements DialogInterface.OnClickListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13807H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Intent f13808L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f13809M;

    public /* synthetic */ p(Intent intent, Object obj, int i6) {
        this.f13807H = i6;
        this.f13808L = intent;
        this.f13809M = obj;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, u2.i] */
    public final void a() {
        switch (this.f13807H) {
            case 0:
                Intent intent = this.f13808L;
                if (intent != null) {
                    ((GoogleApiActivity) this.f13809M).startActivityForResult(intent, 2);
                    return;
                }
                return;
            default:
                Intent intent2 = this.f13808L;
                if (intent2 != null) {
                    this.f13809M.startActivityForResult(intent2, 2);
                    return;
                }
                return;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e5) {
                String str = "Failed to start resolution intent.";
                if (true == Build.FINGERPRINT.contains("generic")) {
                    str = "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.";
                }
                Log.e("DialogRedirect", str, e5);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
