package com.genexus.android.qrscanner;

import aa.k;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.g;
import c8.c;
import com.genexus.android.core.controls.c1;
import com.genexus.android.qrscanner.QRScannerInlineControl;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.Barcode;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.common.InputImage;
import d3.a;
import f6.n;
import f6.o;
import f6.p;
import io.fotoapparat.view.CameraView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import n9.u;
import o9.w;
import u3.g0;
import z7.a;
import z9.l;

/* loaded from: classes.dex */
public final class QRScannerInlineControl extends RelativeLayout implements c1, d3.a, View.OnClickListener {

    /* renamed from: q, reason: collision with root package name */
    public static final a f7768q = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f7769a;

    /* renamed from: b, reason: collision with root package name */
    private z7.a f7770b;

    /* renamed from: c, reason: collision with root package name */
    private l f7771c;

    /* renamed from: d, reason: collision with root package name */
    private BarcodeScanner f7772d;

    /* renamed from: e, reason: collision with root package name */
    private f6.d f7773e;

    /* renamed from: f, reason: collision with root package name */
    private CameraView f7774f;

    /* renamed from: g, reason: collision with root package name */
    private g f7775g;

    /* renamed from: h, reason: collision with root package name */
    private g f7776h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7777i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7778j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7779k;

    /* renamed from: l, reason: collision with root package name */
    private long f7780l;

    /* renamed from: m, reason: collision with root package name */
    private MediaPlayer f7781m;

    /* renamed from: n, reason: collision with root package name */
    private List f7782n;

    /* renamed from: o, reason: collision with root package name */
    private List f7783o;

    /* renamed from: p, reason: collision with root package name */
    private b f7784p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public interface b {
        void e(int i10, String str);
    }

    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7785a;

