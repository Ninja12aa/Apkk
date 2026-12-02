package com.huawei.location.sdm;

import android.app.NotificationChannelGroup;
import android.location.GnssMeasurement;
import android.location.GnssMeasurementsEvent;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfoNr;
import java.io.File;
import java.nio.charset.Charset;
import java.util.zip.ZipFile;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class Sdm$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ NotificationChannelGroup m(String str, CharSequence charSequence) {
        return new NotificationChannelGroup(str, charSequence);
    }

    public static /* bridge */ /* synthetic */ GnssMeasurement m(Object obj) {
        return (GnssMeasurement) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ GnssMeasurementsEvent m4454m(Object obj) {
        return (GnssMeasurementsEvent) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CellIdentityNr m4455m(Object obj) {
        return (CellIdentityNr) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CellInfoNr m4456m(Object obj) {
        return (CellInfoNr) obj;
    }

    public static /* synthetic */ ZipFile m(File file, Charset charset) {
        return new ZipFile(file, charset);
    }

    public static /* synthetic */ ZipFile m(String str, Charset charset) {
        return new ZipFile(str, charset);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m4460m() {
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m4464m(Object obj) {
        return obj instanceof CellInfoNr;
    }

    public static /* bridge */ /* synthetic */ boolean m$1(Object obj) {
        return obj instanceof CellIdentityNr;
    }

    public static /* bridge */ /* synthetic */ boolean m$2(Object obj) {
        return obj instanceof GnssMeasurementsEvent;
    }
}
