package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.M;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1xSDK implements AFc1cSDK {

    @NotNull
    private final AFc1eSDK getMediationNetwork;

    public AFd1xSDK(@NotNull AFc1eSDK aFc1eSDK) {
        Intrinsics.checkNotNullParameter(aFc1eSDK, "");
        this.getMediationNetwork = aFc1eSDK;
    }

    private final File getRevenue() {
        Context context = this.getMediationNetwork.getRevenue;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "AFExceptionsCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final void AFAdRevenueData(int i10, int i11) {
        File[] fileArrListFiles;
        synchronized (this) {
            try {
                File revenue = getRevenue();
                if (revenue != null && (fileArrListFiles = revenue.listFiles()) != null) {
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "");
                    ArrayList<File> arrayList = new ArrayList();
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "");
                        int mediationNetwork = AFk1xSDK.getMediationNetwork(name);
                        if (i10 > mediationNetwork || mediationNetwork > i11) {
                            arrayList.add(file);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
                    for (File file2 : arrayList) {
                        Intrinsics.checkNotNullExpressionValue(file2, "");
                        arrayList2.add(Boolean.valueOf(p156jd.k.f(file2)));
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final boolean AFAdRevenueData() {
        return getMediationNetwork(new String[0]);
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    @NotNull
    public final List<AFc1bSDK> getMediationNetwork() {
        List<AFc1bSDK> listN;
        File[] fileArrListFiles;
        ArrayList arrayList;
        synchronized (this) {
            try {
                File revenue = getRevenue();
                listN = null;
                if (revenue != null && (fileArrListFiles = revenue.listFiles()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file : fileArrListFiles) {
                        try {
                            File[] fileArrListFiles2 = file.listFiles();
                            if (fileArrListFiles2 != null) {
                                Intrinsics.checkNotNullExpressionValue(fileArrListFiles2, "");
                                arrayList = new ArrayList();
                                for (File file2 : fileArrListFiles2) {
                                    AFc1bSDK.Companion companion = AFc1bSDK.INSTANCE;
                                    Intrinsics.checkNotNullExpressionValue(file2, "");
                                    AFc1bSDK aFc1bSDKAFAdRevenueData = AFc1bSDK.Companion.AFAdRevenueData(p156jd.i.b(file2));
                                    if (aFc1bSDKAFAdRevenueData != null) {
                                        arrayList.add(aFc1bSDKAFAdRevenueData);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                        } catch (Throwable th) {
                            AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "Could not get stored exceptions\n " + th.getMessage(), false, 4, null);
                        }
                        if (arrayList != null) {
                            arrayList2.add(arrayList);
                        }
                    }
                    listN = q.n(arrayList2);
                }
                if (listN == null) {
                    listN = EmptyList.f31207a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listN;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final boolean getMediationNetwork(@NotNull String... strArr) {
        boolean zF;
        Intrinsics.checkNotNullParameter(strArr, "");
        synchronized (this) {
            try {
                File revenue = getRevenue();
                zF = true;
                if (revenue != null) {
                    if (strArr.length == 0) {
                        AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions", false, 4, null);
                        zF = p156jd.k.f(revenue);
                    } else {
                        AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions except for: " + C2978n.B(strArr, ", ", null, null, null, 62), false, 4, null);
                        File[] fileArrListFiles = revenue.listFiles();
                        if (fileArrListFiles != null) {
                            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "");
                            ArrayList<File> arrayList = new ArrayList();
                            for (File file : fileArrListFiles) {
                                if (!C2978n.q(strArr, file.getName())) {
                                    arrayList.add(file);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
                            for (File file2 : arrayList) {
                                Intrinsics.checkNotNullExpressionValue(file2, "");
                                arrayList2.add(Boolean.valueOf(p156jd.k.f(file2)));
                            }
                            Set setL0 = CollectionsKt.l0(arrayList2);
                            if (setL0.isEmpty()) {
                                setL0 = M.b(Boolean.TRUE);
                            }
                            if (setL0.size() != 1 || !((Boolean) CollectionsKt.H(setL0)).booleanValue()) {
                                zF = false;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zF;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final int getMonetizationNetwork() {
        Iterator<T> it = getMediationNetwork().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((AFc1bSDK) it.next()).getCurrencyIso4217Code;
        }
        return i10;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    @Nullable
    public final String getRevenue(@NotNull Throwable th, @NotNull String str) {
        String str2;
        File file;
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        synchronized (this) {
            File revenue = getRevenue();
            str2 = null;
            if (revenue != null) {
                file = new File(revenue, "6.18.1");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } else {
                file = null;
            }
            if (file != null) {
                try {
                    AFc1bSDK mediationNetwork = AFd1pSDK.getMediationNetwork(th, str);
                    String str3 = mediationNetwork.getMonetizationNetwork;
                    File file2 = new File(file, str3);
                    if (file2.exists()) {
                        AFc1bSDK.Companion companion = AFc1bSDK.INSTANCE;
                        AFc1bSDK aFc1bSDKAFAdRevenueData = AFc1bSDK.Companion.AFAdRevenueData(p156jd.i.b(file2));
                        if (aFc1bSDKAFAdRevenueData != null) {
                            aFc1bSDKAFAdRevenueData.getCurrencyIso4217Code++;
                            mediationNetwork = aFc1bSDKAFAdRevenueData;
                        }
                    }
                    p156jd.i.d(file2, mediationNetwork.getRevenue());
                    str2 = str3;
                } catch (Exception e10) {
                    AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "Could not cache exception\n " + e10.getMessage(), false, 4, null);
                }
            }
        }
        return str2;
    }
}
