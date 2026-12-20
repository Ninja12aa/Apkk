package com.genexus.android.qrscanner;

import aa.g;
import aa.k;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.d;
import com.genexus.android.qrscanner.QRScannerInlineControl;
import f6.n;
import f6.o;
import java.util.ArrayList;
import r3.l;
import u3.g0;

/* loaded from: classes.dex */
public final class QRScannerActivity extends d implements QRScannerInlineControl.b {

    /* renamed from: p, reason: collision with root package name */
    public static final a f7763p = new a(null);

    /* renamed from: o, reason: collision with root package name */
    private QRScannerInlineControl f7764o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public static /* synthetic */ Intent b(a aVar, Context context, boolean z10, boolean z11, l lVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            if ((i10 & 8) != 0) {
                lVar = null;
            }
            return aVar.a(context, z10, z11, lVar);
        }

        public final Intent a(Context context, boolean z10, boolean z11, l lVar) {
            k.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) QRScannerActivity.class);
            intent.putExtra("loop", z10);
            intent.putExtra("beep", z11);
            if (lVar != null) {
                intent.putExtra("barcodeTypes", lVar);
            }
            return intent;
        }
    }

    @Override // androidx.appcompat.app.d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        g0.f34456a.getLifecycle().g(this, context);
    }

    @Override // com.genexus.android.qrscanner.QRScannerInlineControl.b
    public void e(int i10, String str) {
        k.f(str, "value");
        Intent intent = new Intent();
        intent.putExtra("result", str);
        setResult(i10, intent);
        finish();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(o.f27830b);
        boolean booleanExtra = getIntent().getBooleanExtra("loop", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("beep", false);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("barcodeTypes");
        View findViewById = findViewById(n.f27827c);
        k.e(findViewById, "findViewById(R.id.scanner_inline_view)");
        QRScannerInlineControl qRScannerInlineControl = (QRScannerInlineControl) findViewById;
        this.f7764o = qRScannerInlineControl;
        if (qRScannerInlineControl == null) {
            k.s("scannerControl");
            qRScannerInlineControl = null;
        }
        qRScannerInlineControl.R(booleanExtra, booleanExtra2, stringArrayListExtra, this);
    }
}
