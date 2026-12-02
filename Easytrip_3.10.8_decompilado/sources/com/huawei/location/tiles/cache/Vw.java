package com.huawei.location.tiles.cache;

import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.tiles.store.LW;
import com.huawei.location.tiles.store.dC;
import com.huawei.location.tiles.utils.d2;
import com.huawei.location.tiles.utils.zp;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class Vw {
    private static final String yn;
    private int FB;
    private int LW;
    private dC Vw;

    static {
        String str;
        try {
            str = ContextUtil.getContext().getCacheDir().getCanonicalPath() + File.separator + "tileFile";
        } catch (IOException unused) {
            LogLocation.e("TileCacheManager", "failed to get tile cache file path");
            str = "";
        }
        yn = str;
    }

    public Vw(int i, int i2) {
        this.FB = i;
        this.LW = i2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:1|(1:3)|4|(1:6)(3:77|(2:79|(1:94)(3:81|(2:83|84)(2:86|(2:90|91))|85))|95)|(2:8|(2:10|11)(2:13|(2:15|16)(5:17|(3:21|(3:(2:27|28)|29|22)|32)|33|(1:35)|36)))|37|(2:39|(10:41|(1:43)(2:70|(1:72)(2:73|(1:75)))|44|45|46|47|(1:49)|51|52|53))|76|44|45|46|47|(0)|51|52|53|(2:(0)|(1:58))) */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01aa, code lost:
    
        com.huawei.location.lite.common.log.LogLocation.e("FileUtils", "getByteFrom IOException");
        r0 = new byte[0];
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0195 A[Catch: all -> 0x019b, TRY_LEAVE, TryCatch #2 {all -> 0x019b, blocks: (B:47:0x0189, B:49:0x0195), top: B:46:0x0189, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] yn(long j) {
        String str;
        byte[] bArr;
        FileInputStream fileInputStream;
        LogLocation.d("TileCacheManager", "tileId: " + j);
        if (this.Vw == null) {
            this.Vw = new dC(this.FB, this.LW);
        }
        LogLocation.i("TileCacheManager", "Get files from the TileCache");
        long currentTimeMillis = System.currentTimeMillis();
        File[] listFiles = new File(yn).listFiles();
        if (listFiles == null) {
            str = null;
        } else {
            str = null;
            for (File file : listFiles) {
                if (file.isDirectory()) {
                    break;
                }
                String name = file.getName();
                if (name.equals(String.valueOf(j))) {
                    str = yn + File.separator + name;
                } else if (currentTimeMillis - file.lastModified() > 2592000000L && !file.delete()) {
                    LogLocation.d("TileCacheManager", "file delete fail");
                }
            }
        }
        if (str == null) {
            LogLocation.i("TileCacheManager", "Get files from the StoreCache");
            LW FB = this.Vw.FB(String.valueOf(j));
            if (FB.yn() == 2) {
                LogLocation.i("TileCacheManager", "tile downloading.");
                return null;
            }
            if (FB.yn() == 3) {
                LogLocation.i("TileCacheManager", "tile not exists.");
                return new byte[0];
            }
            String Vw = FB.Vw();
            File[] listFiles2 = new File(yn).listFiles();
            if (listFiles2 != null && listFiles2.length >= 4) {
                Arrays.sort(listFiles2, new yn(this));
                for (int i = 0; i < listFiles2.length; i++) {
                    if (i >= 3 && !listFiles2[i].delete()) {
                        LogLocation.d("TileCacheManager", "file delete fail");
                    }
                }
            }
            String str2 = yn + File.separator;
            if (!com.huawei.location.tiles.utils.yn.yn(Vw, str2, String.valueOf(j))) {
                LogLocation.e("TileCacheManager", "Failed to unzip the file.");
            }
            str = str2 + j;
        }
        d2 yn2 = this.Vw.yn();
        double d = yn2.yn;
        try {
            if (d != 0.0d) {
                double d2 = yn2.Vw;
                if (d2 != 0.0d) {
                    if (j != com.huawei.location.activity.model.Vw.yn(d2, d, 15)) {
                        LogLocation.d("TileCacheManager", "no preloading is required.");
                    } else {
                        Long[] yn3 = new zp(Long.valueOf(j), yn2).yn();
                        dC dCVar = this.Vw;
                        dCVar.getClass();
                        if (yn3.length <= 0) {
                            LogLocation.i("TileStoreManager", "tileIdList is empty");
                        } else {
                            LogLocation.i("TileStoreManager", "start preDownload Tile Zip File");
                            for (Long l : yn3) {
                                dCVar.FB(String.valueOf(l.longValue()));
                            }
                        }
                    }
                    fileInputStream = new FileInputStream(new File(str));
                    bArr = new byte[fileInputStream.available()];
                    if (fileInputStream.read(bArr) == 0) {
                        bArr = new byte[0];
                    }
                    fileInputStream.close();
                    LogLocation.i("TileCacheManager", "get tile byte length is: " + bArr.length);
                    return bArr;
                }
            }
            bArr = new byte[fileInputStream.available()];
            if (fileInputStream.read(bArr) == 0) {
            }
            fileInputStream.close();
            LogLocation.i("TileCacheManager", "get tile byte length is: " + bArr.length);
            return bArr;
        } finally {
        }
        LogLocation.d("TileCacheManager", "lat lon is null");
        fileInputStream = new FileInputStream(new File(str));
    }
}
