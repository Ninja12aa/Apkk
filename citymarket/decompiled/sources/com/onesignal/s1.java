package com.onesignal;

import com.google.maps.android.BuildConfig;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class s1 extends n1 {

    /* renamed from: b, reason: collision with root package name */
    public HashMap f25556b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f25557c;

    /* renamed from: d, reason: collision with root package name */
    private Set f25558d;

    /* renamed from: e, reason: collision with root package name */
    private a2 f25559e;

    /* renamed from: f, reason: collision with root package name */
    private double f25560f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f25561g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f25562h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f25563i;

    /* renamed from: j, reason: collision with root package name */
    private Date f25564j;

    /* renamed from: k, reason: collision with root package name */
    boolean f25565k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f25566l;

    s1(String str, Set set, boolean z10, a2 a2Var) {
        super(str);
        new a2();
        this.f25562h = false;
        this.f25558d = set;
        this.f25561g = z10;
        this.f25559e = a2Var;
    }

    private Date j(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("end_time");
            if (string.equals(BuildConfig.TRAVIS)) {
                return null;
            }
            try {
                return l4.a().parse(string);
            } catch (ParseException e10) {
                e10.printStackTrace();
                return null;
            }
        } catch (JSONException unused) {
        }
    }

    private HashMap l(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            HashMap hashMap2 = new HashMap();
            Iterator<String> keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                hashMap2.put(next2, jSONObject2.getString(next2));
            }
            hashMap.put(next, hashMap2);
        }
        return hashMap;
    }

    void a(String str) {
        this.f25558d.add(str);
    }

    void b() {
        this.f25558d.clear();
    }

    Set c() {
        return this.f25558d;
    }

    boolean d() {
        return this.f25566l;
    }

    a2 e() {
        return this.f25559e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f25392a.equals(((s1) obj).f25392a);
    }

    boolean f(String str) {
        return !this.f25558d.contains(str);
    }

    public boolean g() {
        return this.f25561g;
    }

    public boolean h() {
        if (this.f25564j == null) {
            return false;
        }
        return this.f25564j.before(new Date());
    }

    public int hashCode() {
        return this.f25392a.hashCode();
    }

    boolean i() {
        return this.f25562h;
    }

    protected ArrayList k(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i10);
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                arrayList2.add(new m3(jSONArray2.getJSONObject(i11)));
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    void m(String str) {
        this.f25558d.remove(str);
    }

    void n(double d10) {
        this.f25560f = d10;
    }

    public void o(boolean z10) {
        this.f25561g = z10;
    }

    void p(boolean z10) {
        this.f25562h = z10;
    }

    boolean q() {
        if (this.f25563i) {
            return false;
        }
        this.f25563i = true;
        return true;
    }

    public String toString() {
        return "OSInAppMessage{messageId='" + this.f25392a + "', variants=" + this.f25556b + ", triggers=" + this.f25557c + ", clickedClickIds=" + this.f25558d + ", redisplayStats=" + this.f25559e + ", displayDuration=" + this.f25560f + ", displayedInSession=" + this.f25561g + ", triggerChanged=" + this.f25562h + ", actionTaken=" + this.f25563i + ", isPreview=" + this.f25565k + ", endTime=" + this.f25564j + ", hasLiquid=" + this.f25566l + '}';
    }

    s1(JSONObject jSONObject) {
        super(jSONObject.getString("id"));
        this.f25559e = new a2();
        this.f25561g = false;
        this.f25562h = false;
        this.f25556b = l(jSONObject.getJSONObject("variants"));
        this.f25557c = k(jSONObject.getJSONArray("triggers"));
        this.f25558d = new HashSet();
        this.f25564j = j(jSONObject);
        if (jSONObject.has("has_liquid")) {
            this.f25566l = jSONObject.getBoolean("has_liquid");
        }
        if (jSONObject.has("redisplay")) {
            this.f25559e = new a2(jSONObject.getJSONObject("redisplay"));
        }
    }

    s1(boolean z10) {
        super("");
        this.f25559e = new a2();
        this.f25561g = false;
        this.f25562h = false;
        this.f25565k = z10;
    }
}
