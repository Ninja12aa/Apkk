package P2;

import H.AbstractC0083k;
import H.C0105v0;
import H.C0107w0;
import H.C0111y0;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import c0.AbstractC0748G;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0474i {
    /* JADX WARN: Code restructure failed: missing block: B:261:0x050d, code lost:
    
        if ("gta8wifi".equalsIgnoreCase(r4) == false) goto L303;
     */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0111y0 a(v.i iVar) {
        K.k c6;
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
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
        boolean z23;
        boolean z24;
        boolean z25;
        String str;
        boolean z26;
        boolean z27;
        Integer num;
        C0107w0 c0107w0 = C0107w0.f1378c;
        c0107w0.getClass();
        try {
            try {
                Object obj = c0107w0.f1379a.f1359b.get();
                if (obj instanceof AbstractC0083k) {
                    c6 = new K.k(1, null);
                } else {
                    c6 = K.i.c(obj);
                }
                C0105v0 c0105v0 = (C0105v0) c6.get();
                ArrayList arrayList = new ArrayList();
                CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                Integer num2 = (Integer) iVar.a(key);
                boolean z28 = true;
                if (num2 != null && num2.intValue() == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (c0105v0.a(AeFpsRangeLegacyQuirk.class, z3)) {
                    arrayList.add(new AeFpsRangeLegacyQuirk(iVar));
                }
                if (c0105v0.a(AspectRatioLegacyApi21Quirk.class, false)) {
                    arrayList.add(new AspectRatioLegacyApi21Quirk());
                }
                HashSet hashSet = JpegHalCorruptImageQuirk.f5766a;
                String str2 = Build.DEVICE;
                Locale locale = Locale.US;
                if (c0105v0.a(JpegHalCorruptImageQuirk.class, hashSet.contains(str2.toLowerCase(locale)))) {
                    arrayList.add(new JpegHalCorruptImageQuirk());
                }
                HashSet hashSet2 = JpegCaptureDownsizingQuirk.f5765a;
                String str3 = Build.MODEL;
                if (hashSet2.contains(str3.toLowerCase(locale)) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (c0105v0.a(JpegCaptureDownsizingQuirk.class, z4)) {
                    arrayList.add(new JpegCaptureDownsizingQuirk());
                }
                Integer num3 = (Integer) iVar.a(key);
                if (num3 != null && num3.intValue() == 2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (c0105v0.a(CamcorderProfileResolutionQuirk.class, z6)) {
                    Object obj2 = new Object();
                    iVar.c();
                    arrayList.add(obj2);
                }
                String str4 = Build.HARDWARE;
                if (("samsungexynos7420".equalsIgnoreCase(str4) || "universal7420".equalsIgnoreCase(str4)) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c0105v0.a(CaptureNoResponseQuirk.class, z7)) {
                    arrayList.add(new CaptureNoResponseQuirk());
                }
                Integer num4 = (Integer) iVar.a(key);
                if (num4 != null && num4.intValue() == 2) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (c0105v0.a(LegacyCameraOutputConfigNullPointerQuirk.class, z8)) {
                    arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
                }
                if (Build.VERSION.SDK_INT < 29 && (num = (Integer) iVar.a(key)) != null && num.intValue() == 2) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (c0105v0.a(LegacyCameraSurfaceCleanupQuirk.class, z9)) {
                    arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
                }
                if (ImageCaptureWashedOutImageQuirk.f5760a.contains(str3.toUpperCase(locale)) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c0105v0.a(ImageCaptureWashedOutImageQuirk.class, z10)) {
                    arrayList.add(new ImageCaptureWashedOutImageQuirk());
                }
                if (CameraNoResponseWhenEnablingFlashQuirk.f5746a.contains(str3.toUpperCase(locale)) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c0105v0.a(CameraNoResponseWhenEnablingFlashQuirk.class, z11)) {
                    arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
                }
                String str5 = Build.BRAND;
                if (("motorola".equalsIgnoreCase(str5) && "MotoG3".equalsIgnoreCase(str3)) || (("samsung".equalsIgnoreCase(str5) && "SM-G532F".equalsIgnoreCase(str3)) || (("samsung".equalsIgnoreCase(str5) && "SM-J700F".equalsIgnoreCase(str3)) || (("samsung".equalsIgnoreCase(str5) && "SM-A920F".equalsIgnoreCase(str3)) || (("samsung".equalsIgnoreCase(str5) && "SM-J415F".equalsIgnoreCase(str3)) || ("xiaomi".equalsIgnoreCase(str5) && "Mi A1".equalsIgnoreCase(str3))))))) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c0105v0.a(YuvImageOnePixelShiftQuirk.class, z12)) {
                    arrayList.add(new YuvImageOnePixelShiftQuirk());
                }
                Iterator it = FlashTooSlowQuirk.f5754a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it.next())) {
                        if (((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                            z13 = true;
                        }
                    }
                }
                z13 = false;
                if (c0105v0.a(FlashTooSlowQuirk.class, z13)) {
                    arrayList.add(new FlashTooSlowQuirk());
                }
                if (Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (c0105v0.a(AfRegionFlipHorizontallyQuirk.class, z14)) {
                    arrayList.add(new AfRegionFlipHorizontallyQuirk());
                }
                CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                Integer num5 = (Integer) iVar.a(key2);
                if (num5 != null && num5.intValue() == 2) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (c0105v0.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, z15)) {
                    arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
                }
                Integer num6 = (Integer) iVar.a(key2);
                if (num6 != null && num6.intValue() == 2) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (c0105v0.a(PreviewOrientationIncorrectQuirk.class, z16)) {
                    arrayList.add(new PreviewOrientationIncorrectQuirk());
                }
                Integer num7 = (Integer) iVar.a(key2);
                if (num7 != null && num7.intValue() == 2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (c0105v0.a(CaptureSessionStuckQuirk.class, z17)) {
                    arrayList.add(new CaptureSessionStuckQuirk());
                }
                List list = ImageCaptureFlashNotFireQuirk.f5758b;
                String str6 = Build.MODEL;
                Locale locale2 = Locale.US;
                if (list.contains(str6.toLowerCase(locale2)) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean contains = ImageCaptureFlashNotFireQuirk.f5757a.contains(str6.toLowerCase(locale2));
                if (!z18 && !contains) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                if (c0105v0.a(ImageCaptureFlashNotFireQuirk.class, z19)) {
                    arrayList.add(new ImageCaptureFlashNotFireQuirk());
                }
                if (ImageCaptureWithFlashUnderexposureQuirk.f5761a.contains(str6.toLowerCase(locale2)) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (c0105v0.a(ImageCaptureWithFlashUnderexposureQuirk.class, z20)) {
                    arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
                }
                if (ImageCaptureFailWithAutoFlashQuirk.f5755a.contains(str6.toLowerCase(locale2)) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                if (c0105v0.a(ImageCaptureFailWithAutoFlashQuirk.class, z21)) {
                    arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
                }
                Integer num8 = (Integer) iVar.a(key2);
                if (num8 != null && num8.intValue() == 2) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if (c0105v0.a(IncorrectCaptureStateQuirk.class, z22)) {
                    arrayList.add(new IncorrectCaptureStateQuirk());
                }
                Iterator it2 = TorchFlashRequiredFor3aUpdateQuirk.f5772a.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Build.MODEL.toUpperCase(Locale.US).equals((String) it2.next())) {
                        if (((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                            z23 = true;
                        }
                    }
                }
                z23 = false;
                if (c0105v0.a(TorchFlashRequiredFor3aUpdateQuirk.class, z23)) {
                    arrayList.add(new Object());
                }
                String str7 = Build.MANUFACTURER;
                if (("HUAWEI".equalsIgnoreCase(str7) && "HUAWEI ALE-L04".equalsIgnoreCase(Build.MODEL)) || (("Samsung".equalsIgnoreCase(str7) && "sm-j320f".equalsIgnoreCase(Build.MODEL)) || (("Samsung".equalsIgnoreCase(str7) && "sm-j700f".equalsIgnoreCase(Build.MODEL)) || (("Samsung".equalsIgnoreCase(str7) && "sm-j111f".equalsIgnoreCase(Build.MODEL)) || (("OPPO".equalsIgnoreCase(str7) && "A37F".equalsIgnoreCase(Build.MODEL)) || ("Samsung".equalsIgnoreCase(str7) && "sm-j510fn".equalsIgnoreCase(Build.MODEL))))))) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                if (c0105v0.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, z24)) {
                    arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
                }
                if (c0105v0.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, "Huawei".equalsIgnoreCase(str7))) {
                    arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
                }
                String str8 = Build.BRAND;
                if ((!"blu".equalsIgnoreCase(str8) || !"studio x10".equalsIgnoreCase(Build.MODEL)) && ((!"itel".equalsIgnoreCase(str8) || !"itel w6004".equalsIgnoreCase(Build.MODEL)) && ((!"vivo".equalsIgnoreCase(str8) || !"vivo 1805".equalsIgnoreCase(Build.MODEL)) && (!"positivo".equalsIgnoreCase(str8) || !"twist 2 pro".equalsIgnoreCase(Build.MODEL))))) {
                    String str9 = Build.MODEL;
                    if ((!"pixel 4 xl".equalsIgnoreCase(str9) || Build.VERSION.SDK_INT != 29) && (!"motorola".equalsIgnoreCase(str8) || !"moto e13".equalsIgnoreCase(str9))) {
                        if ("samsung".equalsIgnoreCase(str8)) {
                            String str10 = Build.DEVICE;
                            if (!"gta8".equalsIgnoreCase(str10)) {
                            }
                        }
                        if (!AbstractC0748G.b()) {
                            z25 = false;
                            if (c0105v0.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, z25)) {
                                arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
                            }
                            str = Build.MODEL;
                            if (!"Pixel 8".equalsIgnoreCase(str) && ((Integer) iVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                                z26 = true;
                            } else {
                                z26 = false;
                            }
                            if (c0105v0.a(TemporalNoiseQuirk.class, z26)) {
                                arrayList.add(new TemporalNoiseQuirk());
                            }
                            if (c0105v0.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.b())) {
                                arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
                            }
                            if (!"motorola".equalsIgnoreCase(str8) && "moto e20".equalsIgnoreCase(str) && iVar.f13661c.equals("1")) {
                                z27 = true;
                            } else {
                                z27 = false;
                            }
                            if (c0105v0.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, z27)) {
                                arrayList.add(new CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk());
                            }
                            if ("samsung".equalsIgnoreCase(str8) || !Build.DEVICE.equalsIgnoreCase("m55xq")) {
                                z28 = false;
                            }
                            if (c0105v0.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, z28)) {
                                arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
                            }
                            C0111y0 c0111y0 = new C0111y0(arrayList);
                            E1.x.a("CameraQuirks", "camera2 CameraQuirks = " + C0111y0.h(c0111y0));
                            return c0111y0;
                        }
                    }
                }
                z25 = true;
                if (c0105v0.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, z25)) {
                }
                str = Build.MODEL;
                if (!"Pixel 8".equalsIgnoreCase(str)) {
                }
                z26 = false;
                if (c0105v0.a(TemporalNoiseQuirk.class, z26)) {
                }
                if (c0105v0.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.b())) {
                }
                if (!"motorola".equalsIgnoreCase(str8)) {
                }
                z27 = false;
                if (c0105v0.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, z27)) {
                }
                if ("samsung".equalsIgnoreCase(str8)) {
                }
                z28 = false;
                if (c0105v0.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, z28)) {
                }
                C0111y0 c0111y02 = new C0111y0(arrayList);
                E1.x.a("CameraQuirks", "camera2 CameraQuirks = " + C0111y0.h(c0111y02));
                return c0111y02;
            } catch (InterruptedException e5) {
                e = e5;
                throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e);
            }
        } catch (InterruptedException | ExecutionException e6) {
            e = e6;
        }
    }
}
