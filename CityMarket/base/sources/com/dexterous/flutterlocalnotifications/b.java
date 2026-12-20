package com.dexterous.flutterlocalnotifications;

import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: ForegroundServiceStartParameter.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationDetails f16947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Integer> f16949c;

    public b(NotificationDetails notificationDetails, int i10, ArrayList<Integer> arrayList) {
        this.f16947a = notificationDetails;
        this.f16948b = i10;
        this.f16949c = arrayList;
    }

    public final String toString() {
        return "ForegroundServiceStartParameter{notificationData=" + this.f16947a + ", startMode=" + this.f16948b + ", foregroundServiceTypes=" + this.f16949c + '}';
    }
}
