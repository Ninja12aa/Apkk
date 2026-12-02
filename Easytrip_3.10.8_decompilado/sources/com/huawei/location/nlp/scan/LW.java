package com.huawei.location.nlp.scan;

import android.net.wifi.ScanResult;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.CellIdentity;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthNr;
import android.text.TextUtils;
import android.util.Pair;
import androidx.work.WorkRequest;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.gms.common.util.GmsVersion;
import com.huawei.hms.locationSdk.b0$$ExternalSyntheticApiModelOutline0;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.ReflectionUtils;
import com.huawei.location.nlp.network.request.cell.CellSourceInfo;
import com.huawei.location.nlp.network.request.cell.CurrentCell;
import com.huawei.location.nlp.network.request.cell.HwCellInfo;
import com.huawei.location.nlp.network.request.cell.HwNeighborCellInfo;
import com.huawei.location.nlp.network.request.cell.NeighborCell;
import com.huawei.location.nlp.network.request.wifi.WifiInfo;
import com.huawei.location.sdm.Sdm$$ExternalSyntheticApiModelOutline0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class LW {
    private boolean FB;
    protected long Vw = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    protected com.huawei.location.nlp.api.Vw yn;

    public LW(com.huawei.location.nlp.api.Vw vw) {
        this.yn = vw;
        this.FB = Build.VERSION.SDK_INT >= 29 ? ReflectionUtils.isSupportClass("android.telephony.CellInfoNr") : false;
    }

    private void yn(long j, long j2, long j3, HwCellInfo hwCellInfo) {
        if (j3 <= 5000000000L) {
            return;
        }
        long boottime = hwCellInfo.getBoottime();
        if (Math.abs(j - boottime) <= 30000000000L && Math.abs(j2 - boottime) >= 30000000000L) {
            hwCellInfo.setBoottime(boottime + j3);
            LogLocation.i("ScanBase", "amendCellTimeStamp bootTime is " + hwCellInfo.getBoottime());
        }
    }

    private boolean yn(HwCellInfo hwCellInfo) {
        if (hwCellInfo.getMcc() < 1 || hwCellInfo.getMcc() >= Integer.MAX_VALUE) {
            LogLocation.w("ScanBase", "hwCellInfo is invalid, mcc error");
            return false;
        }
        if (hwCellInfo.getMnc() < 0 || hwCellInfo.getMnc() >= Integer.MAX_VALUE) {
            LogLocation.w("ScanBase", "hwCellInfo is invalid, mnc error");
            return false;
        }
        if (hwCellInfo.getRssi() >= -139 && hwCellInfo.getRssi() <= -1) {
            int rat = hwCellInfo.getRat();
            long cellId = hwCellInfo.getCellId();
            if (rat != 4 ? cellId < 1 || hwCellInfo.getCellId() >= 2147483647L : cellId < 1 || hwCellInfo.getCellId() >= Long.MAX_VALUE) {
                LogLocation.w("ScanBase", "hwCellInfo is invalid, cellId error");
                return false;
            }
            if (hwCellInfo.getRat() != 4 ? hwCellInfo.getLac() < 0 || hwCellInfo.getLac() > 65535 : hwCellInfo.getLac() < 0 || hwCellInfo.getLac() > 16777215) {
                LogLocation.w("ScanBase", "hwCellInfo is invalid, lac error");
                return false;
            }
            if (hwCellInfo.getChannelNumber() >= 1 && hwCellInfo.getChannelNumber() < Integer.MAX_VALUE) {
                return true;
            }
            LogLocation.w("ScanBase", "hwCellInfo is invalid, channelNumber error");
            return false;
        }
        LogLocation.w("ScanBase", "hwCellInfo is invalid, rssi error");
        return false;
    }

    public static boolean yn(List<WifiInfo> list, List<WifiInfo> list2) {
        if (list2 == null || list2.isEmpty() || list.isEmpty()) {
            LogLocation.e("ScanBase", "wifi cache is null");
            return false;
        }
        if (list.size() != list2.size()) {
            return false;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < list2.size(); i++) {
            WifiInfo wifiInfo = list2.get(i);
            hashMap.put(String.valueOf(wifiInfo.getMac()), String.valueOf(wifiInfo.getRssi()));
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            WifiInfo wifiInfo2 = list.get(i2);
            String valueOf = String.valueOf(wifiInfo2.getMac());
            if (!hashMap.containsKey(valueOf) || !TextUtils.equals((CharSequence) hashMap.get(valueOf), String.valueOf(wifiInfo2.getRssi()))) {
                return false;
            }
        }
        return true;
    }

    public Pair<Long, List<CellSourceInfo>> Vw(List<CellInfo> list) {
        int arfcn;
        int uarfcn;
        int earfcn;
        CellIdentity cellIdentity;
        String mccString;
        String mncString;
        int tac;
        long nci;
        int nrarfcn;
        int arfcn2;
        int bsic;
        int uarfcn2;
        int earfcn2;
        CellIdentity cellIdentity2;
        String mccString2;
        String mncString2;
        int pci;
        int nrarfcn2;
        List<CellSourceInfo> arrayList = new ArrayList<>();
        if (list.isEmpty()) {
            return new Pair<>(0L, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (CellInfo cellInfo : list) {
            if (cellInfo.isRegistered()) {
                if (cellInfo instanceof CellInfoGsm) {
                    HwCellInfo hwCellInfo = new HwCellInfo();
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    hwCellInfo.setBoottime(cellInfo.getTimeStamp());
                    hwCellInfo.setMcc(cellInfoGsm.getCellIdentity().getMcc());
                    hwCellInfo.setMnc(cellInfoGsm.getCellIdentity().getMnc());
                    hwCellInfo.setLac(cellInfoGsm.getCellIdentity().getLac());
                    hwCellInfo.setCellId(cellInfoGsm.getCellIdentity().getCid());
                    hwCellInfo.setRssi((short) cellInfoGsm.getCellSignalStrength().getDbm());
                    hwCellInfo.setRat(1);
                    if (Build.VERSION.SDK_INT >= 24) {
                        arfcn = cellInfoGsm.getCellIdentity().getArfcn();
                        hwCellInfo.setChannelNumber(arfcn);
                    }
                    if (yn(hwCellInfo)) {
                        arrayList2.add(hwCellInfo);
                    }
                } else if (cellInfo instanceof CellInfoWcdma) {
                    HwCellInfo hwCellInfo2 = new HwCellInfo();
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    hwCellInfo2.setBoottime(cellInfo.getTimeStamp());
                    hwCellInfo2.setMcc(cellInfoWcdma.getCellIdentity().getMcc());
                    hwCellInfo2.setMnc(cellInfoWcdma.getCellIdentity().getMnc());
                    hwCellInfo2.setLac(cellInfoWcdma.getCellIdentity().getLac());
                    hwCellInfo2.setCellId(cellInfoWcdma.getCellIdentity().getCid());
                    hwCellInfo2.setRssi((short) cellInfoWcdma.getCellSignalStrength().getDbm());
                    hwCellInfo2.setRat(2);
                    if (Build.VERSION.SDK_INT >= 24) {
                        uarfcn = cellInfoWcdma.getCellIdentity().getUarfcn();
                        hwCellInfo2.setChannelNumber(uarfcn);
                    }
                    if (yn(hwCellInfo2)) {
                        arrayList2.add(hwCellInfo2);
                    }
                } else if (cellInfo instanceof CellInfoLte) {
                    HwCellInfo hwCellInfo3 = new HwCellInfo();
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    hwCellInfo3.setBoottime(cellInfo.getTimeStamp());
                    hwCellInfo3.setMcc(cellInfoLte.getCellIdentity().getMcc());
                    hwCellInfo3.setMnc(cellInfoLte.getCellIdentity().getMnc());
                    hwCellInfo3.setLac(cellInfoLte.getCellIdentity().getTac());
                    hwCellInfo3.setCellId(cellInfoLte.getCellIdentity().getCi());
                    hwCellInfo3.setRssi((short) cellInfoLte.getCellSignalStrength().getDbm());
                    hwCellInfo3.setRat(3);
                    if (Build.VERSION.SDK_INT >= 24) {
                        earfcn = cellInfoLte.getCellIdentity().getEarfcn();
                        hwCellInfo3.setChannelNumber(earfcn);
                    }
                    if (yn(hwCellInfo3)) {
                        arrayList2.add(hwCellInfo3);
                    }
                } else if (this.FB) {
                    if (Build.VERSION.SDK_INT >= 29 && Sdm$$ExternalSyntheticApiModelOutline0.m4464m((Object) cellInfo)) {
                        CellInfoNr m4456m = Sdm$$ExternalSyntheticApiModelOutline0.m4456m((Object) cellInfo);
                        cellIdentity = m4456m.getCellIdentity();
                        if (Sdm$$ExternalSyntheticApiModelOutline0.m$1(cellIdentity)) {
                            CellIdentityNr m4455m = Sdm$$ExternalSyntheticApiModelOutline0.m4455m((Object) cellIdentity);
                            mccString = m4455m.getMccString();
                            mncString = m4455m.getMncString();
                            if (mccString != null && mncString != null) {
                                HwCellInfo hwCellInfo4 = new HwCellInfo();
                                hwCellInfo4.setBoottime(cellInfo.getTimeStamp());
                                hwCellInfo4.setMcc(Integer.parseInt(mccString));
                                hwCellInfo4.setMnc(Integer.parseInt(mncString));
                                tac = m4455m.getTac();
                                hwCellInfo4.setLac(tac);
                                nci = m4455m.getNci();
                                hwCellInfo4.setCellId(nci);
                                hwCellInfo4.setRssi((short) yn(m4456m));
                                hwCellInfo4.setRat(4);
                                nrarfcn = m4455m.getNrarfcn();
                                hwCellInfo4.setChannelNumber(nrarfcn);
                                if (yn(hwCellInfo4)) {
                                    arrayList2.add(hwCellInfo4);
                                }
                            }
                        }
                    }
                } else {
                    LogLocation.i("ScanBase", "getCurrentCellList fail");
                }
            } else if (cellInfo instanceof CellInfoGsm) {
                CellInfoGsm cellInfoGsm2 = (CellInfoGsm) cellInfo;
                HwNeighborCellInfo hwNeighborCellInfo = new HwNeighborCellInfo();
                hwNeighborCellInfo.setMcc(cellInfoGsm2.getCellIdentity().getMcc());
                hwNeighborCellInfo.setMnc(cellInfoGsm2.getCellIdentity().getMnc());
                hwNeighborCellInfo.setRssi((short) cellInfoGsm2.getCellSignalStrength().getDbm());
                hwNeighborCellInfo.setRat(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    arfcn2 = cellInfoGsm2.getCellIdentity().getArfcn();
                    hwNeighborCellInfo.setChannelNumber(arfcn2);
                    bsic = cellInfoGsm2.getCellIdentity().getBsic();
                    hwNeighborCellInfo.setPhysicalIdentity(bsic);
                }
                arrayList3.add(hwNeighborCellInfo);
            } else if (cellInfo instanceof CellInfoWcdma) {
                CellInfoWcdma cellInfoWcdma2 = (CellInfoWcdma) cellInfo;
                HwNeighborCellInfo hwNeighborCellInfo2 = new HwNeighborCellInfo();
                hwNeighborCellInfo2.setMcc(cellInfoWcdma2.getCellIdentity().getMcc());
                hwNeighborCellInfo2.setMnc(cellInfoWcdma2.getCellIdentity().getMnc());
                hwNeighborCellInfo2.setPhysicalIdentity(cellInfoWcdma2.getCellIdentity().getPsc());
                hwNeighborCellInfo2.setRssi((short) cellInfoWcdma2.getCellSignalStrength().getDbm());
                hwNeighborCellInfo2.setRat(2);
                if (Build.VERSION.SDK_INT >= 24) {
                    uarfcn2 = cellInfoWcdma2.getCellIdentity().getUarfcn();
                    hwNeighborCellInfo2.setChannelNumber(uarfcn2);
                }
                arrayList3.add(hwNeighborCellInfo2);
            } else if (cellInfo instanceof CellInfoLte) {
                CellInfoLte cellInfoLte2 = (CellInfoLte) cellInfo;
                HwNeighborCellInfo hwNeighborCellInfo3 = new HwNeighborCellInfo();
                hwNeighborCellInfo3.setMcc(cellInfoLte2.getCellIdentity().getMcc());
                hwNeighborCellInfo3.setMnc(cellInfoLte2.getCellIdentity().getMnc());
                hwNeighborCellInfo3.setPhysicalIdentity(cellInfoLte2.getCellIdentity().getPci());
                hwNeighborCellInfo3.setRssi((short) cellInfoLte2.getCellSignalStrength().getDbm());
                hwNeighborCellInfo3.setRat(3);
                if (Build.VERSION.SDK_INT >= 24) {
                    earfcn2 = cellInfoLte2.getCellIdentity().getEarfcn();
                    hwNeighborCellInfo3.setChannelNumber(earfcn2);
                }
                arrayList3.add(hwNeighborCellInfo3);
            } else if (this.FB) {
                if (Build.VERSION.SDK_INT >= 29 && Sdm$$ExternalSyntheticApiModelOutline0.m4464m((Object) cellInfo)) {
                    CellInfoNr m4456m2 = Sdm$$ExternalSyntheticApiModelOutline0.m4456m((Object) cellInfo);
                    cellIdentity2 = m4456m2.getCellIdentity();
                    if (Sdm$$ExternalSyntheticApiModelOutline0.m$1(cellIdentity2)) {
                        CellIdentityNr m4455m2 = Sdm$$ExternalSyntheticApiModelOutline0.m4455m((Object) cellIdentity2);
                        mccString2 = m4455m2.getMccString();
                        mncString2 = m4455m2.getMncString();
                        if (mccString2 != null && mncString2 != null) {
                            HwNeighborCellInfo hwNeighborCellInfo4 = new HwNeighborCellInfo();
                            hwNeighborCellInfo4.setMcc(Integer.parseInt(mccString2));
                            hwNeighborCellInfo4.setMnc(Integer.parseInt(mncString2));
                            pci = m4455m2.getPci();
                            hwNeighborCellInfo4.setPhysicalIdentity(pci);
                            hwNeighborCellInfo4.setRssi((short) yn(m4456m2));
                            hwNeighborCellInfo4.setRat(4);
                            nrarfcn2 = m4455m2.getNrarfcn();
                            hwNeighborCellInfo4.setChannelNumber(nrarfcn2);
                            arrayList3.add(hwNeighborCellInfo4);
                        }
                    }
                }
            } else {
                LogLocation.e("ScanBase", "getNeighborCellInfoList fail");
            }
        }
        int size = arrayList2.size();
        long nanoTime = System.nanoTime();
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j = elapsedRealtimeNanos < nanoTime ? 0L : elapsedRealtimeNanos - nanoTime;
        LogLocation.i("ScanBase", "current cell is " + size + ", neighbor Cell size is " + arrayList3.size());
        if (size == 2 && ((HwCellInfo) arrayList2.get(0)).getMcc() == ((HwCellInfo) arrayList2.get(1)).getMcc() && ((HwCellInfo) arrayList2.get(0)).getMnc() == ((HwCellInfo) arrayList2.get(1)).getMnc() && ((HwCellInfo) arrayList2.get(0)).getRat() == ((HwCellInfo) arrayList2.get(1)).getRat()) {
            yn((HwCellInfo) arrayList2.get(1), arrayList3, arrayList);
            yn(nanoTime, elapsedRealtimeNanos, j, (HwCellInfo) arrayList2.get(1));
            return new Pair<>(Long.valueOf(((HwCellInfo) arrayList2.get(1)).getBoottime()), arrayList);
        }
        long j2 = -1;
        for (int i = 0; i < size; i++) {
            HwCellInfo hwCellInfo5 = (HwCellInfo) arrayList2.get(i);
            yn(hwCellInfo5, arrayList3, arrayList);
            if (hwCellInfo5.getBoottime() >= j2) {
                yn(nanoTime, elapsedRealtimeNanos, j, hwCellInfo5);
                j2 = hwCellInfo5.getBoottime();
            }
        }
        return new Pair<>(Long.valueOf(j2), arrayList);
    }

    public int yn(CellInfoNr cellInfoNr) {
        CellSignalStrength cellSignalStrength;
        CellSignalStrength cellSignalStrength2;
        int ssRsrp;
        int ssRsrq;
        int ssSinr;
        int csiRsrp;
        int csiRsrq;
        int csiSinr;
        cellSignalStrength = cellInfoNr.getCellSignalStrength();
        int dbm = cellSignalStrength.getDbm();
        if (dbm != Integer.MAX_VALUE) {
            return dbm;
        }
        cellSignalStrength2 = cellInfoNr.getCellSignalStrength();
        if (!b0$$ExternalSyntheticApiModelOutline0.m$2(cellSignalStrength2)) {
            return Integer.MAX_VALUE;
        }
        CellSignalStrengthNr m4435m = b0$$ExternalSyntheticApiModelOutline0.m4435m((Object) cellSignalStrength2);
        ssRsrp = m4435m.getSsRsrp();
        ssRsrq = m4435m.getSsRsrq();
        ssSinr = m4435m.getSsSinr();
        csiRsrp = m4435m.getCsiRsrp();
        csiRsrq = m4435m.getCsiRsrq();
        csiSinr = m4435m.getCsiSinr();
        if (ssRsrp != Integer.MAX_VALUE && ssRsrq != Integer.MAX_VALUE && ssSinr != Integer.MAX_VALUE) {
            return ssRsrp > 0 ? -ssRsrp : ssRsrp;
        }
        if (csiRsrp != Integer.MAX_VALUE && csiRsrq != Integer.MAX_VALUE && csiSinr != Integer.MAX_VALUE) {
            return csiRsrp > 0 ? -csiRsrp : csiRsrp;
        }
        LogLocation.d("ScanBase", "getCellSignalStrength error");
        return dbm;
    }

    public void yn(HwCellInfo hwCellInfo, List<HwNeighborCellInfo> list, List<CellSourceInfo> list2) {
        boolean z;
        String str = hwCellInfo.getMcc() + "_" + hwCellInfo.getMnc();
        if (hwCellInfo.getRat() == 2 || hwCellInfo.getRat() == 3) {
            str = str + "_" + hwCellInfo.getChannelNumber();
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                HwNeighborCellInfo hwNeighborCellInfo = list.get(i);
                String str2 = hwNeighborCellInfo.getMcc() + "_" + hwNeighborCellInfo.getMnc();
                if (z) {
                    str2 = str2 + "_" + hwNeighborCellInfo.getChannelNumber();
                }
                if (str2.equals(str)) {
                    arrayList.add(new NeighborCell(hwNeighborCellInfo.getChannelNumber(), hwNeighborCellInfo.getPhysicalIdentity(), hwNeighborCellInfo.getRssi()));
                }
                if (arrayList.size() == 8) {
                    break;
                }
            }
        }
        CurrentCell currentCell = new CurrentCell();
        currentCell.setBoottime(hwCellInfo.getBoottime());
        currentCell.setMcc(hwCellInfo.getMcc());
        currentCell.setMnc(hwCellInfo.getMnc());
        currentCell.setLac(hwCellInfo.getLac());
        currentCell.setCellId(hwCellInfo.getCellId());
        currentCell.setRat(hwCellInfo.getRat());
        currentCell.setRssi(hwCellInfo.getRssi());
        list2.add(new CellSourceInfo(currentCell, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0151 A[EDGE_INSN: B:69:0x0151->B:65:0x0151 BREAK  A[LOOP:1: B:52:0x0104->B:67:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<Long, List<WifiInfo>> yn(List<ScanResult> list) {
        Iterator it;
        String str;
        ArrayList arrayList = new ArrayList();
        long j = -1;
        for (ScanResult scanResult : list) {
            long parseLong = Long.parseLong(scanResult.BSSID.replace(CertificateUtil.DELIMITER, ""), 16);
            long millis = TimeUnit.MICROSECONDS.toMillis(scanResult.timestamp);
            int i = scanResult.level;
            long j2 = scanResult.timestamp;
            int i2 = scanResult.frequency;
            if (parseLong < 1 || parseLong > 281474976710654L) {
                str = "isValidScanResult false mac";
            } else if (i >= 0 || i <= -120) {
                str = "isValidScanResult false rssi";
            } else if (j2 <= 0) {
                str = "isValidScanResult false boot";
            } else if ((i2 < 2400 || i2 > 2500) && (i2 < 4900 || i2 > 5850)) {
                str = "isValidScanResult false frequency";
            } else {
                if (millis > j) {
                    j = millis;
                }
                arrayList.add(new WifiInfo(parseLong, scanResult.level, millis, scanResult.frequency));
            }
            LogLocation.e("ScanBase", str);
        }
        LogLocation.i("ScanBase", "convertScanResult size is " + arrayList.size() + ", current time is " + SystemClock.elapsedRealtime() + ", bootTimeMax is " + j);
        Pair<Long, List<WifiInfo>> pair = new Pair<>(Long.valueOf(j), arrayList);
        StringBuilder sb = new StringBuilder("filterResult, wifiScanResult bootTime is ");
        sb.append(pair.first);
        LogLocation.i("ScanBase", sb.toString());
        if (((List) pair.second).size() > 120) {
            long longValue = ((Long) pair.first).longValue();
            List list2 = (List) pair.second;
            try {
                try {
                    Collections.sort(list2, new FB(this));
                } catch (Exception unused) {
                    LogLocation.e("ScanBase", "sort exception");
                    ArrayList arrayList2 = new ArrayList();
                    it = list2.iterator();
                    int i3 = -1;
                    long j3 = -1;
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    return pair;
                }
            } catch (Exception unused2) {
            }
            ArrayList arrayList22 = new ArrayList();
            it = list2.iterator();
            int i32 = -1;
            long j32 = -1;
            while (true) {
                if (it.hasNext()) {
                    break;
                }
                WifiInfo wifiInfo = (WifiInfo) it.next();
                if (longValue - wifiInfo.getTime() >= GmsVersion.VERSION_SAGA) {
                    it.remove();
                }
                if (j32 != wifiInfo.getMac() / 16 || i32 != wifiInfo.getFrequency()) {
                    arrayList22.add(wifiInfo);
                    long mac = wifiInfo.getMac() / 16;
                    i32 = wifiInfo.getFrequency();
                    j32 = mac;
                }
                if (arrayList22.size() + list2.size() == 120) {
                    arrayList22.addAll(list2);
                    break;
                }
            }
        }
        return pair;
    }
}
