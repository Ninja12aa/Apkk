package p187lc;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: MethodCallHandlerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Ldev/fluttercommunity/plus/device_info/MethodCallHandlerImpl;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "packageManager", "Landroid/content/pm/PackageManager;", "activityManager", "Landroid/app/ActivityManager;", "contentResolver", "Landroid/content/ContentResolver;", "<init>", "(Landroid/content/pm/PackageManager;Landroid/app/ActivityManager;Landroid/content/ContentResolver;)V", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "getSystemFeatures", "", "", "isEmulator", "", "()Z", "device_info_plus_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final PackageManager f33150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ActivityManager f33151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ContentResolver f33152c;

    public b(@NotNull PackageManager packageManager, @NotNull ActivityManager activityManager, @NotNull ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(activityManager, "activityManager");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.f33150a = packageManager;
        this.f33151b = activityManager;
        this.f33152c = contentResolver;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:13:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:15:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:17:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:19:0x0104  */
    /* JADX WARN: Code duplicated, block: B:21:0x0111  */
    /* JADX WARN: Code duplicated, block: B:23:0x011c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0127  */
    /* JADX WARN: Code duplicated, block: B:27:0x0134  */
    /* JADX WARN: Code duplicated, block: B:29:0x0141  */
    /* JADX WARN: Code duplicated, block: B:31:0x014c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0157  */
    /* JADX WARN: Code duplicated, block: B:36:0x0163  */
    /* JADX WARN: Code duplicated, block: B:37:0x0165  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        boolean z10;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!call.method.equals("getDeviceInfo")) {
            result.notImplemented();
            return;
        }
        HashMap map = new HashMap();
        map.put("board", Build.BOARD);
        map.put("bootloader", Build.BOOTLOADER);
        String BRAND = Build.BRAND;
        map.put("brand", BRAND);
        String DEVICE = Build.DEVICE;
        map.put("device", DEVICE);
        map.put("display", Build.DISPLAY);
        String FINGERPRINT = Build.FINGERPRINT;
        map.put(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT, FINGERPRINT);
        String HARDWARE = Build.HARDWARE;
        map.put("hardware", HARDWARE);
        map.put("host", Build.HOST);
        map.put("id", Build.ID);
        String MANUFACTURER = Build.MANUFACTURER;
        map.put("manufacturer", MANUFACTURER);
        String MODEL = Build.MODEL;
        map.put("model", MODEL);
        String PRODUCT = Build.PRODUCT;
        map.put("product", PRODUCT);
        String string = Settings.Global.getString(this.f33152c, "device_name");
        if (string == null) {
            string = "";
        }
        map.put(Constants.NAME, string);
        String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
        map.put("supported32BitAbis", p.g(Arrays.copyOf(strArr, strArr.length)));
        String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
        map.put("supported64BitAbis", p.g(Arrays.copyOf(strArr2, strArr2.length)));
        String[] strArr3 = Build.SUPPORTED_ABIS;
        map.put("supportedAbis", p.g(Arrays.copyOf(strArr3, strArr3.length)));
        map.put("tags", Build.TAGS);
        map.put(S0.f24292a, Build.TYPE);
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        if (n.q(BRAND, "generic", false)) {
            Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
            if (n.q(DEVICE, "generic", false)) {
                z10 = true;
            } else {
                Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                if (n.q(FINGERPRINT, "generic", false)) {
                    z10 = true;
                } else {
                    Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                    if (n.q(FINGERPRINT, SystemUtils.UNKNOWN, false)) {
                        z10 = true;
                    } else {
                        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                        if (StringsKt.B(HARDWARE, "goldfish", false)) {
                            z10 = true;
                        } else {
                            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                            if (StringsKt.B(HARDWARE, "ranchu", false)) {
                                z10 = true;
                            } else {
                                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                if (StringsKt.B(MODEL, "google_sdk", false)) {
                                    z10 = true;
                                } else {
                                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                    if (StringsKt.B(MODEL, "Emulator", false)) {
                                        z10 = true;
                                    } else {
                                        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                        if (StringsKt.B(MODEL, "Android SDK built for x86", false)) {
                                            z10 = true;
                                        } else {
                                            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                            if (StringsKt.B(MANUFACTURER, "Genymotion", false)) {
                                                z10 = true;
                                            } else {
                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                if (StringsKt.B(PRODUCT, "sdk", false)) {
                                                    z10 = true;
                                                } else {
                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                    if (StringsKt.B(PRODUCT, "vbox86p", false)) {
                                                        z10 = true;
                                                    } else {
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (StringsKt.B(PRODUCT, "emulator", false)) {
                                                            z10 = true;
                                                        } else {
                                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                            if (StringsKt.B(PRODUCT, "simulator", false)) {
                                                                z10 = true;
                                                            } else {
                                                                z10 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
            if (n.q(FINGERPRINT, "generic", false)) {
                Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
                if (n.q(FINGERPRINT, SystemUtils.UNKNOWN, false)) {
                    Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                    if (StringsKt.B(HARDWARE, "goldfish", false)) {
                        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
                        if (StringsKt.B(HARDWARE, "ranchu", false)) {
                            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                            if (StringsKt.B(MODEL, "google_sdk", false)) {
                                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                if (StringsKt.B(MODEL, "Emulator", false)) {
                                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                                    if (StringsKt.B(MODEL, "Android SDK built for x86", false)) {
                                        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                                        if (StringsKt.B(MANUFACTURER, "Genymotion", false)) {
                                            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                            if (StringsKt.B(PRODUCT, "sdk", false)) {
                                                Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                if (StringsKt.B(PRODUCT, "vbox86p", false)) {
                                                    Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                    if (StringsKt.B(PRODUCT, "emulator", false)) {
                                                        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
                                                        if (StringsKt.B(PRODUCT, "simulator", false)) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                    } else {
                                                        z10 = true;
                                                    }
                                                } else {
                                                    z10 = true;
                                                }
                                            } else {
                                                z10 = true;
                                            }
                                        } else {
                                            z10 = true;
                                        }
                                    } else {
                                        z10 = true;
                                    }
                                } else {
                                    z10 = true;
                                }
                            } else {
                                z10 = true;
                            }
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        }
        map.put("isPhysicalDevice", Boolean.valueOf(!z10));
        FeatureInfo[] systemAvailableFeatures = this.f33150a.getSystemAvailableFeatures();
        Intrinsics.checkNotNullExpressionValue(systemAvailableFeatures, "getSystemAvailableFeatures(...)");
        ArrayList arrayList = new ArrayList();
        for (FeatureInfo featureInfo : systemAvailableFeatures) {
            if (featureInfo.name != null) {
                arrayList.add(featureInfo);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((FeatureInfo) it.next()).name);
        }
        map.put("systemFeatures", arrayList2);
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        map.put("freeDiskSize", Long.valueOf(statFs.getFreeBytes()));
        map.put("totalDiskSize", Long.valueOf(statFs.getTotalBytes()));
        HashMap map2 = new HashMap();
        int i10 = Build.VERSION.SDK_INT;
        map2.put("baseOS", Build.VERSION.BASE_OS);
        map2.put("previewSdkInt", Integer.valueOf(Build.VERSION.PREVIEW_SDK_INT));
        map2.put("securityPatch", Build.VERSION.SECURITY_PATCH);
        map2.put("codename", Build.VERSION.CODENAME);
        map2.put("incremental", Build.VERSION.INCREMENTAL);
        map2.put("release", Build.VERSION.RELEASE);
        map2.put("sdkInt", Integer.valueOf(i10));
        map.put("version", map2);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f33151b.getMemoryInfo(memoryInfo);
        map.put("isLowRamDevice", Boolean.valueOf(memoryInfo.lowMemory));
        map.put("physicalRamSize", Long.valueOf(memoryInfo.totalMem / 1048576));
        map.put("availableRamSize", Long.valueOf(memoryInfo.availMem / 1048576));
        result.success(map);
    }
}
