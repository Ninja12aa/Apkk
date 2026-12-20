package com.usdk.android;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("oobAppLabel")
    @FormatValidation(maxLength = 45, minLength = 1)
    private String f26217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("oobAppURL")
    @FormatValidation(maxLength = 2048, minLength = 1)
    private String f26218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("challengeDataEntryMasking")
    @FormatValidation(maxLength = 1, minLength = 1)
    private String f26219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ChallengeDataEntryMasking f26220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f26221e;

    public static j0 a(f0 f0Var) {
        j0 j0Var = new j0();
        if (f0Var.h() != null) {
            Object obj = f0Var.h().get("challengeData");
            if (obj instanceof Map) {
                Map map = (Map) obj;
                j0Var.f26221e = map;
                if (map.containsKey("oobAppLabel") && j0Var.f26221e.get("oobAppLabel") != null) {
                    j0Var.f26217a = j0Var.f26221e.get("oobAppLabel").toString();
                }
                if (j0Var.f26221e.containsKey("oobAppURL") && j0Var.f26221e.get("oobAppURL") != null) {
                    j0Var.f26218b = j0Var.f26221e.get("oobAppURL").toString();
                }
                if (j0Var.f26221e.containsKey("challengeDataEntryMasking") && j0Var.f26221e.get("challengeDataEntryMasking") != null) {
                    String string = j0Var.f26221e.get("challengeDataEntryMasking").toString();
                    j0Var.f26219c = string;
                    j0Var.f26220d = (ChallengeDataEntryMasking) r0.a(ChallengeDataEntryMasking.class, string);
                }
            }
        }
        return j0Var;
    }

    public final String b() {
        return this.f26219c;
    }

    public final String c() {
        return this.f26217a;
    }

    public final String d() {
        return this.f26218b;
    }

    public final boolean e() {
        Map map = this.f26221e;
        if (map == null) {
            return true;
        }
        if (map.containsKey("oobAppLabel") && (this.f26217a == null || !(this.f26221e.get("oobAppLabel") instanceof String) || this.f26217a.length() > 45)) {
            return false;
        }
        if (!this.f26221e.containsKey("oobAppURL") || (this.f26218b != null && (this.f26221e.get("oobAppURL") instanceof String) && this.f26218b.length() <= 2048)) {
            return (this.f26221e.containsKey("challengeDataEntryMasking") && this.f26220d == null) ? false : true;
        }
        return false;
    }
}
