package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: classes.dex */
public final class y extends p291s5.a {
    public static final Parcelable.Creator<y> CREATOR = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f22402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p080f0.a f22403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f22404c;

    /* JADX INFO: compiled from: RemoteMessage.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f22406b;

        private b(t tVar) {
            this.f22405a = tVar.i("gcm.n.title");
            tVar.f("gcm.n.title");
            Object[] objArrE = tVar.e("gcm.n.title");
            if (objArrE != null) {
                String[] strArr = new String[objArrE.length];
                for (int i10 = 0; i10 < objArrE.length; i10++) {
                    strArr[i10] = String.valueOf(objArrE[i10]);
                }
            }
            this.f22406b = tVar.i("gcm.n.body");
            tVar.f("gcm.n.body");
            Object[] objArrE2 = tVar.e("gcm.n.body");
            if (objArrE2 != null) {
                String[] strArr2 = new String[objArrE2.length];
                for (int i11 = 0; i11 < objArrE2.length; i11++) {
                    strArr2[i11] = String.valueOf(objArrE2[i11]);
                }
            }
            tVar.i("gcm.n.icon");
            if (TextUtils.isEmpty(tVar.i("gcm.n.sound2"))) {
                tVar.i("gcm.n.sound");
            }
            tVar.i("gcm.n.tag");
            tVar.i("gcm.n.color");
            tVar.i("gcm.n.click_action");
            tVar.i("gcm.n.android_channel_id");
            String strI = tVar.i("gcm.n.link_android");
            strI = TextUtils.isEmpty(strI) ? tVar.i("gcm.n.link") : strI;
            if (!TextUtils.isEmpty(strI)) {
                Uri.parse(strI);
            }
            tVar.i("gcm.n.image");
            tVar.i("gcm.n.ticker");
            tVar.b("gcm.n.notification_priority");
            tVar.b("gcm.n.visibility");
            tVar.b("gcm.n.notification_count");
            tVar.a("gcm.n.sticky");
            tVar.a("gcm.n.local_only");
            tVar.a("gcm.n.default_sound");
            tVar.a("gcm.n.default_vibrate_timings");
            tVar.a("gcm.n.default_light_settings");
            tVar.g();
            tVar.d();
            tVar.j();
        }
    }

    public y(Bundle bundle) {
        this.f22402a = bundle;
    }

    @NonNull
    public final HashMap t() {
        if (this.f22403b == null) {
            p080f0.a aVar = new p080f0.a();
            Bundle bundle = this.f22402a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        aVar.put(str, str2);
                    }
                }
            }
            this.f22403b = aVar;
        }
        return new HashMap(this.f22403b);
    }

    public final b v() {
        if (this.f22404c == null) {
            Bundle bundle = this.f22402a;
            if (t.k(bundle)) {
                this.f22404c = new b(new t(bundle));
            }
        }
        return this.f22404c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.a(parcel, 2, this.f22402a);
        p291s5.c.q(iP, parcel);
    }
}
