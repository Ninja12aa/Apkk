package com.onesignal;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.onesignal.a;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class PermissionsActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    private static final String f24889c = "com.onesignal.PermissionsActivity";

    /* renamed from: d, reason: collision with root package name */
    private static boolean f24890d;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f24891e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f24892f;

    /* renamed from: g, reason: collision with root package name */
    private static a.b f24893g;

    /* renamed from: h, reason: collision with root package name */
    private static final HashMap f24894h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private String f24895a;

    /* renamed from: b, reason: collision with root package name */
    private String f24896b;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int[] f24897a;

        a(int[] iArr) {
            this.f24897a = iArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = this.f24897a;
            boolean z10 = false;
            if (iArr.length > 0 && iArr[0] == 0) {
                z10 = true;
            }
            c cVar = (c) PermissionsActivity.f24894h.get(PermissionsActivity.this.f24895a);
            if (cVar == null) {
                throw new RuntimeException("Missing handler for permissionRequestType: " + PermissionsActivity.this.f24895a);
            }
            if (z10) {
                cVar.a();
            } else {
                cVar.b(PermissionsActivity.this.h());
            }
        }
    }

    class b extends a.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24899a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24900b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f24901c;

        b(String str, String str2, Class cls) {
            this.f24899a = str;
            this.f24900b = str2;
            this.f24901c = cls;
        }

        @Override // com.onesignal.a.b
        public void a(Activity activity) {
            if (activity.getClass().equals(PermissionsActivity.class)) {
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) PermissionsActivity.class);
            intent.setFlags(131072);
            intent.putExtra("INTENT_EXTRA_PERMISSION_TYPE", this.f24899a).putExtra("INTENT_EXTRA_ANDROID_PERMISSION_STRING", this.f24900b).putExtra("INTENT_EXTRA_CALLBACK_CLASS", this.f24901c.getName());
            activity.startActivity(intent);
            activity.overridePendingTransition(s4.f25588a, s4.f25589b);
        }
    }

    interface c {
        void a();

        void b(boolean z10);
    }

    private void d(Bundle bundle) {
        if (Build.VERSION.SDK_INT < 23) {
            finish();
            overridePendingTransition(s4.f25588a, s4.f25589b);
            return;
        }
        g(bundle);
        this.f24895a = bundle.getString("INTENT_EXTRA_PERMISSION_TYPE");
        String string = bundle.getString("INTENT_EXTRA_ANDROID_PERMISSION_STRING");
        this.f24896b = string;
        f(string);
    }

    public static void e(String str, c cVar) {
        f24894h.put(str, cVar);
    }

    private void f(String str) {
        if (f24890d) {
            return;
        }
        f24890d = true;
        f24892f = true ^ d.b(this, str);
        d.a(this, new String[]{str}, 2);
    }

    private void g(Bundle bundle) {
        String string = bundle.getString("INTENT_EXTRA_CALLBACK_CLASS");
        try {
            Class.forName(string);
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Could not find callback class for PermissionActivity: " + string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        return f24891e && f24892f && !d.b(this, this.f24896b);
    }

    static void i(boolean z10, String str, String str2, Class cls) {
        if (f24890d) {
            return;
        }
        f24891e = z10;
        f24893g = new b(str, str2, cls);
        com.onesignal.a b10 = com.onesignal.b.b();
        if (b10 != null) {
            b10.b(f24889c, f24893g);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w3.O0(this);
        d(getIntent().getExtras());
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent.getExtras());
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        f24890d = false;
        if (i10 == 2) {
            new Handler().postDelayed(new a(iArr), 500L);
        }
        com.onesignal.a b10 = com.onesignal.b.b();
        if (b10 != null) {
            b10.q(f24889c);
        }
        finish();
        overridePendingTransition(s4.f25588a, s4.f25589b);
    }
}
