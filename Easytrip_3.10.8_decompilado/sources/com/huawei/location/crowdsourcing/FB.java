package com.huawei.location.crowdsourcing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.location.crowdsourcing.Config;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.secure.android.common.encrypt.aes.AesGcm;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.intent.SafeIntent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class FB implements com.huawei.location.crowdsourcing.common.yn {
    private static int yn;
    private byte[] E5;
    private final LW FB;
    private int LW;
    private final Vw Vw;
    private C0106FB d2;
    private final File dC;

    /* renamed from: com.huawei.location.crowdsourcing.FB$FB, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private class C0106FB extends BroadcastReceiver {
        private C0106FB() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SafeIntent safeIntent = new SafeIntent(intent);
            String action = safeIntent.getAction();
            if (action == null) {
                LogLocation.e("Recorder", "get null action");
                return;
            }
            if (!action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                LogLocation.e("Recorder", "receive unknown action,action:" + action);
                return;
            }
            LogLocation.i("Recorder", "onReceive action=" + action);
            NetworkInfo networkInfo = (NetworkInfo) safeIntent.getParcelableExtra("networkInfo");
            if (networkInfo == null) {
                LogLocation.e("Recorder", "no EXTRA_NETWORK_INFO");
            } else if (networkInfo.isConnected() && networkInfo.getType() == 1) {
                FB.this.Vw.obtainMessage(0).sendToTarget();
            }
        }
    }

    /* loaded from: classes5.dex */
    private class Vw extends Handler {
        Vw(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 0) {
                FB.yn(FB.this);
                return;
            }
            LogLocation.e("Recorder", "unknown msg:" + message.what);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FB(Looper looper, String str) {
        this.Vw = new Vw(looper);
        this.FB = new LW(str);
        this.dC = new File(str + File.separator + "crowdsourcing_record");
    }

    private void LW() {
        if (!this.dC.exists()) {
            LogLocation.i("Recorder", "file not exists, not upload");
            return;
        }
        try {
            if (!this.FB.Vw(this.dC.getCanonicalPath())) {
                LogLocation.i("Recorder", "not upload file");
            } else if (this.dC.delete()) {
                LogLocation.i("Recorder", "upload file success and delete file success");
                this.LW = 0;
            } else {
                LogLocation.e("Recorder", "upload file success but delete file failed");
            }
        } catch (IOException unused) {
            LogLocation.e("Recorder", "get path failed");
        }
    }

    static void yn(FB fb) {
        fb.getClass();
        LogLocation.i("Recorder", "wifi connected, try upload");
        fb.LW();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean FB() {
        String str;
        String str2;
        File file = this.dC;
        if (file.exists()) {
            if (file.isFile()) {
                if (!file.canWrite()) {
                    str2 = "file can not write";
                    LogLocation.e("FileUtil", str2);
                    str = "regularize file failed";
                }
            } else if (!file.delete()) {
                str2 = "file delete failed";
                LogLocation.e("FileUtil", str2);
                str = "regularize file failed";
            }
            LogLocation.e("Recorder", str);
            return false;
        }
        if (!this.FB.Vw()) {
            str = "uploader init failed";
            LogLocation.e("Recorder", str);
            return false;
        }
        C0106FB c0106fb = new C0106FB();
        this.d2 = c0106fb;
        com.huawei.location.crowdsourcing.Vw.Vw().registerReceiver(c0106fb, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        LogLocation.i("Recorder", "wifi connect register success");
        return true;
    }

    public void Vw() {
        File file = this.dC;
        if (file == null || !file.delete()) {
            return;
        }
        LogLocation.w("Recorder", "clear file success");
        this.LW = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void yn(Location location, List<ScanResult> list, List<com.huawei.location.crowdsourcing.common.entity.yn> list2) {
        boolean z;
        Config config;
        String str;
        int i;
        Config config2;
        Config config3;
        String str2;
        com.huawei.location.crowdsourcing.record.yn ynVar = new com.huawei.location.crowdsourcing.record.yn();
        ynVar.yn(location);
        if (list != null) {
            ynVar.yn(list, com.huawei.location.crowdsourcing.Vw.Vw());
            z = true;
        } else {
            z = false;
        }
        if (list2 != null) {
            ynVar.yn(list2);
            z = true;
        }
        if (!z) {
            LogLocation.e("Recorder", "record not filled cell or wifi");
        }
        String json = GsonUtil.getInstance().toJson(ynVar);
        StringBuilder sb = new StringBuilder("generate record.w:");
        sb.append(list == null ? 0 : list.size());
        sb.append(" c:");
        sb.append(list2 == null ? 0 : list2.size());
        LogLocation.i("Recorder", sb.toString());
        if (yn == 0) {
            int length = json.getBytes(StandardCharsets.UTF_8).length;
            if (length == 0) {
                LogLocation.w("Recorder", "calcLocalNum first record bytes empty.");
                length = json.length();
            }
            if (length == 0) {
                str2 = "calcLocalNum first record empty.";
            } else {
                yn = length;
                if (this.dC.exists()) {
                    long length2 = this.dC.length();
                    if (length2 <= 0) {
                        str2 = "calcLocalNum file exist, but size is abnormal." + length2;
                    } else {
                        this.LW = ((int) (length2 / yn)) + 1;
                        config3 = Config.FB.yn;
                        if (length2 >= config3.dC()) {
                            this.LW += config3.h1();
                        }
                        LogLocation.i("Recorder", String.format(Locale.ENGLISH, "calcLocalNum file size:%d, one record size:%d, num:%d", Long.valueOf(length2), Integer.valueOf(yn), Integer.valueOf(this.LW)));
                    }
                } else {
                    LogLocation.i("Recorder", "calcLocalNum no file");
                }
            }
            LogLocation.e("Recorder", str2);
        }
        if (this.E5 == null) {
            byte[] hexStr2ByteArray = HexUtil.hexStr2ByteArray(Config.oc());
            this.E5 = hexStr2ByteArray;
            if (hexStr2ByteArray == null || hexStr2ByteArray.length == 0) {
                LogLocation.e("Recorder", "store get aes key error");
                i = this.LW;
                config2 = Config.FB.yn;
                if (i >= config2.h1()) {
                    LogLocation.d("Recorder", "not reach upload num");
                    return;
                } else {
                    LW();
                    return;
                }
            }
        }
        long length3 = this.dC.length();
        config = Config.FB.yn;
        if (length3 >= ((long) config.dC())) {
            LogLocation.e("Recorder", "local cache too big, can not write");
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.dC, true);
                try {
                    fileOutputStream.write(AesGcm.encrypt(json, this.E5).getBytes(StandardCharsets.UTF_8));
                    fileOutputStream.write(System.lineSeparator().getBytes(StandardCharsets.UTF_8));
                    this.LW++;
                    fileOutputStream.close();
                } finally {
                }
            } catch (FileNotFoundException unused) {
                str = "local cache open failed";
                LogLocation.e("Recorder", str);
                i = this.LW;
                config2 = Config.FB.yn;
                if (i >= config2.h1()) {
                }
            } catch (IOException unused2) {
                str = "local cache IO or close failed";
                LogLocation.e("Recorder", str);
                i = this.LW;
                config2 = Config.FB.yn;
                if (i >= config2.h1()) {
                }
            }
        }
        i = this.LW;
        config2 = Config.FB.yn;
        if (i >= config2.h1()) {
        }
    }

    @Override // com.huawei.location.crowdsourcing.common.yn
    public void yn() {
        LogLocation.w("Recorder", "Stop");
        C0106FB c0106fb = this.d2;
        if (c0106fb != null) {
            c0106fb.getClass();
            com.huawei.location.crowdsourcing.Vw.Vw().unregisterReceiver(c0106fb);
        }
        this.FB.getClass();
        LogLocation.w("Uploader", "Stop");
    }
}
