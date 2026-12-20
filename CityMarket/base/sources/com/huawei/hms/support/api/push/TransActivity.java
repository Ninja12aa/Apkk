package com.huawei.hms.support.api.push;

import B8.h;
import android.app.Activity;
import android.os.Bundle;
import com.citymarket.nuevaapp.R;

/* JADX INFO: loaded from: classes3.dex */
public class TransActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.hwpush_trans_activity);
        getWindow().addFlags(67108864);
        h.d(this, getIntent());
        finish();
    }
}
