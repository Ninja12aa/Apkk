package Q6;

import E0.x;
import U.P;
import Z6.m;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.animation.BaseInterpolator;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.FlutterCallbackInformation;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import v7.AbstractC1397a;
import z5.C1563d;

/* loaded from: classes.dex */
public final class b implements Z6.f {

    /* renamed from: a, reason: collision with root package name */
    public long f5468a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5469b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5470c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5471d;

    /* renamed from: e, reason: collision with root package name */
    public Object f5472e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f5473f;

    public b() {
        this.f5468a = -1L;
        this.f5473f = new o.i(this);
        this.f5470c = new ArrayList();
    }

    @Override // Z6.f
    public void a(String str, Z6.d dVar) {
        ((L5.c) this.f5473f).a(str, dVar);
    }

    public void b() {
        if (this.f5469b) {
            Iterator it = ((ArrayList) this.f5470c).iterator();
            while (it.hasNext()) {
                ((P) it.next()).b();
            }
            this.f5469b = false;
        }
    }

    public void c(s3.k kVar) {
        if (this.f5469b) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        AbstractC1397a.b("DartExecutor#executeDartCallback");
        try {
            Objects.toString(kVar);
            FlutterJNI flutterJNI = (FlutterJNI) this.f5470c;
            String str = (String) kVar.f16022c;
            FlutterCallbackInformation flutterCallbackInformation = (FlutterCallbackInformation) kVar.f16023d;
            flutterJNI.runBundleAndSnapshotFromLibrary(str, flutterCallbackInformation.callbackName, flutterCallbackInformation.callbackLibraryPath, (AssetManager) kVar.f16021b, null, this.f5468a);
            this.f5469b = true;
            Trace.endSection();
        } finally {
        }
    }

    public void d(a aVar, ArrayList arrayList) {
        if (this.f5469b) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        AbstractC1397a.b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            ((FlutterJNI) this.f5470c).runBundleAndSnapshotFromLibrary(aVar.f5465a, aVar.f5467c, aVar.f5466b, (AssetManager) this.f5471d, arrayList, this.f5468a);
            this.f5469b = true;
            Trace.endSection();
        } finally {
        }
    }

    public void e() {
        View view;
        if (this.f5469b) {
            return;
        }
        Iterator it = ((ArrayList) this.f5470c).iterator();
        while (it.hasNext()) {
            P p9 = (P) it.next();
            long j9 = this.f5468a;
            if (j9 >= 0) {
                p9.c(j9);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.f5471d;
            if (baseInterpolator != null && (view = (View) p9.f6634a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((E2.e) this.f5472e) != null) {
                p9.d((o.i) this.f5473f);
            }
            View view2 = (View) p9.f6634a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f5469b = true;
    }

    @Override // Z6.f
    public void l(String str, ByteBuffer byteBuffer) {
        ((L5.c) this.f5473f).l(str, byteBuffer);
    }

    @Override // Z6.f
    public C1563d p(m mVar) {
        return ((i) ((L5.c) this.f5473f).f4340a).p(mVar);
    }

    @Override // Z6.f
    public void s(String str, ByteBuffer byteBuffer, Z6.e eVar) {
        ((L5.c) this.f5473f).s(str, byteBuffer, eVar);
    }

    @Override // Z6.f
    public void y(String str, Z6.d dVar, C1563d c1563d) {
        ((L5.c) this.f5473f).y(str, dVar, c1563d);
    }

    public b(FlutterJNI flutterJNI, AssetManager assetManager, long j9) {
        this.f5469b = false;
        x xVar = new x(this, 13);
        this.f5470c = flutterJNI;
        this.f5471d = assetManager;
        this.f5468a = j9;
        i iVar = new i(flutterJNI);
        this.f5472e = iVar;
        iVar.y("flutter/isolate", xVar, null);
        this.f5473f = new L5.c(iVar);
        if (flutterJNI.isAttached()) {
            this.f5469b = true;
        }
    }
}
