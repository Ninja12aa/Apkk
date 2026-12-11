package u;

import X2.K3;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import u.C1770j;

/* renamed from: u.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1770j extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11993a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11994b;

    /* renamed from: c, reason: collision with root package name */
    public Object f11995c;

    public C1770j(int i5) {
        this.f11993a = i5;
        switch (i5) {
            case 3:
                this.f11994b = K3.a(new k2.b(18, this));
                break;
            default:
                this.f11995c = null;
                this.f11994b = new HashMap();
                break;
        }
    }

    public void a(CaptureRequest captureRequest, List list) {
        HashMap hashMap = (HashMap) this.f11994b;
        List list2 = (List) hashMap.get(captureRequest);
        if (list2 == null) {
            hashMap.put(captureRequest, list);
            return;
        }
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        hashMap.put(captureRequest, arrayList);
    }

    public void b() {
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f11995c;
        if (kVar != null) {
            kVar.b(null);
            this.f11995c = null;
        }
    }

    public List c(CaptureRequest captureRequest) {
        List list = (List) ((HashMap) this.f11994b).get(captureRequest);
        return list != null ? list : Collections.EMPTY_LIST;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
        switch (this.f11993a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    CaptureRequest captureRequest2 = captureRequest;
                    Surface surface2 = surface;
                    long j6 = j;
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureBufferLost(cameraCaptureSession, captureRequest2, surface2, j6);
                    captureRequest = captureRequest2;
                    surface = surface2;
                    j = j6;
                }
                break;
            case 2:
                ((G.k) this.f11995c).execute(new io.flutter.plugins.firebase.messaging.b(this, cameraCaptureSession, captureRequest, surface, j, 1));
                break;
            default:
                super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        switch (this.f11993a) {
            case 0:
                ((G.k) this.f11995c).execute(new e.c(14, this, totalCaptureResult));
                break;
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
                break;
            case 2:
                ((G.k) this.f11995c).execute(new B.Y(this, cameraCaptureSession, captureRequest, totalCaptureResult, 13));
                break;
            default:
                b();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        switch (this.f11993a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
                break;
            case 2:
                ((G.k) this.f11995c).execute(new B.Y(this, cameraCaptureSession, captureRequest, captureFailure, 15));
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        switch (this.f11993a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
                break;
            case 2:
                ((G.k) this.f11995c).execute(new B.Y(this, cameraCaptureSession, captureRequest, captureResult, 14));
                break;
            default:
                super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i5) {
        switch (this.f11993a) {
            case 1:
                Iterator it = ((HashMap) this.f11994b).values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureSequenceAborted(cameraCaptureSession, i5);
                    }
                }
                C1762c0 c1762c0 = (C1762c0) this.f11995c;
                if (c1762c0 != null) {
                    c1762c0.a();
                    break;
                }
                break;
            case 2:
                ((G.k) this.f11995c).execute(new Y0.a(this, cameraCaptureSession, i5, 6));
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureSequenceAborted(cameraCaptureSession, i5);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(final CameraCaptureSession cameraCaptureSession, final int i5, final long j) {
        switch (this.f11993a) {
            case 1:
                Iterator it = ((HashMap) this.f11994b).values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureSequenceCompleted(cameraCaptureSession, i5, j);
                    }
                }
                C1762c0 c1762c0 = (C1762c0) this.f11995c;
                if (c1762c0 != null) {
                    c1762c0.a();
                    break;
                }
                break;
            case 2:
                ((G.k) this.f11995c).execute(new Runnable() { // from class: v.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((CameraCaptureSession.CaptureCallback) C1770j.this.f11994b).onCaptureSequenceCompleted(cameraCaptureSession, i5, j);
                    }
                });
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureSequenceCompleted(cameraCaptureSession, i5, j);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final long j, final long j6) {
        switch (this.f11993a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureStarted(cameraCaptureSession, captureRequest, j, j6);
                }
                break;
            case 2:
                ((G.k) this.f11995c).execute(new Runnable() { // from class: v.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((CameraCaptureSession.CaptureCallback) C1770j.this.f11994b).onCaptureStarted(cameraCaptureSession, captureRequest, j, j6);
                    }
                });
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j6);
                break;
        }
    }

    public C1770j(G.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        this.f11993a = 2;
        this.f11995c = kVar;
        this.f11994b = captureCallback;
    }

    public C1770j(G.k kVar) {
        this.f11993a = 0;
        this.f11994b = new HashSet();
        this.f11995c = kVar;
    }
}
