package com.medallia.digital.mobilesdk;

import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class MedalliaFullFormActivity extends AbstractActivityC2525f2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Toolbar f24036r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f24037s;

    private void q() {
        O2 o10;
        O0 o11 = this.f24702a;
        if (o11 != null) {
            String title = o11.getTitle();
            String titleTextColor = this.f24702a.getTitleTextColor();
            String titleBackgroundColor = this.f24702a.getTitleBackgroundColor();
            try {
                if (this.f24702a.isDarkModeEnabled() && (o10 = this.f24711j) != null) {
                    titleBackgroundColor = o10.b().b();
                    titleTextColor = this.f24711j.c().b();
                }
            } catch (Exception unused) {
                J1.f("Error on set title text and background dark mode color");
            }
            if (this.f24702a.isRtl()) {
                try {
                    this.f24036r.setLayoutDirection(1);
                    this.f24036r.setTextDirection(4);
                } catch (Exception unused2) {
                    J1.f("Error on set toolbar direction to RTL");
                }
            } else {
                try {
                    this.f24036r.setLayoutDirection(0);
                    this.f24036r.setTextDirection(3);
                } catch (Exception unused3) {
                    J1.f("Error on set toolbar direction to LTR");
                }
            }
            if (!TextUtils.isEmpty(title)) {
                this.f24712k.setText(title);
                m();
            }
            if (!TextUtils.isEmpty(titleBackgroundColor)) {
                try {
                    int color = Color.parseColor(titleBackgroundColor);
                    this.f24036r.setBackgroundColor(color);
                    this.f24037s.setBackgroundColor(color);
                } catch (Exception unused4) {
                    J1.f("Error on set title background color");
                }
            }
            if (TextUtils.isEmpty(titleTextColor)) {
                return;
            }
            try {
                this.f24712k.setTextColor(Color.parseColor(titleTextColor));
                Drawable navigationIcon = this.f24036r.getNavigationIcon();
                if (navigationIcon != null) {
                    navigationIcon.setColorFilter(Color.parseColor(titleTextColor), PorterDuff.Mode.MULTIPLY);
                }
            } catch (Exception unused5) {
                J1.f("Error on set title text color");
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.MedalliaWebView.e
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.MedalliaWebView.e
    public /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, android.app.Activity, android.view.Window.Callback
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2
    public View f() {
        return findViewById(R.id.medallia_form_layout);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, android.app.Activity
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2
    public int g() {
        return 0;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2
    public void j() {
        setContentView(R.layout.medallia_activity_full_form);
        this.f24036r = (Toolbar) findViewById(R.id.medallia_toolbar);
        this.f24037s = findViewById(R.id.medallia_delimiter);
        setSupportActionBar(this.f24036r);
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
            getSupportActionBar().n(true);
            getSupportActionBar().p(p());
        }
        this.f24712k = (TextView) findViewById(R.id.medallia_title_text_view);
        q();
    }

    @Override // com.medallia.digital.mobilesdk.N0
    public void mediaCaptureResult(String str) {
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2
    public boolean n() {
        if (Build.VERSION.SDK_INT < 29) {
            return true;
        }
        try {
            return Settings.Secure.getInt(getContentResolver(), "navigation_mode") != 2;
        } catch (Exception e10) {
            J1.b(e10.getMessage());
            return true;
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p079f.j, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.N0
    public /* bridge */ /* synthetic */ void onClose() {
        super.onClose();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p158k.d, p079f.j, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p158k.d, androidx.fragment.app.ActivityC1473j, android.app.Activity
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p158k.d, android.app.Activity, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        e();
        return true;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.N0
    public /* bridge */ /* synthetic */ void onReady() {
        super.onReady();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, androidx.fragment.app.ActivityC1473j, p079f.j, android.app.Activity
    public /* bridge */ /* synthetic */ void onRequestPermissionsResult(int i10, @NotNull String[] strArr, @NotNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    public String p() {
        H1 localization;
        String string = getString(R.string.back);
        try {
            O0 o10 = this.f24702a;
            if (o10 != null && o10.getCloseOrBackWcagString() != null && !this.f24702a.getCloseOrBackWcagString().isEmpty()) {
                return this.f24702a.getCloseOrBackWcagString();
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService("accessibility");
            if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (localization = V.c().a().getLocalization()) != null) {
                ResourceContract resourceContractF = localization.f();
                String strA = G1.e().a(resourceContractF != null ? resourceContractF.getLocalUrl() : null, this.f24702a.getFormLanguage(), G1.c.BACK, (G1.a) null);
                if (!TextUtils.isEmpty(strA)) {
                    return strA;
                }
            }
            return string;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return string;
        }
    }
}
