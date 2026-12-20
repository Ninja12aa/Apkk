package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p183l7.h;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.U, reason: from Kotlin metadata */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001YBS\b\u0017\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\f\u0010\rBc\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\f\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0018\"\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0018\"\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001cJC\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0018\"\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b%\u0010$J+\u0010&\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0018\"\u00020\u0004H\u0007¢\u0006\u0004\b&\u0010\"J\u0017\u0010'\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b'\u0010$J\u000f\u0010(\u001a\u00020\u0000H\u0007¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b*\u0010)J-\u0010-\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010+\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\tH\u0007¢\u0006\u0004\b0\u00101J\u001f\u00100\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b0\u00105R\u0018\u00106\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048GX\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b;\u0010<R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8GX\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010?R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00020@8G¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100@8G¢\u0006\u0006\u001a\u0004\bC\u0010BR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010DR\u001e\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001a0@8Ç\u0002¢\u0006\u0006\u001a\u0004\bE\u0010BR\u0011\u0010F\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0011\u0010H\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bH\u0010GR\u0011\u0010I\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0011\u0010J\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bJ\u0010GR\u0011\u0010K\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\bK\u0010GR\u001e\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001a0@8Ç\u0002¢\u0006\u0006\u001a\u0004\bL\u0010BR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048GX\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010:\u001a\u0004\bM\u0010<R\u001a\u0010\u0005\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\bN\u0010<R\u0017\u0010\u000e\u001a\u00020\u00028G¢\u0006\f\n\u0004\b\u000e\u0010O\u001a\u0004\bP\u0010QR\u0011\u0010S\u001a\u00020\u00008G¢\u0006\u0006\u001a\u0004\bR\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028GX\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010O\u001a\u0004\bT\u0010QR\u0011\u0010X\u001a\u00020U8G¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Z"}, d2 = {"Lcom/google/android/gms/libs/identity/ClientIdentity;", "Ls5/a;", "", "uid", "", "packageName", "attributionTag", "listenerId", "", "Lo5/d;", "clientFeatures", "impersonator", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/google/android/gms/libs/identity/ClientIdentity;)V", "pid", "clientSdkVersion", "Lcom/google/android/gms/libs/identity/ClientType;", "clientType", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/google/android/gms/libs/identity/ClientType;Lcom/google/android/gms/libs/identity/ClientIdentity;)V", "Landroid/content/Context;", "context", "Lcom/google/android/gms/libs/identity/Impersonator;", "asImpersonator", "(Landroid/content/Context;)Lcom/google/android/gms/libs/identity/Impersonator;", "", "permissions", "", "checkAnyPermissions", "(Landroid/content/Context;[Ljava/lang/String;)Z", "checkPermissions", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/google/android/gms/libs/identity/Impersonator;)Lcom/google/android/gms/libs/identity/ClientIdentity;", "", "enforceAnyPermissions", "(Landroid/content/Context;[Ljava/lang/String;)V", "enforceFirstParty", "(Landroid/content/Context;)V", "enforcePackageName", "enforcePermissions", "enforceZeroParty", "forAggregation", "()Lcom/google/android/gms/libs/identity/ClientIdentity;", "getImpersonator", "impersonatee", "impersonateeListenerId", "impersonate", "(Landroid/content/Context;Lcom/google/android/gms/libs/identity/ClientIdentity;Ljava/lang/String;)Lcom/google/android/gms/libs/identity/ClientIdentity;", "feature", "supportsFeature", "(Lo5/d;)Z", Constants.NAME, "", "version", "(Ljava/lang/String;J)Z", "_clientSdkVersion", "Ljava/lang/Integer;", "_clientType", "Lcom/google/android/gms/libs/identity/ClientType;", "Ljava/lang/String;", "getAttributionTag", "()Ljava/lang/String;", "Ljava/util/List;", "getClientFeatures", "()Ljava/util/List;", "Lkotlin/Function1;", "getClientSdkVersion", "()Lkotlin/jvm/functions/Function1;", "getClientType", "Lcom/google/android/gms/libs/identity/ClientIdentity;", "isFirstParty", "isImpersonatedIdentity", "()Z", "isMyProcess", "isMyUid", "isMyUser", "isSystemServer", "isZeroParty", "getListenerId", "getPackageName", "I", "getPid", "()I", "getRealIdentity", "realIdentity", "getUid", "Landroid/os/UserHandle;", "getUserHandle", "()Landroid/os/UserHandle;", "userHandle", "Companion", "java.com.google.android.gms.libs.identity_identity"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClientIdentity extends a {

    @NotNull
    public static final Parcelable.Creator<ClientIdentity> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f17195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f17196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f17197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final k0 f17198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final ClientIdentity f17199f;

    static {
        new A(null);
        CREATOR = new n0();
        Process.myUid();
        Process.myPid();
    }

    public ClientIdentity(int i10, @NotNull String packageName, @Nullable String str, @Nullable String str2, @Nullable List list, @Nullable ClientIdentity clientIdentity) {
        l0 l0Var;
        k0 k0VarF;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (clientIdentity != null && clientIdentity.f17199f != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f17194a = i10;
        this.f17195b = packageName;
        this.f17196c = str;
        this.f17197d = str2 == null ? clientIdentity != null ? clientIdentity.f17197d : null : str2;
        Collection collection = list;
        if (list == null) {
            k0 k0Var = clientIdentity != null ? clientIdentity.f17198e : null;
            collection = k0Var;
            if (k0Var == null) {
                i0 i0Var = k0.f17240b;
                l0 l0Var2 = l0.f17241e;
                Intrinsics.checkNotNullExpressionValue(l0Var2, "of(...)");
                collection = l0Var2;
            }
        }
        Intrinsics.checkNotNullParameter(collection, "<this>");
        i0 i0Var2 = k0.f17240b;
        if (collection instanceof h0) {
            k0VarF = ((h0) collection).f();
            if (k0VarF.g()) {
                Object[] array = k0VarF.toArray(h0.f17232a);
                int length = array.length;
                if (length == 0) {
                    k0VarF = l0.f17241e;
                } else {
                    l0Var = new l0(array, length);
                    k0VarF = l0Var;
                }
            }
        } else {
            Object[] array2 = collection.toArray();
            int length2 = array2.length;
            for (int i11 = 0; i11 < length2; i11++) {
                if (array2[i11] == null) {
                    throw new NullPointerException(h.i(new StringBuilder(String.valueOf(i11).length() + 9), "at index ", i11));
                }
            }
            if (length2 == 0) {
                k0VarF = l0.f17241e;
            } else {
                l0Var = new l0(array2, length2);
                k0VarF = l0Var;
            }
        }
        Intrinsics.checkNotNullExpressionValue(k0VarF, "copyOf(...)");
        this.f17198e = k0VarF;
        this.f17199f = clientIdentity;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof ClientIdentity) {
            ClientIdentity clientIdentity = (ClientIdentity) obj;
            if (this.f17194a == clientIdentity.f17194a && Intrinsics.a(this.f17195b, clientIdentity.f17195b) && Intrinsics.a(this.f17196c, clientIdentity.f17196c) && Intrinsics.a(this.f17197d, clientIdentity.f17197d) && Intrinsics.a(this.f17199f, clientIdentity.f17199f) && Intrinsics.a(this.f17198e, clientIdentity.f17198e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17194a), this.f17195b, this.f17196c, this.f17197d, this.f17199f});
    }

    @NotNull
    public final String toString() {
        String str = this.f17195b;
        int length = str.length() + 18;
        String str2 = this.f17196c;
        StringBuilder sb2 = new StringBuilder(length + (str2 != null ? str2.length() : 0));
        sb2.append(this.f17194a);
        sb2.append(W0.f24417c);
        sb2.append(str);
        if (str2 != null) {
            sb2.append("[");
            if (n.q(str2, str, false)) {
                sb2.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb2.append(str2);
            }
            sb2.append("]");
        }
        String str3 = this.f17197d;
        if (str3 != null) {
            sb2.append(W0.f24417c);
            sb2.append(Integer.toHexString(str3.hashCode()));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iP = c.p(20293, dest);
        c.o(dest, 1, 4);
        dest.writeInt(this.f17194a);
        c.j(dest, 3, this.f17195b);
        c.j(dest, 4, this.f17196c);
        c.j(dest, 6, this.f17197d);
        c.i(dest, 7, this.f17199f, i10);
        c.n(dest, 8, this.f17198e);
        c.q(iP, dest);
    }
}
