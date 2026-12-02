package com.huawei.location.tiles.store;

import android.text.TextUtils;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.ExecutorUtil;
import com.huawei.location.lite.common.util.GsonUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class dC {
    private static double E5;
    private static final String FB;
    private static final String LW;
    private static final String Vw;
    private static double d2;
    private static String dC;
    public static final String yn;
    private com.huawei.location.tiles.store.Vw Ot;
    private com.huawei.location.tiles.store.yn oc;
    private int zp = 25;
    private int ut = 30;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class FB extends TypeToken<com.huawei.location.tiles.store.Vw> {
        FB(dC dCVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class LW implements Runnable {
        final /* synthetic */ String yn;

        LW(String str) {
            this.yn = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("SDM-TileStoreManager-" + hashCode());
            dC.yn(dC.this, this.yn);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class Vw implements Runnable {
        final /* synthetic */ String FB;
        final /* synthetic */ String LW;
        final /* synthetic */ String Vw;
        final /* synthetic */ String yn;

        Vw(dC dCVar, String str, String str2, String str3, String str4) {
            this.yn = str;
            this.Vw = str2;
            this.FB = str3;
            this.LW = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("SDM-TileStoreManager-" + hashCode());
            if (com.huawei.location.activity.model.Vw.yn(this.yn, this.Vw, this.FB, this.LW)) {
                return;
            }
            com.huawei.location.tiles.utils.FB.FB();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class yn implements Runnable {
        yn() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("SDM-TileStoreManager-" + hashCode());
            dC.yn(dC.this);
            dC.Vw(dC.this);
        }
    }

    static {
        String str;
        try {
            str = ContextUtil.getContext().getCacheDir().getCanonicalPath() + File.separator;
        } catch (IOException unused) {
            LogLocation.e("FileUtils", "Failed to obtain the store dir path.");
            str = null;
        }
        yn = str;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("CityAdmin");
        String str2 = File.separator;
        sb.append(str2);
        Vw = sb.toString();
        FB = str + "CityInfo" + str2;
        LW = str + "TileList" + str2;
        E5 = 0.0d;
        d2 = 0.0d;
    }

    public dC(int i, int i2) {
        Vw(i);
        yn(i2);
    }

    private void Vw(int i) {
        if (i > 0) {
            this.zp = i;
        } else {
            LogLocation.i("TileStoreManager", "tileDailyMaxNum is Invalid.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Vw(dC dCVar) {
        String str;
        String str2;
        synchronized (dCVar) {
            com.huawei.location.tiles.store.yn ynVar = dCVar.oc;
            if (ynVar != null) {
                String yn2 = ynVar.yn();
                String FB2 = dCVar.oc.FB();
                String Vw2 = dCVar.oc.Vw();
                String str3 = Vw;
                String yn3 = com.huawei.location.tiles.utils.yn.yn(str3, yn2);
                if (!TextUtils.isEmpty(yn3) && !TextUtils.isEmpty(Vw2)) {
                    File file = new File(yn3);
                    if (file.exists()) {
                        String yn4 = com.huawei.location.tiles.utils.LW.yn(yn3, FB2);
                        if (!TextUtils.isEmpty(yn4) && yn4.equals(Vw2)) {
                            str = "TileStoreManager";
                            str2 = "The file is the latest version.";
                            LogLocation.d(str, str2);
                        } else if (file.getParentFile().delete()) {
                            LogLocation.e("TileStoreManager", "Failed to delete the file.");
                        }
                    }
                    if (com.huawei.location.activity.model.Vw.yn(yn3, yn2, FB2, Vw2) && !com.huawei.location.tiles.utils.yn.yn(yn3, str3, file.getName().replace(".zip", ""))) {
                        LogLocation.e("TileStoreManager", "Failed to unzip the adminJson file.");
                    }
                }
                str = "TileStoreManager";
                str2 = "The adminJson file data is abnormal.";
                LogLocation.d(str, str2);
            }
        }
    }

    private synchronized void Vw(String str) {
        LogLocation.i("TileStoreManager", "get cityInfo form cloud");
        ExecutorUtil.getInstance().execute(new LW(str));
    }

    private com.huawei.location.tiles.store.FB yn(String str, List<com.huawei.location.tiles.store.FB> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            for (com.huawei.location.tiles.store.FB fb : list) {
                if (fb != null) {
                    String yn2 = fb.yn();
                    if (TextUtils.isEmpty(yn2)) {
                        continue;
                    } else {
                        if (yn2.endsWith(str + ".zip")) {
                            return fb;
                        }
                    }
                }
            }
        }
        return null;
    }

    private com.huawei.location.tiles.store.Vw yn(String str) {
        String str2;
        File file = new File(FB + str);
        if (!file.exists() || System.currentTimeMillis() - file.lastModified() >= 604800000) {
            return null;
        }
        try {
            return (com.huawei.location.tiles.store.Vw) GsonUtil.getInstance().fromJson(com.huawei.location.tiles.utils.yn.Vw(file.getCanonicalPath()), new FB(this).getType());
        } catch (JsonSyntaxException unused) {
            str2 = "json syntax error";
            LogLocation.e("TileStoreManager", str2);
            return null;
        } catch (IOException unused2) {
            str2 = "Invalid file path";
            LogLocation.e("TileStoreManager", str2);
            return null;
        }
    }

    private void yn(int i) {
        if (i > 0) {
            this.ut = i;
        } else {
            LogLocation.i("TileStoreManager", "storeFileMaxNum is Invalid.");
        }
    }

    static void yn(dC dCVar) {
        String str;
        String str2;
        synchronized (dCVar) {
            if (dCVar.oc == null) {
                String Vw2 = com.huawei.location.activity.model.Vw.Vw("CITYADMIN-WKT");
                if (TextUtils.isEmpty(Vw2)) {
                    LogLocation.d("TileStoreManager", "get adminJson from cloud is fail");
                } else {
                    try {
                        List list = (List) GsonUtil.getInstance().fromJson(Vw2, new d2(dCVar).getType());
                        if (list != null && list.size() != 0) {
                            com.huawei.location.tiles.store.yn ynVar = (com.huawei.location.tiles.store.yn) list.get(0);
                            if (ynVar == null) {
                                str = "TileStoreManager";
                                str2 = "tempAdminJson is null";
                                LogLocation.d(str, str2);
                            } else {
                                dCVar.oc = ynVar;
                                com.huawei.location.tiles.utils.yn.yn(GsonUtil.getInstance().toJson(dCVar.oc), new File(yn + "CityAdminJson"));
                            }
                        }
                        str = "TileStoreManager";
                        str2 = "adminJsonList is null";
                        LogLocation.d(str, str2);
                    } catch (JsonSyntaxException unused) {
                        LogLocation.e("TileStoreManager", "json syntax error");
                    }
                }
            }
        }
    }

    private void yn(String str, String str2, String str3, String str4) {
        if (com.huawei.location.tiles.utils.FB.Vw() >= this.zp) {
            LogLocation.i("TileStoreManager", "The maximum number of downloads per day is exceeded.");
            return;
        }
        com.huawei.location.tiles.utils.FB.yn();
        com.huawei.location.tiles.utils.yn.yn(LW, this.ut);
        ExecutorUtil.getInstance().execute(new Vw(this, str, str2, str3, str4));
    }

    public com.huawei.location.tiles.store.LW FB(String str) {
        if (TextUtils.isEmpty(yn)) {
            LogLocation.i("TileStoreManager", "store dir is empty");
            return new com.huawei.location.tiles.store.LW(3, null);
        }
        if (TextUtils.isEmpty(dC)) {
            LogLocation.i("TileStoreManager", "Failed to get tile,currCityCode is empty");
            return new com.huawei.location.tiles.store.LW(3, null);
        }
        if (this.Ot == null) {
            this.Ot = yn(dC);
        }
        com.huawei.location.tiles.store.Vw vw = this.Ot;
        if (vw == null) {
            LogLocation.i("TileStoreManager", "Failed to get tile,cityInfo cache is null");
            Vw(dC);
            return new com.huawei.location.tiles.store.LW(2, null);
        }
        com.huawei.location.tiles.store.FB yn2 = yn(str, vw.Vw());
        if (yn2 == null) {
            LogLocation.d("TileStoreManager", "current location does not have tile info");
            return new com.huawei.location.tiles.store.LW(3, null);
        }
        String yn3 = yn2.yn();
        String yn4 = com.huawei.location.tiles.utils.yn.yn(LW, yn3);
        String FB2 = yn2.FB();
        String Vw2 = yn2.Vw();
        if (TextUtils.isEmpty(yn4)) {
            LogLocation.d("TileStoreManager", "get filePath from downloadUrl error");
            return new com.huawei.location.tiles.store.LW(3, null);
        }
        File file = new File(yn4);
        if (!file.exists()) {
            LogLocation.i("TileStoreManager", "tile zip file does not exist");
            yn(yn4, yn3, FB2, Vw2);
            return new com.huawei.location.tiles.store.LW(2, null);
        }
        String yn5 = com.huawei.location.tiles.utils.LW.yn(yn4, FB2);
        if (!TextUtils.isEmpty(yn5) && yn5.equals(Vw2)) {
            LogLocation.i("TileStoreManager", "get tilePath success from the tileStore.");
            return new com.huawei.location.tiles.store.LW(1, yn4);
        }
        LogLocation.i("TileStoreManager", "The signature information is incorrect.");
        if (file.delete()) {
            LogLocation.e("TileStoreManager", "Failed to delete the file.");
        }
        yn(yn4, yn3, FB2, Vw2);
        return new com.huawei.location.tiles.store.LW(2, null);
    }

    public com.huawei.location.tiles.utils.d2 yn() {
        return new com.huawei.location.tiles.utils.d2(d2, E5);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean Vw() {
        boolean yn2;
        StringBuilder sb;
        com.huawei.location.tiles.store.yn ynVar;
        String str;
        if (this.oc == null) {
            String str2 = yn + "CityAdminJson";
            File file = new File(str2);
            if (file.exists()) {
                if (System.currentTimeMillis() - file.lastModified() <= 604800000) {
                    String Vw2 = com.huawei.location.tiles.utils.yn.Vw(str2);
                    if (!TextUtils.isEmpty(Vw2)) {
                        try {
                            ynVar = (com.huawei.location.tiles.store.yn) GsonUtil.getInstance().fromJson(Vw2, com.huawei.location.tiles.store.yn.class);
                        } catch (JsonSyntaxException unused) {
                            str = "json syntax error";
                        }
                        this.oc = ynVar;
                        yn2 = ynVar == null;
                        sb = new StringBuilder("hasAdminJson is: ");
                    }
                } else if (file.delete()) {
                    str = "Failed to delete old adminJson file.";
                    LogLocation.e("TileStoreManager", str);
                }
            }
            ynVar = null;
            this.oc = ynVar;
            if (ynVar == null) {
            }
            sb = new StringBuilder("hasAdminJson is: ");
        } else {
            yn2 = com.huawei.location.tiles.utils.yn.yn(yn + "CityAdminJson", 604800000L);
            sb = new StringBuilder("adminJson is exist, checking local files are expired: ");
        }
        sb.append(yn2);
        LogLocation.i("TileStoreManager", sb.toString());
        if (!yn2) {
            LogLocation.i("TileStoreManager", "set adminJson is null");
            this.oc = null;
            ExecutorUtil.getInstance().execute(new yn());
        }
        return yn2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069 A[Catch: JsonSyntaxException -> 0x006d, TRY_LEAVE, TryCatch #2 {JsonSyntaxException -> 0x006d, blocks: (B:13:0x0054, B:15:0x0069), top: B:12:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void yn(dC dCVar, String str) {
        List list;
        List list2;
        dCVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (true) {
            try {
                list = (List) GsonUtil.getInstance().fromJson(com.huawei.location.activity.model.Vw.Vw(str + "_" + i), new zp(dCVar).getType());
                if (list != null) {
                    try {
                        arrayList.addAll(list);
                    } catch (JsonSyntaxException unused) {
                        LogLocation.e("TileStoreManager", "json syntax error");
                        if (list == null) {
                            break;
                        } else {
                            break;
                        }
                        list2 = (List) GsonUtil.getInstance().fromJson(com.huawei.location.activity.model.Vw.Vw(str), new ut(dCVar).getType());
                        if (list2 != null) {
                        }
                        if (arrayList.size() <= 0) {
                        }
                    }
                }
            } catch (JsonSyntaxException unused2) {
                list = null;
            }
            if (list == null || list.size() < 59) {
                break;
            } else {
                i++;
            }
        }
        try {
            list2 = (List) GsonUtil.getInstance().fromJson(com.huawei.location.activity.model.Vw.Vw(str), new ut(dCVar).getType());
            if (list2 != null) {
                arrayList.addAll(list2);
            }
        } catch (JsonSyntaxException unused3) {
            LogLocation.e("TileStoreManager", "json syntax error");
        }
        if (arrayList.size() <= 0) {
            dCVar.Ot = new com.huawei.location.tiles.store.Vw(str, arrayList);
            String json = GsonUtil.getInstance().toJson(dCVar.Ot);
            File file = new File(FB + str);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            com.huawei.location.tiles.utils.yn.yn(json, file);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0122, code lost:
    
        if (com.huawei.location.tiles.utils.yn.yn(com.huawei.location.tiles.store.dC.FB + r0, 604800000L) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0145, code lost:
    
        if (yn(java.lang.String.valueOf(com.huawei.location.activity.model.Vw.yn(r10, r12, 15)), r9.Ot.Vw()) == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0147, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012d, code lost:
    
        Vw(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012b, code lost:
    
        if (r3 == null) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean yn(double d, double d3) {
        com.huawei.location.tiles.store.yn ynVar;
        E5 = d;
        d2 = d3;
        boolean z = false;
        if (TextUtils.isEmpty(yn)) {
            LogLocation.i("TileStoreManager", "store dir is empty");
            return false;
        }
        if (Vw() && (ynVar = this.oc) != null) {
            String yn2 = ynVar.yn();
            String str = Vw;
            String yn3 = com.huawei.location.tiles.utils.yn.yn(str, yn2);
            String FB2 = this.oc.FB();
            String Vw2 = this.oc.Vw();
            if (TextUtils.isEmpty(yn3)) {
                LogLocation.i("TileStoreManager", "The local compressed file path does not exist.");
            } else {
                File file = new File(yn3);
                String yn4 = com.huawei.location.tiles.utils.LW.yn(yn3, FB2);
                if (file.exists() && !TextUtils.isEmpty(yn4) && yn4.equals(Vw2)) {
                    String replace = file.getName().replace(".zip", "");
                    if (new File(str + replace).exists() || com.huawei.location.tiles.utils.yn.yn(yn3, str, replace)) {
                        LogLocation.i("TileStoreManager", "The local cityAdmin file exists.");
                        com.huawei.location.tiles.store.yn ynVar2 = this.oc;
                        if (ynVar2 == null) {
                            LogLocation.i("TileStoreManager", "adminJson is null");
                            return false;
                        }
                        String yn5 = com.huawei.location.tiles.utils.yn.yn(str, ynVar2.yn());
                        if (TextUtils.isEmpty(yn5)) {
                            LogLocation.i("TileStoreManager", "Invalid zip file path.");
                            return false;
                        }
                        String yn6 = com.huawei.location.tiles.utils.yn.yn(str + new File(yn5).getName().replace(".zip", ""), d, d3);
                        if (TextUtils.isEmpty(yn6)) {
                            LogLocation.i("TileStoreManager", "The cityCode is not found.");
                            return false;
                        }
                        if (!Pattern.compile("[a-zA-Z0-9\\.\\-\\_]+").matcher(yn6).matches()) {
                            LogLocation.i("TileStoreManager", "The cityCode contains invalid characters.");
                            return false;
                        }
                        dC = yn6;
                        com.huawei.location.tiles.store.Vw vw = this.Ot;
                        if (vw == null || !yn6.equals(vw.yn())) {
                            com.huawei.location.tiles.store.Vw yn7 = yn(yn6);
                            this.Ot = yn7;
                        }
                        LogLocation.i("TileStoreManager", "check city Support is：" + z);
                        return z;
                    }
                    LogLocation.e("TileStoreManager", "Failed to unzip the file.");
                } else {
                    ExecutorUtil.getInstance().execute(new E5(this));
                }
            }
        }
        LogLocation.d("TileStoreManager", "do not have adminJson or adminFile");
        return false;
    }
}
