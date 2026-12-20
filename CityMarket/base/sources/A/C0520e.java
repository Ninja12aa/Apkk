package A;

import E.C0575p;
import Ie.InterfaceC0682z;
import Ie.U;
import Ie.W;
import O.f0;
import O.g0;
import O.i0;
import Y7.InterfaceC1291m;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.compat.quirk.CloseCaptureSessionOnVideoQuirk;
import androidx.camera.camera2.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.compat.quirk.FinalizeSessionOnCloseQuirk;
import androidx.camera.camera2.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.compat.quirk.QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk;
import androidx.camera.camera2.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.compat.quirk.UltraWideFlashCaptureUnderexposureQuirk;
import androidx.camera.camera2.compat.quirk.YuvImageOnePixelShiftQuirk;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1332p;
import androidx.camera.camera2.impl.CapturePipelineImpl;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.T0;
import androidx.camera.camera2.impl.W0;
import androidx.camera.core.h0;
import com.appsflyer.internal.AFc1dSDK;
import com.huawei.hms.api.ConnectionResult;
import java.io.File;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: renamed from: A.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0520e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30b;

    public /* synthetic */ C0520e(Object obj, int i10) {
        this.f29a = i10;
        this.f30b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:126:0x0303  */
    /* JADX WARN: Code duplicated, block: B:141:0x036d  */
    /* JADX WARN: Code duplicated, block: B:242:0x0543  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:283:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:285:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:288:0x0600  */
    /* JADX WARN: Code duplicated, block: B:290:0x0606  */
    /* JADX WARN: Code duplicated, block: B:291:0x0608  */
    /* JADX WARN: Code duplicated, block: B:303:0x0641  */
    /* JADX WARN: Code duplicated, block: B:430:0x0936 A[PHI: r2
      0x0936: PHI (r2v17 int) = (r2v16 int), (r2v18 int) binds: [B:420:0x0924, B:424:0x092a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0226  */
    /* JADX WARN: Code duplicated, block: B:96:0x0267  */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        long[] jArr;
        int iNextSetBit;
        ListIterator listIterator;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        Object obj = this.f30b;
        switch (this.f29a) {
            case 0:
                C0522g.a aVar = C0522g.f33f;
                androidx.camera.camera2.pipe.g.a aVar2 = androidx.camera.camera2.pipe.g.f13131T2;
                androidx.camera.camera2.pipe.g metadata = ((InterfaceC1334q) obj).getF12302c();
                aVar2.getClass();
                return Boolean.valueOf(androidx.camera.camera2.pipe.g.a.c(metadata));
            case 1:
                return Boolean.valueOf(((P) obj).f19a.a().a(UltraWideFlashCaptureUnderexposureQuirk.class));
            case 2:
                C.g.a aVar3 = C.g.f896f;
                List list = (List) ((C.g) obj).f902e.getValue();
                if (list.isEmpty()) {
                    list = null;
                }
                if (list == null) {
                    return null;
                }
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object next = it.next();
                if (it.hasNext()) {
                    int iA = V.c.a((Size) next);
                    do {
                        Object next2 = it.next();
                        int iA2 = V.c.a((Size) next2);
                        if (iA < iA2) {
                            next = next2;
                            iA = iA2;
                        }
                    } while (it.hasNext());
                }
                return (Size) next;
            case 3:
                return (Handler) ((Function0) obj).invoke();
            case 4:
                Ge.g gVar = (Ge.g) obj;
                return Integer.valueOf(Ie.C.d(gVar, gVar.f2497k));
            case 5:
                InterfaceC0682z<?> interfaceC0682z = ((W) obj).f3284b;
                return interfaceC0682z != null ? interfaceC0682z.c() : U.f3280a;
            case 6:
                int i11 = 0;
                int i12 = J.a.f3369a;
                int i13 = J.a.b.f3370a[((J.a) obj).getF4514c().ordinal()];
                int i14 = 1;
                if (i13 != 1) {
                    i11 = 2;
                    if (i13 != 2) {
                        i14 = 3;
                        if (i13 != 3) {
                            i11 = 4;
                            if (i13 == 4) {
                                i11 = i14;
                            } else if (i13 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    } else {
                        i11 = i14;
                    }
                }
                return Integer.valueOf(i11);
            case 7:
                InterfaceC1291m.a.C0139a c0139a = InterfaceC1291m.a.C0139a.f10062a;
                File fileA = O0.a.a((Context) obj, "firebaseSessions/sessionConfigsDataStore.data");
                InterfaceC1291m.a.C0139a.f10062a.getClass();
                InterfaceC1291m.a.C0139a.b(fileA);
                return fileA;
            case 8:
                return ((Y7.W) obj).next().toString();
            case 9:
                return ((CapturePipelineImpl) obj).f11717h.get();
            case 10:
                return ((T0) obj).f11900g.get();
            case 11:
                return ((W0) obj).f11931b.get();
            case 12:
                return androidx.lifecycle.J.c((androidx.lifecycle.W) obj);
            case 13:
                return ((AFc1dSDK) obj).o_();
            case 14:
                p161k2.c.f31020a.getClass();
                N3.i iVarA = p193m3.n.a();
                p193m3.j jVar = (p193m3.j) W3.b.a();
                Object objNewProxyInstance = Proxy.newProxyInstance(iVarA.getClass().getClassLoader(), iVarA.getClass().getInterfaces(), new p256q2.d(iVarA));
                if (objNewProxyInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
                }
                N3.i iVar = (N3.i) objNewProxyInstance;
                Object objNewProxyInstance2 = Proxy.newProxyInstance(iVar.getClass().getClassLoader(), iVar.getClass().getInterfaces(), new p256q2.b(iVar, jVar.f33307f, 5L));
                if (objNewProxyInstance2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
                }
                ((N3.i) objNewProxyInstance2).b((p305t3.a) obj);
                return Unit.f31176a;
            case 15:
                return ((Iterable) obj).iterator();
            case 16:
                Object systemService = ((p234oc.t) obj).f34084a.getSystemService("camera");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
                return (CameraManager) systemService;
            case 17:
                ((p254q0.e) obj).getClass();
                String str = "";
                try {
                    Class<?> cls = Class.forName("android.os.SystemProperties");
                    Object objInvoke = cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.backported_fixes.alias_bitset.long_list", "");
                    Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.String");
                    str = (String) objInvoke;
                    while (true) {
                        ad.b.c cVar = (ad.b.c) listIterator;
                        if (!cVar.hasNext()) {
                            BitSet bitSetValueOf = BitSet.valueOf(jArr);
                            int size = bitSetValueOf.size();
                            if (size == 0) {
                                return EmptySet.f31178a;
                            }
                            p013ad.h hVar = new p013ad.h(size);
                            for (iNextSetBit = 0; iNextSetBit >= 0; iNextSetBit = bitSetValueOf.nextSetBit(iNextSetBit + 1)) {
                                if (bitSetValueOf.get(iNextSetBit)) {
                                    hVar.add(Integer.valueOf(iNextSetBit));
                                }
                                if (iNextSetBit == Integer.MAX_VALUE) {
                                    return p174kotlin.collections.M.a(hVar);
                                }
                            }
                            return p174kotlin.collections.M.a(hVar);
                        }
                        jArr[i10] = ((Number) cVar.next()).longValue();
                        i10++;
                    }
                } catch (Exception unused) {
                }
                p013ad.b bVarB = C2979o.b();
                Iterator it2 = StringsKt.P(str, new char[]{','}).iterator();
                while (it2.hasNext()) {
                    try {
                        bVarB.add(Long.valueOf(Long.parseLong((String) it2.next())));
                    } catch (NumberFormatException unused2) {
                    }
                }
                p013ad.b bVarA = C2979o.a(bVarB);
                Intrinsics.checkNotNullParameter(bVarA, "<this>");
                jArr = new long[bVarA.getF31201c()];
                listIterator = bVarA.listIterator(0);
                i10 = 0;
                break;
            case 18:
                p364x.i iVar2 = (p364x.i) obj;
                Set<C0575p> setR = iVar2.f37215a.getF12302c().r();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it3 = setR.iterator();
                while (it3.hasNext()) {
                    String str2 = ((C0575p) it3.next()).f1442a;
                    linkedHashSet.add(new p364x.y(new C1332p(new B.d(str2, null), iVar2.f37215a.getF12302c().j(str2))));
                }
                return linkedHashSet;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                int i15 = androidx.camera.camera2.compat.quirk.a.f11687d;
                g0 g0Var = g0.f5357c;
                g0Var.getClass();
                try {
                    f0 f0Var = g0Var.f5358a.b().get();
                    Intrinsics.checkNotNullExpressionValue(f0Var, "get(...)");
                    ArrayList arrayList = new ArrayList();
                    androidx.camera.camera2.compat.quirk.a aVar4 = (androidx.camera.camera2.compat.quirk.a) obj;
                    androidx.camera.camera2.pipe.g cameraMetadata = aVar4.f11688a;
                    if (cameraMetadata == null) {
                        String str3 = C1306c.f12063a;
                        if (h0.e(6, "CXCP")) {
                            Log.e(C1306c.f12063a, "Failed to enable quirks: camera metadata injection failed");
                        }
                        return new i0(arrayList);
                    }
                    AeFpsRangeLegacyQuirk.f11589c.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
                    androidx.camera.camera2.pipe.g.f13131T2.getClass();
                    boolean zA = f0Var.a(AeFpsRangeLegacyQuirk.class, androidx.camera.camera2.pipe.g.a.c(cameraMetadata));
                    androidx.camera.camera2.pipe.g cameraMetadata2 = aVar4.f11688a;
                    if (zA) {
                        arrayList.add(new AeFpsRangeLegacyQuirk(cameraMetadata2));
                    }
                    AfRegionFlipHorizontallyQuirk.f11591b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    p396z.a.f38129a.getClass();
                    if (!p396z.a.a("Samsung") || Build.VERSION.SDK_INT >= 33) {
                        z10 = false;
                    } else {
                        CameraCharacteristics.Key LENS_FACING = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
                        Integer num = (Integer) cameraMetadata2.l0(LENS_FACING);
                        if (num != null && num.intValue() == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (f0Var.a(AfRegionFlipHorizontallyQuirk.class, z10)) {
                        arrayList.add(new AfRegionFlipHorizontallyQuirk());
                    }
                    AspectRatioLegacyApi21Quirk.f11592b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    androidx.camera.camera2.pipe.g.a.c(cameraMetadata2);
                    if (f0Var.a(AspectRatioLegacyApi21Quirk.class, false)) {
                        arrayList.add(new AspectRatioLegacyApi21Quirk());
                    }
                    CamcorderProfileResolutionQuirk.f11593d.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    if (f0Var.a(CamcorderProfileResolutionQuirk.class, androidx.camera.camera2.pipe.g.a.c(cameraMetadata2))) {
                        arrayList.add(new CamcorderProfileResolutionQuirk(aVar4.f11689b));
                    }
                    CameraNoResponseWhenEnablingFlashQuirk.f11596b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    List<String> list2 = CameraNoResponseWhenEnablingFlashQuirk.f11597c;
                    String MODEL = Build.MODEL;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    String upperCase = MODEL.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    if (list2.contains(upperCase)) {
                        CameraCharacteristics.Key LENS_FACING2 = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING2, "LENS_FACING");
                        Integer num2 = (Integer) cameraMetadata2.l0(LENS_FACING2);
                        if (num2 != null && num2.intValue() == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                    if (f0Var.a(CameraNoResponseWhenEnablingFlashQuirk.class, z11)) {
                        arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
                    }
                    CaptureSessionStuckQuirk.f11601b.getClass();
                    if (f0Var.a(CaptureSessionStuckQuirk.class, false)) {
                        arrayList.add(new CaptureSessionStuckQuirk());
                    }
                    CloseCaptureSessionOnVideoQuirk.f11608b.getClass();
                    if (f0Var.a(CloseCaptureSessionOnVideoQuirk.class, true)) {
                        arrayList.add(new CloseCaptureSessionOnVideoQuirk());
                    }
                    ConfigureSurfaceToSecondarySessionFailQuirk.f11609b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    if (f0Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, androidx.camera.camera2.pipe.g.a.c(cameraMetadata2))) {
                        arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
                    }
                    FinalizeSessionOnCloseQuirk.f11627b.getClass();
                    if (f0Var.a(FinalizeSessionOnCloseQuirk.class, true)) {
                        arrayList.add(new FinalizeSessionOnCloseQuirk());
                    }
                    FlashTooSlowQuirk.f11633b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    Iterator<String> it4 = FlashTooSlowQuirk.f11634c.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            String next3 = it4.next();
                            String MODEL2 = Build.MODEL;
                            Intrinsics.checkNotNullExpressionValue(MODEL2, "MODEL");
                            String upperCase2 = MODEL2.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                            if (p174kotlin.text.n.q(upperCase2, next3, false)) {
                                CameraCharacteristics.Key LENS_FACING3 = CameraCharacteristics.LENS_FACING;
                                Intrinsics.checkNotNullExpressionValue(LENS_FACING3, "LENS_FACING");
                                Integer num3 = (Integer) cameraMetadata2.l0(LENS_FACING3);
                                z12 = num3 != null && num3.intValue() == 1;
                            }
                        }
                    }
                    if (f0Var.a(FlashTooSlowQuirk.class, z12)) {
                        arrayList.add(new FlashTooSlowQuirk());
                    }
                    ImageCaptureFailWithAutoFlashQuirk.f11635b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    List<String> list3 = ImageCaptureFailWithAutoFlashQuirk.f11636c;
                    String MODEL3 = Build.MODEL;
                    Intrinsics.checkNotNullExpressionValue(MODEL3, "MODEL");
                    Locale locale = Locale.ROOT;
                    String lowerCase = MODEL3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (list3.contains(lowerCase)) {
                        CameraCharacteristics.Key LENS_FACING4 = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING4, "LENS_FACING");
                        Integer num4 = (Integer) cameraMetadata2.l0(LENS_FACING4);
                        if (num4 != null && num4.intValue() == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else {
                        z13 = false;
                    }
                    if (f0Var.a(ImageCaptureFailWithAutoFlashQuirk.class, z13)) {
                        arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
                    }
                    ImageCaptureFlashNotFireQuirk.f11640b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    List<String> list4 = ImageCaptureFlashNotFireQuirk.f11642d;
                    Intrinsics.checkNotNullExpressionValue(MODEL3, "MODEL");
                    String lowerCase2 = MODEL3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (list4.contains(lowerCase2)) {
                        CameraCharacteristics.Key LENS_FACING5 = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING5, "LENS_FACING");
                        Integer num5 = (Integer) cameraMetadata2.l0(LENS_FACING5);
                        if (num5 != null && num5.intValue() == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                    List<String> list5 = ImageCaptureFlashNotFireQuirk.f11641c;
                    Intrinsics.checkNotNullExpressionValue(MODEL3, "MODEL");
                    String lowerCase3 = MODEL3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (f0Var.a(ImageCaptureFlashNotFireQuirk.class, z14 || list5.contains(lowerCase3))) {
                        arrayList.add(new ImageCaptureFlashNotFireQuirk());
                    }
                    ImageCaptureWashedOutImageQuirk.f11645b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    List<String> list6 = ImageCaptureWashedOutImageQuirk.f11646c;
                    Intrinsics.checkNotNullExpressionValue(MODEL3, "MODEL");
                    String upperCase3 = MODEL3.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                    if (list6.contains(upperCase3)) {
                        CameraCharacteristics.Key LENS_FACING6 = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING6, "LENS_FACING");
                        Integer num6 = (Integer) cameraMetadata2.l0(LENS_FACING6);
                        if (num6 != null && num6.intValue() == 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        z15 = false;
                    }
                    if (f0Var.a(ImageCaptureWashedOutImageQuirk.class, z15)) {
                        arrayList.add(new ImageCaptureWashedOutImageQuirk());
                    }
                    ImageCaptureWithFlashUnderexposureQuirk.f11647b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    List<String> list7 = ImageCaptureWithFlashUnderexposureQuirk.f11648c;
                    Intrinsics.checkNotNullExpressionValue(MODEL3, "MODEL");
                    String lowerCase4 = MODEL3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (list7.contains(lowerCase4)) {
                        CameraCharacteristics.Key LENS_FACING7 = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING7, "LENS_FACING");
                        Integer num7 = (Integer) cameraMetadata2.l0(LENS_FACING7);
                        if (num7 != null && num7.intValue() == 1) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                    } else {
                        z16 = false;
                    }
                    if (f0Var.a(ImageCaptureWithFlashUnderexposureQuirk.class, z16)) {
                        arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
                    }
                    JpegHalCorruptImageQuirk.f11655b.getClass();
                    List<String> list8 = JpegHalCorruptImageQuirk.f11656c;
                    String DEVICE = Build.DEVICE;
                    Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                    String lowerCase5 = DEVICE.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    if (f0Var.a(JpegHalCorruptImageQuirk.class, list8.contains(lowerCase5))) {
                        arrayList.add(new JpegHalCorruptImageQuirk());
                    }
                    JpegCaptureDownsizingQuirk jpegCaptureDownsizingQuirk = JpegCaptureDownsizingQuirk.f11653b;
                    jpegCaptureDownsizingQuirk.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    Intrinsics.checkNotNullExpressionValue(MODEL3, "MODEL");
                    String lowerCase6 = MODEL3.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                    if (JpegCaptureDownsizingQuirk.f11654c.contains(lowerCase6)) {
                        CameraCharacteristics.Key LENS_FACING8 = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING8, "LENS_FACING");
                        Integer num8 = (Integer) cameraMetadata2.l0(LENS_FACING8);
                        if (num8 != null && num8.intValue() == 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                    } else {
                        z17 = false;
                    }
                    if (f0Var.a(JpegCaptureDownsizingQuirk.class, z17)) {
                        arrayList.add(jpegCaptureDownsizingQuirk);
                    }
                    PreviewOrientationIncorrectQuirk.f11661b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    androidx.camera.camera2.pipe.g.f13131T2.getClass();
                    if (f0Var.a(PreviewOrientationIncorrectQuirk.class, androidx.camera.camera2.pipe.g.a.c(cameraMetadata2))) {
                        arrayList.add(new PreviewOrientationIncorrectQuirk());
                    }
                    TextureViewIsClosedQuirk.f11675b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    if (f0Var.a(TextureViewIsClosedQuirk.class, false)) {
                        arrayList.add(new TextureViewIsClosedQuirk());
                    }
                    TorchFlashRequiredFor3aUpdateQuirk.f11676c.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    Iterator it5 = TorchFlashRequiredFor3aUpdateQuirk.f11677d.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            String str4 = (String) it5.next();
                            String MODEL4 = Build.MODEL;
                            Intrinsics.checkNotNullExpressionValue(MODEL4, "MODEL");
                            String upperCase4 = MODEL4.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                            if (Intrinsics.a(upperCase4, str4)) {
                                CameraCharacteristics.Key LENS_FACING9 = CameraCharacteristics.LENS_FACING;
                                Intrinsics.checkNotNullExpressionValue(LENS_FACING9, "LENS_FACING");
                                Integer num9 = (Integer) cameraMetadata2.l0(LENS_FACING9);
                                z18 = num9 != null && num9.intValue() == 0;
                            }
                        }
                    }
                    if (f0Var.a(TorchFlashRequiredFor3aUpdateQuirk.class, z18)) {
                        arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(cameraMetadata2));
                    }
                    YuvImageOnePixelShiftQuirk.f11683b.getClass();
                    p396z.a aVar5 = p396z.a.f38129a;
                    aVar5.getClass();
                    if (f0Var.a(YuvImageOnePixelShiftQuirk.class, (p396z.a.a("Motorola") && "MotoG3".equalsIgnoreCase(Build.MODEL)) || (p396z.a.a("Samsung") && "SM-G532F".equalsIgnoreCase(Build.MODEL)) || ((p396z.a.a("Samsung") && "SM-J700F".equalsIgnoreCase(Build.MODEL)) || ((p396z.a.a("Samsung") && "SM-A920F".equalsIgnoreCase(Build.MODEL)) || ((p396z.a.a("Samsung") && "SM-J415F".equalsIgnoreCase(Build.MODEL)) || (p396z.a.a("Xiaomi") && "Mi A1".equalsIgnoreCase(Build.MODEL))))))) {
                        arrayList.add(new YuvImageOnePixelShiftQuirk());
                    }
                    PreviewStretchWhenVideoCaptureIsBoundQuirk.f11664b.getClass();
                    if (f0Var.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, (p396z.a.a("Huawei") && "HUAWEI ALE-L04".equalsIgnoreCase(Build.MODEL)) || (p396z.a.a("Samsung") && "sm-j320f".equalsIgnoreCase(Build.MODEL)) || ((p396z.a.a("Samsung") && "sm-j700f".equalsIgnoreCase(Build.MODEL)) || ((p396z.a.a("Samsung") && "sm-j111f".equalsIgnoreCase(Build.MODEL)) || ((p396z.a.a("Oppo") && "A37F".equalsIgnoreCase(Build.MODEL)) || (p396z.a.a("Samsung") && "sm-j510fn".equalsIgnoreCase(Build.MODEL))))))) {
                        arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
                    }
                    PreviewDelayWhenVideoCaptureIsBoundQuirk.f11660b.getClass();
                    if (f0Var.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, p396z.a.a("Huawei"))) {
                        arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
                    }
                    QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk.f11667b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    if (p396z.a.a("Samsung")) {
                        androidx.camera.camera2.pipe.g.f13131T2.getClass();
                        if (androidx.camera.camera2.pipe.g.a.c(cameraMetadata2)) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                    } else {
                        z19 = false;
                    }
                    if (f0Var.a(QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk.class, z19)) {
                        arrayList.add(new QuickSuccessiveImageCaptureFailsRepeatingRequestQuirk());
                    }
                    ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.f11639b.getClass();
                    aVar5.getClass();
                    if (p396z.a.a("Blu") && "studio x10".equalsIgnoreCase(Build.MODEL)) {
                        z20 = true;
                    } else {
                        aVar5.getClass();
                        if (p396z.a.a("Itel") && "itel w6004".equalsIgnoreCase(Build.MODEL)) {
                            z20 = true;
                        } else {
                            aVar5.getClass();
                            if (p396z.a.a("Vivo") && "vivo 1805".equalsIgnoreCase(Build.MODEL)) {
                                z20 = true;
                            } else {
                                aVar5.getClass();
                                if (p396z.a.a("Positivo") && "twist 2 pro".equalsIgnoreCase(Build.MODEL)) {
                                    z20 = true;
                                } else {
                                    String MODEL5 = Build.MODEL;
                                    if (("pixel 4 xl".equalsIgnoreCase(MODEL5) && Build.VERSION.SDK_INT == 29) || (p396z.a.a("Motorola") && "moto e13".equalsIgnoreCase(MODEL5))) {
                                        z20 = true;
                                    } else if (p396z.a.a("Samsung")) {
                                        String str5 = Build.DEVICE;
                                        if ("gta8".equalsIgnoreCase(str5) || "gta8wifi".equalsIgnoreCase(str5)) {
                                            z20 = true;
                                        } else if (p396z.a.a("Samsung")) {
                                            Intrinsics.checkNotNullExpressionValue(MODEL5, "MODEL");
                                            if (p174kotlin.text.n.q(MODEL5, "SM-A536", false)) {
                                                z20 = true;
                                            } else if (p396z.a.b()) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                        } else if (p396z.a.b()) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                    } else if (p396z.a.a("Samsung")) {
                                        Intrinsics.checkNotNullExpressionValue(MODEL5, "MODEL");
                                        if (p174kotlin.text.n.q(MODEL5, "SM-A536", false)) {
                                            z20 = true;
                                        } else if (p396z.a.b()) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                    } else if (p396z.a.b()) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (f0Var.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, z20)) {
                        arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
                    }
                    TemporalNoiseQuirk.f11674b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    String MODEL6 = Build.MODEL;
                    if ("Pixel 8".equalsIgnoreCase(MODEL6)) {
                        CameraCharacteristics.Key LENS_FACING10 = CameraCharacteristics.LENS_FACING;
                        Intrinsics.checkNotNullExpressionValue(LENS_FACING10, "LENS_FACING");
                        Integer num10 = (Integer) cameraMetadata2.l0(LENS_FACING10);
                        if (num10 != null && num10.intValue() == 0) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                    } else {
                        z21 = false;
                    }
                    if (f0Var.a(TemporalNoiseQuirk.class, z21)) {
                        arrayList.add(new TemporalNoiseQuirk());
                    }
                    ImageCaptureFailedForVideoSnapshotQuirk.f11637b.getClass();
                    Set<String> set = ImageCaptureFailedForVideoSnapshotQuirk.f11638c;
                    Intrinsics.checkNotNullExpressionValue(MODEL6, "MODEL");
                    String lowerCase7 = MODEL6.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                    if (f0Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class, set.contains(lowerCase7) || p396z.a.b() || (p396z.a.a("Huawei") && "FIG-LX1".equalsIgnoreCase(MODEL6)))) {
                        arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
                    }
                    AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.f11588b.getClass();
                    aVar5.getClass();
                    if (f0Var.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, p396z.a.a("Samsung") && p174kotlin.text.n.j(Build.DEVICE, "m55xq", true))) {
                        arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
                    }
                    UltraWideFlashCaptureUnderexposureQuirk.f11681b.getClass();
                    Intrinsics.checkNotNullParameter(cameraMetadata2, "cameraMetadata");
                    List<String> list9 = UltraWideFlashCaptureUnderexposureQuirk.f11682c;
                    if (!(list9 instanceof Collection) || !list9.isEmpty()) {
                        Iterator<T> it6 = list9.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                String str6 = (String) it6.next();
                                String MODEL7 = Build.MODEL;
                                Intrinsics.checkNotNullExpressionValue(MODEL7, "MODEL");
                                String lowerCase8 = MODEL7.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                                if (p174kotlin.text.n.q(lowerCase8, str6, false)) {
                                    CameraCharacteristics.Key LENS_FACING11 = CameraCharacteristics.LENS_FACING;
                                    Intrinsics.checkNotNullExpressionValue(LENS_FACING11, "LENS_FACING");
                                    Integer num11 = (Integer) cameraMetadata2.l0(LENS_FACING11);
                                    z22 = num11 != null && num11.intValue() == 1;
                                }
                            }
                        }
                    }
                    if (f0Var.a(UltraWideFlashCaptureUnderexposureQuirk.class, z22)) {
                        arrayList.add(new UltraWideFlashCaptureUnderexposureQuirk());
                    }
                    i0 i0Var = new i0(arrayList);
                    h0.a("CameraQuirks", "camera2 CameraQuirks = " + i0.d(i0Var));
                    return i0Var;
                } catch (InterruptedException | ExecutionException e10) {
                    throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e10);
                }
            default:
                return ((p400z3.b) obj).f38224b.getSharedPreferences("flutter_wrapper", 0);
        }
    }
}
