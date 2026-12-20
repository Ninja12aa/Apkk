package p290s4;

import E.z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: NotificationData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0014HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003Jß\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0003HÆ\u0001J\u0006\u0010A\u001a\u00020\fJ\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\fHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\u0016\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001a¨\u0006M"}, d2 = {"Lcom/emarsys/mobileengage/service/NotificationData;", "Landroid/os/Parcelable;", "imageUrl", "", "iconImageUrl", "style", "title", "body", "channelId", "campaignId", "sid", "smallIconResourceId", "", "colorResourceId", "collapseId", "operation", "actions", "defaultAction", "inapp", "rootParams", "", "u", "message_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getImageUrl", "()Ljava/lang/String;", "getIconImageUrl", "getStyle", "getTitle", "getBody", "getChannelId", "getCampaignId", "getSid", "getSmallIconResourceId", "()I", "getColorResourceId", "getCollapseId", "getOperation", "getActions", "getDefaultAction", "getInapp", "getRootParams", "()Ljava/util/Map;", "getU", "getMessage_id", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class h implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f35767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f35768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f35769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f35770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f35771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f35772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f35773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f35774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f35775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f35776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f35777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f35778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final String f35779m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final String f35780n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final String f35781o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f35782p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final String f35783q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final String f35784r;

    /* JADX INFO: compiled from: NotificationData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<h> {
        @Override // android.os.Parcelable.Creator
        public final h createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            int i10 = parcel.readInt();
            int i11 = parcel.readInt();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            int i12 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i12);
            int i13 = 0;
            while (i13 != i12) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
                i13++;
                i12 = i12;
                string11 = string11;
            }
            return new h(string, string2, string3, string4, string5, string6, string7, string8, i10, i11, string9, string10, string11, string12, string13, linkedHashMap, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull String sid, int i10, int i11, @NotNull String collapseId, @NotNull String operation, @Nullable String str8, @Nullable String str9, @Nullable String str10, @NotNull Map<String, String> rootParams, @NotNull String u10, @NotNull String message_id) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(collapseId, "collapseId");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(rootParams, "rootParams");
        Intrinsics.checkNotNullParameter(u10, "u");
        Intrinsics.checkNotNullParameter(message_id, "message_id");
        this.f35767a = str;
        this.f35768b = str2;
        this.f35769c = str3;
        this.f35770d = str4;
        this.f35771e = str5;
        this.f35772f = str6;
        this.f35773g = str7;
        this.f35774h = sid;
        this.f35775i = i10;
        this.f35776j = i11;
        this.f35777k = collapseId;
        this.f35778l = operation;
        this.f35779m = str8;
        this.f35780n = str9;
        this.f35781o = str10;
        this.f35782p = rootParams;
        this.f35783q = u10;
        this.f35784r = message_id;
    }

    public /* synthetic */ h(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, int i11, String str9, String str10, String str11, String str12, String str13, Map map, String str14, String str15, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? null : str5, (i12 & 32) != 0 ? null : str6, (i12 & 64) != 0 ? null : str7, str8, i10, i11, str9, str10, (i12 & 4096) != 0 ? null : str11, (i12 & Segment.SIZE) != 0 ? null : str12, (i12 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str13, (i12 & RecognitionOptions.TEZ_CODE) != 0 ? I.f() : map, str14, str15);
    }

    public static h a(h hVar, String str, String str2, String str3, String str4, int i10) {
        String str5 = (i10 & 8) != 0 ? hVar.f35770d : str;
        String str6 = (i10 & 16) != 0 ? hVar.f35771e : str2;
        String str7 = (i10 & 32) != 0 ? hVar.f35772f : str3;
        String str8 = (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? hVar.f35781o : str4;
        String sid = hVar.f35774h;
        Intrinsics.checkNotNullParameter(sid, "sid");
        String collapseId = hVar.f35777k;
        Intrinsics.checkNotNullParameter(collapseId, "collapseId");
        String operation = hVar.f35778l;
        Intrinsics.checkNotNullParameter(operation, "operation");
        Map<String, String> rootParams = hVar.f35782p;
        Intrinsics.checkNotNullParameter(rootParams, "rootParams");
        String u10 = hVar.f35783q;
        Intrinsics.checkNotNullParameter(u10, "u");
        String message_id = hVar.f35784r;
        Intrinsics.checkNotNullParameter(message_id, "message_id");
        return new h(hVar.f35767a, hVar.f35768b, hVar.f35769c, str5, str6, str7, hVar.f35773g, sid, hVar.f35775i, hVar.f35776j, collapseId, operation, hVar.f35779m, hVar.f35780n, str8, rootParams, u10, message_id);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof h)) {
            return false;
        }
        h hVar = (h) other;
        return Intrinsics.a(this.f35767a, hVar.f35767a) && Intrinsics.a(this.f35768b, hVar.f35768b) && Intrinsics.a(this.f35769c, hVar.f35769c) && Intrinsics.a(this.f35770d, hVar.f35770d) && Intrinsics.a(this.f35771e, hVar.f35771e) && Intrinsics.a(this.f35772f, hVar.f35772f) && Intrinsics.a(this.f35773g, hVar.f35773g) && Intrinsics.a(this.f35774h, hVar.f35774h) && this.f35775i == hVar.f35775i && this.f35776j == hVar.f35776j && Intrinsics.a(this.f35777k, hVar.f35777k) && Intrinsics.a(this.f35778l, hVar.f35778l) && Intrinsics.a(this.f35779m, hVar.f35779m) && Intrinsics.a(this.f35780n, hVar.f35780n) && Intrinsics.a(this.f35781o, hVar.f35781o) && Intrinsics.a(this.f35782p, hVar.f35782p) && Intrinsics.a(this.f35783q, hVar.f35783q) && Intrinsics.a(this.f35784r, hVar.f35784r);
    }

    public final int hashCode() {
        String str = this.f35767a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f35768b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35769c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f35770d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f35771e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f35772f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f35773g;
        int iA = i.a(i.a(p183l7.h.e(this.f35776j, p183l7.h.e(this.f35775i, i.a((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.f35774h), 31), 31), 31, this.f35777k), 31, this.f35778l);
        String str8 = this.f35779m;
        int iHashCode7 = (iA + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f35780n;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f35781o;
        return this.f35784r.hashCode() + i.a(z.c(this.f35782p, (iHashCode8 + (str10 != null ? str10.hashCode() : 0)) * 31, 31), 31, this.f35783q);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NotificationData(imageUrl=");
        sb2.append(this.f35767a);
        sb2.append(", iconImageUrl=");
        sb2.append(this.f35768b);
        sb2.append(", style=");
        sb2.append(this.f35769c);
        sb2.append(", title=");
        sb2.append(this.f35770d);
        sb2.append(", body=");
        sb2.append(this.f35771e);
        sb2.append(", channelId=");
        sb2.append(this.f35772f);
        sb2.append(", campaignId=");
        sb2.append(this.f35773g);
        sb2.append(", sid=");
        sb2.append(this.f35774h);
        sb2.append(", smallIconResourceId=");
        sb2.append(this.f35775i);
        sb2.append(", colorResourceId=");
        sb2.append(this.f35776j);
        sb2.append(", collapseId=");
        sb2.append(this.f35777k);
        sb2.append(", operation=");
        sb2.append(this.f35778l);
        sb2.append(", actions=");
        sb2.append(this.f35779m);
        sb2.append(", defaultAction=");
        sb2.append(this.f35780n);
        sb2.append(", inapp=");
        sb2.append(this.f35781o);
        sb2.append(", rootParams=");
        sb2.append(this.f35782p);
        sb2.append(", u=");
        sb2.append(this.f35783q);
        sb2.append(", message_id=");
        return p246p8.a.h(this.f35784r, ")", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f35767a);
        dest.writeString(this.f35768b);
        dest.writeString(this.f35769c);
        dest.writeString(this.f35770d);
        dest.writeString(this.f35771e);
        dest.writeString(this.f35772f);
        dest.writeString(this.f35773g);
        dest.writeString(this.f35774h);
        dest.writeInt(this.f35775i);
        dest.writeInt(this.f35776j);
        dest.writeString(this.f35777k);
        dest.writeString(this.f35778l);
        dest.writeString(this.f35779m);
        dest.writeString(this.f35780n);
        dest.writeString(this.f35781o);
        Map<String, String> map = this.f35782p;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeString(this.f35783q);
        dest.writeString(this.f35784r);
    }
}
