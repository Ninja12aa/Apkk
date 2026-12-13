package pub.devrel.easypermissions;

import L0.w;
import O1.a;
import O1.e;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.linn.datcel.R;
import k.AbstractActivityC0897g;
import k.C0892b;
import k.C0896f;
import k.DialogInterfaceC0895e;
import u8.b;

/* loaded from: classes.dex */
public class AppSettingsDialogHolderActivity extends AbstractActivityC0897g implements DialogInterface.OnClickListener {

    /* renamed from: L, reason: collision with root package name */
    public DialogInterfaceC0895e f15102L;

    /* renamed from: M, reason: collision with root package name */
    public int f15103M;

    public AppSettingsDialogHolderActivity() {
        ((e) this.f11874d.f3032d).g("androidx:appcompat", new a(this));
        m(new C0896f(this));
    }

    @Override // l0.AbstractActivityC0918A, f.l, android.app.Activity
    public final void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        setResult(i10, intent);
        finish();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        if (i9 == -1) {
            Intent data = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", getPackageName(), null));
            data.addFlags(this.f15103M);
            startActivityForResult(data, 7534);
        } else {
            if (i9 != -2) {
                throw new IllegalStateException(h.e.i(i9, "Unknown button type: "));
            }
            setResult(0);
            finish();
        }
    }

    @Override // l0.AbstractActivityC0918A, f.l, I.AbstractActivityC0059h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AppSettingsDialogHolderActivity appSettingsDialogHolderActivity;
        super.onCreate(bundle);
        Intent intent = getIntent();
        b bVar = (b) intent.getParcelableExtra("extra_app_settings");
        if (bVar == null) {
            Log.e("EasyPermissions", "Intent contains null value for EXTRA_APP_SETTINGS: intent=" + intent + ", extras=" + intent.getExtras());
            appSettingsDialogHolderActivity = this;
            bVar = new b(appSettingsDialogHolderActivity, TextUtils.isEmpty(null) ? getString(R.string.rationale_ask_again) : null, TextUtils.isEmpty(null) ? getString(R.string.title_settings_dialog) : null, TextUtils.isEmpty(null) ? getString(android.R.string.ok) : null, TextUtils.isEmpty(null) ? getString(android.R.string.cancel) : null, 16061);
        } else {
            appSettingsDialogHolderActivity = this;
        }
        appSettingsDialogHolderActivity.f15103M = bVar.f16724t;
        int i9 = bVar.f16718a;
        w wVar = i9 != -1 ? new w((Context) this, i9) : new w(this);
        C0892b c0892b = (C0892b) wVar.f4274b;
        c0892b.f13529k = false;
        c0892b.f13522d = bVar.f16720c;
        c0892b.f13524f = bVar.f16719b;
        c0892b.f13525g = bVar.f16721d;
        c0892b.f13526h = appSettingsDialogHolderActivity;
        c0892b.f13527i = bVar.f16722e;
        c0892b.f13528j = appSettingsDialogHolderActivity;
        DialogInterfaceC0895e e9 = wVar.e();
        e9.show();
        appSettingsDialogHolderActivity.f15102L = e9;
    }

    @Override // k.AbstractActivityC0897g, l0.AbstractActivityC0918A, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        DialogInterfaceC0895e dialogInterfaceC0895e = this.f15102L;
        if (dialogInterfaceC0895e == null || !dialogInterfaceC0895e.isShowing()) {
            return;
        }
        this.f15102L.dismiss();
    }
}
