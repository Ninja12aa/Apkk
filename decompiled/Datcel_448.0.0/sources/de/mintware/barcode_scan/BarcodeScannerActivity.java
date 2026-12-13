package de.mintware.barcode_scan;

import G6.e;
import G6.h;
import G6.n;
import P7.i;
import V5.c;
import a8.b;
import a8.d;
import a8.g;
import android.app.ActionBar;
import android.app.Activity;
import android.graphics.Paint;
import android.hardware.Camera;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.WindowManager;
import b8.a;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public final class BarcodeScannerActivity extends Activity implements a {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f11489c = s.F(new C1496e(e.aztec, V5.a.f7043a), new C1496e(e.code39, V5.a.f7045c), new C1496e(e.code93, V5.a.f7046d), new C1496e(e.code128, V5.a.f7047e), new C1496e(e.dataMatrix, V5.a.f7048f), new C1496e(e.ean8, V5.a.f7049t), new C1496e(e.ean13, V5.a.f7050u), new C1496e(e.interleaved2of5, V5.a.f7051v), new C1496e(e.pdf417, V5.a.f7053x), new C1496e(e.qr, V5.a.f7054y), new C1496e(e.upce, V5.a.f7040C));

    /* renamed from: a, reason: collision with root package name */
    public h f11490a;

    /* renamed from: b, reason: collision with root package name */
    public n f11491b;

    public BarcodeScannerActivity() {
        setTitle(StringUtils.EMPTY);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ActionBar actionBar;
        super.onCreate(bundle);
        Object systemService = getSystemService("window");
        k.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        setRequestedOrientation(rotation != 0 ? rotation != 1 ? rotation != 2 ? 8 : 9 : 0 : 1);
        Bundle extras = getIntent().getExtras();
        k.c(extras);
        h w9 = h.w(extras.getByteArray("config"));
        this.f11490a = w9;
        String o8 = w9.q().o();
        k.d(o8, "null cannot be cast to non-null type kotlin.String");
        if (o8.length() <= 0 || (actionBar = getActionBar()) == null) {
            return;
        }
        actionBar.setTitle(o8);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        k.f(menu, "menu");
        h hVar = this.f11490a;
        if (hVar == null) {
            k.k("config");
            throw null;
        }
        String str = (String) hVar.t().get("flash_on");
        n nVar = this.f11491b;
        if (nVar != null && nVar.getFlash()) {
            h hVar2 = this.f11490a;
            if (hVar2 == null) {
                k.k("config");
                throw null;
            }
            str = (String) hVar2.t().get("flash_off");
        }
        menu.add(0, 200, 0, str).setShowAsAction(2);
        h hVar3 = this.f11490a;
        if (hVar3 != null) {
            menu.add(0, 300, 0, (CharSequence) hVar3.t().get("cancel")).setShowAsAction(2);
            return super.onCreateOptionsMenu(menu);
        }
        k.k("config");
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        a8.e eVar;
        k.f(item, "item");
        if (item.getItemId() != 200) {
            if (item.getItemId() != 300) {
                return super.onOptionsItemSelected(item);
            }
            setResult(0);
            finish();
            return true;
        }
        n nVar = this.f11491b;
        if (nVar != null && (eVar = nVar.f8469a) != null && i.p(eVar.f8494a)) {
            Camera.Parameters parameters = nVar.f8469a.f8494a.getParameters();
            if (parameters.getFlashMode().equals("torch")) {
                parameters.setFlashMode("off");
            } else {
                parameters.setFlashMode("torch");
            }
            nVar.f8469a.f8494a.setParameters(parameters);
        }
        invalidateOptionsMenu();
        return true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        n nVar = this.f11491b;
        if (nVar != null) {
            if (nVar.f8469a != null) {
                nVar.f8470b.d();
                d dVar = nVar.f8470b;
                dVar.f8484a = null;
                dVar.f8490t = null;
                nVar.f8469a.f8494a.release();
                nVar.f8469a = null;
            }
            b bVar = nVar.f8473e;
            if (bVar != null) {
                bVar.quit();
                nVar.f8473e = null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.Map] */
    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        int i9 = 0;
        if (this.f11491b == null) {
            n nVar = new n(this);
            nVar.f8475t = true;
            nVar.f8476u = true;
            nVar.f8477v = true;
            nVar.f8478w = nVar.getResources().getColor(R.color.viewfinder_laser);
            nVar.f8479x = nVar.getResources().getColor(R.color.viewfinder_border);
            nVar.f8480y = nVar.getResources().getColor(R.color.viewfinder_mask);
            nVar.f8481z = nVar.getResources().getInteger(2131361864);
            nVar.f8464A = nVar.getResources().getInteger(2131361863);
            nVar.f8465B = false;
            nVar.f8466C = 0;
            nVar.f8467D = false;
            nVar.f8468E = 0.1f;
            g gVar = new g(nVar.getContext());
            int color = gVar.getResources().getColor(R.color.viewfinder_laser);
            int color2 = gVar.getResources().getColor(R.color.viewfinder_mask);
            int color3 = gVar.getResources().getColor(R.color.viewfinder_border);
            int integer = gVar.getResources().getInteger(2131361864);
            int integer2 = gVar.getResources().getInteger(2131361863);
            gVar.f8505v = 0;
            Paint paint = new Paint();
            gVar.f8499c = paint;
            paint.setColor(color);
            gVar.f8499c.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint();
            gVar.f8500d = paint2;
            paint2.setColor(color2);
            Paint paint3 = new Paint();
            gVar.f8501e = paint3;
            paint3.setColor(color3);
            gVar.f8501e.setStyle(Paint.Style.STROKE);
            gVar.f8501e.setStrokeWidth(integer);
            gVar.f8501e.setAntiAlias(true);
            gVar.f8502f = integer2;
            gVar.setBorderColor(nVar.f8479x);
            gVar.setLaserColor(nVar.f8478w);
            gVar.setLaserEnabled(nVar.f8477v);
            gVar.setBorderStrokeWidth(nVar.f8481z);
            gVar.setBorderLineLength(nVar.f8464A);
            gVar.setMaskColor(nVar.f8480y);
            gVar.setBorderCornerRounded(nVar.f8465B);
            gVar.setBorderCornerRadius(nVar.f8466C);
            gVar.setSquareViewFinder(nVar.f8467D);
            gVar.setViewFinderOffset(0);
            nVar.f8471c = gVar;
            EnumMap enumMap = new EnumMap(c.class);
            enumMap.put((EnumMap) c.f7058b, (c) nVar.getFormats());
            V5.h hVar = new V5.h();
            nVar.f9474F = hVar;
            hVar.c(enumMap);
            h hVar2 = this.f11490a;
            if (hVar2 == null) {
                k.k("config");
                throw null;
            }
            nVar.setAutoFocus(hVar2.q().r());
            ArrayList arrayList = new ArrayList();
            h hVar3 = this.f11490a;
            if (hVar3 == null) {
                k.k("config");
                throw null;
            }
            Iterator it = y7.g.O(hVar3.s()).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                ?? r72 = f11489c;
                if (r72.containsKey(eVar)) {
                    arrayList.add(s.B(eVar, r72));
                } else {
                    System.out.print((Object) "Unrecognized");
                }
            }
            if (!arrayList.isEmpty()) {
                nVar.setFormats(arrayList);
            }
            h hVar4 = this.f11490a;
            if (hVar4 == null) {
                k.k("config");
                throw null;
            }
            nVar.setAspectTolerance((float) hVar4.q().p());
            h hVar5 = this.f11490a;
            if (hVar5 == null) {
                k.k("config");
                throw null;
            }
            if (hVar5.r()) {
                h hVar6 = this.f11490a;
                if (hVar6 == null) {
                    k.k("config");
                    throw null;
                }
                nVar.setFlash(hVar6.r());
                invalidateOptionsMenu();
            }
            this.f11491b = nVar;
            setContentView(nVar);
        }
        n nVar2 = this.f11491b;
        if (nVar2 != null) {
            nVar2.setResultHandler(this);
        }
        h hVar7 = this.f11490a;
        if (hVar7 == null) {
            k.k("config");
            throw null;
        }
        int i10 = -1;
        if (hVar7.u() > -1) {
            n nVar3 = this.f11491b;
            if (nVar3 != null) {
                h hVar8 = this.f11490a;
                if (hVar8 != null) {
                    nVar3.a(hVar8.u());
                    return;
                } else {
                    k.k("config");
                    throw null;
                }
            }
            return;
        }
        n nVar4 = this.f11491b;
        if (nVar4 != null) {
            int numberOfCameras = Camera.getNumberOfCameras();
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            while (true) {
                if (i9 >= numberOfCameras) {
                    i9 = i10;
                    break;
                }
                Camera.getCameraInfo(i9, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i10 = i9;
                i9++;
            }
            nVar4.a(i9);
        }
    }
}
