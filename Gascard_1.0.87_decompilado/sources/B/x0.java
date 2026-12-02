package B;

import H.C0105v0;
import H.C0111y0;
import android.os.Build;
import android.util.Pair;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import m0.InterfaceC1392a;
import q2.C1567k;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x0 implements InterfaceC1392a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f339a;

    public /* synthetic */ x0(int i6) {
        this.f339a = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x02b5, code lost:
    
        if (r3.toLowerCase(r10).startsWith("td1a") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02f4, code lost:
    
        if (r3 != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x030a, code lost:
    
        if (r3 != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02dc, code lost:
    
        if (r3.toLowerCase(r10).startsWith("tp1a") == false) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026f  */
    @Override // m0.InterfaceC1392a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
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
        List list;
        Locale locale;
        String str;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean contains;
        boolean z19 = false;
        switch (this.f339a) {
            case 0:
                return;
            case 1:
                if (obj == null) {
                    O2.M0.a();
                    throw null;
                }
                throw new ClassCastException();
            case 2:
                if (obj == null) {
                    O2.M0.a();
                    throw null;
                }
                throw new ClassCastException();
            case 3:
                C0105v0 c0105v0 = (C0105v0) obj;
                ArrayList arrayList = new ArrayList();
                String str2 = Build.BRAND;
                if (("HUAWEI".equalsIgnoreCase(str2) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str2) && "STK-LX1".equalsIgnoreCase(Build.MODEL))) {
                    z3 = true;
                } else {
                    String str3 = Build.FINGERPRINT;
                    if (!str3.startsWith("generic") && !str3.startsWith("unknown")) {
                        String str4 = Build.MODEL;
                        if (!str4.contains("google_sdk") && !str4.contains("Emulator") && !str4.contains("Cuttlefish") && !str4.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!str2.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.PRODUCT.equals("google_sdk"))) {
                            Build.HARDWARE.contains("ranchu");
                        }
                    }
                    z3 = false;
                }
                if (c0105v0.a(ImageCaptureRotationOptionQuirk.class, z3)) {
                    arrayList.add(new ImageCaptureRotationOptionQuirk());
                }
                if (c0105v0.a(SurfaceOrderQuirk.class, true)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                HashSet hashSet = CaptureFailedRetryQuirk.f5777a;
                Locale locale2 = Locale.US;
                String upperCase = str2.toUpperCase(locale2);
                String str5 = Build.MODEL;
                if (c0105v0.a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.f5777a.contains(Pair.create(upperCase, str5.toUpperCase(locale2))))) {
                    arrayList.add(new CaptureFailedRetryQuirk());
                }
                if (c0105v0.a(LowMemoryQuirk.class, LowMemoryQuirk.f5781a.contains(str5.toUpperCase(locale2)))) {
                    arrayList.add(new LowMemoryQuirk());
                }
                HashSet hashSet2 = LargeJpegImageQuirk.f5780a;
                if (!"Samsung".equalsIgnoreCase(str2) && (!"Vivo".equalsIgnoreCase(str2) || !LargeJpegImageQuirk.f5780a.contains(str5.toUpperCase(locale2)))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (c0105v0.a(LargeJpegImageQuirk.class, z4)) {
                    arrayList.add(new LargeJpegImageQuirk());
                }
                HashSet hashSet3 = IncorrectJpegMetadataQuirk.f5779a;
                if ("Samsung".equalsIgnoreCase(str2) && IncorrectJpegMetadataQuirk.f5779a.contains(Build.DEVICE.toUpperCase(locale2))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (c0105v0.a(IncorrectJpegMetadataQuirk.class, z6)) {
                    arrayList.add(new IncorrectJpegMetadataQuirk());
                }
                HashSet hashSet4 = ImageCaptureFailedForSpecificCombinationQuirk.f5778a;
                if (("oneplus".equalsIgnoreCase(str2) && "cph2583".equalsIgnoreCase(str5)) || ("google".equalsIgnoreCase(str2) && ImageCaptureFailedForSpecificCombinationQuirk.f5778a.contains(str5.toLowerCase()))) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c0105v0.a(ImageCaptureFailedForSpecificCombinationQuirk.class, z7)) {
                    arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
                }
                PreviewGreenTintQuirk previewGreenTintQuirk = PreviewGreenTintQuirk.f5782a;
                previewGreenTintQuirk.getClass();
                if ("motorola".equalsIgnoreCase(str2) && "moto e20".equalsIgnoreCase(str5)) {
                    z19 = true;
                }
                if (c0105v0.a(PreviewGreenTintQuirk.class, z19)) {
                    arrayList.add(previewGreenTintQuirk);
                }
                M.a.f1955a = new C0111y0(arrayList);
                E1.x.a("DeviceQuirks", "core DeviceQuirks = " + C0111y0.h(M.a.f1955a));
                return;
            default:
                C0105v0 c0105v02 = (C0105v0) obj;
                ArrayList arrayList2 = new ArrayList();
                List list2 = ImageCapturePixelHDRPlusQuirk.f5759a;
                String str6 = Build.MODEL;
                if (list2.contains(str6) && "Google".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT >= 26) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (c0105v02.a(ImageCapturePixelHDRPlusQuirk.class, z8)) {
                    arrayList2.add(new ImageCapturePixelHDRPlusQuirk());
                }
                if (c0105v02.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.c())) {
                    arrayList2.add(new ExtraCroppingQuirk());
                }
                int i6 = Nexus4AndroidLTargetAspectRatioQuirk.f5767a;
                String str7 = Build.BRAND;
                "GOOGLE".equalsIgnoreCase(str7);
                if (c0105v02.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList2.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                if ((!"OnePlus".equalsIgnoreCase(str7) || !"OnePlus6".equalsIgnoreCase(Build.DEVICE)) && ((!"OnePlus".equalsIgnoreCase(str7) || !"OnePlus6T".equalsIgnoreCase(Build.DEVICE)) && ((!"HUAWEI".equalsIgnoreCase(str7) || !"HWANE".equalsIgnoreCase(Build.DEVICE)) && !ExcludedSupportedSizesQuirk.e() && !ExcludedSupportedSizesQuirk.d() && ((!"REDMI".equalsIgnoreCase(str7) || !"joyeuse".equalsIgnoreCase(Build.DEVICE)) && !ExcludedSupportedSizesQuirk.c() && !ExcludedSupportedSizesQuirk.b())))) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (c0105v02.a(ExcludedSupportedSizesQuirk.class, z9)) {
                    arrayList2.add(new ExcludedSupportedSizesQuirk());
                }
                List list3 = CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.f5747a;
                Locale locale3 = Locale.US;
                if (c0105v02.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, list3.contains(str6.toUpperCase(locale3)))) {
                    arrayList2.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
                }
                List list4 = PreviewPixelHDRnetQuirk.f5768a;
                String str8 = Build.MANUFACTURER;
                if ("Google".equals(str8) && PreviewPixelHDRnetQuirk.f5768a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c0105v02.a(PreviewPixelHDRnetQuirk.class, z10)) {
                    arrayList2.add(new PreviewPixelHDRnetQuirk());
                }
                if ("SAMSUNG".equals(str8.toUpperCase(locale3)) && str6.toUpperCase(locale3).startsWith("SM-A716")) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c0105v02.a(StillCaptureFlashStopRepeatingQuirk.class, z11)) {
                    arrayList2.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                H.K0 k02 = ExtraSupportedSurfaceCombinationsQuirk.f5749a;
                String str9 = Build.DEVICE;
                if (!"heroqltevzw".equalsIgnoreCase(str9) && !"heroqltetmo".equalsIgnoreCase(str9)) {
                    if (!"google".equalsIgnoreCase(str7)) {
                        contains = false;
                    } else {
                        contains = ExtraSupportedSurfaceCombinationsQuirk.f5751c.contains(str6.toUpperCase(locale3));
                    }
                    if (!contains && !ExtraSupportedSurfaceCombinationsQuirk.b()) {
                        z12 = false;
                        if (c0105v02.a(ExtraSupportedSurfaceCombinationsQuirk.class, z12)) {
                            arrayList2.add(new ExtraSupportedSurfaceCombinationsQuirk());
                        }
                        if (c0105v02.a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.f5753a.contains(new Pair(str8.toLowerCase(locale3), str6.toLowerCase(locale3))))) {
                            arrayList2.add(new FlashAvailabilityBufferUnderflowQuirk());
                        }
                        if (!"Huawei".equalsIgnoreCase(str7) && "mha-l29".equalsIgnoreCase(str6)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (c0105v02.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                            arrayList2.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                        }
                        if (c0105v02.a(TextureViewIsClosedQuirk.class, false)) {
                            arrayList2.add(new TextureViewIsClosedQuirk());
                        }
                        if (c0105v02.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                            arrayList2.add(new CaptureSessionOnClosedNotCalledQuirk());
                        }
                        if (c0105v02.a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.f5773a.contains(str6.toLowerCase(locale3)))) {
                            arrayList2.add(new TorchIsClosedAfterImageCapturingQuirk());
                        }
                        List list5 = ZslDisablerQuirk.f5774a;
                        if ((!"samsung".equalsIgnoreCase(str7) && ZslDisablerQuirk.b(ZslDisablerQuirk.f5774a)) || ("xiaomi".equalsIgnoreCase(str7) && ZslDisablerQuirk.b(ZslDisablerQuirk.f5775b))) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (c0105v02.a(ZslDisablerQuirk.class, z14)) {
                            arrayList2.add(new ZslDisablerQuirk());
                        }
                        if (!"motorola".equalsIgnoreCase(str7) && "moto e5 play".equalsIgnoreCase(str6)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (c0105v02.a(ExtraSupportedOutputSizeQuirk.class, z15)) {
                            arrayList2.add(new ExtraSupportedOutputSizeQuirk());
                        }
                        List list6 = InvalidVideoProfilesQuirk.f5762a;
                        if ("samsung".equalsIgnoreCase(str7) || !Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a")) {
                            list = InvalidVideoProfilesQuirk.f5762a;
                            locale = Locale.ROOT;
                            if (list.contains(str6.toLowerCase(locale))) {
                                String str10 = Build.ID;
                                if (!str10.toLowerCase(locale).startsWith("tp1a")) {
                                    break;
                                }
                            }
                            if (!"redmi".equalsIgnoreCase(str7) || "xiaomi".equalsIgnoreCase(str7)) {
                                str = Build.ID;
                                if (!str.toLowerCase(locale).startsWith("tkq1")) {
                                    break;
                                }
                            }
                            if (InvalidVideoProfilesQuirk.f5763b.contains(str6.toLowerCase(locale))) {
                                if (Build.VERSION.SDK_INT == 33) {
                                    z18 = true;
                                    break;
                                } else {
                                    z18 = false;
                                    break;
                                }
                            }
                            if (InvalidVideoProfilesQuirk.f5764c.contains(str6.toLowerCase(locale))) {
                                if (Build.VERSION.SDK_INT == 33) {
                                    z17 = true;
                                    break;
                                } else {
                                    z17 = false;
                                    break;
                                }
                            }
                            z16 = false;
                            if (c0105v02.a(InvalidVideoProfilesQuirk.class, z16)) {
                                arrayList2.add(new InvalidVideoProfilesQuirk());
                            }
                            if (c0105v02.a(Preview3AThreadCrashQuirk.class, "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE))) {
                                arrayList2.add(new Preview3AThreadCrashQuirk());
                            }
                            if (c0105v02.a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.f5771a.containsKey(str6.toUpperCase(locale3)))) {
                                arrayList2.add(new SmallDisplaySizeQuirk());
                            }
                            if (c0105v02.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f5770b)) {
                                arrayList2.add(PreviewUnderExposureQuirk.f5769a);
                            }
                            if ("google".equalsIgnoreCase(str7) && Build.VERSION.SDK_INT >= 35) {
                                z19 = true;
                            }
                            if (c0105v02.a(CaptureSessionShouldUseMrirQuirk.class, z19)) {
                                arrayList2.add(new CaptureSessionShouldUseMrirQuirk());
                            }
                            AbstractC1880a.f13997a = new C0111y0(arrayList2);
                            E1.x.a("DeviceQuirks", "camera2 DeviceQuirks = " + C0111y0.h(AbstractC1880a.f13997a));
                            return;
                        }
                        z16 = true;
                        if (c0105v02.a(InvalidVideoProfilesQuirk.class, z16)) {
                        }
                        if (c0105v02.a(Preview3AThreadCrashQuirk.class, "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE))) {
                        }
                        if (c0105v02.a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.f5771a.containsKey(str6.toUpperCase(locale3)))) {
                        }
                        if (c0105v02.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f5770b)) {
                        }
                        if ("google".equalsIgnoreCase(str7)) {
                            z19 = true;
                        }
                        if (c0105v02.a(CaptureSessionShouldUseMrirQuirk.class, z19)) {
                        }
                        AbstractC1880a.f13997a = new C0111y0(arrayList2);
                        E1.x.a("DeviceQuirks", "camera2 DeviceQuirks = " + C0111y0.h(AbstractC1880a.f13997a));
                        return;
                    }
                }
                z12 = true;
                if (c0105v02.a(ExtraSupportedSurfaceCombinationsQuirk.class, z12)) {
                }
                if (c0105v02.a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.f5753a.contains(new Pair(str8.toLowerCase(locale3), str6.toLowerCase(locale3))))) {
                }
                if (!"Huawei".equalsIgnoreCase(str7)) {
                }
                z13 = false;
                if (c0105v02.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                }
                if (c0105v02.a(TextureViewIsClosedQuirk.class, false)) {
                }
                if (c0105v02.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                }
                if (c0105v02.a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.f5773a.contains(str6.toLowerCase(locale3)))) {
                }
                List list52 = ZslDisablerQuirk.f5774a;
                if (!"samsung".equalsIgnoreCase(str7)) {
                }
                z14 = false;
                if (c0105v02.a(ZslDisablerQuirk.class, z14)) {
                }
                if (!"motorola".equalsIgnoreCase(str7)) {
                }
                z15 = false;
                if (c0105v02.a(ExtraSupportedOutputSizeQuirk.class, z15)) {
                }
                List list62 = InvalidVideoProfilesQuirk.f5762a;
                if ("samsung".equalsIgnoreCase(str7)) {
                }
                list = InvalidVideoProfilesQuirk.f5762a;
                locale = Locale.ROOT;
                if (list.contains(str6.toLowerCase(locale))) {
                }
                if (!"redmi".equalsIgnoreCase(str7)) {
                }
                str = Build.ID;
                if (!str.toLowerCase(locale).startsWith("tkq1")) {
                }
                z16 = true;
                if (c0105v02.a(InvalidVideoProfilesQuirk.class, z16)) {
                }
                if (c0105v02.a(Preview3AThreadCrashQuirk.class, "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE))) {
                }
                if (c0105v02.a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.f5771a.containsKey(str6.toUpperCase(locale3)))) {
                }
                if (c0105v02.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.f5770b)) {
                }
                if ("google".equalsIgnoreCase(str7)) {
                }
                if (c0105v02.a(CaptureSessionShouldUseMrirQuirk.class, z19)) {
                }
                AbstractC1880a.f13997a = new C0111y0(arrayList2);
                E1.x.a("DeviceQuirks", "camera2 DeviceQuirks = " + C0111y0.h(AbstractC1880a.f13997a));
                return;
        }
    }

    public /* synthetic */ x0(C1567k c1567k, int i6) {
        this.f339a = i6;
    }
}
