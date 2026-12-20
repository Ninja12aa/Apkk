package com.huawei.hms.utils;

import B.l;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidException;
import android.util.Pair;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.HmsCheckedState;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.log.HMSLog;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class HMSPackageManager {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static HMSPackageManager f23032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f23033o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f23034p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f23035q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final HashMap f23036r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PackageManagerHelper f23038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f23043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f23044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f23047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f23049m;

    public static class PackagePriorityInfo implements Comparable<PackagePriorityInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f23052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f23053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f23054e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Long f23055f;

        public PackagePriorityInfo(String str, String str2, String str3, String str4, String str5, long j10) {
            this.f23050a = str;
            this.f23051b = str2;
            this.f23052c = str3;
            this.f23053d = str4;
            this.f23054e = str5;
            this.f23055f = Long.valueOf(j10);
        }

        @Override // java.lang.Comparable
        public int compareTo(PackagePriorityInfo packagePriorityInfo) {
            String str = packagePriorityInfo.f23054e;
            String str2 = this.f23054e;
            return TextUtils.equals(str2, str) ? this.f23055f.compareTo(packagePriorityInfo.f23055f) : str2.compareTo(packagePriorityInfo.f23054e);
        }
    }

    class a implements Comparator<ResolveInfo> {
        public a(HMSPackageManager hMSPackageManager) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
            String str = resolveInfo.serviceInfo.applicationInfo.packageName;
            String str2 = resolveInfo2.serviceInfo.applicationInfo.packageName;
            HashMap map = HMSPackageManager.f23036r;
            if (map.containsKey(str) && map.containsKey(str2)) {
                return str.compareTo(str2);
            }
            if (map.containsKey(str)) {
                return -1;
            }
            return map.containsKey(str2) ? 1 : 0;
        }
    }

    class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSPackageManager hMSPackageManager = HMSPackageManager.this;
            HMSLog.i("HMSPackageManager", "enter asyncOnceCheckMDMState");
            try {
                List<ResolveInfo> listQueryIntentServices = hMSPackageManager.f23037a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
                if (listQueryIntentServices == null || listQueryIntentServices.size() == 0) {
                    HMSLog.w("HMSPackageManager", "resolveInfoList is empty.");
                    return;
                }
                Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                while (it.hasNext()) {
                    if ("com.huawei.hwid".equals(it.next().serviceInfo.applicationInfo.packageName)) {
                        hMSPackageManager.f();
                    }
                }
                HMSLog.i("HMSPackageManager", "quit asyncOnceCheckMDMState");
            } catch (Exception e10) {
                p246p8.a.k(e10, new StringBuilder("asyncOnceCheckMDMState query hms action failed. "), "HMSPackageManager");
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f23036r = map;
        map.put("com.huawei.hwid", "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05");
        map.put("com.huawei.hwid.tv", "3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C");
    }

    private HMSPackageManager(Context context) {
        this.f23037a = context;
        this.f23038b = new PackageManagerHelper(context);
    }

    public static String a(int i10) {
        if (i10 == 1) {
            return "SPOOFED";
        }
        if (i10 == 2) {
            return "SUCCESS";
        }
        if (i10 == 3) {
            return "UNCHECKED";
        }
        HMSLog.e("HMSPackageManager", "invalid checkMDM state: " + i10);
        return "";
    }

    public static String b(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return bundle.getString(str);
        }
        HMSLog.e("HMSPackageManager", "no " + str + " in metaData");
        return null;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("priority=");
        if (iIndexOf == -1) {
            HMSLog.e("HMSPackageManager", "get indexOfIdentifier -1");
            return null;
        }
        int iIndexOf2 = str.indexOf(",", iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        return str.substring(iIndexOf, iIndexOf2);
    }

    public static HMSPackageManager getInstance(Context context) {
        synchronized (f23033o) {
            try {
                if (f23032n == null && context != null) {
                    if (context.getApplicationContext() != null) {
                        f23032n = new HMSPackageManager(context.getApplicationContext());
                    } else {
                        f23032n = new HMSPackageManager(context);
                    }
                    f23032n.k();
                    HMSPackageManager hMSPackageManager = f23032n;
                    hMSPackageManager.getClass();
                    new Thread(hMSPackageManager.new b(), "Thread-asyncOnceCheckMDMState").start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f23032n;
    }

    public final boolean d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            HMSLog.e("HMSPackageManager", "args is invalid");
            return false;
        }
        List<X509Certificate> listB = com.huawei.hms.device.a.b(str3);
        if (listB.size() == 0) {
            HMSLog.e("HMSPackageManager", "certChain is empty");
            return false;
        }
        if (!com.huawei.hms.device.a.a(com.huawei.hms.device.a.a(this.f23037a), listB)) {
            HMSLog.e("HMSPackageManager", "failed to verify cert chain");
            return false;
        }
        List listAsList = Arrays.asList("Huawei CBG Application Integration CA", "Huawei CBG HMS");
        List listAsList2 = Arrays.asList("Huawei CBG", "Huawei CBG Cloud Security Signer");
        if (listAsList != null && listAsList2 != null) {
            for (int size = listB.size() - 1; size >= 0; size--) {
                X509Certificate x509Certificate = listB.get(size);
                if (size >= listAsList.size()) {
                    HMSLog.e("HMSPackageManager", "CN is invalid, Array length mismatch.");
                } else if (!com.huawei.hms.device.a.a(x509Certificate, (String) listAsList.get(size))) {
                    HMSLog.e("HMSPackageManager", "CN is invalid");
                } else if (size >= listAsList2.size()) {
                    HMSLog.e("HMSPackageManager", "OU is invalid, Array length mismatch.");
                } else if (!com.huawei.hms.device.a.b(x509Certificate, (String) listAsList2.get(size))) {
                    HMSLog.e("HMSPackageManager", "OU is invalid");
                }
            }
            if (com.huawei.hms.device.a.a(listB.get(listB.size() - 1), str, str2)) {
                return true;
            }
            HMSLog.e("HMSPackageManager", "signature is invalid: " + str);
            return false;
        }
        HMSLog.e("HMSPackageManager", "checkSubjects, params is null.");
        HMSLog.i("HMSPackageManager", "failed to verify cert chain.");
        return false;
    }

    public final void e(String str) {
        if ("com.huawei.hwid".equals(str) && AgHmsUpdateState.getInstance().isUpdateHms() && this.f23038b.getPackageVersionCode(str) >= AgHmsUpdateState.getInstance().getTargetVersionCode()) {
            AgHmsUpdateState.getInstance().resetUpdateState();
            HMSLog.i("HMSPackageManager", "refresh update state for HMS V3");
        }
    }

    public final int f() {
        synchronized (f23035q) {
            try {
                HMSLog.i("HMSPackageManager", "enter checkHmsIsSpoof");
                long packageFirstInstallTime = this.f23038b.getPackageFirstInstallTime("com.huawei.hwid");
                int i10 = this.f23046j;
                if (i10 != 3 && this.f23047k == packageFirstInstallTime) {
                    HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof cached state: ".concat(a(i10)));
                    return this.f23046j;
                }
                String hmsPath = ReadApkFileUtil.getHmsPath(this.f23037a);
                boolean z10 = false;
                if (hmsPath == null) {
                    HMSLog.i("HMSPackageManager", "hmsPath is null!");
                } else if (!ReadApkFileUtil.isCertFound(hmsPath)) {
                    HMSLog.i("HMSPackageManager", "NO huawer.cer in HMS!");
                } else if (!ReadApkFileUtil.checkSignature()) {
                    HMSLog.i("HMSPackageManager", "checkSignature fail!");
                } else if (ReadApkFileUtil.verifyApkHash(hmsPath)) {
                    z10 = true;
                } else {
                    HMSLog.i("HMSPackageManager", "verifyApkHash fail!");
                }
                this.f23046j = z10 ? 2 : 1;
                this.f23047k = this.f23038b.getPackageFirstInstallTime("com.huawei.hwid");
                HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof state: ".concat(a(this.f23046j)));
                return this.f23046j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (f23034p) {
            this.f23042f = null;
            this.f23043g = null;
            this.f23044h = null;
            this.f23045i = 0;
        }
    }

    public String getHMSFingerprint() {
        String str = this.f23040d;
        return str == null ? "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05" : str;
    }

    public String getHMSPackageName() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageName");
        refresh();
        String str = this.f23039c;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f23038b.getPackageStates(str))) {
                HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                j();
            }
            String str2 = this.f23039c;
            if (str2 != null) {
                return str2;
            }
        }
        HMSLog.i("HMSPackageManager", "return default packageName: com.huawei.hwid");
        return "com.huawei.hwid";
    }

    public String getHMSPackageNameForMultiService() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageNameForMultiService");
        refreshForMultiService();
        String str = this.f23042f;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f23038b.getPackageStates(str))) {
                HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                k();
            }
            String str2 = this.f23042f;
            if (str2 != null) {
                return str2;
            }
        }
        HMSLog.i("HMSPackageManager", "return default packageName: com.huawei.hwid");
        return "com.huawei.hwid";
    }

    public PackageManagerHelper.PackageStates getHMSPackageStates() {
        synchronized (f23033o) {
            refresh();
            PackageManagerHelper.PackageStates packageStates = this.f23038b.getPackageStates(this.f23039c);
            PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
            if (packageStates == packageStates2) {
                synchronized (f23034p) {
                    this.f23039c = null;
                    this.f23040d = null;
                    this.f23041e = 0;
                }
                return packageStates2;
            }
            if ("com.huawei.hwid".equals(this.f23039c) && f() == 1) {
                return PackageManagerHelper.PackageStates.SPOOF;
            }
            if (packageStates == PackageManagerHelper.PackageStates.ENABLED) {
                String str = this.f23039c;
                String str2 = this.f23040d;
                PackageManagerHelper packageManagerHelper = this.f23038b;
                if (!(Objects.equals(str2, packageManagerHelper.getPackageSigningCertificate(str)) || Objects.equals(str2, packageManagerHelper.getPackageSignature(str)))) {
                    return packageStates2;
                }
            }
            return packageStates;
        }
    }

    public PackageManagerHelper.PackageStates getHMSPackageStatesForMultiService() {
        synchronized (f23033o) {
            try {
                refreshForMultiService();
                PackageManagerHelper.PackageStates packageStates = this.f23038b.getPackageStates(this.f23042f);
                PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
                if (packageStates == packageStates2) {
                    g();
                    return packageStates2;
                }
                boolean z10 = true;
                if ("com.huawei.hwid".equals(this.f23042f) && f() == 1) {
                    return PackageManagerHelper.PackageStates.SPOOF;
                }
                if (packageStates == PackageManagerHelper.PackageStates.ENABLED) {
                    String str = this.f23042f;
                    String str2 = this.f23043g;
                    PackageManagerHelper packageManagerHelper = this.f23038b;
                    if (!Objects.equals(str2, packageManagerHelper.getPackageSigningCertificate(str)) && !Objects.equals(str2, packageManagerHelper.getPackageSignature(str))) {
                        z10 = false;
                    }
                    if (!z10) {
                        return packageStates2;
                    }
                }
                return packageStates;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getHmsMultiServiceVersion() {
        return this.f23038b.getPackageVersionCode(getHMSPackageNameForMultiService());
    }

    public int getHmsVersionCode() {
        return this.f23038b.getPackageVersionCode(getHMSPackageName());
    }

    public String getInnerServiceAction() {
        return PackageConstants.INTERNAL_SERVICES_ACTION;
    }

    public String getServiceAction() {
        return !TextUtils.isEmpty(this.f23044h) ? this.f23044h : "com.huawei.hms.core.aidlservice";
    }

    /* JADX WARN: Code duplicated, block: B:55:0x012d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:0: B:13:0x0034->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0145, please report this as an issue */
    public final Pair<String, String> h() {
        Pair<String, String> pair;
        String str;
        String str2;
        Pair<String, String> pair2;
        Pair<String, String> pair3;
        try {
            List<ResolveInfo> listQueryIntentServices = this.f23037a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
            if (listQueryIntentServices == null || listQueryIntentServices.size() == 0) {
                HMSLog.e("HMSPackageManager", "query hms action, resolveInfoList is null or empty.");
                return null;
            }
            if (listQueryIntentServices.size() > 1) {
                Collections.sort(listQueryIntentServices, new a(this));
            }
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                String str3 = resolveInfo.serviceInfo.applicationInfo.packageName;
                PackageManagerHelper packageManagerHelper = this.f23038b;
                String packageSigningCertificate = packageManagerHelper.getPackageSigningCertificate(str3);
                String packageSignature = packageManagerHelper.getPackageSignature(str3);
                HashMap map = f23036r;
                if (map.containsKey(str3) && PackageConstants.SERVICES_SIGNATURE_V3.equalsIgnoreCase(packageSigningCertificate)) {
                    this.f23049m = 3;
                    pair = new Pair<>(str3, packageSigningCertificate);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    HMSLog.i("HMSPackageManager", "signature V3 check success");
                    return pair;
                }
                Bundle bundle = resolveInfo.serviceInfo.metaData;
                if (bundle == null) {
                    HMSLog.e("HMSPackageManager", "DSS check: " + str3 + " for metadata is null");
                } else {
                    this.f23049m = 2;
                    if (!bundle.containsKey("hms_app_signer_v3") || ((map.containsKey(str3) && ((String) map.get(str3)).equalsIgnoreCase(packageSigningCertificate)) || Build.VERSION.SDK_INT < 28)) {
                        str = "hms_app_signer";
                        str2 = packageSignature;
                    } else {
                        HMSLog.i("HMSPackageManager", "support DSS V3 check");
                        str2 = packageSigningCertificate;
                        str = "hms_app_signer_v3";
                    }
                    if (!bundle.containsKey(str)) {
                        HMSLog.e("HMSPackageManager", "skip package " + str3 + " for no " + str);
                    } else if (bundle.containsKey("hms_app_cert_chain")) {
                        if (d(Dc.a.l(str3, ContainerUtils.FIELD_DELIMITER, str2), bundle.getString(str), bundle.getString("hms_app_cert_chain"))) {
                            if (str.equals("hms_app_signer_v3")) {
                                this.f23049m = 3;
                            }
                            pair2 = new Pair<>(str3, str2);
                        } else {
                            HMSLog.e("HMSPackageManager", "checkSigner failed");
                        }
                        if (pair2 != null) {
                            HMSLog.i("HMSPackageManager", "DSS signature check success");
                            return pair2;
                        }
                        if (map.containsKey(str3) || !((String) map.get(str3)).equalsIgnoreCase(packageSignature)) {
                            HMSLog.w("HMSPackageManager", "check sign fail: " + str3 + BundleUtil.UNDERLINE_TAG + packageSignature);
                            pair3 = null;
                        } else {
                            pair3 = new Pair<>(str3, packageSignature);
                        }
                        if (pair3 != null) {
                            HMSLog.i("HMSPackageManager", "signature V2 check success");
                            return pair3;
                        }
                    } else {
                        HMSLog.e("HMSPackageManager", "skip package " + str3 + " for no cert chain");
                    }
                }
                pair2 = null;
                if (pair2 != null) {
                    HMSLog.i("HMSPackageManager", "DSS signature check success");
                    return pair2;
                }
                if (map.containsKey(str3)) {
                    HMSLog.w("HMSPackageManager", "check sign fail: " + str3 + BundleUtil.UNDERLINE_TAG + packageSignature);
                    pair3 = null;
                } else {
                    HMSLog.w("HMSPackageManager", "check sign fail: " + str3 + BundleUtil.UNDERLINE_TAG + packageSignature);
                    pair3 = null;
                }
                if (pair3 != null) {
                    HMSLog.i("HMSPackageManager", "signature V2 check success");
                    return pair3;
                }
            }
            return null;
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("getHmsPackageName query hms action failed. "), "HMSPackageManager");
            return null;
        }
    }

    public boolean hmsVerHigherThan(int i10) {
        if (this.f23041e >= i10 || !l()) {
            return true;
        }
        int packageVersionCode = this.f23038b.getPackageVersionCode(getHMSPackageName());
        this.f23041e = packageVersionCode;
        return packageVersionCode >= i10;
    }

    public final Pair<String, String> i() {
        ArrayList<PackagePriorityInfo> arrayList;
        PackageManagerHelper packageManagerHelper = this.f23038b;
        Pair<String, String> pairH = h();
        if (pairH != null) {
            HMSLog.i("HMSPackageManager", "aidlService pkgName: " + ((String) pairH.first));
            this.f23044h = "com.huawei.hms.core.aidlservice";
            return pairH;
        }
        try {
            List<ResolveInfo> listQueryIntentServices = this.f23037a.getPackageManager().queryIntentServices(new Intent(PackageConstants.GENERAL_SERVICES_ACTION), 128);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                HMSLog.e("HMSPackageManager", "query aglite action, resolveInfoList is null or empty");
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    String str = resolveInfo.serviceInfo.applicationInfo.packageName;
                    long packageFirstInstallTime = packageManagerHelper.getPackageFirstInstallTime(str);
                    Bundle bundle = resolveInfo.serviceInfo.metaData;
                    if (bundle == null) {
                        HMSLog.e("HMSPackageManager", "package " + str + " get metaData is null");
                    } else {
                        String strB = b(bundle, "hms_app_checker_config");
                        String strC = c(strB);
                        if (TextUtils.isEmpty(strC)) {
                            HMSLog.i("HMSPackageManager", "get priority fail. hmsCheckerCfg: " + strB);
                        } else {
                            String strB2 = b(bundle, "hms_app_signer_v2");
                            if (TextUtils.isEmpty(strB2)) {
                                HMSLog.i("HMSPackageManager", "get signerV2 fail.");
                            } else {
                                String strB3 = b(bundle, "hms_app_cert_chain");
                                if (TextUtils.isEmpty(strB3)) {
                                    HMSLog.i("HMSPackageManager", "get certChain fail.");
                                } else {
                                    StringBuilder sbM = l.m("add: ", str, ", ", strB, ", ");
                                    sbM.append(packageFirstInstallTime);
                                    HMSLog.i("HMSPackageManager", sbM.toString());
                                    arrayList.add(new PackagePriorityInfo(str, strB, strB2, strB3, strC, packageFirstInstallTime));
                                }
                            }
                        }
                    }
                }
                Collections.sort(arrayList);
            }
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("query aglite action failed. "), "HMSPackageManager");
        }
        if (arrayList == null) {
            HMSLog.e("HMSPackageManager", "PackagePriorityInfo list is null");
            return null;
        }
        for (PackagePriorityInfo packagePriorityInfo : arrayList) {
            String str2 = packagePriorityInfo.f23050a;
            String packageSignature = packageManagerHelper.getPackageSignature(str2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(ContainerUtils.FIELD_DELIMITER);
            sb2.append(packageSignature);
            sb2.append(ContainerUtils.FIELD_DELIMITER);
            String str3 = packagePriorityInfo.f23051b;
            sb2.append(str3);
            if (d(sb2.toString(), packagePriorityInfo.f23052c, packagePriorityInfo.f23053d)) {
                StringBuilder sbM2 = l.m("result: ", str2, ", ", str3, ", ");
                sbM2.append(packagePriorityInfo.f23055f);
                HMSLog.i("HMSPackageManager", sbM2.toString());
                this.f23044h = PackageConstants.GENERAL_SERVICES_ACTION;
                String strC2 = c(str3);
                if (!TextUtils.isEmpty(strC2)) {
                    strC2.substring(9);
                }
                return new Pair<>(str2, packageSignature);
            }
        }
        return null;
    }

    public boolean isApkNeedUpdate(int i10) {
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", target version requirements: " + i10);
        return hmsVersionCode < i10;
    }

    public boolean isApkUpdateNecessary(int i10) {
        if (isUpdateHmsForThirdPartyDevice()) {
            return true;
        }
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", minimum version requirements: " + i10);
        return l() && hmsVersionCode < i10;
    }

    public boolean isUpdateHmsForThirdPartyDevice() {
        return "com.huawei.hwid".equals(this.f23042f) && AgHmsUpdateState.getInstance().isUpdateHms();
    }

    public boolean isUseOldCertificate() {
        return this.f23048l;
    }

    public final void j() {
        Object obj = f23034p;
        synchronized (obj) {
            Pair<String, String> pairH = h();
            if (pairH == null) {
                HMSLog.e("HMSPackageManager", "<initHmsPackageInfo> Failed to find HMS apk");
                synchronized (obj) {
                    this.f23039c = null;
                    this.f23040d = null;
                    this.f23041e = 0;
                }
                return;
            }
            String str = (String) pairH.first;
            this.f23039c = str;
            this.f23040d = (String) pairH.second;
            this.f23041e = this.f23038b.getPackageVersionCode(str);
            HMSLog.i("HMSPackageManager", "<initHmsPackageInfo> Succeed to find HMS apk: " + this.f23039c + " version: " + this.f23041e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x0005, B:6:0x000b, B:7:0x001e, B:11:0x0023, B:13:0x003c, B:15:0x004f, B:19:0x005b, B:21:0x0069, B:23:0x0071, B:25:0x0077, B:27:0x007f, B:30:0x008d, B:31:0x00aa, B:29:0x0084, B:18:0x0054), top: B:35:0x0005 }] */
    public final void k() {
        String str;
        synchronized (f23034p) {
            try {
                Pair<String, String> pairI = i();
                if (pairI == null) {
                    HMSLog.e("HMSPackageManager", "<initHmsPackageInfoForMultiService> Failed to find HMS apk");
                    g();
                    AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
                    return;
                }
                this.f23042f = (String) pairI.first;
                this.f23043g = (String) pairI.second;
                PackageManagerHelper packageManagerHelper = this.f23038b;
                HMSLog.i("HMSPackageManager", "Enter getAvailableHMSPackageNameForMultiService.");
                String str2 = this.f23042f;
                if (str2 != null) {
                    e(str2);
                    if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f23038b.getPackageStates(this.f23042f)) || (str = this.f23042f) == null) {
                        HMSLog.i("HMSPackageManager", " return default packageName: com.huawei.hwid");
                        str = "com.huawei.hwid";
                    }
                } else {
                    HMSLog.i("HMSPackageManager", " return default packageName: com.huawei.hwid");
                    str = "com.huawei.hwid";
                }
                this.f23045i = packageManagerHelper.getPackageVersionCode(str);
                String str3 = this.f23042f;
                if (SystemUtils.isHuawei() || SystemUtils.isSystemApp(this.f23037a, str3) || Build.VERSION.SDK_INT < 28 || !"com.huawei.hwid".equals(str3) || this.f23049m == 3) {
                    AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
                }
                HMSLog.i("HMSPackageManager", "<initHmsPackageInfoForMultiService> Succeed to find HMS apk: " + this.f23042f + " version: " + this.f23045i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean l() {
        Bundle bundle;
        PackageManager packageManager = this.f23037a.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
            return true;
        }
        try {
            if (TextUtils.isEmpty(this.f23044h) || (!this.f23044h.equals(PackageConstants.GENERAL_SERVICES_ACTION) && !this.f23044h.equals(PackageConstants.INTERNAL_SERVICES_ACTION))) {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(getHMSPackageName(), 128).applicationInfo;
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.kit.api_level:hmscore") && (getHmsVersionCode() >= 50000000 || getHmsVersionCode() <= 19999999)) {
                    HMSLog.i("HMSPackageManager", "MinApkVersion is disabled.");
                    return false;
                }
                return true;
            }
            HMSLog.i("HMSPackageManager", "action = " + this.f23044h + " exist");
            return false;
        } catch (AndroidException unused) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
        } catch (RuntimeException e10) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.", e10);
        }
    }

    public void refresh() {
        if (TextUtils.isEmpty(this.f23039c) || TextUtils.isEmpty(this.f23040d)) {
            j();
        }
        e(this.f23039c);
    }

    public void refreshForMultiService() {
        if (TextUtils.isEmpty(this.f23042f) || TextUtils.isEmpty(this.f23043g)) {
            k();
        }
        e(this.f23042f);
    }

    public void resetMultiServiceState() {
        g();
    }

    public void setUseOldCertificate(boolean z10) {
        this.f23048l = z10;
    }
}
