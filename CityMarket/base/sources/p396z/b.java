package p396z;

import D0.a;
import O.f0;
import O.i0;
import android.os.Build;
import androidx.camera.camera2.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.camera.camera2.compat.quirk.ControlZoomRatioRangeAssertionErrorQuirk;
import androidx.camera.camera2.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopWithSessionProcessorQuirk;
import androidx.camera.camera2.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.compat.quirk.PixelJpegRSupportedQuirk;
import androidx.camera.camera2.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk;
import androidx.camera.camera2.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.h0;
import androidx.camera.core.internal.compat.quirk.BackportedFixQuirk;
import androidx.core.backported.fixes.Status;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p254q0.c;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements a {
    /* JADX WARN: Code duplicated, block: B:123:0x0253 A[PHI: r19
      0x0253: PHI (r19v5 java.lang.String) = (r19v1 java.lang.String), (r19v6 java.lang.String) binds: [B:129:0x0276, B:122:0x0251] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:149:0x02d7 A[PHI: r14 r19 r20
      0x02d7: PHI (r14v7 boolean) = (r14v3 boolean), (r14v3 boolean), (r14v4 boolean), (r14v4 boolean), (r14v8 boolean) binds: [B:148:0x02d5, B:144:0x02c0, B:137:0x029f, B:139:0x02a8, B:124:0x0255] A[DONT_GENERATE, DONT_INLINE]
      0x02d7: PHI (r19v3 java.lang.String) = 
      (r19v1 java.lang.String)
      (r19v1 java.lang.String)
      (r19v1 java.lang.String)
      (r19v1 java.lang.String)
      (r19v4 java.lang.String)
     binds: [B:148:0x02d5, B:144:0x02c0, B:137:0x029f, B:139:0x02a8, B:124:0x0255] A[DONT_GENERATE, DONT_INLINE]
      0x02d7: PHI (r20v4 java.lang.String) = 
      (r20v1 java.lang.String)
      (r20v1 java.lang.String)
      (r20v1 java.lang.String)
      (r20v1 java.lang.String)
      (r20v5 java.lang.String)
     binds: [B:148:0x02d5, B:144:0x02c0, B:137:0x029f, B:139:0x02a8, B:124:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:159:0x0305  */
    /* JADX WARN: Code duplicated, block: B:161:0x030e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0319  */
    /* JADX WARN: Code duplicated, block: B:166:0x0322  */
    /* JADX WARN: Code duplicated, block: B:169:0x032d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0342  */
    /* JADX WARN: Code duplicated, block: B:178:0x034d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0362  */
    /* JADX WARN: Code duplicated, block: B:189:0x036b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0384  */
    /* JADX WARN: Code duplicated, block: B:195:0x039c  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:201:0x03af  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:213:0x03de  */
    /* JADX WARN: Code duplicated, block: B:216:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:219:0x0400  */
    /* JADX WARN: Code duplicated, block: B:222:0x0415  */
    /* JADX WARN: Code duplicated, block: B:224:0x0430  */
    /* JADX WARN: Code duplicated, block: B:225:0x0432  */
    /* JADX WARN: Code duplicated, block: B:228:0x043b  */
    /* JADX WARN: Code duplicated, block: B:231:0x044e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0458  */
    /* JADX WARN: Code duplicated, block: B:237:0x0461  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:240:0x0474  */
    /* JADX WARN: Code duplicated, block: B:242:0x0489  */
    /* JADX WARN: Code duplicated, block: B:243:0x048b  */
    /* JADX WARN: Code duplicated, block: B:247:0x0496  */
    /* JADX WARN: Code duplicated, block: B:250:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:253:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:255:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:256:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:259:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:262:0x050c  */
    /* JADX WARN: Code duplicated, block: B:265:0x051f  */
    /* JADX WARN: Code duplicated, block: B:268:0x0528  */
    /* JADX WARN: Code duplicated, block: B:275:0x053f  */
    /* JADX WARN: Code duplicated, block: B:278:0x0564  */
    /* JADX WARN: Code duplicated, block: B:281:0x0576  */
    /* JADX WARN: Code duplicated, block: B:284:0x0592  */
    /* JADX WARN: Code duplicated, block: B:286:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0164  */
    /* JADX WARN: Code duplicated, block: B:77:0x016c  */
    /* JADX WARN: Type inference failed for: r1v74, types: [java.lang.Object, java.util.Map] */
    @Override // D0.a
    public final void accept(Object obj) {
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        String str2;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        String DEVICE;
        boolean z17;
        boolean z18;
        boolean z19;
        String str3;
        boolean z20;
        List<String> list;
        String lowerCase;
        boolean z21;
        boolean z22;
        ?? r10;
        String upperCase;
        StringBuilder sb2;
        i0 i0Var;
        List<String> list2;
        String lowerCase2;
        List<String> list3;
        String lowerCase3;
        Status statusA;
        f0 quirkSettings = (f0) obj;
        c cVar = c.f38130a;
        androidx.camera.camera2.compat.quirk.b bVar = androidx.camera.camera2.compat.quirk.b.f11691a;
        Intrinsics.c(quirkSettings);
        bVar.getClass();
        Intrinsics.checkNotNullParameter(quirkSettings, "quirkSettings");
        ArrayList arrayList = new ArrayList();
        PixelJpegRSupportedQuirk.f11659d.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            new PixelJpegRSupportedQuirk();
            BackportedFixQuirk.f13854b.getClass();
            p254q0.a aVar = (p254q0.a) BackportedFixQuirk.f13855c.getValue();
            p254q0.b ki = c.f34870a;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(ki, "ki");
            Intrinsics.checkNotNullParameter(ki, "ki");
            if (ki.f34869d.invoke().booleanValue()) {
                statusA = ki.f34868c.contains(Build.FINGERPRINT) ? Status.Fixed : aVar.f34864a.a(ki);
            } else {
                statusA = Status.NotApplicable;
            }
            int i11 = p254q0.a.C0440a.f34865a[statusA.ordinal()];
            if (i11 != 1) {
                if (i11 == 2 || i11 == 3) {
                    z10 = false;
                } else if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (quirkSettings.a(PixelJpegRSupportedQuirk.class, z10)) {
            arrayList.add(new PixelJpegRSupportedQuirk());
        }
        CloseCameraDeviceOnCameraGraphCloseQuirk.f11602b.getClass();
        if (CloseCameraDeviceOnCameraGraphCloseQuirk.f11603c || CloseCameraDeviceOnCameraGraphCloseQuirk.f11604d) {
            z11 = true;
        } else if (30 > i10 || i10 >= 34) {
            a.f38129a.getClass();
            if (!a.a("Vivo") || CloseCameraDeviceOnCameraGraphCloseQuirk.f11605e || CloseCameraDeviceOnCameraGraphCloseQuirk.f11607g || CloseCameraDeviceOnCameraGraphCloseQuirk.f11606f) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            a.f38129a.getClass();
            if (a.a("Oppo") || a.a("OnePlus") || a.a("Realme")) {
                z11 = true;
            } else {
                a.f38129a.getClass();
                if (!a.a("Vivo")) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
        }
        if (quirkSettings.a(CloseCameraDeviceOnCameraGraphCloseQuirk.class, z11)) {
            arrayList.add(new CloseCameraDeviceOnCameraGraphCloseQuirk());
        }
        CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.f11611b.getClass();
        List<String> list4 = CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.f11612c;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        Locale locale = Locale.ROOT;
        String upperCase2 = MODEL.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        if (quirkSettings.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, list4.contains(upperCase2))) {
            arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
        }
        ControlZoomRatioRangeAssertionErrorQuirk.f11610b.getClass();
        a aVar2 = a.f38129a;
        aVar2.getClass();
        if (a.a("Jio")) {
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            if (n.q(MODEL, "LS1542QW", true)) {
                z12 = true;
            } else if (a.a("Samsung")) {
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                if (!n.q(MODEL, "SM-A025", true) || MODEL.equalsIgnoreCase("SM-S124DL")) {
                    z12 = true;
                } else if (a.a("Vivo") || !MODEL.equalsIgnoreCase("VIVO 2039")) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            } else {
                if (a.a("Vivo")) {
                }
                z12 = false;
            }
        } else if (a.a("Samsung")) {
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            if (n.q(MODEL, "SM-A025", true)) {
            }
            z12 = true;
        } else {
            if (a.a("Vivo")) {
            }
            z12 = false;
        }
        if (quirkSettings.a(ControlZoomRatioRangeAssertionErrorQuirk.class, z12)) {
            arrayList.add(new ControlZoomRatioRangeAssertionErrorQuirk());
        }
        DisableAbortCapturesOnStopQuirk.f11613b.getClass();
        if (quirkSettings.a(DisableAbortCapturesOnStopQuirk.class, a.a("Tecno") || a.a("Tecno-mobile") || DisableAbortCapturesOnStopQuirk.f11614c || DisableAbortCapturesOnStopQuirk.f11615d)) {
            arrayList.add(new DisableAbortCapturesOnStopQuirk());
        }
        DisableAbortCapturesOnStopWithSessionProcessorQuirk.f11616b.getClass();
        if (quirkSettings.a(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class, a.a("Samsung") || a.a("Xiaomi"))) {
            arrayList.add(new DisableAbortCapturesOnStopWithSessionProcessorQuirk());
        }
        FlashAvailabilityBufferUnderflowQuirk.f11628b.getClass();
        Set<FlashAvailabilityBufferUnderflowQuirk.b> set = FlashAvailabilityBufferUnderflowQuirk.f11629c;
        FlashAvailabilityBufferUnderflowQuirk.b.a aVar3 = FlashAvailabilityBufferUnderflowQuirk.b.f11630c;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        aVar3.getClass();
        if (quirkSettings.a(FlashAvailabilityBufferUnderflowQuirk.class, set.contains(FlashAvailabilityBufferUnderflowQuirk.b.a.a(MANUFACTURER, MODEL)))) {
            arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
        }
        ImageCapturePixelHDRPlusQuirk.f11643b.getClass();
        if (quirkSettings.a(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.f11644c.contains(MODEL) && a.a("Google"))) {
            arrayList.add(new ImageCapturePixelHDRPlusQuirk());
        }
        InvalidVideoProfilesQuirk.f11649b.getClass();
        if (a.a("Samsung")) {
            String ID = Build.ID;
            Intrinsics.checkNotNullExpressionValue(ID, "ID");
            str = "Samsung";
            if (n.q(ID, "TP1A", true)) {
                str2 = "Google";
                z13 = true;
                z14 = z13;
            }
            if (quirkSettings.a(InvalidVideoProfilesQuirk.class, z14)) {
                arrayList.add(new InvalidVideoProfilesQuirk());
            }
            ExcludedSupportedSizesQuirk.f11617b.getClass();
            aVar2.getClass();
            if (a.a("OnePlus") || !"OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                aVar2.getClass();
                if (a.a("OnePlus") || !"OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                    aVar2.getClass();
                    if ((!a.a("Huawei") && "HWANE".equalsIgnoreCase(Build.DEVICE)) || ExcludedSupportedSizesQuirk.a.d() || ExcludedSupportedSizesQuirk.a.c()) {
                        z15 = z13;
                    } else {
                        aVar2.getClass();
                        if ((!a.a("Redmi") && "joyeuse".equalsIgnoreCase(Build.DEVICE)) || ExcludedSupportedSizesQuirk.a.b() || ExcludedSupportedSizesQuirk.a.a() || ExcludedSupportedSizesQuirk.a.e()) {
                            z15 = z13;
                        }
                    }
                } else {
                    z15 = z13;
                }
            } else {
                z15 = z13;
            }
            if (quirkSettings.a(ExcludedSupportedSizesQuirk.class, z15)) {
                arrayList.add(new ExcludedSupportedSizesQuirk());
            }
            ExtraCroppingQuirk.f11618b.getClass();
            if (quirkSettings.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.a.a())) {
                arrayList.add(new ExtraCroppingQuirk());
            }
            ExtraSupportedOutputSizeQuirk.f11621b.getClass();
            aVar2.getClass();
            if (a.a("Motorola") || !"moto e5 play".equalsIgnoreCase(MODEL)) {
                z16 = false;
            } else {
                z16 = z13;
            }
            if (quirkSettings.a(ExtraSupportedOutputSizeQuirk.class, z16)) {
                arrayList.add(new ExtraSupportedOutputSizeQuirk());
            }
            ExtraSupportedSurfaceCombinationsQuirk.f11622b.getClass();
            DEVICE = Build.DEVICE;
            if (!"heroqltevzw".equalsIgnoreCase(DEVICE) || "heroqltetmo".equalsIgnoreCase(DEVICE) || ExtraSupportedSurfaceCombinationsQuirk.a.a() || ExtraSupportedSurfaceCombinationsQuirk.a.b()) {
                z17 = z13;
            } else {
                z17 = false;
            }
            if (quirkSettings.a(ExtraSupportedSurfaceCombinationsQuirk.class, z17)) {
                arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
            }
            Nexus4AndroidLTargetAspectRatioQuirk.f11657b.getClass();
            a.a(str2);
            if (quirkSettings.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
            }
            PreviewPixelHDRnetQuirk.f11662b.getClass();
            if (a.a(str2)) {
                list3 = PreviewPixelHDRnetQuirk.f11663c;
                Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                lowerCase3 = DEVICE.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (list3.contains(lowerCase3)) {
                    z18 = z13;
                } else {
                    z18 = false;
                }
            } else {
                z18 = false;
            }
            if (quirkSettings.a(PreviewPixelHDRnetQuirk.class, z18)) {
                arrayList.add(new PreviewPixelHDRnetQuirk());
            }
            RepeatingStreamConstraintForVideoRecordingQuirk.f11668b.getClass();
            if (a.a("Huawei") || !"mha-l29".equalsIgnoreCase(MODEL)) {
                z19 = false;
            } else {
                z19 = z13;
            }
            if (quirkSettings.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z19)) {
                arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
            }
            StillCaptureFlashStopRepeatingQuirk.f11671b.getClass();
            if (a.a(str)) {
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                String upperCase3 = MODEL.toUpperCase(locale);
                str3 = "toUpperCase(...)";
                Intrinsics.checkNotNullExpressionValue(upperCase3, str3);
                z20 = n.q(upperCase3, "SM-A716", false) ? z13 : false;
                if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                    arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
                list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                lowerCase = MODEL.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                    arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                SurfaceOrderQuirk.f11672b.getClass();
                if (a.a(str)) {
                    list2 = SurfaceOrderQuirk.f11673c;
                    String HARDWARE = Build.HARDWARE;
                    Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                    Locale locale3 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                    lowerCase2 = HARDWARE.toLowerCase(locale3);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (list2.contains(lowerCase2)) {
                        z21 = z13;
                    } else {
                        z21 = false;
                    }
                } else {
                    z21 = false;
                }
                if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
                z22 = false;
                if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                ZslDisablerQuirk.f11684b.getClass();
                if ((!a.a(str) && ZslDisablerQuirk.a.a(ZslDisablerQuirk.f11685c)) || (a.a("Xiaomi") && ZslDisablerQuirk.a.a(ZslDisablerQuirk.f11686d))) {
                }
                if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                    arrayList.add(new ZslDisablerQuirk());
                }
                SmallDisplaySizeQuirk.f11669b.getClass();
                r10 = SmallDisplaySizeQuirk.f11670c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                upperCase = MODEL.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, str3);
                if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                    arrayList.add(new SmallDisplaySizeQuirk());
                }
                if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                    arrayList.add(PreviewUnderExposureQuirk.f11665b);
                }
                i0 i0Var2 = new i0(arrayList);
                Intrinsics.checkNotNullParameter(i0Var2, "<set-?>");
                c.f38131b = i0Var2;
                sb2 = new StringBuilder("camera2 DeviceQuirks = ");
                i0Var = c.f38131b;
                if (i0Var != null) {
                    Intrinsics.l("all");
                    throw null;
                }
                sb2.append(i0.d(i0Var));
                h0.a("DeviceQuirks", sb2.toString());
            }
            str3 = "toUpperCase(...)";
            if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
            }
            TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
            list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            lowerCase = MODEL.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
            }
            SurfaceOrderQuirk.f11672b.getClass();
            if (a.a(str)) {
                list2 = SurfaceOrderQuirk.f11673c;
                String HARDWARE2 = Build.HARDWARE;
                Intrinsics.checkNotNullExpressionValue(HARDWARE2, "HARDWARE");
                Locale locale4 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                lowerCase2 = HARDWARE2.toLowerCase(locale4);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (list2.contains(lowerCase2)) {
                    z21 = z13;
                } else {
                    z21 = false;
                }
            } else {
                z21 = false;
            }
            if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                arrayList.add(new SurfaceOrderQuirk());
            }
            CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
            z22 = false;
            if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
            }
            ZslDisablerQuirk.f11684b.getClass();
            z22 = !a.a(str) ? z13 : z13;
            if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                arrayList.add(new ZslDisablerQuirk());
            }
            SmallDisplaySizeQuirk.f11669b.getClass();
            r10 = SmallDisplaySizeQuirk.f11670c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            upperCase = MODEL.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, str3);
            if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                arrayList.add(new SmallDisplaySizeQuirk());
            }
            if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                arrayList.add(PreviewUnderExposureQuirk.f11665b);
            }
            i0 i0Var3 = new i0(arrayList);
            Intrinsics.checkNotNullParameter(i0Var3, "<set-?>");
            c.f38131b = i0Var3;
            sb2 = new StringBuilder("camera2 DeviceQuirks = ");
            i0Var = c.f38131b;
            if (i0Var != null) {
                Intrinsics.l("all");
                throw null;
            }
            sb2.append(i0.d(i0Var));
            h0.a("DeviceQuirks", sb2.toString());
        }
        str = "Samsung";
        List<String> list5 = InvalidVideoProfilesQuirk.f11650c;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String lowerCase4 = MODEL.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        if (list5.contains(lowerCase4)) {
            String ID2 = Build.ID;
            Intrinsics.checkNotNullExpressionValue(ID2, "ID");
            if (!n.q(ID2, "TP1A", true)) {
                Intrinsics.checkNotNullExpressionValue(ID2, "ID");
                str2 = "Google";
                if (n.q(ID2, "TD1A", true)) {
                }
                z14 = z13;
                if (quirkSettings.a(InvalidVideoProfilesQuirk.class, z14)) {
                    arrayList.add(new InvalidVideoProfilesQuirk());
                }
                ExcludedSupportedSizesQuirk.f11617b.getClass();
                aVar2.getClass();
                if (a.a("OnePlus")) {
                    aVar2.getClass();
                    if (a.a("OnePlus")) {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            z15 = !a.a("Redmi") ? false : false;
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    }
                } else {
                    aVar2.getClass();
                    if (a.a("OnePlus")) {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    }
                }
                if (quirkSettings.a(ExcludedSupportedSizesQuirk.class, z15)) {
                    arrayList.add(new ExcludedSupportedSizesQuirk());
                }
                ExtraCroppingQuirk.f11618b.getClass();
                if (quirkSettings.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.a.a())) {
                    arrayList.add(new ExtraCroppingQuirk());
                }
                ExtraSupportedOutputSizeQuirk.f11621b.getClass();
                aVar2.getClass();
                if (a.a("Motorola")) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (quirkSettings.a(ExtraSupportedOutputSizeQuirk.class, z16)) {
                    arrayList.add(new ExtraSupportedOutputSizeQuirk());
                }
                ExtraSupportedSurfaceCombinationsQuirk.f11622b.getClass();
                DEVICE = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(DEVICE)) {
                    z17 = z13;
                } else {
                    z17 = z13;
                }
                if (quirkSettings.a(ExtraSupportedSurfaceCombinationsQuirk.class, z17)) {
                    arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                Nexus4AndroidLTargetAspectRatioQuirk.f11657b.getClass();
                a.a(str2);
                if (quirkSettings.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                PreviewPixelHDRnetQuirk.f11662b.getClass();
                if (a.a(str2)) {
                    list3 = PreviewPixelHDRnetQuirk.f11663c;
                    Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                    Locale locale5 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale5, "getDefault(...)");
                    lowerCase3 = DEVICE.toLowerCase(locale5);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (list3.contains(lowerCase3)) {
                        z18 = z13;
                    } else {
                        z18 = false;
                    }
                } else {
                    z18 = false;
                }
                if (quirkSettings.a(PreviewPixelHDRnetQuirk.class, z18)) {
                    arrayList.add(new PreviewPixelHDRnetQuirk());
                }
                RepeatingStreamConstraintForVideoRecordingQuirk.f11668b.getClass();
                if (a.a("Huawei")) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                if (quirkSettings.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z19)) {
                    arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                StillCaptureFlashStopRepeatingQuirk.f11671b.getClass();
                if (a.a(str)) {
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    String upperCase4 = MODEL.toUpperCase(locale);
                    str3 = "toUpperCase(...)";
                    Intrinsics.checkNotNullExpressionValue(upperCase4, str3);
                    if (n.q(upperCase4, "SM-A716", false)) {
                    }
                    if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                        arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                    }
                    TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
                    list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    lowerCase = MODEL.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                        arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                    }
                    SurfaceOrderQuirk.f11672b.getClass();
                    if (a.a(str)) {
                        list2 = SurfaceOrderQuirk.f11673c;
                        String HARDWARE3 = Build.HARDWARE;
                        Intrinsics.checkNotNullExpressionValue(HARDWARE3, "HARDWARE");
                        Locale locale6 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale6, "getDefault(...)");
                        lowerCase2 = HARDWARE3.toLowerCase(locale6);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (list2.contains(lowerCase2)) {
                            z21 = z13;
                        } else {
                            z21 = false;
                        }
                    } else {
                        z21 = false;
                    }
                    if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                        arrayList.add(new SurfaceOrderQuirk());
                    }
                    CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
                    z22 = false;
                    if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                        arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                    }
                    ZslDisablerQuirk.f11684b.getClass();
                    if (!a.a(str)) {
                    }
                    if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                        arrayList.add(new ZslDisablerQuirk());
                    }
                    SmallDisplaySizeQuirk.f11669b.getClass();
                    r10 = SmallDisplaySizeQuirk.f11670c;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    upperCase = MODEL.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, str3);
                    if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                        arrayList.add(new SmallDisplaySizeQuirk());
                    }
                    if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                        arrayList.add(PreviewUnderExposureQuirk.f11665b);
                    }
                    i0 i0Var4 = new i0(arrayList);
                    Intrinsics.checkNotNullParameter(i0Var4, "<set-?>");
                    c.f38131b = i0Var4;
                    sb2 = new StringBuilder("camera2 DeviceQuirks = ");
                    i0Var = c.f38131b;
                    if (i0Var != null) {
                        Intrinsics.l("all");
                        throw null;
                    }
                    sb2.append(i0.d(i0Var));
                    h0.a("DeviceQuirks", sb2.toString());
                }
                str3 = "toUpperCase(...)";
                if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                    arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
                list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                lowerCase = MODEL.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                    arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                SurfaceOrderQuirk.f11672b.getClass();
                if (a.a(str)) {
                    list2 = SurfaceOrderQuirk.f11673c;
                    String HARDWARE4 = Build.HARDWARE;
                    Intrinsics.checkNotNullExpressionValue(HARDWARE4, "HARDWARE");
                    Locale locale7 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale7, "getDefault(...)");
                    lowerCase2 = HARDWARE4.toLowerCase(locale7);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (list2.contains(lowerCase2)) {
                        z21 = z13;
                    } else {
                        z21 = false;
                    }
                } else {
                    z21 = false;
                }
                if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
                z22 = false;
                if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                ZslDisablerQuirk.f11684b.getClass();
                if (!a.a(str)) {
                }
                if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                    arrayList.add(new ZslDisablerQuirk());
                }
                SmallDisplaySizeQuirk.f11669b.getClass();
                r10 = SmallDisplaySizeQuirk.f11670c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                upperCase = MODEL.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, str3);
                if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                    arrayList.add(new SmallDisplaySizeQuirk());
                }
                if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                    arrayList.add(PreviewUnderExposureQuirk.f11665b);
                }
                i0 i0Var5 = new i0(arrayList);
                Intrinsics.checkNotNullParameter(i0Var5, "<set-?>");
                c.f38131b = i0Var5;
                sb2 = new StringBuilder("camera2 DeviceQuirks = ");
                i0Var = c.f38131b;
                if (i0Var != null) {
                    Intrinsics.l("all");
                    throw null;
                }
                sb2.append(i0.d(i0Var));
                h0.a("DeviceQuirks", sb2.toString());
            }
            str2 = "Google";
            z13 = true;
            z14 = z13;
            if (quirkSettings.a(InvalidVideoProfilesQuirk.class, z14)) {
                arrayList.add(new InvalidVideoProfilesQuirk());
            }
            ExcludedSupportedSizesQuirk.f11617b.getClass();
            aVar2.getClass();
            if (a.a("OnePlus")) {
                aVar2.getClass();
                if (a.a("OnePlus")) {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                }
            } else {
                aVar2.getClass();
                if (a.a("OnePlus")) {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                }
            }
            if (quirkSettings.a(ExcludedSupportedSizesQuirk.class, z15)) {
                arrayList.add(new ExcludedSupportedSizesQuirk());
            }
            ExtraCroppingQuirk.f11618b.getClass();
            if (quirkSettings.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.a.a())) {
                arrayList.add(new ExtraCroppingQuirk());
            }
            ExtraSupportedOutputSizeQuirk.f11621b.getClass();
            aVar2.getClass();
            if (a.a("Motorola")) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (quirkSettings.a(ExtraSupportedOutputSizeQuirk.class, z16)) {
                arrayList.add(new ExtraSupportedOutputSizeQuirk());
            }
            ExtraSupportedSurfaceCombinationsQuirk.f11622b.getClass();
            DEVICE = Build.DEVICE;
            if ("heroqltevzw".equalsIgnoreCase(DEVICE)) {
                z17 = z13;
            } else {
                z17 = z13;
            }
            if (quirkSettings.a(ExtraSupportedSurfaceCombinationsQuirk.class, z17)) {
                arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
            }
            Nexus4AndroidLTargetAspectRatioQuirk.f11657b.getClass();
            a.a(str2);
            if (quirkSettings.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
            }
            PreviewPixelHDRnetQuirk.f11662b.getClass();
            if (a.a(str2)) {
                list3 = PreviewPixelHDRnetQuirk.f11663c;
                Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                Locale locale8 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale8, "getDefault(...)");
                lowerCase3 = DEVICE.toLowerCase(locale8);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (list3.contains(lowerCase3)) {
                    z18 = z13;
                } else {
                    z18 = false;
                }
            } else {
                z18 = false;
            }
            if (quirkSettings.a(PreviewPixelHDRnetQuirk.class, z18)) {
                arrayList.add(new PreviewPixelHDRnetQuirk());
            }
            RepeatingStreamConstraintForVideoRecordingQuirk.f11668b.getClass();
            if (a.a("Huawei")) {
                z19 = false;
            } else {
                z19 = false;
            }
            if (quirkSettings.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z19)) {
                arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
            }
            StillCaptureFlashStopRepeatingQuirk.f11671b.getClass();
            if (a.a(str)) {
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                String upperCase5 = MODEL.toUpperCase(locale);
                str3 = "toUpperCase(...)";
                Intrinsics.checkNotNullExpressionValue(upperCase5, str3);
                if (n.q(upperCase5, "SM-A716", false)) {
                }
                if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                    arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
                list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                lowerCase = MODEL.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                    arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                SurfaceOrderQuirk.f11672b.getClass();
                if (a.a(str)) {
                    list2 = SurfaceOrderQuirk.f11673c;
                    String HARDWARE5 = Build.HARDWARE;
                    Intrinsics.checkNotNullExpressionValue(HARDWARE5, "HARDWARE");
                    Locale locale9 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale9, "getDefault(...)");
                    lowerCase2 = HARDWARE5.toLowerCase(locale9);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (list2.contains(lowerCase2)) {
                        z21 = z13;
                    } else {
                        z21 = false;
                    }
                } else {
                    z21 = false;
                }
                if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
                z22 = false;
                if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                ZslDisablerQuirk.f11684b.getClass();
                if (!a.a(str)) {
                }
                if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                    arrayList.add(new ZslDisablerQuirk());
                }
                SmallDisplaySizeQuirk.f11669b.getClass();
                r10 = SmallDisplaySizeQuirk.f11670c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                upperCase = MODEL.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, str3);
                if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                    arrayList.add(new SmallDisplaySizeQuirk());
                }
                if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                    arrayList.add(PreviewUnderExposureQuirk.f11665b);
                }
                i0 i0Var6 = new i0(arrayList);
                Intrinsics.checkNotNullParameter(i0Var6, "<set-?>");
                c.f38131b = i0Var6;
                sb2 = new StringBuilder("camera2 DeviceQuirks = ");
                i0Var = c.f38131b;
                if (i0Var != null) {
                    Intrinsics.l("all");
                    throw null;
                }
                sb2.append(i0.d(i0Var));
                h0.a("DeviceQuirks", sb2.toString());
            }
            str3 = "toUpperCase(...)";
            if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
            }
            TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
            list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            lowerCase = MODEL.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
            }
            SurfaceOrderQuirk.f11672b.getClass();
            if (a.a(str)) {
                list2 = SurfaceOrderQuirk.f11673c;
                String HARDWARE6 = Build.HARDWARE;
                Intrinsics.checkNotNullExpressionValue(HARDWARE6, "HARDWARE");
                Locale locale10 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale10, "getDefault(...)");
                lowerCase2 = HARDWARE6.toLowerCase(locale10);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (list2.contains(lowerCase2)) {
                    z21 = z13;
                } else {
                    z21 = false;
                }
            } else {
                z21 = false;
            }
            if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                arrayList.add(new SurfaceOrderQuirk());
            }
            CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
            z22 = false;
            if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
            }
            ZslDisablerQuirk.f11684b.getClass();
            if (!a.a(str)) {
            }
            if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                arrayList.add(new ZslDisablerQuirk());
            }
            SmallDisplaySizeQuirk.f11669b.getClass();
            r10 = SmallDisplaySizeQuirk.f11670c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            upperCase = MODEL.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, str3);
            if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                arrayList.add(new SmallDisplaySizeQuirk());
            }
            if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                arrayList.add(PreviewUnderExposureQuirk.f11665b);
            }
            i0 i0Var7 = new i0(arrayList);
            Intrinsics.checkNotNullParameter(i0Var7, "<set-?>");
            c.f38131b = i0Var7;
            sb2 = new StringBuilder("camera2 DeviceQuirks = ");
            i0Var = c.f38131b;
            if (i0Var != null) {
                Intrinsics.l("all");
                throw null;
            }
            sb2.append(i0.d(i0Var));
            h0.a("DeviceQuirks", sb2.toString());
        }
        str2 = "Google";
        if (a.a("Redmi") || a.a("Xiaomi")) {
            String ID3 = Build.ID;
            Intrinsics.checkNotNullExpressionValue(ID3, "ID");
            z13 = true;
            if (!n.q(ID3, "TKQ1", true)) {
                Intrinsics.checkNotNullExpressionValue(ID3, "ID");
                if (n.q(ID3, "TP1A", true)) {
                }
                if (quirkSettings.a(InvalidVideoProfilesQuirk.class, z14)) {
                    arrayList.add(new InvalidVideoProfilesQuirk());
                }
                ExcludedSupportedSizesQuirk.f11617b.getClass();
                aVar2.getClass();
                if (a.a("OnePlus")) {
                    aVar2.getClass();
                    if (a.a("OnePlus")) {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    }
                } else {
                    aVar2.getClass();
                    if (a.a("OnePlus")) {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Huawei")) {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        } else {
                            aVar2.getClass();
                            if (!a.a("Redmi")) {
                            }
                        }
                    }
                }
                if (quirkSettings.a(ExcludedSupportedSizesQuirk.class, z15)) {
                    arrayList.add(new ExcludedSupportedSizesQuirk());
                }
                ExtraCroppingQuirk.f11618b.getClass();
                if (quirkSettings.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.a.a())) {
                    arrayList.add(new ExtraCroppingQuirk());
                }
                ExtraSupportedOutputSizeQuirk.f11621b.getClass();
                aVar2.getClass();
                if (a.a("Motorola")) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (quirkSettings.a(ExtraSupportedOutputSizeQuirk.class, z16)) {
                    arrayList.add(new ExtraSupportedOutputSizeQuirk());
                }
                ExtraSupportedSurfaceCombinationsQuirk.f11622b.getClass();
                DEVICE = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(DEVICE)) {
                    z17 = z13;
                } else {
                    z17 = z13;
                }
                if (quirkSettings.a(ExtraSupportedSurfaceCombinationsQuirk.class, z17)) {
                    arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                Nexus4AndroidLTargetAspectRatioQuirk.f11657b.getClass();
                a.a(str2);
                if (quirkSettings.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                PreviewPixelHDRnetQuirk.f11662b.getClass();
                if (a.a(str2)) {
                    list3 = PreviewPixelHDRnetQuirk.f11663c;
                    Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                    Locale locale11 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale11, "getDefault(...)");
                    lowerCase3 = DEVICE.toLowerCase(locale11);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (list3.contains(lowerCase3)) {
                        z18 = z13;
                    } else {
                        z18 = false;
                    }
                } else {
                    z18 = false;
                }
                if (quirkSettings.a(PreviewPixelHDRnetQuirk.class, z18)) {
                    arrayList.add(new PreviewPixelHDRnetQuirk());
                }
                RepeatingStreamConstraintForVideoRecordingQuirk.f11668b.getClass();
                if (a.a("Huawei")) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                if (quirkSettings.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z19)) {
                    arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                StillCaptureFlashStopRepeatingQuirk.f11671b.getClass();
                if (a.a(str)) {
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    String upperCase6 = MODEL.toUpperCase(locale);
                    str3 = "toUpperCase(...)";
                    Intrinsics.checkNotNullExpressionValue(upperCase6, str3);
                    if (n.q(upperCase6, "SM-A716", false)) {
                    }
                    if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                        arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                    }
                    TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
                    list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    lowerCase = MODEL.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                        arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                    }
                    SurfaceOrderQuirk.f11672b.getClass();
                    if (a.a(str)) {
                        list2 = SurfaceOrderQuirk.f11673c;
                        String HARDWARE7 = Build.HARDWARE;
                        Intrinsics.checkNotNullExpressionValue(HARDWARE7, "HARDWARE");
                        Locale locale12 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale12, "getDefault(...)");
                        lowerCase2 = HARDWARE7.toLowerCase(locale12);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (list2.contains(lowerCase2)) {
                            z21 = z13;
                        } else {
                            z21 = false;
                        }
                    } else {
                        z21 = false;
                    }
                    if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                        arrayList.add(new SurfaceOrderQuirk());
                    }
                    CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
                    z22 = false;
                    if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                        arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                    }
                    ZslDisablerQuirk.f11684b.getClass();
                    if (!a.a(str)) {
                    }
                    if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                        arrayList.add(new ZslDisablerQuirk());
                    }
                    SmallDisplaySizeQuirk.f11669b.getClass();
                    r10 = SmallDisplaySizeQuirk.f11670c;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    upperCase = MODEL.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, str3);
                    if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                        arrayList.add(new SmallDisplaySizeQuirk());
                    }
                    if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                        arrayList.add(PreviewUnderExposureQuirk.f11665b);
                    }
                    i0 i0Var8 = new i0(arrayList);
                    Intrinsics.checkNotNullParameter(i0Var8, "<set-?>");
                    c.f38131b = i0Var8;
                    sb2 = new StringBuilder("camera2 DeviceQuirks = ");
                    i0Var = c.f38131b;
                    if (i0Var != null) {
                        Intrinsics.l("all");
                        throw null;
                    }
                    sb2.append(i0.d(i0Var));
                    h0.a("DeviceQuirks", sb2.toString());
                }
                str3 = "toUpperCase(...)";
                if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                    arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
                list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                lowerCase = MODEL.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                    arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                SurfaceOrderQuirk.f11672b.getClass();
                if (a.a(str)) {
                    list2 = SurfaceOrderQuirk.f11673c;
                    String HARDWARE8 = Build.HARDWARE;
                    Intrinsics.checkNotNullExpressionValue(HARDWARE8, "HARDWARE");
                    Locale locale13 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale13, "getDefault(...)");
                    lowerCase2 = HARDWARE8.toLowerCase(locale13);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (list2.contains(lowerCase2)) {
                        z21 = z13;
                    } else {
                        z21 = false;
                    }
                } else {
                    z21 = false;
                }
                if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
                z22 = false;
                if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                ZslDisablerQuirk.f11684b.getClass();
                if (!a.a(str)) {
                }
                if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                    arrayList.add(new ZslDisablerQuirk());
                }
                SmallDisplaySizeQuirk.f11669b.getClass();
                r10 = SmallDisplaySizeQuirk.f11670c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                upperCase = MODEL.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, str3);
                if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                    arrayList.add(new SmallDisplaySizeQuirk());
                }
                if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                    arrayList.add(PreviewUnderExposureQuirk.f11665b);
                }
                i0 i0Var9 = new i0(arrayList);
                Intrinsics.checkNotNullParameter(i0Var9, "<set-?>");
                c.f38131b = i0Var9;
                sb2 = new StringBuilder("camera2 DeviceQuirks = ");
                i0Var = c.f38131b;
                if (i0Var != null) {
                    Intrinsics.l("all");
                    throw null;
                }
                sb2.append(i0.d(i0Var));
                h0.a("DeviceQuirks", sb2.toString());
            }
            z14 = z13;
            if (quirkSettings.a(InvalidVideoProfilesQuirk.class, z14)) {
                arrayList.add(new InvalidVideoProfilesQuirk());
            }
            ExcludedSupportedSizesQuirk.f11617b.getClass();
            aVar2.getClass();
            if (a.a("OnePlus")) {
                aVar2.getClass();
                if (a.a("OnePlus")) {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                }
            } else {
                aVar2.getClass();
                if (a.a("OnePlus")) {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Huawei")) {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    } else {
                        aVar2.getClass();
                        if (!a.a("Redmi")) {
                        }
                    }
                }
            }
            if (quirkSettings.a(ExcludedSupportedSizesQuirk.class, z15)) {
                arrayList.add(new ExcludedSupportedSizesQuirk());
            }
            ExtraCroppingQuirk.f11618b.getClass();
            if (quirkSettings.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.a.a())) {
                arrayList.add(new ExtraCroppingQuirk());
            }
            ExtraSupportedOutputSizeQuirk.f11621b.getClass();
            aVar2.getClass();
            if (a.a("Motorola")) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (quirkSettings.a(ExtraSupportedOutputSizeQuirk.class, z16)) {
                arrayList.add(new ExtraSupportedOutputSizeQuirk());
            }
            ExtraSupportedSurfaceCombinationsQuirk.f11622b.getClass();
            DEVICE = Build.DEVICE;
            if ("heroqltevzw".equalsIgnoreCase(DEVICE)) {
                z17 = z13;
            } else {
                z17 = z13;
            }
            if (quirkSettings.a(ExtraSupportedSurfaceCombinationsQuirk.class, z17)) {
                arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
            }
            Nexus4AndroidLTargetAspectRatioQuirk.f11657b.getClass();
            a.a(str2);
            if (quirkSettings.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
            }
            PreviewPixelHDRnetQuirk.f11662b.getClass();
            if (a.a(str2)) {
                list3 = PreviewPixelHDRnetQuirk.f11663c;
                Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                Locale locale14 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale14, "getDefault(...)");
                lowerCase3 = DEVICE.toLowerCase(locale14);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (list3.contains(lowerCase3)) {
                    z18 = z13;
                } else {
                    z18 = false;
                }
            } else {
                z18 = false;
            }
            if (quirkSettings.a(PreviewPixelHDRnetQuirk.class, z18)) {
                arrayList.add(new PreviewPixelHDRnetQuirk());
            }
            RepeatingStreamConstraintForVideoRecordingQuirk.f11668b.getClass();
            if (a.a("Huawei")) {
                z19 = false;
            } else {
                z19 = false;
            }
            if (quirkSettings.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z19)) {
                arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
            }
            StillCaptureFlashStopRepeatingQuirk.f11671b.getClass();
            if (a.a(str)) {
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                String upperCase7 = MODEL.toUpperCase(locale);
                str3 = "toUpperCase(...)";
                Intrinsics.checkNotNullExpressionValue(upperCase7, str3);
                if (n.q(upperCase7, "SM-A716", false)) {
                }
                if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                    arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
                list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                lowerCase = MODEL.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                    arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                SurfaceOrderQuirk.f11672b.getClass();
                if (a.a(str)) {
                    list2 = SurfaceOrderQuirk.f11673c;
                    String HARDWARE9 = Build.HARDWARE;
                    Intrinsics.checkNotNullExpressionValue(HARDWARE9, "HARDWARE");
                    Locale locale15 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale15, "getDefault(...)");
                    lowerCase2 = HARDWARE9.toLowerCase(locale15);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (list2.contains(lowerCase2)) {
                        z21 = z13;
                    } else {
                        z21 = false;
                    }
                } else {
                    z21 = false;
                }
                if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
                z22 = false;
                if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                ZslDisablerQuirk.f11684b.getClass();
                if (!a.a(str)) {
                }
                if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                    arrayList.add(new ZslDisablerQuirk());
                }
                SmallDisplaySizeQuirk.f11669b.getClass();
                r10 = SmallDisplaySizeQuirk.f11670c;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                upperCase = MODEL.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, str3);
                if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                    arrayList.add(new SmallDisplaySizeQuirk());
                }
                if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                    arrayList.add(PreviewUnderExposureQuirk.f11665b);
                }
                i0 i0Var10 = new i0(arrayList);
                Intrinsics.checkNotNullParameter(i0Var10, "<set-?>");
                c.f38131b = i0Var10;
                sb2 = new StringBuilder("camera2 DeviceQuirks = ");
                i0Var = c.f38131b;
                if (i0Var != null) {
                    Intrinsics.l("all");
                    throw null;
                }
                sb2.append(i0.d(i0Var));
                h0.a("DeviceQuirks", sb2.toString());
            }
            str3 = "toUpperCase(...)";
            if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
            }
            TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
            list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            lowerCase = MODEL.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
            }
            SurfaceOrderQuirk.f11672b.getClass();
            if (a.a(str)) {
                list2 = SurfaceOrderQuirk.f11673c;
                String HARDWARE10 = Build.HARDWARE;
                Intrinsics.checkNotNullExpressionValue(HARDWARE10, "HARDWARE");
                Locale locale16 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale16, "getDefault(...)");
                lowerCase2 = HARDWARE10.toLowerCase(locale16);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (list2.contains(lowerCase2)) {
                    z21 = z13;
                } else {
                    z21 = false;
                }
            } else {
                z21 = false;
            }
            if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                arrayList.add(new SurfaceOrderQuirk());
            }
            CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
            z22 = false;
            if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
            }
            ZslDisablerQuirk.f11684b.getClass();
            if (!a.a(str)) {
            }
            if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                arrayList.add(new ZslDisablerQuirk());
            }
            SmallDisplaySizeQuirk.f11669b.getClass();
            r10 = SmallDisplaySizeQuirk.f11670c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            upperCase = MODEL.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, str3);
            if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                arrayList.add(new SmallDisplaySizeQuirk());
            }
            if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                arrayList.add(PreviewUnderExposureQuirk.f11665b);
            }
            i0 i0Var11 = new i0(arrayList);
            Intrinsics.checkNotNullParameter(i0Var11, "<set-?>");
            c.f38131b = i0Var11;
            sb2 = new StringBuilder("camera2 DeviceQuirks = ");
            i0Var = c.f38131b;
            if (i0Var != null) {
                Intrinsics.l("all");
                throw null;
            }
            sb2.append(i0.d(i0Var));
            h0.a("DeviceQuirks", sb2.toString());
        }
        z13 = true;
        List<String> list6 = InvalidVideoProfilesQuirk.f11652e;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String lowerCase5 = MODEL.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
        if (list6.contains(lowerCase5) && i10 == 33) {
            z14 = z13;
        } else {
            List<String> list7 = InvalidVideoProfilesQuirk.f11651d;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            String lowerCase6 = MODEL.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            if (list7.contains(lowerCase6) && i10 == 33) {
                z14 = z13;
            } else {
                z14 = false;
            }
        }
        if (quirkSettings.a(InvalidVideoProfilesQuirk.class, z14)) {
            arrayList.add(new InvalidVideoProfilesQuirk());
        }
        ExcludedSupportedSizesQuirk.f11617b.getClass();
        aVar2.getClass();
        if (a.a("OnePlus")) {
            aVar2.getClass();
            if (a.a("OnePlus")) {
                aVar2.getClass();
                if (!a.a("Huawei")) {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                }
            } else {
                aVar2.getClass();
                if (!a.a("Huawei")) {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                }
            }
        } else {
            aVar2.getClass();
            if (a.a("OnePlus")) {
                aVar2.getClass();
                if (!a.a("Huawei")) {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                }
            } else {
                aVar2.getClass();
                if (!a.a("Huawei")) {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                } else {
                    aVar2.getClass();
                    if (!a.a("Redmi")) {
                    }
                }
            }
        }
        if (quirkSettings.a(ExcludedSupportedSizesQuirk.class, z15)) {
            arrayList.add(new ExcludedSupportedSizesQuirk());
        }
        ExtraCroppingQuirk.f11618b.getClass();
        if (quirkSettings.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.a.a())) {
            arrayList.add(new ExtraCroppingQuirk());
        }
        ExtraSupportedOutputSizeQuirk.f11621b.getClass();
        aVar2.getClass();
        if (a.a("Motorola")) {
            z16 = false;
        } else {
            z16 = false;
        }
        if (quirkSettings.a(ExtraSupportedOutputSizeQuirk.class, z16)) {
            arrayList.add(new ExtraSupportedOutputSizeQuirk());
        }
        ExtraSupportedSurfaceCombinationsQuirk.f11622b.getClass();
        DEVICE = Build.DEVICE;
        if ("heroqltevzw".equalsIgnoreCase(DEVICE)) {
            z17 = z13;
        } else {
            z17 = z13;
        }
        if (quirkSettings.a(ExtraSupportedSurfaceCombinationsQuirk.class, z17)) {
            arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
        }
        Nexus4AndroidLTargetAspectRatioQuirk.f11657b.getClass();
        a.a(str2);
        if (quirkSettings.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
            arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
        }
        PreviewPixelHDRnetQuirk.f11662b.getClass();
        if (a.a(str2)) {
            list3 = PreviewPixelHDRnetQuirk.f11663c;
            Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
            Locale locale17 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale17, "getDefault(...)");
            lowerCase3 = DEVICE.toLowerCase(locale17);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (list3.contains(lowerCase3)) {
                z18 = z13;
            } else {
                z18 = false;
            }
        } else {
            z18 = false;
        }
        if (quirkSettings.a(PreviewPixelHDRnetQuirk.class, z18)) {
            arrayList.add(new PreviewPixelHDRnetQuirk());
        }
        RepeatingStreamConstraintForVideoRecordingQuirk.f11668b.getClass();
        if (a.a("Huawei")) {
            z19 = false;
        } else {
            z19 = false;
        }
        if (quirkSettings.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z19)) {
            arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
        }
        StillCaptureFlashStopRepeatingQuirk.f11671b.getClass();
        if (a.a(str)) {
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            String upperCase8 = MODEL.toUpperCase(locale);
            str3 = "toUpperCase(...)";
            Intrinsics.checkNotNullExpressionValue(upperCase8, str3);
            if (n.q(upperCase8, "SM-A716", false)) {
            }
            if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
                arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
            }
            TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
            list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            lowerCase = MODEL.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
                arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
            }
            SurfaceOrderQuirk.f11672b.getClass();
            if (a.a(str)) {
                list2 = SurfaceOrderQuirk.f11673c;
                String HARDWARE11 = Build.HARDWARE;
                Intrinsics.checkNotNullExpressionValue(HARDWARE11, "HARDWARE");
                Locale locale18 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale18, "getDefault(...)");
                lowerCase2 = HARDWARE11.toLowerCase(locale18);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (list2.contains(lowerCase2)) {
                    z21 = z13;
                } else {
                    z21 = false;
                }
            } else {
                z21 = false;
            }
            if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
                arrayList.add(new SurfaceOrderQuirk());
            }
            CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
            z22 = false;
            if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
            }
            ZslDisablerQuirk.f11684b.getClass();
            if (!a.a(str)) {
            }
            if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
                arrayList.add(new ZslDisablerQuirk());
            }
            SmallDisplaySizeQuirk.f11669b.getClass();
            r10 = SmallDisplaySizeQuirk.f11670c;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            upperCase = MODEL.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, str3);
            if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
                arrayList.add(new SmallDisplaySizeQuirk());
            }
            if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
                arrayList.add(PreviewUnderExposureQuirk.f11665b);
            }
            i0 i0Var12 = new i0(arrayList);
            Intrinsics.checkNotNullParameter(i0Var12, "<set-?>");
            c.f38131b = i0Var12;
            sb2 = new StringBuilder("camera2 DeviceQuirks = ");
            i0Var = c.f38131b;
            if (i0Var != null) {
                Intrinsics.l("all");
                throw null;
            }
            sb2.append(i0.d(i0Var));
            h0.a("DeviceQuirks", sb2.toString());
        }
        str3 = "toUpperCase(...)";
        if (quirkSettings.a(StillCaptureFlashStopRepeatingQuirk.class, z20)) {
            arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
        }
        TorchIsClosedAfterImageCapturingQuirk.f11679b.getClass();
        list = TorchIsClosedAfterImageCapturingQuirk.f11680c;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        lowerCase = MODEL.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (quirkSettings.a(TorchIsClosedAfterImageCapturingQuirk.class, list.contains(lowerCase))) {
            arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
        }
        SurfaceOrderQuirk.f11672b.getClass();
        if (a.a(str)) {
            list2 = SurfaceOrderQuirk.f11673c;
            String HARDWARE12 = Build.HARDWARE;
            Intrinsics.checkNotNullExpressionValue(HARDWARE12, "HARDWARE");
            Locale locale19 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale19, "getDefault(...)");
            lowerCase2 = HARDWARE12.toLowerCase(locale19);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (list2.contains(lowerCase2)) {
                z21 = z13;
            } else {
                z21 = false;
            }
        } else {
            z21 = false;
        }
        if (quirkSettings.a(SurfaceOrderQuirk.class, z21)) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        CaptureSessionOnClosedNotCalledQuirk.f11600b.getClass();
        z22 = false;
        if (quirkSettings.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
            arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
        }
        ZslDisablerQuirk.f11684b.getClass();
        if (!a.a(str)) {
        }
        if (quirkSettings.a(ZslDisablerQuirk.class, z22)) {
            arrayList.add(new ZslDisablerQuirk());
        }
        SmallDisplaySizeQuirk.f11669b.getClass();
        r10 = SmallDisplaySizeQuirk.f11670c;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        upperCase = MODEL.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, str3);
        if (quirkSettings.a(SmallDisplaySizeQuirk.class, r10.containsKey(upperCase))) {
            arrayList.add(new SmallDisplaySizeQuirk());
        }
        if (quirkSettings.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f11666c)) {
            arrayList.add(PreviewUnderExposureQuirk.f11665b);
        }
        i0 i0Var13 = new i0(arrayList);
        Intrinsics.checkNotNullParameter(i0Var13, "<set-?>");
        c.f38131b = i0Var13;
        sb2 = new StringBuilder("camera2 DeviceQuirks = ");
        i0Var = c.f38131b;
        if (i0Var != null) {
            Intrinsics.l("all");
            throw null;
        }
        sb2.append(i0.d(i0Var));
        h0.a("DeviceQuirks", sb2.toString());
    }
}
