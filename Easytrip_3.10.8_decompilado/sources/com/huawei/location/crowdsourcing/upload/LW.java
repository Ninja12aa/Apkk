package com.huawei.location.crowdsourcing.upload;

import com.huawei.location.crowdsourcing.upload.entity.FB;
import com.huawei.location.lite.common.log.LogLocation;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes5.dex */
public class LW {
    private void yn(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, long j, byte[] bArr) throws IOException {
        int read = fileInputStream.read(bArr, 0, (int) j);
        if (read != -1) {
            bufferedOutputStream.write(bArr, 0, read);
        }
    }

    private boolean yn(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!yn(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9 A[LOOP:2: B:44:0x00c3->B:46:0x00c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7 A[LOOP:0: B:2:0x0005->B:50:0x00e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean yn(List<FB.yn> list, String str, FileInputStream fileInputStream) {
        String str2;
        com.huawei.location.crowdsourcing.upload.http.LW Vw;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        boolean z = false;
        int i = 0;
        while (i < list.size()) {
            FB.yn ynVar = list.get(i);
            String str3 = str + String.format(Locale.ENGLISH, ".%02d", Integer.valueOf(i));
            byte[] bArr = new byte[8192];
            try {
                BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(str3));
                try {
                    long j = ynVar.Vw;
                    long j2 = 8192;
                    if (j > j2) {
                        long j3 = j / j2;
                        long j4 = j % j2;
                        int i2 = 0;
                        while (i2 < j3) {
                            long j5 = j2;
                            bufferedOutputStream = bufferedOutputStream3;
                            try {
                                yn(fileInputStream, bufferedOutputStream3, j5, bArr);
                                i2++;
                                j2 = j5;
                                bufferedOutputStream3 = bufferedOutputStream;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    throw th;
                                    break;
                                } finally {
                                    break;
                                }
                            }
                        }
                        bufferedOutputStream2 = bufferedOutputStream3;
                        if (j4 > 0) {
                            yn(fileInputStream, bufferedOutputStream2, j4, bArr);
                        }
                    } else {
                        bufferedOutputStream2 = bufferedOutputStream3;
                        yn(fileInputStream, bufferedOutputStream2, j, bArr);
                    }
                    bufferedOutputStream2.flush();
                    bufferedOutputStream2.close();
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream = bufferedOutputStream3;
                }
            } catch (FileNotFoundException unused) {
                str2 = "FileNotFoundException";
                LogLocation.e("UploadFile", str2);
                Vw = new com.huawei.location.crowdsourcing.upload.http.LW(ynVar.yn).Vw(str3);
                while (r5.hasNext()) {
                }
                if (Vw.yn(com.huawei.location.crowdsourcing.upload.http.yn.class) == null) {
                }
            } catch (IOException unused2) {
                str2 = "IOException";
                LogLocation.e("UploadFile", str2);
                Vw = new com.huawei.location.crowdsourcing.upload.http.LW(ynVar.yn).Vw(str3);
                while (r5.hasNext()) {
                }
                if (Vw.yn(com.huawei.location.crowdsourcing.upload.http.yn.class) == null) {
                }
            }
            Vw = new com.huawei.location.crowdsourcing.upload.http.LW(ynVar.yn).Vw(str3);
            for (Map.Entry<String, String> entry : ynVar.FB.entrySet()) {
                Vw.yn(entry.getKey(), entry.getValue());
            }
            if (Vw.yn(com.huawei.location.crowdsourcing.upload.http.yn.class) == null) {
                return false;
            }
            i++;
            z = true;
        }
        return z;
    }

    public boolean yn(List<FB.yn> list, String str) {
        File file = new File(str);
        String name = file.getName();
        StringBuilder sb = new StringBuilder();
        sb.append(file.getParent());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("split");
        File file2 = new File(sb.toString());
        yn(file2);
        boolean z = false;
        if (!file2.mkdir()) {
            LogLocation.e("UploadFile", "make split dir failed");
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                z = yn(list, file2.getCanonicalPath() + str2 + name, fileInputStream);
                fileInputStream.close();
            } finally {
            }
        } catch (IOException unused) {
            LogLocation.i("UploadFile", "IOException:....fileinputstream.");
        }
        yn(file2);
        return z;
    }
}
