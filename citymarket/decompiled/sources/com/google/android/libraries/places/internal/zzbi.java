package com.google.android.libraries.places.internal;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class zzbi {
    public static final /* synthetic */ int zza = 0;
    private static final long zzb = TimeUnit.MINUTES.toMicros(1);
    private final zzas zzc;
    private final Context zzd;

    zzbi(Context context, zzas zzasVar) {
        this.zzd = context;
        this.zzc = zzasVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (r10.contains("_optout") == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzhs zza(String str) {
        boolean z10;
        WifiManager wifiManager = (WifiManager) this.zzd.getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return zzhs.zzm();
        }
        List<ScanResult> scanResults = wifiManager.getScanResults();
        if (scanResults == null || scanResults.isEmpty()) {
            return zzhs.zzm();
        }
        zzhs zzp = zzhs.zzp(zzid.zza(new Comparator() { // from class: com.google.android.libraries.places.internal.zzbh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i10 = zzbi.zza;
                return ((ScanResult) obj2).level - ((ScanResult) obj).level;
            }
        }), scanResults);
        ArrayList arrayList = new ArrayList();
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        int size = zzp.size();
        for (int i10 = 0; i10 < size; i10++) {
            ScanResult scanResult = (ScanResult) zzp.get(i10);
            if (scanResult != null && !TextUtils.isEmpty(scanResult.SSID)) {
                long zza2 = (this.zzc.zza() * 1000) - scanResult.timestamp;
                long j10 = zzb;
                String str2 = scanResult.SSID;
                if (str2 == null) {
                    throw new IllegalArgumentException("Null SSID.");
                }
                if (str2.indexOf(95) >= 0) {
                    String lowerCase = str2.toLowerCase(Locale.ENGLISH);
                    z10 = true;
                    if (!lowerCase.contains("_nomap")) {
                    }
                    if (zza2 <= j10 && !z10) {
                        arrayList.add(new zzbg(connectionInfo, scanResult));
                    }
                }
                z10 = false;
                if (zza2 <= j10) {
                    arrayList.add(new zzbg(connectionInfo, scanResult));
                }
            }
        }
        return zzhs.zzk(arrayList);
    }
}
