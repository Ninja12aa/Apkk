package com.usdk.android;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import com.citymarket.nuevaapp.R;

/* JADX INFO: loaded from: classes3.dex */
public class AuthActivity extends U {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f26024v = false;

    @Override // androidx.fragment.app.ActivityC1473j, p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_auth);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        UsdkThreeDS2ServiceImpl.f26112i.getClass();
        Log.e("AuthActivity", "Transaction state has been lost so there is not ability to continue transaction.");
        k(bundle != null ? bundle.getString("threeDsTransIdKey") : null);
    }

    @Override // p158k.d, androidx.fragment.app.ActivityC1473j, android.app.Activity
    public final void onDestroy() {
        if (this.f26024v) {
            throw null;
        }
        super.onDestroy();
    }

    @Override // p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        throw null;
    }
}
