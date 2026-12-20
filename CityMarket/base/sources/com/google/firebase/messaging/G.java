package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TopicOperation.java */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f22251d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22254c;

    private G(String str, String str2) {
        String strSubstring;
        if (str2 == null || !str2.startsWith("/topics/")) {
            strSubstring = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            strSubstring = str2.substring(8);
        }
        if (strSubstring == null || !f22251d.matcher(strSubstring).matches()) {
            throw new IllegalArgumentException(android.support.v4.media.session.c.k("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
        }
        this.f22252a = strSubstring;
        this.f22253b = str;
        this.f22254c = Dc.a.l(str, "!", str2);
    }

    public static G a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new G(strArrSplit[0], strArrSplit[1]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return this.f22252a.equals(g10.f22252a) && this.f22253b.equals(g10.f22253b);
    }

    public final int hashCode() {
        return Objects.hash(this.f22253b, this.f22252a);
    }
}
