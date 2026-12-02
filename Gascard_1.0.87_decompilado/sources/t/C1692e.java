package t;

import B.AbstractC0025m0;
import E1.x;
import G5.i;
import H.C0081j;
import H.G0;
import H.S;
import H.Y;
import O2.I7;
import O2.O0;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import m0.AbstractC1394c;
import o0.C1492b;
import s5.C1682j;
import t5.AbstractC1731j;
import v.C1821a;
import v.p;
import w.AbstractC1854a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1692e implements D.b {

    /* renamed from: b0, reason: collision with root package name */
    public static final C1691d f12865b0 = new CameraCaptureSession.StateCallback();

    /* renamed from: H, reason: collision with root package name */
    public final Context f12866H;

    /* renamed from: L, reason: collision with root package name */
    public final String f12867L;

    /* renamed from: M, reason: collision with root package name */
    public final p f12868M;

    /* renamed from: Q, reason: collision with root package name */
    public final C1682j f12869Q;

    /* renamed from: X, reason: collision with root package name */
    public final C1682j f12870X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1682j f12871Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1682j f12872Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C1682j f12873a0;

    public C1692e(Context context, String str, p pVar) {
        i.f("context", context);
        i.f("cameraId", str);
        i.f("cameraManagerCompat", pVar);
        this.f12866H = context;
        this.f12867L = str;
        this.f12868M = pVar;
        final int i6 = 0;
        this.f12869Q = I7.b(new Function0(this) { // from class: t.b

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ C1692e f12862L;

            {
                this.f12862L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                U.c cVar;
                String string;
                boolean z3;
                Boolean bool;
                boolean z4;
                switch (i6) {
                    case 0:
                        C1692e c1692e = this.f12862L;
                        Context context2 = c1692e.f12866H;
                        U.c cVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            cVar = new U.c(context2);
                        } else {
                            cVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        cVar2 = (U.c) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e5) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e5);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = c1692e.f12867L;
                        ArrayList arrayList = new ArrayList();
                        if (cVar2 != null) {
                            arrayList.add(new U.b(cVar2.f4294a, str3));
                        }
                        if (cVar != null) {
                            try {
                                arrayList.add(new U.b(cVar.f4294a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new U.a(arrayList);
                    case 1:
                        return C1692e.a(this.f12862L);
                    case 2:
                        C1692e c1692e2 = this.f12862L;
                        try {
                            return c1692e2.f12868M.b(c1692e2.f12867L);
                        } catch (C1821a e6) {
                            throw new Exception(e6);
                        }
                    case 3:
                        w.c d6 = w.c.d((v.i) this.f12862L.f12871Y.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC1394c.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((w.b) d6.f13853a).b();
                    default:
                        Context context3 = this.f12862L.f12866H;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i7 = 0;
                                while (true) {
                                    if (i7 < serviceInfoArr2.length) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        int i8 = i7 + 1;
                                        try {
                                            Bundle bundle2 = serviceInfoArr2[i7].metaData;
                                            if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                                bool = Boolean.TRUE;
                                            } else {
                                                i7 = i8;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e7) {
                                            throw new NoSuchElementException(e7.getMessage());
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(i.a(bool, Boolean.FALSE));
                }
            }
        });
        final int i7 = 1;
        this.f12870X = I7.b(new Function0(this) { // from class: t.b

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ C1692e f12862L;

            {
                this.f12862L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                U.c cVar;
                String string;
                boolean z3;
                Boolean bool;
                boolean z4;
                switch (i7) {
                    case 0:
                        C1692e c1692e = this.f12862L;
                        Context context2 = c1692e.f12866H;
                        U.c cVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            cVar = new U.c(context2);
                        } else {
                            cVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        cVar2 = (U.c) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e5) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e5);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = c1692e.f12867L;
                        ArrayList arrayList = new ArrayList();
                        if (cVar2 != null) {
                            arrayList.add(new U.b(cVar2.f4294a, str3));
                        }
                        if (cVar != null) {
                            try {
                                arrayList.add(new U.b(cVar.f4294a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new U.a(arrayList);
                    case 1:
                        return C1692e.a(this.f12862L);
                    case 2:
                        C1692e c1692e2 = this.f12862L;
                        try {
                            return c1692e2.f12868M.b(c1692e2.f12867L);
                        } catch (C1821a e6) {
                            throw new Exception(e6);
                        }
                    case 3:
                        w.c d6 = w.c.d((v.i) this.f12862L.f12871Y.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC1394c.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((w.b) d6.f13853a).b();
                    default:
                        Context context3 = this.f12862L.f12866H;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i72 = 0;
                                while (true) {
                                    if (i72 < serviceInfoArr2.length) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        int i8 = i72 + 1;
                                        try {
                                            Bundle bundle2 = serviceInfoArr2[i72].metaData;
                                            if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                                bool = Boolean.TRUE;
                                            } else {
                                                i72 = i8;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e7) {
                                            throw new NoSuchElementException(e7.getMessage());
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(i.a(bool, Boolean.FALSE));
                }
            }
        });
        final int i8 = 2;
        this.f12871Y = I7.b(new Function0(this) { // from class: t.b

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ C1692e f12862L;

            {
                this.f12862L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                U.c cVar;
                String string;
                boolean z3;
                Boolean bool;
                boolean z4;
                switch (i8) {
                    case 0:
                        C1692e c1692e = this.f12862L;
                        Context context2 = c1692e.f12866H;
                        U.c cVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            cVar = new U.c(context2);
                        } else {
                            cVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        cVar2 = (U.c) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e5) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e5);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = c1692e.f12867L;
                        ArrayList arrayList = new ArrayList();
                        if (cVar2 != null) {
                            arrayList.add(new U.b(cVar2.f4294a, str3));
                        }
                        if (cVar != null) {
                            try {
                                arrayList.add(new U.b(cVar.f4294a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new U.a(arrayList);
                    case 1:
                        return C1692e.a(this.f12862L);
                    case 2:
                        C1692e c1692e2 = this.f12862L;
                        try {
                            return c1692e2.f12868M.b(c1692e2.f12867L);
                        } catch (C1821a e6) {
                            throw new Exception(e6);
                        }
                    case 3:
                        w.c d6 = w.c.d((v.i) this.f12862L.f12871Y.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC1394c.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((w.b) d6.f13853a).b();
                    default:
                        Context context3 = this.f12862L.f12866H;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i72 = 0;
                                while (true) {
                                    if (i72 < serviceInfoArr2.length) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        int i82 = i72 + 1;
                                        try {
                                            Bundle bundle2 = serviceInfoArr2[i72].metaData;
                                            if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                                bool = Boolean.TRUE;
                                            } else {
                                                i72 = i82;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e7) {
                                            throw new NoSuchElementException(e7.getMessage());
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(i.a(bool, Boolean.FALSE));
                }
            }
        });
        final int i9 = 3;
        this.f12872Z = I7.b(new Function0(this) { // from class: t.b

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ C1692e f12862L;

            {
                this.f12862L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                U.c cVar;
                String string;
                boolean z3;
                Boolean bool;
                boolean z4;
                switch (i9) {
                    case 0:
                        C1692e c1692e = this.f12862L;
                        Context context2 = c1692e.f12866H;
                        U.c cVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            cVar = new U.c(context2);
                        } else {
                            cVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        cVar2 = (U.c) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e5) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e5);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = c1692e.f12867L;
                        ArrayList arrayList = new ArrayList();
                        if (cVar2 != null) {
                            arrayList.add(new U.b(cVar2.f4294a, str3));
                        }
                        if (cVar != null) {
                            try {
                                arrayList.add(new U.b(cVar.f4294a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new U.a(arrayList);
                    case 1:
                        return C1692e.a(this.f12862L);
                    case 2:
                        C1692e c1692e2 = this.f12862L;
                        try {
                            return c1692e2.f12868M.b(c1692e2.f12867L);
                        } catch (C1821a e6) {
                            throw new Exception(e6);
                        }
                    case 3:
                        w.c d6 = w.c.d((v.i) this.f12862L.f12871Y.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC1394c.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((w.b) d6.f13853a).b();
                    default:
                        Context context3 = this.f12862L.f12866H;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i72 = 0;
                                while (true) {
                                    if (i72 < serviceInfoArr2.length) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        int i82 = i72 + 1;
                                        try {
                                            Bundle bundle2 = serviceInfoArr2[i72].metaData;
                                            if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                                bool = Boolean.TRUE;
                                            } else {
                                                i72 = i82;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e7) {
                                            throw new NoSuchElementException(e7.getMessage());
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(i.a(bool, Boolean.FALSE));
                }
            }
        });
        final int i10 = 4;
        this.f12873a0 = I7.b(new Function0(this) { // from class: t.b

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ C1692e f12862L;

            {
                this.f12862L = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                U.c cVar;
                String string;
                boolean z3;
                Boolean bool;
                boolean z4;
                switch (i10) {
                    case 0:
                        C1692e c1692e = this.f12862L;
                        Context context2 = c1692e.f12866H;
                        U.c cVar2 = null;
                        if (Build.VERSION.SDK_INT >= 35) {
                            cVar = new U.c(context2);
                        } else {
                            cVar = null;
                        }
                        try {
                            ServiceInfo[] serviceInfoArr = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 132).services;
                            if (serviceInfoArr != null) {
                                String str2 = null;
                                for (ServiceInfo serviceInfo : serviceInfoArr) {
                                    Bundle bundle = serviceInfo.metaData;
                                    if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                        if (str2 == null) {
                                            str2 = string;
                                        } else {
                                            throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                        }
                                    }
                                }
                                if (str2 != null) {
                                    try {
                                        cVar2 = (U.c) Class.forName(str2).getConstructor(Context.class).newInstance(context2);
                                    } catch (Exception e5) {
                                        throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e5);
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        String str3 = c1692e.f12867L;
                        ArrayList arrayList = new ArrayList();
                        if (cVar2 != null) {
                            arrayList.add(new U.b(cVar2.f4294a, str3));
                        }
                        if (cVar != null) {
                            try {
                                arrayList.add(new U.b(cVar.f4294a, str3));
                            } catch (UnsupportedOperationException unused2) {
                            }
                        }
                        return new U.a(arrayList);
                    case 1:
                        return C1692e.a(this.f12862L);
                    case 2:
                        C1692e c1692e2 = this.f12862L;
                        try {
                            return c1692e2.f12868M.b(c1692e2.f12867L);
                        } catch (C1821a e6) {
                            throw new Exception(e6);
                        }
                    case 3:
                        w.c d6 = w.c.d((v.i) this.f12862L.f12871Y.getValue());
                        if (Build.VERSION.SDK_INT >= 33) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC1394c.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
                        return ((w.b) d6.f13853a).b();
                    default:
                        Context context3 = this.f12862L.f12866H;
                        try {
                            ServiceInfo[] serviceInfoArr2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 132).services;
                            if (serviceInfoArr2 == null) {
                                bool = Boolean.FALSE;
                            } else {
                                int i72 = 0;
                                while (true) {
                                    if (i72 < serviceInfoArr2.length) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        int i82 = i72 + 1;
                                        try {
                                            Bundle bundle2 = serviceInfoArr2[i72].metaData;
                                            if (bundle2 != null && bundle2.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                                                bool = Boolean.TRUE;
                                            } else {
                                                i72 = i82;
                                            }
                                        } catch (ArrayIndexOutOfBoundsException e7) {
                                            throw new NoSuchElementException(e7.getMessage());
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            bool = null;
                        }
                        return Boolean.valueOf(i.a(bool, Boolean.FALSE));
                }
            }
        });
    }

    public static CameraDevice.CameraDeviceSetup a(C1692e c1692e) {
        p pVar = c1692e.f12868M;
        CameraManager cameraManager = (CameraManager) pVar.f13676a.f10417L;
        String str = c1692e.f12867L;
        if (cameraManager.isCameraDeviceSetupSupported(str)) {
            return ((CameraManager) pVar.f13676a.f10417L).getCameraDeviceSetup(str);
        }
        return null;
    }

    @Override // D.b
    public final boolean b(G0 g02) {
        boolean z3;
        boolean isTerminated;
        long j;
        C1690c c1690c;
        DynamicRangeProfiles f2;
        OutputConfiguration outputConfiguration;
        S s6 = g02.f1167g;
        ArrayList arrayList = g02.f1161a;
        ArrayList arrayList2 = new ArrayList(AbstractC1731j.f(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            SessionConfiguration sessionConfiguration = null;
            if (it.hasNext()) {
                C0081j c0081j = (C0081j) it.next();
                if (((Boolean) this.f12873a0.getValue()).booleanValue()) {
                    i.c(c0081j);
                    Y y2 = c0081j.f1331a;
                    Class cls = y2.j;
                    StringBuilder sb = new StringBuilder("toDeferredOutputConfiguration: surface containerClass = ");
                    Class cls2 = y2.j;
                    Size size = y2.f1263h;
                    sb.append(cls2);
                    x.a("FeatureCombinationQueryImpl", sb.toString());
                    if (cls != null) {
                        if (size != null) {
                            outputConfiguration = new OutputConfiguration(size, cls);
                        } else {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    } else {
                        outputConfiguration = new OutputConfiguration(y2.f1264i, size);
                    }
                    c1690c = new C1690c(outputConfiguration, null);
                } else {
                    i.c(c0081j);
                    Y y6 = c0081j.f1331a;
                    Class cls3 = y6.j;
                    if (i.a(cls3, MediaCodec.class)) {
                        j = 65536;
                    } else if (i.a(cls3, SurfaceHolder.class)) {
                        j = 2048;
                    } else if (i.a(cls3, SurfaceTexture.class)) {
                        j = 256;
                    } else {
                        j = 0;
                    }
                    StringBuilder sb2 = new StringBuilder("toConcreteOutputConfiguration: surface containerClass = ");
                    Class cls4 = y6.j;
                    Size size2 = y6.f1263h;
                    sb2.append(cls4);
                    sb2.append(", usageFlag = ");
                    sb2.append(j);
                    x.a("FeatureCombinationQueryImpl", sb2.toString());
                    ImageReader newInstance = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), y6.f1264i, 1, j);
                    i.e("newInstance(...)", newInstance);
                    c1690c = new C1690c(new OutputConfiguration(newInstance.getSurface()), newInstance);
                }
                if (c0081j.f1331a.j != null && (f2 = C1492b.f(this.f12872Z.getValue())) != null) {
                    Long a6 = AbstractC1854a.a(c0081j.f1335e, f2);
                    if (a6 != null) {
                        c1690c.f12863H.setDynamicRangeProfile(a6.longValue());
                    } else {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
                arrayList2.add(c1690c);
            } else {
                ArrayList arrayList3 = new ArrayList(AbstractC1731j.f(arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C1690c) it2.next()).f12863H);
                }
                SessionConfiguration sessionConfiguration2 = new SessionConfiguration(0, arrayList3, O0.a(), f12865b0);
                CameraDevice.CameraDeviceSetup cameraDeviceSetup = (CameraDevice.CameraDeviceSetup) this.f12870X.getValue();
                if (cameraDeviceSetup != null) {
                    CaptureRequest.Builder createCaptureRequest = cameraDeviceSetup.createCaptureRequest(s6.f1221c);
                    createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, s6.a());
                    if (s6.b() == 2) {
                        createCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
                    }
                    sessionConfiguration2.setSessionParameters(createCaptureRequest.build());
                    sessionConfiguration = sessionConfiguration2;
                }
                if (sessionConfiguration == null) {
                    return false;
                }
                int i6 = ((U.d) this.f12869Q.getValue()).a(sessionConfiguration).f1110H;
                StringBuilder p6 = AbstractC0025m0.p("isSupported: supported = ", i6, " for session config with ");
                StringBuilder sb3 = new StringBuilder("sessionParameters=[");
                sb3.append("fpsRange=" + s6.a());
                sb3.append(", previewStabilizationMode=" + s6.b());
                sb3.append("], outputConfigurations=[");
                Iterator it3 = arrayList.iterator();
                int i7 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i8 = i7 + 1;
                    if (i7 >= 0) {
                        C0081j c0081j2 = (C0081j) next;
                        if (i7 != 0) {
                            sb3.append(",");
                        }
                        StringBuilder sb4 = new StringBuilder("{format=");
                        Y y7 = c0081j2.f1331a;
                        sb4.append(y7.f1264i);
                        sb4.append(", size=");
                        sb4.append(y7.f1263h);
                        sb4.append(", dynamicRange=");
                        sb4.append(c0081j2.f1335e);
                        sb4.append(", class=");
                        sb4.append(y7.j);
                        sb4.append('}');
                        sb3.append(sb4.toString());
                        i7 = i8;
                    } else {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                }
                sb3.append("]");
                String sb5 = sb3.toString();
                i.e("toString(...)", sb5);
                p6.append(sb5);
                x.a("FeatureCombinationQueryImpl", p6.toString());
                if (i6 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    AutoCloseable autoCloseable = (AutoCloseable) it4.next();
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z4 = false;
                            while (!isTerminated) {
                                try {
                                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z4) {
                                        executorService.shutdownNow();
                                        z4 = true;
                                    }
                                }
                            }
                            if (z4) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else if (autoCloseable instanceof MediaDrm) {
                        ((MediaDrm) autoCloseable).release();
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
                return z3;
            }
        }
    }
}
