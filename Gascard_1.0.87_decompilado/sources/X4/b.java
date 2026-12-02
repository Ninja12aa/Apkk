package X4;

import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import g5.C1017k;
import g5.InterfaceC1010d;
import g5.InterfaceC1011e;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.FlutterCallbackInformation;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import p4.C1546a;
import q2.C1567k;
import q5.AbstractC1625a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements InterfaceC1012f {

    /* renamed from: H, reason: collision with root package name */
    public final FlutterJNI f5179H;

    /* renamed from: L, reason: collision with root package name */
    public final AssetManager f5180L;

    /* renamed from: M, reason: collision with root package name */
    public final long f5181M;

    /* renamed from: Q, reason: collision with root package name */
    public final h f5182Q;

    /* renamed from: X, reason: collision with root package name */
    public final Q3.c f5183X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f5184Y;

    public b(FlutterJNI flutterJNI, AssetManager assetManager, long j) {
        this.f5184Y = false;
        C1546a c1546a = new C1546a(8, this);
        this.f5179H = flutterJNI;
        this.f5180L = assetManager;
        this.f5181M = j;
        h hVar = new h(flutterJNI);
        this.f5182Q = hVar;
        hVar.h("flutter/isolate", c1546a, null);
        this.f5183X = new Q3.c(22, hVar);
        if (flutterJNI.isAttached()) {
            this.f5184Y = true;
        }
    }

    @Override // g5.InterfaceC1012f
    public final void a(String str, InterfaceC1010d interfaceC1010d) {
        this.f5183X.a(str, interfaceC1010d);
    }

    public final void b(C1567k c1567k) {
        if (this.f5184Y) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        AbstractC1625a.b("DartExecutor#executeDartCallback");
        try {
            Objects.toString(c1567k);
            FlutterJNI flutterJNI = this.f5179H;
            String str = (String) c1567k.f12439M;
            FlutterCallbackInformation flutterCallbackInformation = (FlutterCallbackInformation) c1567k.f12440Q;
            flutterJNI.runBundleAndSnapshotFromLibrary(str, flutterCallbackInformation.callbackName, flutterCallbackInformation.callbackLibraryPath, (AssetManager) c1567k.f12438L, null, this.f5181M);
            this.f5184Y = true;
            Trace.endSection();
        } finally {
        }
    }

    public final void c(a aVar, List list) {
        if (this.f5184Y) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        AbstractC1625a.b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            this.f5179H.runBundleAndSnapshotFromLibrary(aVar.f5176a, aVar.f5178c, aVar.f5177b, this.f5180L, list, this.f5181M);
            this.f5184Y = true;
            Trace.endSection();
        } finally {
        }
    }

    @Override // g5.InterfaceC1012f
    public final F3.f d(C1017k c1017k) {
        return ((h) this.f5183X.f3867L).d(c1017k);
    }

    @Override // g5.InterfaceC1012f
    public final void f(String str, ByteBuffer byteBuffer) {
        this.f5183X.f(str, byteBuffer);
    }

    @Override // g5.InterfaceC1012f
    public final void h(String str, InterfaceC1010d interfaceC1010d, F3.f fVar) {
        this.f5183X.h(str, interfaceC1010d, fVar);
    }

    @Override // g5.InterfaceC1012f
    public final void j(String str, ByteBuffer byteBuffer, InterfaceC1011e interfaceC1011e) {
        this.f5183X.j(str, byteBuffer, interfaceC1011e);
    }
}
