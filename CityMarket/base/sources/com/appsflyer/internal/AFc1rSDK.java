package com.appsflyer.internal;

import android.content.Context;
import android.util.Base64;
import com.appsflyer.AFLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.collections.p;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1rSDK implements AFc1uSDK {

    @NotNull
    private final AFc1eSDK AFAdRevenueData;

    @NotNull
    private final AFc1sSDK getCurrencyIso4217Code;

    @NotNull
    private final AFc1qSDK getMediationNetwork;

    @NotNull
    private final Map<String, Integer> getRevenue;

    public AFc1rSDK(@NotNull AFc1eSDK aFc1eSDK, @NotNull AFc1qSDK aFc1qSDK) {
        Intrinsics.checkNotNullParameter(aFc1eSDK, "");
        Intrinsics.checkNotNullParameter(aFc1qSDK, "");
        this.AFAdRevenueData = aFc1eSDK;
        this.getMediationNetwork = aFc1qSDK;
        this.getCurrencyIso4217Code = new AFc1sSDK(p.g(new AFc1tSDK("ConversionsCache", C2979o.c(AFe1nSDK.CONVERSION), 1), new AFc1tSDK("AttrCache", C2979o.c(AFe1nSDK.ATTR), 1), new AFc1tSDK("OtherCache", p.g(AFe1nSDK.LAUNCH, AFe1nSDK.INAPP, AFe1nSDK.ADREVENUE, AFe1nSDK.ARS_VALIDATE, AFe1nSDK.PURCHASE_VALIDATE, AFe1nSDK.MANUAL_PURCHASE_VALIDATION, AFe1nSDK.SDK_SERVICES), 40)));
        this.getRevenue = I.i(new Pair("ConversionsCache", 0), new Pair("AttrCache", 0), new Pair("OtherCache", 0));
    }

    private static AFc1vSDK AFAdRevenueData(File file) {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
            try {
                char[] cArr = new char[(int) file.length()];
                inputStreamReader.read(cArr);
                AFc1vSDK aFc1vSDK = new AFc1vSDK(cArr);
                aFc1vSDK.AFAdRevenueData = file.getName();
                p156jd.c.a(inputStreamReader, null);
                return aFc1vSDK;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p156jd.c.a(inputStreamReader, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            AFLogger.INSTANCE.e(AFg1cSDK.CACHE, "Error while loading request from cache", e10, false, false, true, false);
            return null;
        }
    }

    private final AFc1tSDK getMediationNetwork(AFe1nSDK aFe1nSDK) {
        Object next;
        Iterator<T> it = this.getCurrencyIso4217Code.getRevenue.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((AFc1tSDK) next).getCurrencyIso4217Code.contains(aFe1nSDK)) {
                return (AFc1tSDK) next;
            }
        }
        next = null;
        return (AFc1tSDK) next;
    }

    private final boolean getMonetizationNetwork(File file) {
        try {
            file.delete();
            getRevenue();
            return true;
        } catch (Exception e10) {
            AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, android.support.v4.media.session.c.k("Could not delete ", file.getName(), " from cache"), e10, false, false, false, false, 120, null);
            return false;
        }
    }

    private final String getRevenue(AFe1nSDK aFe1nSDK) {
        String str;
        AFc1tSDK mediationNetwork = getMediationNetwork(aFe1nSDK);
        if (mediationNetwork == null || (str = mediationNetwork.getRevenue) == null) {
            throw new UnsupportedOperationException("Cache do not support this type of events");
        }
        return str;
    }

    private final void getRevenue() {
        for (AFc1tSDK aFc1tSDK : this.getCurrencyIso4217Code.getRevenue) {
            String str = aFc1tSDK.getRevenue;
            Context context = this.AFAdRevenueData.getRevenue;
            Intrinsics.c(context);
            File file = new File(new File(context.getFilesDir(), "AFRequestCache"), str);
            if (file.exists()) {
                Map<String, Integer> map = this.getRevenue;
                String str2 = aFc1tSDK.getRevenue;
                File[] fileArrListFiles = file.listFiles();
                map.put(str2, Integer.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
            } else {
                file.mkdirs();
                this.getRevenue.put(aFc1tSDK.getRevenue, 0);
            }
        }
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final void AFAdRevenueData() {
        try {
            Context context = this.AFAdRevenueData.getRevenue;
            Intrinsics.c(context);
            if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
                Context context2 = this.AFAdRevenueData.getRevenue;
                Intrinsics.c(context2);
                new File(context2.getFilesDir(), "AFRequestCache").mkdir();
                return;
            }
            Iterator<T> it = this.getCurrencyIso4217Code.getRevenue.iterator();
            while (it.hasNext()) {
                String str = ((AFc1tSDK) it.next()).getRevenue;
                Context context3 = this.AFAdRevenueData.getRevenue;
                Intrinsics.c(context3);
                File[] fileArrListFiles = new File(new File(context3.getFilesDir(), "AFRequestCache"), str).listFiles();
                if (fileArrListFiles != null) {
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "");
                    for (File file : fileArrListFiles) {
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK = AFg1cSDK.CACHE;
                        AFg1gSDK.i$default(aFLogger, aFg1cSDK, "ClearCache : Found cached request " + file.getName(), false, 4, null);
                        AFg1gSDK.i$default(aFLogger, aFg1cSDK, "Deleting " + file.getName() + " from cache", false, 4, null);
                        file.delete();
                    }
                }
            }
            Context context4 = this.AFAdRevenueData.getRevenue;
            Intrinsics.c(context4);
            p156jd.k.f(new File(context4.getFilesDir(), "AFRequestCache"));
            getRevenue();
        } catch (Exception e10) {
            AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not clearCache request", e10, false, false, false, false, 120, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x020f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    @Override // com.appsflyer.internal.AFc1uSDK
    @Nullable
    public final String getCurrencyIso4217Code(@NotNull AFc1vSDK aFc1vSDK) {
        Exception exc;
        ?? r15;
        Throwable th;
        String str;
        List listF;
        List<File> listF0;
        ?? file = "Cache request: done, cacheKey: ";
        Intrinsics.checkNotNullParameter(aFc1vSDK, "");
        try {
            AFe1nSDK aFe1nSDK = aFc1vSDK.getCurrencyIso4217Code;
            Intrinsics.checkNotNullExpressionValue(aFe1nSDK, "");
            Context context = this.AFAdRevenueData.getRevenue;
            Intrinsics.c(context);
            File file2 = new File(new File(context.getFilesDir(), "AFRequestCache"), getRevenue(aFe1nSDK));
            if (!file2.exists()) {
                file2.mkdirs();
            }
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.CACHE;
            AFg1gSDK.i$default(aFLogger, aFg1cSDK, "Caching request with URL: " + aFc1vSDK.getRevenue, false, 4, null);
            String strValueOf = String.valueOf(System.currentTimeMillis());
            file = new File(file2, strValueOf);
            try {
                try {
                    file.createNewFile();
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file.getPath(), true), Charset.defaultCharset());
                    try {
                        outputStreamWriter.write("version=");
                        outputStreamWriter.write(aFc1vSDK.getMonetizationNetwork);
                        outputStreamWriter.write(10);
                        outputStreamWriter.write("url=");
                        outputStreamWriter.write(aFc1vSDK.getRevenue);
                        outputStreamWriter.write(10);
                        outputStreamWriter.write("data=");
                        outputStreamWriter.write(Base64.encodeToString(aFc1vSDK.getMediationNetwork(), 2));
                        outputStreamWriter.write(10);
                        AFe1nSDK aFe1nSDK2 = aFc1vSDK.getCurrencyIso4217Code;
                        outputStreamWriter.write("type=");
                        outputStreamWriter.write(aFe1nSDK2.name());
                        outputStreamWriter.write(10);
                        Map<String, String> map = aFc1vSDK.getMediationNetwork;
                        if (map != null) {
                            try {
                                if (!map.isEmpty()) {
                                    outputStreamWriter.write("headers=");
                                    Map<String, String> map2 = aFc1vSDK.getMediationNetwork;
                                    Intrinsics.d(map2, "");
                                    String string = new JSONObject(map2).toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "");
                                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes, "");
                                    outputStreamWriter.write(Base64.encodeToString(bytes, 2));
                                    outputStreamWriter.write(10);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    p156jd.c.a(outputStreamWriter, th);
                                    throw th3;
                                }
                            }
                        }
                        outputStreamWriter.flush();
                        Unit unit = Unit.f31176a;
                        p156jd.c.a(outputStreamWriter, null);
                        AFg1gSDK.i$default(aFLogger, aFg1cSDK, "Cache request: done, cacheKey: " + strValueOf, false, 4, null);
                        AFe1nSDK aFe1nSDK3 = aFc1vSDK.getCurrencyIso4217Code;
                        Intrinsics.checkNotNullExpressionValue(aFe1nSDK3, "");
                        AFc1tSDK mediationNetwork = getMediationNetwork(aFe1nSDK3);
                        Integer numValueOf = mediationNetwork != null ? Integer.valueOf(mediationNetwork.getMediationNetwork) : null;
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            Map<String, Integer> map3 = this.getRevenue;
                            AFc1tSDK mediationNetwork2 = getMediationNetwork(aFe1nSDK3);
                            if (mediationNetwork2 == null || (str = mediationNetwork2.getRevenue) == null) {
                                throw new UnsupportedOperationException("Cache do not support this type of events");
                            }
                            Integer num = map3.get(str);
                            int iIntValue2 = num != null ? num.intValue() : 0;
                            if (iIntValue2 >= iIntValue) {
                                int i10 = (iIntValue2 + 1) - iIntValue;
                                AFg1gSDK.i$default(aFLogger, aFg1cSDK, "Cache overflown for type " + aFe1nSDK3 + ", removing " + i10 + " item(s)", false, 4, null);
                                Context context2 = this.AFAdRevenueData.getRevenue;
                                Intrinsics.c(context2);
                                File file3 = new File(new File(context2.getFilesDir(), "AFRequestCache"), getRevenue(aFe1nSDK3));
                                if (!file3.exists()) {
                                    file3.mkdirs();
                                }
                                File[] fileArrListFiles = file3.listFiles();
                                if (fileArrListFiles != null && (listF = C2978n.F(fileArrListFiles, new Comparator() { // from class: com.appsflyer.internal.AFc1rSDK.2
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t10, T t11) {
                                        return p029bd.a.a(((File) t10).getName(), ((File) t11).getName());
                                    }
                                })) != null && (listF0 = CollectionsKt.f0(listF, i10)) != null) {
                                    for (File file4 : listF0) {
                                        file4.delete();
                                        AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Cache entry " + file4.getName() + " removed", false, 4, null);
                                    }
                                }
                            }
                            getRevenue();
                        }
                        return strValueOf;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e10) {
                    exc = e10;
                    r15 = file;
                    if (r15 != 0) {
                        r15.delete();
                    }
                    AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not cache request", exc, false, false, false, false, 120, null);
                    return null;
                }
            } catch (Exception e11) {
                exc = e11;
                r15 = file;
                if (r15 != 0) {
                    r15.delete();
                }
                AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not cache request", exc, false, false, false, false, 120, null);
                return null;
            }
        } catch (Exception e12) {
            exc = e12;
            r15 = 0;
        }
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    @NotNull
    public final List<AFc1vSDK> getCurrencyIso4217Code() {
        AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Get Cached Requests", false, 4, null);
        ArrayList arrayList = new ArrayList();
        ArrayList<File> arrayList2 = new ArrayList();
        try {
            Context context = this.AFAdRevenueData.getRevenue;
            Intrinsics.c(context);
            if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
                Context context2 = this.AFAdRevenueData.getRevenue;
                Intrinsics.c(context2);
                new File(context2.getFilesDir(), "AFRequestCache").mkdir();
            }
            Iterator<T> it = this.getCurrencyIso4217Code.getRevenue.iterator();
            while (it.hasNext()) {
                String str = ((AFc1tSDK) it.next()).getRevenue;
                Context context3 = this.AFAdRevenueData.getRevenue;
                Intrinsics.c(context3);
                File file = new File(new File(context3.getFilesDir(), "AFRequestCache"), str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                u.r(arrayList2, fileArrListFiles);
            }
            for (File file2 : arrayList2) {
                AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Found cached request: " + file2.getName(), false, 4, null);
                AFc1vSDK aFc1vSDKAFAdRevenueData = AFAdRevenueData(file2);
                if (aFc1vSDKAFAdRevenueData != null) {
                    arrayList.add(aFc1vSDKAFAdRevenueData);
                }
            }
        } catch (Exception e10) {
            AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not get cached requests", e10, false, false, false, false, 120, null);
        }
        AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, p183l7.i.h("Found ", arrayList.size(), " Cached Requests"), false, 4, null);
        return arrayList;
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final void getMediationNetwork() {
        try {
            if (this.getMediationNetwork.getMonetizationNetwork("AF_CACHE_VERSION", -1) == 2) {
                Context context = this.AFAdRevenueData.getRevenue;
                Intrinsics.c(context);
                if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
                    Context context2 = this.AFAdRevenueData.getRevenue;
                    Intrinsics.c(context2);
                    new File(context2.getFilesDir(), "AFRequestCache").mkdir();
                }
            } else {
                this.getMediationNetwork.getCurrencyIso4217Code("AF_CACHE_VERSION", 2);
                Context context3 = this.AFAdRevenueData.getRevenue;
                Intrinsics.c(context3);
                if (new File(context3.getFilesDir(), "AFRequestCache").exists()) {
                    Context context4 = this.AFAdRevenueData.getRevenue;
                    Intrinsics.c(context4);
                    p156jd.k.f(new File(context4.getFilesDir(), "AFRequestCache"));
                    Context context5 = this.AFAdRevenueData.getRevenue;
                    Intrinsics.c(context5);
                    new File(context5.getFilesDir(), "AFRequestCache").mkdir();
                }
            }
            getRevenue();
        } catch (Exception e10) {
            AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not init cache", e10, false, false, false, false, 120, null);
        }
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final boolean getMediationNetwork(@Nullable String str) {
        if (str == null) {
            return false;
        }
        Context context = this.AFAdRevenueData.getRevenue;
        Intrinsics.c(context);
        if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
            Context context2 = this.AFAdRevenueData.getRevenue;
            Intrinsics.c(context2);
            new File(context2.getFilesDir(), "AFRequestCache").mkdir();
            return true;
        }
        AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, android.support.v4.media.session.c.k("Deleting ", str, " from cache"), false, 4, null);
        Iterator<T> it = this.getCurrencyIso4217Code.getRevenue.iterator();
        while (it.hasNext()) {
            String str2 = ((AFc1tSDK) it.next()).getRevenue;
            Context context3 = this.AFAdRevenueData.getRevenue;
            Intrinsics.c(context3);
            File file = new File(new File(new File(context3.getFilesDir(), "AFRequestCache"), str2), str);
            if (file.exists()) {
                return getMonetizationNetwork(file);
            }
        }
        return true;
    }
}
