package S5;

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f7136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f7137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1042a3 f7138d;

    public W2(C1042a3 c1042a3, String str, Bundle bundle) {
        Objects.requireNonNull(c1042a3);
        this.f7138d = c1042a3;
        C3247p.e(str);
        this.f7135a = str;
        this.f7136b = new Bundle();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    public final Bundle a() {
        byte b10;
        if (this.f7137c == null) {
            C1042a3 c1042a3 = this.f7138d;
            SharedPreferences sharedPreferencesL = c1042a3.l();
            C1178s3 c1178s3 = c1042a3.f7124a;
            String string = sharedPreferencesL.getString(this.f7135a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                b10 = 4;
                                            } else {
                                                b10 = -1;
                                            }
                                        } else if (string3.equals("ia")) {
                                            b10 = 3;
                                        } else {
                                            b10 = -1;
                                        }
                                    } else if (string3.equals("s")) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (string3.equals("l")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (string3.equals("d")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            if (b10 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b10 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b10 == 2) {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            } else if (b10 == 3) {
                                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                int length = jSONArray2.length();
                                int[] iArr = new int[length];
                                for (int i11 = 0; i11 < length; i11++) {
                                    iArr[i11] = jSONArray2.optInt(i11);
                                }
                                bundle.putIntArray(string2, iArr);
                            } else if (b10 != 4) {
                                N2 n10 = c1178s3.f7580f;
                                C1178s3.m(n10);
                                n10.f6995f.b(string3, "Unrecognized persisted bundle type. Type");
                            } else {
                                JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                int length2 = jSONArray3.length();
                                long[] jArr = new long[length2];
                                for (int i12 = 0; i12 < length2; i12++) {
                                    jArr[i12] = jSONArray3.optLong(i12);
                                }
                                bundle.putLongArray(string2, jArr);
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            N2 n11 = c1178s3.f7580f;
                            C1178s3.m(n11);
                            n11.f6995f.a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f7137c = bundle;
                } catch (JSONException unused2) {
                    N2 n12 = c1178s3.f7580f;
                    C1178s3.m(n12);
                    n12.f6995f.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f7137c == null) {
                this.f7137c = this.f7136b;
            }
        }
        Bundle bundle2 = this.f7137c;
        C3247p.h(bundle2);
        return new Bundle(bundle2);
    }

    public final void b(Bundle bundle) {
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C1042a3 c1042a3 = this.f7138d;
        SharedPreferences.Editor editorEdit = c1042a3.l().edit();
        int size = bundle2.size();
        String str = this.f7135a;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        if (obj instanceof String) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "l");
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "d");
                        } else {
                            N2 n10 = c1042a3.f7124a.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e10) {
                        N2 n11 = c1042a3.f7124a.f7580f;
                        C1178s3.m(n11);
                        n11.f6995f.b(e10, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f7137c = bundle2;
    }
}
