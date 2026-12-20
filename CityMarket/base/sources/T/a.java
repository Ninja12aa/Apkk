package T;

import O.f0;
import O.i0;
import android.os.Build;
import android.util.Pair;
import androidx.camera.core.h0;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import com.huawei.hms.android.SystemUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements D0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7903a;

    public /* synthetic */ a(int i10) {
        this.f7903a = i10;
    }

    @Override // D0.a
    public final void accept(Object obj) {
        switch (this.f7903a) {
            case 0:
                f0 f0Var = (f0) obj;
                i0 i0Var = b.f7904a;
                ArrayList arrayList = new ArrayList();
                String str = Build.BRAND;
                if (f0Var.a(ImageCaptureRotationOptionQuirk.class, (SystemUtils.PRODUCT_HUAWEI.equalsIgnoreCase(str) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || (SystemUtils.PRODUCT_HONOR.equalsIgnoreCase(str) && "STK-LX1".equalsIgnoreCase(Build.MODEL)))) {
                    arrayList.add(new ImageCaptureRotationOptionQuirk());
                }
                if (f0Var.a(SurfaceOrderQuirk.class, true)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                HashSet hashSet = CaptureFailedRetryQuirk.f13856b;
                Locale locale = Locale.US;
                String upperCase = str.toUpperCase(locale);
                String str2 = Build.MODEL;
                if (f0Var.a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.f13856b.contains(Pair.create(upperCase, str2.toUpperCase(locale))))) {
                    arrayList.add(new CaptureFailedRetryQuirk());
                }
                if (f0Var.a(LowMemoryQuirk.class, LowMemoryQuirk.f13861b.contains(str2.toUpperCase(locale)))) {
                    arrayList.add(new LowMemoryQuirk());
                }
                HashSet hashSet2 = LargeJpegImageQuirk.f13859b;
                if (f0Var.a(LargeJpegImageQuirk.class, "Samsung".equalsIgnoreCase(str) || LargeJpegImageQuirk.c())) {
                    arrayList.add(new LargeJpegImageQuirk());
                }
                HashSet hashSet3 = IncorrectJpegMetadataQuirk.f13858b;
                if (f0Var.a(IncorrectJpegMetadataQuirk.class, "Samsung".equalsIgnoreCase(str) && IncorrectJpegMetadataQuirk.f13858b.contains(Build.DEVICE.toUpperCase(locale)))) {
                    arrayList.add(new IncorrectJpegMetadataQuirk());
                }
                HashSet hashSet4 = ImageCaptureFailedForSpecificCombinationQuirk.f13857b;
                if (f0Var.a(ImageCaptureFailedForSpecificCombinationQuirk.class, ("oneplus".equalsIgnoreCase(str) && "cph2583".equalsIgnoreCase(str2)) || ImageCaptureFailedForSpecificCombinationQuirk.c())) {
                    arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
                }
                PreviewGreenTintQuirk previewGreenTintQuirk = PreviewGreenTintQuirk.f13862b;
                previewGreenTintQuirk.getClass();
                if (f0Var.a(PreviewGreenTintQuirk.class, "motorola".equalsIgnoreCase(str) && "moto e20".equalsIgnoreCase(str2))) {
                    arrayList.add(previewGreenTintQuirk);
                }
                b.f7904a = new i0(arrayList);
                h0.a("DeviceQuirks", "core DeviceQuirks = " + i0.d(b.f7904a));
                break;
            default:
                break;
        }
    }
}
