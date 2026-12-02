package com.huawei.location.lite.common.log;

import android.os.Bundle;
import com.huawei.location.lite.common.plug.PluginManager;
import com.huawei.location.lite.common.plug.PluginReqMessage;
import com.huawei.location.lite.common.report.HiAnalyticsConstant;
import com.huawei.location.lite.common.report.ReportBuilder;
import com.huawei.location.lite.common.report.Tracker;
import com.huawei.location.lite.common.util.CollectionsUtils;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.location.lite.common.util.SDKComponentType;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class LW {
    private static int FB;
    private static final byte[] yn = new byte[0];
    private static byte[] Vw = new byte[2048];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String yn(List<String> list) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        if (CollectionsUtils.isEmpty(list)) {
            stringBuffer.append("|\r\n");
        } else {
            for (int i = 0; i < list.size(); i++) {
                if (i != list.size() - 1) {
                    stringBuffer.append("|");
                    str = list.get(i);
                } else {
                    str = "\r\n";
                }
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void yn(String str, byte[] bArr) {
        if (bArr.length + FB + 1 > 2048) {
            ReportBuilder reportBuilder = new ReportBuilder();
            reportBuilder.setTag(str);
            String str2 = "";
            int i = FB;
            if (i > 0) {
                try {
                    byte[] bArr2 = Vw;
                    int i2 = i + 1;
                    if (i2 > 2048) {
                        i2 = 2048;
                    }
                    str2 = new String(bArr2, 0, i2, "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                    LogLocation.w("LogCache", "toString() UnsupportedEncodingException");
                }
            }
            reportBuilder.setErrorMessage(str2);
            if (SDKComponentType.getComponentType() == 200) {
                PluginReqMessage pluginReqMessage = new PluginReqMessage();
                pluginReqMessage.setData(GsonUtil.getInstance().toJson(reportBuilder));
                Bundle bundle = new Bundle();
                bundle.putString("report_type", "event");
                pluginReqMessage.setExtraData(bundle);
                PluginManager.getInstance().startFunction(102, "report", pluginReqMessage, null);
            } else {
                Tracker.getInstance().onEvent(1, HiAnalyticsConstant.LOCATION_LOG_EVENT, reportBuilder.build());
            }
            synchronized (yn) {
                Vw = new byte[2048];
                FB = 0;
            }
        }
        synchronized (yn) {
            for (byte b : bArr) {
                int i3 = FB;
                if (i3 >= 0 && i3 < 2048) {
                    Vw[i3] = b;
                    FB = i3 + 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] yn(String str, String str2) {
        byte[] bArr = new byte[0];
        try {
            return (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date()) + "|" + str + "|" + str2 + "\r\n").getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            LogLocation.w("LogCache", "putStr() UnsupportedEncodingException");
            return bArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] yn(String str, List<String> list) {
        String stringBuffer;
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date());
        byte[] bArr = new byte[0];
        try {
            if (CollectionsUtils.isEmpty(list)) {
                stringBuffer = format + "|" + str + "\r\n";
            } else {
                StringBuffer stringBuffer2 = new StringBuffer(format);
                for (int i = 0; i < list.size(); i++) {
                    if (i != list.size() - 1) {
                        stringBuffer2.append("|");
                        stringBuffer2.append(list.get(i));
                    } else {
                        stringBuffer2.append('\r');
                        stringBuffer2.append('\n');
                    }
                }
                stringBuffer = stringBuffer2.toString();
            }
            return stringBuffer.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            LogLocation.w("LogCache", "putStr() UnsupportedEncodingException");
            return bArr;
        }
    }
}
