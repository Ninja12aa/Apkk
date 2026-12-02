package com.dexterous.flutterlocalnotifications;

import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final NotificationDetails f6468H;

    /* renamed from: L, reason: collision with root package name */
    public final int f6469L;

    /* renamed from: M, reason: collision with root package name */
    public final ArrayList f6470M;

    public h(NotificationDetails notificationDetails, int i6, ArrayList arrayList) {
        this.f6468H = notificationDetails;
        this.f6469L = i6;
        this.f6470M = arrayList;
    }

    public final String toString() {
        return "ForegroundServiceStartParameter{notificationData=" + this.f6468H + ", startMode=" + this.f6469L + ", foregroundServiceTypes=" + this.f6470M + '}';
    }
}
