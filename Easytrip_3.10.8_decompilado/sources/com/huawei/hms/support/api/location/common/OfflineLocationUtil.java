package com.huawei.hms.support.api.location.common;

import android.net.wifi.ScanResult;
import android.os.Build;
import android.telephony.CellIdentity;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthNr;
import com.huawei.hms.locationSdk.b0$$ExternalSyntheticApiModelOutline0;
import com.huawei.hms.support.api.entity.location.offlinelocation.HwCellInfo;
import com.huawei.hms.support.api.entity.location.offlinelocation.HwWifiInfo;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.ReflectionUtils;
import com.huawei.location.sdm.Sdm$$ExternalSyntheticApiModelOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes5.dex */
public class OfflineLocationUtil {
    private static final int RAT_GSM = 1;
    private static final int RAT_LTE = 3;
    private static final int RAT_NR = 4;
    private static final int RAT_WCDMA = 2;
    private static final String TAG = "OfflineLocationUtil";
    private static AtomicBoolean isHasCellInfoNr;

    private static int getCellSignalStrength(CellInfoNr cellInfoNr) {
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
        LogLocation.d(TAG, "getCellSignalStrength error");
        return dbm;
    }

    private static HwCellInfo parseCellInfo(CellInfo cellInfo) {
        HwCellInfo hwCellInfo = new HwCellInfo();
        if (cellInfo instanceof CellInfoGsm) {
            parseCellInfoGsm((CellInfoGsm) cellInfo, hwCellInfo);
        } else if (cellInfo instanceof CellInfoWcdma) {
            parseCellInfoWcdma((CellInfoWcdma) cellInfo, hwCellInfo);
        } else if (cellInfo instanceof CellInfoLte) {
            parseCellInfoLte((CellInfoLte) cellInfo, hwCellInfo);
        } else {
            if (Build.VERSION.SDK_INT < 29) {
                LogLocation.i(TAG, "parseCellInfo fail");
                return null;
            }
            if (isHasCellInfoNr == null) {
                isHasCellInfoNr = new AtomicBoolean(ReflectionUtils.isSupportClass("android.telephony.CellInfoNr"));
            }
            if (isHasCellInfoNr.get() && Sdm$$ExternalSyntheticApiModelOutline0.m4464m((Object) cellInfo)) {
                parseCellInfoNr(Sdm$$ExternalSyntheticApiModelOutline0.m4456m((Object) cellInfo), hwCellInfo);
            }
        }
        hwCellInfo.setTimeStamp(cellInfo.getTimeStamp());
        hwCellInfo.setRegistered(cellInfo.isRegistered());
        return hwCellInfo;
    }

    private static void parseCellInfoGsm(CellInfoGsm cellInfoGsm, HwCellInfo hwCellInfo) {
        int arfcn;
        int bsic;
        hwCellInfo.setMcc(cellInfoGsm.getCellIdentity().getMcc());
        hwCellInfo.setMnc(cellInfoGsm.getCellIdentity().getMnc());
        hwCellInfo.setLacOrTac(cellInfoGsm.getCellIdentity().getLac());
        hwCellInfo.setCellId(cellInfoGsm.getCellIdentity().getCid());
        hwCellInfo.setRat(1);
        hwCellInfo.setRssi(cellInfoGsm.getCellSignalStrength().getDbm());
        if (Build.VERSION.SDK_INT >= 24) {
            arfcn = cellInfoGsm.getCellIdentity().getArfcn();
            hwCellInfo.setChannelNumber(arfcn);
            bsic = cellInfoGsm.getCellIdentity().getBsic();
            hwCellInfo.setPhysicalIdentity(bsic);
        }
    }

