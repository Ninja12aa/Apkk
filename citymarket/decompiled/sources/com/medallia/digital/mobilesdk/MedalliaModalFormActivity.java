package com.medallia.digital.mobilesdk;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.medallia.digital.mobilesdk.w3;

/* loaded from: classes3.dex */
public class MedalliaModalFormActivity extends l4 {

    /* renamed from: m, reason: collision with root package name */
    private ImageView f22930m;

    /* renamed from: n, reason: collision with root package name */
    private TextView f22931n;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MedalliaModalFormActivity.this.e();
        }
    }

    private void i() {
        this.f22930m.setOnClickListener(new a());
    }

    private void j() {
        x3 localization;
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService("accessibility");
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (localization = t0.c().a().getLocalization()) == null) {
                return;
            }
            ResourceContract f10 = localization.f();
            String a10 = w3.d().a(f10 != null ? f10.getLocalUrl() : null, this.f23812a.getFormLanguage(), w3.c.CLOSE, (w3.a) null);
            if (TextUtils.isEmpty(a10)) {
                return;
            }
            this.f22930m.setContentDescription(a10);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void k() {
        t5 t5Var;
        this.f22931n.setText(this.f23812a.getTitle());
        String titleTextColor = this.f23812a.getTitleTextColor();
        String titleBackgroundColor = this.f23812a.getTitleBackgroundColor();
        try {
            if (this.f23812a.isDarkModeEnabled() && (t5Var = this.f23820i) != null) {
                titleBackgroundColor = t5Var.b().b();
                titleTextColor = this.f23820i.c().b();
            }
        } catch (Exception unused) {
            z3.f("Error on set title text and background dark mode color");
        }
        if (!TextUtils.isEmpty(titleTextColor)) {
            try {
                this.f22931n.setTextColor(Color.parseColor(titleTextColor));
                this.f22930m.setColorFilter(Color.parseColor(titleTextColor), PorterDuff.Mode.SRC_IN);
            } catch (Exception unused2) {
                z3.f("Error on set title text color");
            }
        }
        if (TextUtils.isEmpty(titleBackgroundColor)) {
            return;
        }
        try {
            this.f22931n.setBackgroundColor(Color.parseColor(titleBackgroundColor));
        } catch (Exception unused3) {
            z3.f("Error on set title background color");
        }
    }

    @Override // com.medallia.digital.mobilesdk.l4, com.medallia.digital.mobilesdk.MedalliaWebView.e
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // com.medallia.digital.mobilesdk.l4, com.medallia.digital.mobilesdk.MedalliaWebView.e
    public /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // com.medallia.digital.mobilesdk.l4
    protected void f() {
        setContentView(R.layout.medallia_activity_modal_form);
        this.f22930m = (ImageView) findViewById(R.id.medallia_modal_close_button);
        this.f22931n = (TextView) findViewById(R.id.medallia_typ_form_title);
        j();
        k();
        i();
    }

    @Override // com.medallia.digital.mobilesdk.l4, android.app.Activity
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.medallia.digital.mobilesdk.g2
    public void mediaCaptureResult(String str) {
    }

    @Override // com.medallia.digital.mobilesdk.l4, androidx.activity.ComponentActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.medallia.digital.mobilesdk.l4, com.medallia.digital.mobilesdk.g2
    public /* bridge */ /* synthetic */ void onClose() {
        super.onClose();
    }

    @Override // com.medallia.digital.mobilesdk.l4, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.medallia.digital.mobilesdk.l4, com.medallia.digital.mobilesdk.g2
    public /* bridge */ /* synthetic */ void onReady() {
        super.onReady();
    }

    @Override // com.medallia.digital.mobilesdk.l4, androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }
}
