package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0915o3;
import com.google.android.gms.internal.measurement.F3;

/* loaded from: classes.dex */
public class GoogleAnalyticsServerPreviewActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F3 e6 = F3.e(this, null);
        Intent intent = getIntent();
        e6.getClass();
        e6.c(new C0915o3(e6, intent, 3));
        finish();
    }
}