        static {
            int[] iArr = new int[a.EnumC0187a.values().length];
            iArr[a.EnumC0187a.ACTIVITY_RESUMED.ordinal()] = 1;
            iArr[a.EnumC0187a.ACTIVITY_PAUSED.ordinal()] = 2;
            iArr[a.EnumC0187a.ACTIVITY_STOPPED.ordinal()] = 3;
            f7785a = iArr;
        }
    }

    public static final class d implements l {
        d() {
        }

        public void a(s8.a aVar) {
            k.f(aVar, "frame");
            QRScannerInlineControl.this.O(aVar);
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((s8.a) obj);
            return u.f31761a;
        }
    }

    static final class e extends aa.l implements l {

        /* renamed from: b, reason: collision with root package name */
        public static final e f7787b = new e();

        e() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c8.c j(Iterable iterable) {
            k.f(iterable, "$this$lensPosition");
            return c.a.f5793a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QRScannerInlineControl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null);
        k.f(context, "context");
        k.f(attributeSet, "attrs");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(QRScannerInlineControl qRScannerInlineControl, boolean z10) {
        k.f(qRScannerInlineControl, "this$0");
        qRScannerInlineControl.f7779k = z10;
    }

    private final void B() {
        final boolean z10 = this.f7779k;
        d5.c cVar = this.f7769a;
        if (cVar != null) {
            cVar.A(this, true, new Runnable() { // from class: f6.i
                @Override // java.lang.Runnable
                public final void run() {
                    QRScannerInlineControl.E(QRScannerInlineControl.this);
                }
            }, new Runnable() { // from class: f6.j
                @Override // java.lang.Runnable
                public final void run() {
                    QRScannerInlineControl.G(QRScannerInlineControl.this, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(QRScannerInlineControl qRScannerInlineControl) {
        k.f(qRScannerInlineControl, "this$0");
        qRScannerInlineControl.f7779k = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(QRScannerInlineControl qRScannerInlineControl, boolean z10) {
        k.f(qRScannerInlineControl, "this$0");
        qRScannerInlineControl.f7779k = z10;
    }

    private final void J(Barcode barcode) {
        if (this.f7779k) {
            if (this.f7780l == 0 || System.currentTimeMillis() - this.f7780l >= 900) {
                String rawValue = barcode.getRawValue();
                k.c(rawValue);
                String gxValue = getGxValue();
                this.f7780l = System.currentTimeMillis();
                this.f7783o.add(rawValue);
                g0.f34465j.b("Barcode read " + rawValue);
                d5.c cVar = this.f7769a;
                boolean z10 = (cVar != null ? cVar.B(this, "CodeRead") : null) != null;
                d5.c cVar2 = this.f7769a;
                boolean z11 = (cVar2 != null ? cVar2.B(this, "ControlValueChanged") : null) != null;
                if (this.f7778j && (z10 || (z11 && !k.a(gxValue, rawValue)))) {
                    if (this.f7781m == null) {
                        this.f7781m = MediaPlayer.create(getContext(), p.f27831a);
                    }
                    MediaPlayer mediaPlayer = this.f7781m;
                    if (mediaPlayer != null) {
                        mediaPlayer.start();
                    }
                }
                if (this.f7769a != null) {
                    if (!this.f7777i) {
                        z7.a aVar = this.f7770b;
                        if (aVar != null) {
                            aVar.f();
                        }
                        this.f7779k = false;
                    }
                    if (!k.a(gxValue, rawValue)) {
                        B();
                    }
                    y();
                    return;
                }
                if (this.f7777i) {
                    z7.a aVar2 = this.f7770b;
                    if (aVar2 != null) {
                        aVar2.f();
                        return;
                    }
                    return;
                }
                b bVar = this.f7784p;
                if (bVar != null) {
                    bVar.e(-1, rawValue);
                }
            }
        }
    }

    private final void K(boolean z10, boolean z11, boolean z12, List list) {
        this.f7777i = z11;
        this.f7778j = z12;
        this.f7782n = list;
        if (z10 && z11) {
            View findViewById = findViewById(n.f27826b);
            g gVar = (g) findViewById;
            gVar.setOnClickListener(this);
            gVar.setVisibility(0);
            k.e(findViewById, "findViewById<AppCompatBu…y = VISIBLE\n            }");
            this.f7775g = gVar;
            View findViewById2 = findViewById(n.f27825a);
            g gVar2 = (g) findViewById2;
            gVar2.setOnClickListener(this);
            gVar2.setVisibility(0);
            k.e(findViewById2, "findViewById<AppCompatBu…y = VISIBLE\n            }");
            this.f7776h = gVar2;
        }
        this.f7771c = new d();
        a.b bVar = z7.a.f36947i;
        Context context = getContext();
        k.e(context, "context");
        z7.b d10 = bVar.a(context).e(e.f7787b).d(this.f7774f);
        l lVar = this.f7771c;
        if (lVar == null) {
            k.s("frameProcessor");
            lVar = null;
        }
        z7.a a10 = d10.c(lVar).f(m8.g.CenterCrop).a();
        this.f7770b = a10;
        if (a10 != null) {
            a10.e();
        }
        BarcodeScanner client = BarcodeScanning.getClient(w(new BarcodeScannerOptions.Builder(), list).build());
        k.e(client, "getClient(options.build())");
        this.f7772d = client;
    }

    private final String L(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(QRScannerExternalObject.VALUE_SEPARATOR);
        }
        String sb3 = sb2.toString();
        k.e(sb3, "strBuilder.toString()");
        if (sb3.length() <= 0) {
            return sb3;
        }
        String substring = sb3.substring(0, sb3.length() - 2);
        k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    private final void M() {
        z7.a aVar;
        if (!this.f7779k || (aVar = this.f7770b) == null) {
            return;
        }
        aVar.e();
    }

    private final void N() {
        z7.a aVar = this.f7770b;
        if (aVar != null) {
            aVar.f();
        }
        MediaPlayer mediaPlayer = this.f7781m;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.f7781m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(s8.a aVar) {
        InputImage fromByteArray = InputImage.fromByteArray(aVar.a(), aVar.c().f31249a, aVar.c().f31250b, aVar.b(), 17);
        k.e(fromByteArray, "fromByteArray(it.image, …tImage.IMAGE_FORMAT_NV21)");
        BarcodeScanner barcodeScanner = this.f7772d;
        if (barcodeScanner == null) {
            k.s("barcodeScanner");
            barcodeScanner = null;
        }
        Task<List<Barcode>> process = barcodeScanner.process(fromByteArray);
        k.e(process, "barcodeScanner.process(inputImage)");
        process.addOnSuccessListener(new OnSuccessListener() { // from class: f6.g
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                QRScannerInlineControl.P(QRScannerInlineControl.this, (List) obj);
            }
        });
        process.addOnFailureListener(new OnFailureListener() { // from class: f6.h
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                QRScannerInlineControl.Q(exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(QRScannerInlineControl qRScannerInlineControl, List list) {
        k.f(qRScannerInlineControl, "this$0");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Barcode barcode = (Barcode) it.next();
            k.e(barcode, "barcodeObject");
            qRScannerInlineControl.J(barcode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(Exception exc) {
        k.f(exc, "it");
        g0.f34465j.a("An exception occurred reading value from Frame", exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(QRScannerInlineControl qRScannerInlineControl) {
        k.f(qRScannerInlineControl, "this$0");
        f6.d dVar = qRScannerInlineControl.f7773e;
        f6.d dVar2 = null;
        if (dVar == null) {
            k.s("helper");
            dVar = null;
        }
        boolean d10 = dVar.d();
        f6.d dVar3 = qRScannerInlineControl.f7773e;
        if (dVar3 == null) {
            k.s("helper");
            dVar3 = null;
        }
        boolean b10 = dVar3.b();
        f6.d dVar4 = qRScannerInlineControl.f7773e;
        if (dVar4 == null) {
            k.s("helper");
        } else {
            dVar2 = dVar4;
        }
        qRScannerInlineControl.K(false, d10, b10, dVar2.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(QRScannerInlineControl qRScannerInlineControl) {
        k.f(qRScannerInlineControl, "this$0");
        Object parent = qRScannerInlineControl.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private final BarcodeScannerOptions.Builder w(BarcodeScannerOptions.Builder builder, List list) {
        int[] T;
        int i10;
        int i11;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                switch (str.hashCode()) {
                    case -2125333323:
                        if (!str.equals("ITF-14")) {
                            break;
                        } else {
                            i10 = 128;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case -1939698872:
                        if (!str.equals("PDF417")) {
                            break;
                        } else {
                            i10 = 2048;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case -1688517366:
                        if (!str.equals("Code128")) {
                            break;
                        } else {
                            i11 = 1;
                            arrayList.add(i11);
                            break;
                        }
                    case -1213765589:
                        if (!str.equals("DataMatrix")) {
                            break;
                        } else {
                            i10 = 16;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case 2593:
                        if (!str.equals("QR")) {
                            break;
                        } else {
                            i10 = 256;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case 63778073:
                        if (!str.equals("Aztec")) {
                            break;
                        } else {
                            i10 = 4096;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case 65735773:
                        if (!str.equals("EAN-8")) {
                            break;
                        } else {
                            i10 = 64;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case 80948416:
                        if (!str.equals("UPC-E")) {
                            break;
                        } else {
                            i10 = 1024;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case 2023741747:
                        if (!str.equals("Code39")) {
                            break;
                        } else {
                            i10 = 2;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case 2023741927:
                        if (!str.equals("Code93")) {
                            break;
                        } else {
                            i10 = 4;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                    case 2037808797:
                        if (!str.equals("EAN-13")) {
                            break;
                        } else {
                            i10 = 32;
                            i11 = Integer.valueOf(i10);
                            arrayList.add(i11);
                            break;
                        }
                }
            }
            if (arrayList.size() == 1) {
                Object obj = arrayList.get(0);
                k.e(obj, "result[0]");
                builder.setBarcodeFormats(((Number) obj).intValue(), new int[0]);
            } else if (arrayList.size() > 1) {
                Object obj2 = arrayList.get(0);
                k.e(obj2, "result[0]");
                int intValue = ((Number) obj2).intValue();
                arrayList.remove((Object) 0);
                T = w.T(arrayList);
                builder.setBarcodeFormats(intValue, Arrays.copyOf(T, T.length));
            }
        }
        return builder;
    }

    private final void y() {
        final boolean z10 = this.f7779k;
        d5.c cVar = this.f7769a;
        if (cVar != null) {
            cVar.s(this, "CodeRead", new Runnable() { // from class: f6.k
                @Override // java.lang.Runnable
                public final void run() {
                    QRScannerInlineControl.z(QRScannerInlineControl.this);
                }
            }, new Runnable() { // from class: f6.l
                @Override // java.lang.Runnable
                public final void run() {
                    QRScannerInlineControl.A(QRScannerInlineControl.this, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(QRScannerInlineControl qRScannerInlineControl) {
        k.f(qRScannerInlineControl, "this$0");
        qRScannerInlineControl.f7779k = false;
    }

    public final void R(boolean z10, boolean z11, List list, b bVar) {
        this.f7784p = bVar;
        K(true, z10, z11, list);
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return (String) getTag();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        Object I;
        if (!(!this.f7783o.isEmpty())) {
            return "";
        }
        I = w.I(this.f7783o);
        return (String) I;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k.f(view, "v");
        g gVar = this.f7775g;
        g gVar2 = null;
        if (gVar == null) {
            k.s("nextButton");
            gVar = null;
        }
        if (view == gVar) {
            z7.a aVar = this.f7770b;
            if (aVar != null) {
                aVar.e();
                return;
            }
            return;
        }
        g gVar3 = this.f7776h;
        if (gVar3 == null) {
            k.s("finishButton");
        } else {
            gVar2 = gVar3;
        }
        if (view == gVar2) {
            String L = L(this.f7783o);
            b bVar = this.f7784p;
            if (bVar != null) {
                bVar.e(-1, L);
            }
        }
    }

    @Override // d3.a
    public void s(a.EnumC0187a enumC0187a) {
        int i10 = enumC0187a == null ? -1 : c.f7785a[enumC0187a.ordinal()];
        if (i10 == 1) {
            M();
        } else if (i10 == 2 || i10 == 3) {
            N();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.f7779k = z10;
        if (z10) {
            M();
        } else {
            N();
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        boolean z10;
        if (i10 != 0) {
            z10 = (i10 == 4 || i10 == 8) ? false : true;
            super.setVisibility(i10);
        }
        setEnabled(z10);
        super.setVisibility(i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRScannerInlineControl(Context context, AttributeSet attributeSet, d5.c cVar, k3.w wVar) {
        super(context, attributeSet);
        k.f(context, "context");
        this.f7769a = cVar;
        this.f7779k = true;
        this.f7783o = new ArrayList();
        View.inflate(context, o.f27829a, this);
        View findViewById = findViewById(n.f27828d);
        k.e(findViewById, "findViewById(R.id.scanner_view)");
        this.f7774f = (CameraView) findViewById;
        if (cVar == null || wVar == null) {
            return;
        }
        f6.d dVar = new f6.d(context, wVar.W0());
        this.f7773e = dVar;
        dVar.e((Activity) context, new Runnable() { // from class: f6.e
            @Override // java.lang.Runnable
            public final void run() {
                QRScannerInlineControl.r(QRScannerInlineControl.this);
            }
        }, new Runnable() { // from class: f6.f
            @Override // java.lang.Runnable
            public final void run() {
                QRScannerInlineControl.t(QRScannerInlineControl.this);
            }
        }).l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QRScannerInlineControl(Context context, d5.c cVar, k3.w wVar) {
        this(context, null, cVar, wVar);
        k.f(context, "context");
    }
}
