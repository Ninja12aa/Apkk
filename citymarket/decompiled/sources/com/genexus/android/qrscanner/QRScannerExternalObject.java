package com.genexus.android.qrscanner;

import aa.g;
import aa.k;
import android.content.Intent;
import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.m;
import com.genexus.android.qrscanner.QRScannerActivity;
import ha.r;
import java.util.List;
import o9.t;
import o9.w;
import r3.d;
import r3.l;
import x2.h1;

/* loaded from: classes.dex */
public final class QRScannerExternalObject extends h {
    private static final String METHOD_SCAN = "ScanBarcode";
    private static final String METHOD_SCAN_LOOP = "ScanInLoop";
    public static final String NAME = "GeneXus.SD.Scanner";
    private static final int REQUEST_CODE = 30;
    public static final String VALUE_SEPARATOR = ";;";
    private final b methodScan;
    private final c methodScanLoop;
    public static final a Companion = new a(null);
    private static final String[] PERMISSIONS = {"android.permission.CAMERA"};

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public static final class b implements h.e {
        b() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public m a(int i10, int i11, Intent intent) {
            String stringExtra;
            return (i10 == 30 && i11 == -1) ? (intent == null || (stringExtra = intent.getStringExtra("result")) == null) ? m.f7138h : m.f7135e.i(stringExtra) : m.f7138h;
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public m invoke(List list) {
            l lVar;
            k.f(list, "parameters");
            if (list.size() == 1) {
                Object obj = list.get(0);
                k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.base.model.ValueCollection");
                lVar = (l) obj;
            } else {
                lVar = null;
            }
            l lVar2 = lVar;
            QRScannerActivity.a aVar = QRScannerActivity.f7763p;
            h1 context = QRScannerExternalObject.this.getContext();
            k.e(context, "context");
            QRScannerExternalObject.this.startActivityForResult(QRScannerActivity.a.b(aVar, context, false, false, lVar2, 6, null), 30);
            return m.f7137g;
        }
    }

    public static final class c implements h.e {

        static final class a extends aa.l implements z9.l {

            /* renamed from: b, reason: collision with root package name */
            public static final a f7767b = new a();

            a() {
                super(1);
            }

            @Override // z9.l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean j(String str) {
                k.f(str, "s");
                return Boolean.valueOf(str.length() == 0);
            }
        }

        c() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public m a(int i10, int i11, Intent intent) {
            String stringExtra;
            List q02;
            if (i10 != 30 || i11 != -1) {
                return m.f7138h;
            }
            if (intent == null || (stringExtra = intent.getStringExtra("result")) == null) {
                return m.f7138h;
            }
            q02 = r.q0(stringExtra, new String[]{QRScannerExternalObject.VALUE_SEPARATOR}, false, 0, 6, null);
            List W = w.W(q02);
            t.w(W, a.f7767b);
            t3.a l10 = d.l("GeneXus.SD.ScannedBarcodes", W);
            k.e(l10, "newSdtCollection(\"GeneXu…ScannedBarcodes\", values)");
            return m.f7135e.i(l10);
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public m invoke(List list) {
            l lVar;
            k.f(list, "parameters");
            boolean parseBoolean = Boolean.parseBoolean(list.get(0).toString());
            if (list.size() == 2) {
                Object obj = list.get(1);
                k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.base.model.ValueCollection");
                lVar = (l) obj;
            } else {
                lVar = null;
            }
            QRScannerActivity.a aVar = QRScannerActivity.f7763p;
            h1 context = QRScannerExternalObject.this.getContext();
            k.e(context, "context");
            QRScannerExternalObject.this.startActivityForResult(aVar.a(context, true, parseBoolean, lVar), 30);
            return m.f7137g;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRScannerExternalObject(x2.m mVar) {
        super(mVar);
        k.f(mVar, "action");
        b bVar = new b();
        this.methodScan = bVar;
        c cVar = new c();
        this.methodScanLoop = cVar;
        String[] strArr = PERMISSIONS;
        addMethodHandlerRequestingPermissions(METHOD_SCAN, 0, strArr, bVar);
        addMethodHandlerRequestingPermissions(METHOD_SCAN, 1, strArr, bVar);
        addMethodHandlerRequestingPermissions(METHOD_SCAN_LOOP, 1, strArr, cVar);
        addMethodHandlerRequestingPermissions(METHOD_SCAN_LOOP, 2, strArr, cVar);
    }
}
