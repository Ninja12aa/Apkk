package com.medallia.digital.mobilesdk;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.medallia.digital.mobilesdk.w3;

/* loaded from: classes3.dex */
public class MedalliaFullFormActivity extends l4 {

    /* renamed from: m, reason: collision with root package name */
    private Toolbar f22928m;

    /* renamed from: n, reason: collision with root package name */
    private TextView f22929n;

    private String i() {
        x3 localization;
        String string = getString(R.string.back);
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService("accessibility");
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (localization = t0.c().a().getLocalization()) == null) {
                return string;
            }
            ResourceContract f10 = localization.f();
            String a10 = w3.d().a(f10 != null ? f10.getLocalUrl() : null, this.f23812a.getFormLanguage(), w3.c.BACK, (w3.a) null);
            return !TextUtils.isEmpty(a10) ? a10 : string;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return string;
        }
    }

    private void j() {
        t5 t5Var;
        h2 h2Var = this.f23812a;
        if (h2Var != null) {
            String title = h2Var.getTitle();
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
            if (!TextUtils.isEmpty(title)) {
                this.f22929n.setText(title);
            }
            if (!TextUtils.isEmpty(titleBackgroundColor)) {
                try {
                    this.f22928m.setBackgroundColor(Color.parseColor(titleBackgroundColor));
                } catch (Exception unused2) {
                    z3.f("Error on set title background color");
                }
            }
            if (TextUtils.isEmpty(titleTextColor)) {
                return;
            }
            try {
                this.f22929n.setTextColor(Color.parseColor(titleTextColor));
                Drawable navigationIcon = this.f22928m.getNavigationIcon();
                if (navigationIcon != null) {
                    navigationIcon.setColorFilter(Color.parseColor(titleTextColor), PorterDuff.Mode.MULTIPLY);
                }
            } catch (Exception unused3) {
                z3.f("Error on set title text color");
            }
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
        setContentView(R.layout.medallia_activity_full_form);
        Toolbar toolbar = (Toolbar) findViewById(R.id.medallia_toolbar);
        this.f22928m = toolbar;
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().A(false);
            getSupportActionBar().x(true);
            getSupportActionBar().D(i());
        }
        this.f22929n = (TextView) findViewById(R.id.medallia_title_text_view);
        j();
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

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        e();
        return true;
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
