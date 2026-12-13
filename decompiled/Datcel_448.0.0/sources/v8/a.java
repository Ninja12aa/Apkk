package v8;

import I.AbstractC0053b;
import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.crypto.tink.internal.g;
import k.AbstractActivityC0897g;
import l0.C0930M;
import u8.d;
import u8.e;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17211b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Activity activity, int i9) {
        super(activity);
        this.f17211b = i9;
    }

    @Override // com.google.crypto.tink.internal.g
    public final void b(int i9, String... strArr) {
        switch (this.f17211b) {
            case 0:
                AbstractC0053b.e((Activity) this.f10757a, strArr, i9);
                break;
            default:
                AbstractC0053b.e((Activity) this.f10757a, strArr, i9);
                break;
        }
    }

    @Override // com.google.crypto.tink.internal.g
    public final Context c() {
        switch (this.f17211b) {
        }
        return (Activity) this.f10757a;
    }

    @Override // com.google.crypto.tink.internal.g
    public final boolean i(String str) {
        switch (this.f17211b) {
        }
        return AbstractC0053b.f((Activity) this.f10757a, str);
    }

    @Override // com.google.crypto.tink.internal.g
    public final void j(String str, String str2, String str3, int i9, String... strArr) {
        boolean isStateSaved;
        switch (this.f17211b) {
            case 0:
                FragmentManager fragmentManager = ((Activity) this.f10757a).getFragmentManager();
                if (!(fragmentManager.findFragmentByTag("RationaleDialogFragment") instanceof d)) {
                    d dVar = new d();
                    Bundle bundle = new Bundle();
                    bundle.putString("positiveButton", str2);
                    bundle.putString("negativeButton", str3);
                    bundle.putString("rationaleMsg", str);
                    bundle.putInt("theme", i9);
                    bundle.putInt("requestCode", 1452);
                    bundle.putStringArray("permissions", strArr);
                    dVar.setArguments(bundle);
                    if (Build.VERSION.SDK_INT >= 26) {
                        isStateSaved = fragmentManager.isStateSaved();
                        if (isStateSaved) {
                        }
                    }
                    if (!dVar.f16727a) {
                        dVar.show(fragmentManager, "RationaleDialogFragment");
                        break;
                    }
                } else {
                    Log.d("ActPermissionHelper", "Found existing fragment, not showing rationale.");
                    break;
                }
                break;
            default:
                C0930M p9 = ((AbstractActivityC0897g) ((Activity) this.f10757a)).p();
                if (!(p9.C("RationaleDialogFragmentCompat") instanceof e)) {
                    e eVar = new e();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("positiveButton", str2);
                    bundle2.putString("negativeButton", str3);
                    bundle2.putString("rationaleMsg", str);
                    bundle2.putInt("theme", i9);
                    bundle2.putInt("requestCode", 1452);
                    bundle2.putStringArray("permissions", strArr);
                    eVar.X(bundle2);
                    if (!p9.O()) {
                        eVar.c0(p9, "RationaleDialogFragmentCompat");
                        break;
                    }
                } else {
                    Log.d("BSPermissionsHelper", "Found existing fragment, not showing rationale.");
                    break;
                }
                break;
        }
    }
}