    private static void parseCellInfoLte(CellInfoLte cellInfoLte, HwCellInfo hwCellInfo) {
        int earfcn;
        hwCellInfo.setMcc(cellInfoLte.getCellIdentity().getMcc());
        hwCellInfo.setMnc(cellInfoLte.getCellIdentity().getMnc());
        hwCellInfo.setLacOrTac(cellInfoLte.getCellIdentity().getTac());
        hwCellInfo.setCellId(cellInfoLte.getCellIdentity().getCi());
        hwCellInfo.setRat(3);
        hwCellInfo.setRssi(cellInfoLte.getCellSignalStrength().getDbm());
        hwCellInfo.setPhysicalIdentity(cellInfoLte.getCellIdentity().getPci());
        if (Build.VERSION.SDK_INT >= 24) {
            earfcn = cellInfoLte.getCellIdentity().getEarfcn();
            hwCellInfo.setChannelNumber(earfcn);
        }
    }

    private static void parseCellInfoNr(CellInfoNr cellInfoNr, HwCellInfo hwCellInfo) {
        CellIdentity cellIdentity;
        int tac;
        long nci;
        int pci;
        int nrarfcn;
        String mccString;
        String mncString;
        cellIdentity = cellInfoNr.getCellIdentity();
        if (Sdm$$ExternalSyntheticApiModelOutline0.m$1(cellIdentity)) {
            CellIdentityNr m4455m = Sdm$$ExternalSyntheticApiModelOutline0.m4455m((Object) cellIdentity);
            try {
                mccString = m4455m.getMccString();
                hwCellInfo.setMcc(Integer.parseInt(mccString));
                mncString = m4455m.getMncString();
                hwCellInfo.setMnc(Integer.parseInt(mncString));
            } catch (NumberFormatException unused) {
                LogLocation.e(TAG, "parse cellInfoNr mcc/mnc failed");
            }
            tac = m4455m.getTac();
            hwCellInfo.setLacOrTac(tac);
            nci = m4455m.getNci();
            hwCellInfo.setCellId(nci);
            hwCellInfo.setRat(4);
            pci = m4455m.getPci();
            hwCellInfo.setPhysicalIdentity(pci);
            nrarfcn = m4455m.getNrarfcn();
            hwCellInfo.setChannelNumber(nrarfcn);
            hwCellInfo.setRssi(getCellSignalStrength(cellInfoNr));
        }
    }

    private static void parseCellInfoWcdma(CellInfoWcdma cellInfoWcdma, HwCellInfo hwCellInfo) {
        int uarfcn;
        hwCellInfo.setMcc(cellInfoWcdma.getCellIdentity().getMcc());
        hwCellInfo.setMnc(cellInfoWcdma.getCellIdentity().getMnc());
        hwCellInfo.setLacOrTac(cellInfoWcdma.getCellIdentity().getLac());
        hwCellInfo.setCellId(cellInfoWcdma.getCellIdentity().getCid());
        hwCellInfo.setRat(2);
        hwCellInfo.setRssi(cellInfoWcdma.getCellSignalStrength().getDbm());
        hwCellInfo.setPhysicalIdentity(cellInfoWcdma.getCellIdentity().getPsc());
        if (Build.VERSION.SDK_INT >= 24) {
            uarfcn = cellInfoWcdma.getCellIdentity().getUarfcn();
            hwCellInfo.setChannelNumber(uarfcn);
        }
    }

    public static List<HwCellInfo> transformCellInfo(List<CellInfo> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CellInfo> it = list.iterator();
        while (it.hasNext()) {
            HwCellInfo parseCellInfo = parseCellInfo(it.next());
            if (parseCellInfo != null) {
                arrayList.add(parseCellInfo);
            }
        }
        LogLocation.i(TAG, "transformCellInfo end,size is:" + arrayList.size());
        return arrayList;
    }

    public static List<HwWifiInfo> transformWifiInfo(List<ScanResult> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ScanResult scanResult : list) {
            HwWifiInfo hwWifiInfo = new HwWifiInfo();
            try {
                hwWifiInfo.setBssid(scanResult.BSSID);
            } catch (NumberFormatException unused) {
                LogLocation.e(TAG, "parse bssid failed");
            }
            hwWifiInfo.setRssi(scanResult.level);
            hwWifiInfo.setFrequency(scanResult.frequency);
            hwWifiInfo.setTimestamp(scanResult.timestamp);
            arrayList.add(hwWifiInfo);
        }
        LogLocation.i(TAG, "transformWifiInfo end,size is:" + arrayList.size());
        return arrayList;
    }
}
