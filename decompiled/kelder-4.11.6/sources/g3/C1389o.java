package g3;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* renamed from: g3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1389o {

    /* renamed from: f, reason: collision with root package name */
    public static final C1389o f9669f = new C1389o((Boolean) null, 100, (Boolean) null, (String) null);

    /* renamed from: a, reason: collision with root package name */
    public final int f9670a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9671b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f9672c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9673d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumMap f9674e;

    public C1389o(Boolean bool, int i5, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(B0.class);
        this.f9674e = enumMap;
        enumMap.put((EnumMap) B0.AD_USER_DATA, (B0) (bool == null ? EnumC1420z0.UNINITIALIZED : bool.booleanValue() ? EnumC1420z0.GRANTED : EnumC1420z0.DENIED));
        this.f9670a = i5;
        this.f9671b = d();
        this.f9672c = bool2;
        this.f9673d = str;
    }

    public static C1389o b(String str) {
        if (str == null || str.length() <= 0) {
            return f9669f;
        }
        String[] split = str.split(":");
        int parseInt = Integer.parseInt(split[0]);
        EnumMap enumMap = new EnumMap(B0.class);
        B0[] b0Arr = A0.DMA.f8977S;
        int length = b0Arr.length;
        int i5 = 1;
        int i6 = 0;
        while (i6 < length) {
            enumMap.put((EnumMap) b0Arr[i6], (B0) C0.e(split[i5].charAt(0)));
            i6++;
            i5++;
        }
        return new C1389o(enumMap, parseInt, (Boolean) null, (String) null);
    }

    public static C1389o c(int i5, Bundle bundle) {
        if (bundle == null) {
            return new C1389o((Boolean) null, i5, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(B0.class);
        for (B0 b02 : A0.DMA.f8977S) {
            enumMap.put((EnumMap) b02, (B0) C0.d(bundle.getString(b02.f8999S)));
        }
        return new C1389o(enumMap, i5, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public final EnumC1420z0 a() {
        EnumC1420z0 enumC1420z0 = (EnumC1420z0) this.f9674e.get(B0.AD_USER_DATA);
        return enumC1420z0 == null ? EnumC1420z0.UNINITIALIZED : enumC1420z0;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9670a);
        for (B0 b02 : A0.DMA.f8977S) {
            sb.append(":");
            sb.append(C0.h((EnumC1420z0) this.f9674e.get(b02)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1389o)) {
            return false;
        }
        C1389o c1389o = (C1389o) obj;
        if (this.f9671b.equalsIgnoreCase(c1389o.f9671b) && Objects.equals(this.f9672c, c1389o.f9672c)) {
            return Objects.equals(this.f9673d, c1389o.f9673d);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.f9672c;
        int i5 = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.f9673d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.f9671b.hashCode() + (i5 * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(C0.a(this.f9670a));
        for (B0 b02 : A0.DMA.f8977S) {
            sb.append(",");
            sb.append(b02.f8999S);
            sb.append("=");
            EnumC1420z0 enumC1420z0 = (EnumC1420z0) this.f9674e.get(b02);
            if (enumC1420z0 == null) {
                sb.append("uninitialized");
            } else {
                int ordinal = enumC1420z0.ordinal();
                if (ordinal == 0) {
                    sb.append("uninitialized");
                } else if (ordinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (ordinal == 2) {
                    sb.append("denied");
                } else if (ordinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.f9672c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f9673d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public C1389o(EnumMap enumMap, int i5, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(B0.class);
        this.f9674e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f9670a = i5;
        this.f9671b = d();
        this.f9672c = bool;
        this.f9673d = str;
    }
}
