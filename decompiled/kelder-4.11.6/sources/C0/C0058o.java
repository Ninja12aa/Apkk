package C0;

import B.AbstractC0020i;
import B.C0028p;
import V.C0193i;
import V.C0196l;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.util.Range;
import android.util.SparseArray;
import android.view.Surface;
import c0.C0718g;
import c0.C0719h;
import c0.InterfaceC0720i;
import c0.InterfaceC0724m;
import com.google.android.gms.internal.measurement.U1;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.C1366g0;
import g3.C1396q0;
import g3.C1419z;
import g3.J1;
import h0.C1434e;
import h0.C1436g;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import k4.InterfaceC1508d;
import o2.InterfaceC1662b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t2.InterfaceC1744d;
import u2.InterfaceC1790c;
import v.C1800i;

/* renamed from: C0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0058o implements InterfaceC0724m, InterfaceC1508d, InterfaceC1662b, u.B0 {

    /* renamed from: S, reason: collision with root package name */
    public Object f700S;

    /* renamed from: T, reason: collision with root package name */
    public Object f701T;

    /* renamed from: U, reason: collision with root package name */
    public Object f702U;

    /* renamed from: V, reason: collision with root package name */
    public Object f703V;

    public /* synthetic */ C0058o(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f700S = obj;
        this.f701T = obj2;
        this.f702U = obj3;
        this.f703V = obj4;
    }

    public static void p(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
    }

    @Override // u.B0
    public void a(TotalCaptureResult totalCaptureResult) {
        if (((androidx.concurrent.futures.k) this.f702U) != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = (Rect) this.f703V;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            ((androidx.concurrent.futures.k) this.f702U).b(null);
            this.f702U = null;
            this.f703V = null;
        }
    }

    @Override // u.B0
    public void b(float f6, androidx.concurrent.futures.k kVar) {
        ((Rect) ((C1800i) this.f700S).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)).getClass();
        float width = r0.width() / f6;
        float height = r0.height() / f6;
        float width2 = (r0.width() - width) / 2.0f;
        float height2 = (r0.height() - height) / 2.0f;
        this.f701T = new Rect((int) width2, (int) height2, (int) (width2 + width), (int) (height2 + height));
        androidx.concurrent.futures.k kVar2 = (androidx.concurrent.futures.k) this.f702U;
        if (kVar2 != null) {
            kVar2.d(new C0028p("There is a new zoomRatio being set", 0));
        }
        this.f703V = (Rect) this.f701T;
        this.f702U = kVar;
    }

    @Override // u.B0
    public void c(A.g gVar) {
        Rect rect = (Rect) this.f701T;
        if (rect != null) {
            gVar.e(CaptureRequest.SCALER_CROP_REGION, rect);
        }
    }

    @Override // u.B0
    public Rect d() {
        Rect rect = (Rect) this.f701T;
        if (rect != null) {
            return rect;
        }
        Rect rect2 = (Rect) ((C1800i) this.f700S).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect2.getClass();
        return rect2;
    }

    @Override // k4.InterfaceC1508d
    public void e(Serializable serializable) {
        this.f700S = serializable;
    }

    @Override // u.B0
    public float f() {
        Float f6 = (Float) ((C1800i) this.f700S).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f6 != null && f6.floatValue() >= 1.0f) {
            return f6.floatValue();
        }
        return 1.0f;
    }

    @Override // c0.InterfaceC0724m
    public void g(B.J j) {
        ((V.E) this.f703V).f3227G = j;
    }

    @Override // E4.a
    public Object get() {
        return new s2.h((Executor) ((E4.a) this.f700S).get(), (InterfaceC1744d) ((E4.a) this.f701T).get(), (s2.c) ((J1) this.f702U).get(), (InterfaceC1790c) ((E4.a) this.f703V).get());
    }

    @Override // c0.InterfaceC0724m
    public void h(InterfaceC0720i interfaceC0720i) {
        V.E e6 = (V.E) this.f703V;
        if (e6.f3252c0 == 3) {
            interfaceC0720i.close();
            throw new AssertionError("Audio is not enabled but audio encoded data is being produced.");
        }
        MediaMuxer mediaMuxer = e6.f3221A;
        C0193i c0193i = (C0193i) this.f702U;
        if (mediaMuxer != null) {
            try {
                e6.L(interfaceC0720i, c0193i);
                interfaceC0720i.close();
                return;
            } catch (Throwable th) {
                try {
                    interfaceC0720i.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (e6.f3265p) {
            B5.a.b("Recorder", "Drop audio data since recording is stopping.");
        } else {
            e6.f3239S.b(new C0718g(interfaceC0720i));
            if (e6.f3238R != null) {
                B5.a.b("Recorder", "Received audio data. Starting muxer...");
                e6.E(c0193i);
            } else {
                B5.a.b("Recorder", "Cached audio data while we wait for video keyframe before starting muxer.");
            }
        }
        interfaceC0720i.close();
    }

    @Override // k4.InterfaceC1508d
    public void i(String str, HashMap hashMap) {
        this.f701T = "sqlite_error";
        this.f702U = str;
        this.f703V = hashMap;
    }

    @Override // u.B0
    public float j() {
        return 1.0f;
    }

    @Override // c0.InterfaceC0724m
    public void k() {
        ((androidx.concurrent.futures.k) this.f700S).b(null);
    }

    @Override // u.B0
    public void l() {
        this.f703V = null;
        this.f701T = null;
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f702U;
        if (kVar != null) {
            kVar.d(new C0028p("Camera is not active.", 0));
            this.f702U = null;
        }
    }

    @Override // c0.InterfaceC0724m
    public void m(C0719h c0719h) {
        if (((V.E) this.f703V).f3240T == null) {
            ((I.d) this.f701T).accept(c0719h);
        }
    }

    public C0196l n() {
        String str = ((U.g) this.f700S) == null ? " qualitySelector" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((Range) this.f701T) == null) {
            str = str.concat(" frameRate");
        }
        if (((Range) this.f702U) == null) {
            str = AbstractC0020i.i(str, " bitrate");
        }
        if (((Integer) this.f703V) == null) {
            str = AbstractC0020i.i(str, " aspectRatio");
        }
        if (str.isEmpty()) {
            return new C0196l((U.g) this.f700S, (Range) this.f701T, (Range) this.f702U, ((Integer) this.f703V).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public Y.i o() {
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (!FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING));
        }
        int intValue = ((Integer) this.f700S).intValue();
        int intValue2 = ((Integer) this.f701T).intValue();
        int intValue3 = ((Integer) this.f702U).intValue();
        int intValue4 = ((Integer) this.f703V).intValue();
        Y.i iVar = new Y.i(intValue, intValue2, intValue3, intValue4);
        if (intValue == -1) {
            str = " audioSource";
        }
        if (intValue2 <= 0) {
            str = str.concat(" sampleRate");
        }
        if (intValue3 <= 0) {
            str = AbstractC0020i.i(str, " channelCount");
        }
        if (intValue4 == -1) {
            str = AbstractC0020i.i(str, " audioFormat");
        }
        if (str.isEmpty()) {
            return iVar;
        }
        throw new IllegalArgumentException("Required settings missing or non-positive:".concat(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(K4.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof C0.C0054k
            if (r0 == 0) goto L13
            r0 = r7
            C0.k r0 = (C0.C0054k) r0
            int r1 = r0.f654V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f654V = r1
            goto L18
        L13:
            C0.k r0 = new C0.k
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f652T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f654V
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            C0.o r0 = r0.f651S
            X2.AbstractC0323t.b(r7)
            goto L64
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            C0.o r0 = r0.f651S
            X2.AbstractC0323t.b(r7)
            goto L74
        L3a:
            X2.AbstractC0323t.b(r7)
            java.lang.Object r7 = r6.f702U
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r2 = r6.f703V
            C0.T r2 = (C0.T) r2
            if (r7 == 0) goto L67
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4e
            goto L67
        L4e:
            C0.f0 r7 = r2.g()
            C0.n r4 = new C0.n
            r5 = 0
            r4.<init>(r2, r6, r5)
            r0.f651S = r6
            r0.f654V = r3
            java.lang.Object r7 = r7.b(r4, r0)
            if (r7 != r1) goto L63
            goto L72
        L63:
            r0 = r6
        L64:
            C0.e r7 = (C0.C0046e) r7
            goto L76
        L67:
            r0.f651S = r6
            r0.f654V = r4
            r7 = 0
            java.lang.Object r7 = C0.T.f(r2, r7, r0)
            if (r7 != r1) goto L73
        L72:
            return r1
        L73:
            r0 = r6
        L74:
            C0.e r7 = (C0.C0046e) r7
        L76:
            java.lang.Object r0 = r0.f703V
            C0.T r0 = (C0.T) r0
            J3.c r0 = r0.f578h
            r0.H(r7)
            F4.p r7 = F4.p.f1660a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0058o.q(K4.c):java.lang.Object");
    }

    public File r(Context context) {
        ((C1419z) this.f701T).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public void s(String str, Object... objArr) {
        String format = String.format(Locale.US, str, objArr);
        if (((com.google.firebase.c) this.f703V) != null) {
            Log.d(FlutterJNI.TAG, format);
        }
    }

    public void t() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.f700S;
        EGLSurface eGLSurface = (EGLSurface) this.f702U;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, (EGLContext) this.f701T)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    public void u() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.f700S;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    public void v() {
        if (!Objects.equals((EGLDisplay) this.f700S, EGL14.EGL_NO_DISPLAY)) {
            EGL14.eglDestroySurface((EGLDisplay) this.f700S, (EGLSurface) this.f702U);
            EGL14.eglDestroyContext((EGLDisplay) this.f700S, (EGLContext) this.f701T);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.f700S);
        }
        ((Surface) this.f703V).release();
        this.f700S = EGL14.EGL_NO_DISPLAY;
        this.f701T = EGL14.EGL_NO_CONTEXT;
        this.f702U = EGL14.EGL_NO_SURFACE;
        this.f703V = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[Catch: all -> 0x00a2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:25:0x006c, B:29:0x0083), top: B:24:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v7, types: [k5.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object w(K4.c r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof C0.t0
            if (r0 == 0) goto L13
            r0 = r9
            C0.t0 r0 = (C0.t0) r0
            int r1 = r0.f731W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f731W = r1
            goto L18
        L13:
            C0.t0 r0 = new C0.t0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f729U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f731W
            F4.p r3 = F4.p.f1660a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L45
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            k5.a r1 = r0.f728T
            C0.o r0 = r0.f727S
            X2.AbstractC0323t.b(r9)     // Catch: java.lang.Throwable -> L31
            goto L92
        L31:
            r9 = move-exception
            goto La4
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3c:
            k5.a r2 = r0.f728T
            C0.o r5 = r0.f727S
            X2.AbstractC0323t.b(r9)
            r9 = r2
            goto L6c
        L45:
            X2.AbstractC0323t.b(r9)
            java.lang.Object r9 = r8.f701T
            c5.n r9 = (c5.C0760n) r9
            r9.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = c5.c0.f6600S
            java.lang.Object r9 = r2.get(r9)
            boolean r9 = r9 instanceof c5.P
            if (r9 != 0) goto L5a
            return r3
        L5a:
            r0.f727S = r8
            java.lang.Object r9 = r8.f700S
            k5.d r9 = (k5.d) r9
            r0.f728T = r9
            r0.f731W = r5
            java.lang.Object r2 = r9.d(r0)
            if (r2 != r1) goto L6b
            goto L8f
        L6b:
            r5 = r8
        L6c:
            java.lang.Object r2 = r5.f701T     // Catch: java.lang.Throwable -> La2
            c5.n r2 = (c5.C0760n) r2     // Catch: java.lang.Throwable -> La2
            r2.getClass()     // Catch: java.lang.Throwable -> La2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = c5.c0.f6600S     // Catch: java.lang.Throwable -> La2
            java.lang.Object r2 = r7.get(r2)     // Catch: java.lang.Throwable -> La2
            boolean r2 = r2 instanceof c5.P     // Catch: java.lang.Throwable -> La2
            if (r2 != 0) goto L83
            k5.d r9 = (k5.d) r9
            r9.f(r6)
            return r3
        L83:
            r0.f727S = r5     // Catch: java.lang.Throwable -> La2
            r0.f728T = r9     // Catch: java.lang.Throwable -> La2
            r0.f731W = r4     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = r5.q(r0)     // Catch: java.lang.Throwable -> La2
            if (r0 != r1) goto L90
        L8f:
            return r1
        L90:
            r1 = r9
            r0 = r5
        L92:
            java.lang.Object r9 = r0.f701T     // Catch: java.lang.Throwable -> L31
            c5.n r9 = (c5.C0760n) r9     // Catch: java.lang.Throwable -> L31
            r9.H(r3)     // Catch: java.lang.Throwable -> L31
            k5.d r1 = (k5.d) r1
            r1.f(r6)
            return r3
        L9f:
            r1 = r9
            r9 = r0
            goto La4
        La2:
            r0 = move-exception
            goto L9f
        La4:
            k5.d r1 = (k5.d) r1
            r1.f(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0058o.w(K4.c):java.lang.Object");
    }

    public Bundle x() {
        char c6;
        if (((Bundle) this.f702U) == null) {
            C1366g0 c1366g0 = (C1366g0) this.f703V;
            SharedPreferences G5 = c1366g0.G();
            C1396q0 c1396q0 = (C1396q0) c1366g0.f2277S;
            String string = G5.getString((String) this.f700S, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int hashCode = string3.hashCode();
                            if (hashCode == 100) {
                                if (string3.equals("d")) {
                                    c6 = 1;
                                }
                                c6 = 65535;
                            } else if (hashCode == 108) {
                                if (string3.equals("l")) {
                                    c6 = 2;
                                }
                                c6 = 65535;
                            } else if (hashCode == 115) {
                                if (string3.equals("s")) {
                                    c6 = 0;
                                }
                                c6 = 65535;
                            } else if (hashCode != 3352) {
                                if (hashCode == 3445 && string3.equals("la")) {
                                    c6 = 4;
                                }
                                c6 = 65535;
                            } else {
                                if (string3.equals("ia")) {
                                    c6 = 3;
                                }
                                c6 = 65535;
                            }
                            if (c6 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (c6 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (c6 == 2) {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            } else if (c6 == 3) {
                                U1.a();
                                if (c1396q0.f9711V.N(null, g3.G.f9090P0)) {
                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                    int length = jSONArray2.length();
                                    int[] iArr = new int[length];
                                    for (int i6 = 0; i6 < length; i6++) {
                                        iArr[i6] = jSONArray2.optInt(i6);
                                    }
                                    bundle.putIntArray(string2, iArr);
                                }
                            } else if (c6 != 4) {
                                g3.X x6 = c1396q0.f9713X;
                                C1396q0.i(x6);
                                x6.f9395X.b(string3, "Unrecognized persisted bundle type. Type");
                            } else {
                                U1.a();
                                if (c1396q0.f9711V.N(null, g3.G.f9090P0)) {
                                    JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                    int length2 = jSONArray3.length();
                                    long[] jArr = new long[length2];
                                    for (int i7 = 0; i7 < length2; i7++) {
                                        jArr[i7] = jSONArray3.optLong(i7);
                                    }
                                    bundle.putLongArray(string2, jArr);
                                }
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            g3.X x7 = c1396q0.f9713X;
                            C1396q0.i(x7);
                            x7.f9395X.a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f702U = bundle;
                } catch (JSONException unused2) {
                    g3.X x8 = c1396q0.f9713X;
                    C1396q0.i(x8);
                    x8.f9395X.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.f702U) == null) {
                this.f702U = (Bundle) this.f701T;
            }
        }
        Bundle bundle2 = (Bundle) this.f702U;
        F2.C.h(bundle2);
        return new Bundle(bundle2);
    }

    public void y(Bundle bundle) {
        Iterator<String> it;
        JSONObject jSONObject;
        boolean N5;
        g3.X x6;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C1366g0 c1366g0 = (C1366g0) this.f703V;
        SharedPreferences G5 = c1366g0.G();
        C1396q0 c1396q0 = (C1396q0) c1366g0.f2277S;
        SharedPreferences.Editor edit = G5.edit();
        int size = bundle2.size();
        String str = (String) this.f700S;
        if (size == 0) {
            edit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it2 = bundle2.keySet().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                Object obj = bundle2.get(next);
                if (obj != null) {
                    try {
                        jSONObject = new JSONObject();
                        jSONObject.put("n", next);
                        U1.a();
                        N5 = c1396q0.f9711V.N(null, g3.G.f9090P0);
                        x6 = c1396q0.f9713X;
                    } catch (JSONException e6) {
                        e = e6;
                        it = it2;
                    }
                    if (N5) {
                        it = it2;
                        try {
                        } catch (JSONException e7) {
                            e = e7;
                            g3.X x7 = c1396q0.f9713X;
                            C1396q0.i(x7);
                            x7.f9395X.b(e, "Cannot serialize bundle value to SharedPreferences");
                            it2 = it;
                        }
                        if (obj instanceof String) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "l");
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "d");
                        } else {
                            C1396q0.i(x6);
                            x6.f9395X.b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            it2 = it;
                        }
                        jSONArray.put(jSONObject);
                        it2 = it;
                    } else {
                        it = it2;
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            C1396q0.i(x6);
                            x6.f9395X.b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            it2 = it;
                        }
                        jSONArray.put(jSONObject);
                        it2 = it;
                    }
                }
            }
            edit.putString(str, jSONArray.toString());
        }
        edit.apply();
        this.f702U = bundle2;
    }

    public C0058o(C1366g0 c1366g0, String str) {
        Objects.requireNonNull(c1366g0);
        this.f703V = c1366g0;
        F2.C.e(str);
        this.f700S = str;
        this.f701T = new Bundle();
    }

    public C0058o(int i5) {
        switch (i5) {
            case 11:
                C1419z c1419z = new C1419z(12);
                g3.D d4 = new g3.D(11);
                this.f700S = new HashSet();
                this.f701T = c1419z;
                this.f702U = d4;
                break;
            default:
                this.f700S = new C1434e(0);
                this.f701T = new SparseArray();
                this.f702U = new C1436g();
                this.f703V = new C1434e(0);
                break;
        }
    }

    public C0058o(Typeface typeface, I0.b bVar) {
        int i5;
        int i6;
        int i7;
        int i8;
        this.f703V = typeface;
        this.f700S = bVar;
        this.f702U = new H0.s(UserMetadata.MAX_ATTRIBUTE_SIZE);
        int a3 = bVar.a(6);
        if (a3 != 0) {
            int i9 = a3 + bVar.f2032S;
            i5 = ((ByteBuffer) bVar.f2035V).getInt(((ByteBuffer) bVar.f2035V).getInt(i9) + i9);
        } else {
            i5 = 0;
        }
        this.f701T = new char[i5 * 2];
        int a6 = bVar.a(6);
        if (a6 != 0) {
            int i10 = a6 + bVar.f2032S;
            i6 = ((ByteBuffer) bVar.f2035V).getInt(((ByteBuffer) bVar.f2035V).getInt(i10) + i10);
        } else {
            i6 = 0;
        }
        for (int i11 = 0; i11 < i6; i11++) {
            H0.v vVar = new H0.v(this, i11);
            I0.a b2 = vVar.b();
            int a7 = b2.a(4);
            Character.toChars(a7 != 0 ? ((ByteBuffer) b2.f2035V).getInt(a7 + b2.f2032S) : 0, (char[]) this.f701T, i11 * 2);
            I0.a b4 = vVar.b();
            int a8 = b4.a(16);
            if (a8 != 0) {
                int i12 = a8 + b4.f2032S;
                i7 = ((ByteBuffer) b4.f2035V).getInt(((ByteBuffer) b4.f2035V).getInt(i12) + i12);
            } else {
                i7 = 0;
            }
            v0.e.b(i7 > 0, "invalid metadata codepoint length");
            I0.a b6 = vVar.b();
            int a9 = b6.a(16);
            if (a9 != 0) {
                int i13 = a9 + b6.f2032S;
                i8 = ((ByteBuffer) b6.f2035V).getInt(((ByteBuffer) b6.f2035V).getInt(i13) + i13);
            } else {
                i8 = 0;
            }
            ((H0.s) this.f702U).a(vVar, 0, i8 - 1);
        }
    }
}
