package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class IntentSenderRequest implements Parcelable {

    /* renamed from: b, reason: collision with root package name */
    private final IntentSender f570b;

    /* renamed from: e, reason: collision with root package name */
    private final Intent f571e;

    /* renamed from: f, reason: collision with root package name */
    private final int f572f;

    /* renamed from: g, reason: collision with root package name */
    private final int f573g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f569h = new b(null);

    @JvmField
    @NotNull
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final IntentSender f574a;

        /* renamed from: b, reason: collision with root package name */
        private Intent f575b;

        /* renamed from: c, reason: collision with root package name */
        private int f576c;

        /* renamed from: d, reason: collision with root package name */
        private int f577d;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Metadata
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention
        /* loaded from: classes.dex */
        private @interface Flag {
        }

        public Builder(IntentSender intentSender) {
            h.f(intentSender, "intentSender");
            this.f574a = intentSender;
        }

        public final IntentSenderRequest a() {
            return new IntentSenderRequest(this.f574a, this.f575b, this.f576c, this.f577d);
        }

        public final Builder b(Intent intent) {
            this.f575b = intent;
            return this;
        }

        public final Builder c(int i6, int i7) {
            this.f577d = i6;
            this.f576c = i7;
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest createFromParcel(Parcel parcel) {
            h.f(parcel, "inParcel");
            return new IntentSenderRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest[] newArray(int i6) {
            return new IntentSenderRequest[i6];
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i6, int i7) {
        h.f(intentSender, "intentSender");
        this.f570b = intentSender;
        this.f571e = intent;
        this.f572f = i6;
        this.f573g = i7;
    }

    public final Intent a() {
        return this.f571e;
    }

    public final int d() {
        return this.f572f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int e() {
        return this.f573g;
    }

    public final IntentSender f() {
        return this.f570b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        h.f(parcel, "dest");
        parcel.writeParcelable(this.f570b, i6);
        parcel.writeParcelable(this.f571e, i6);
        parcel.writeInt(this.f572f);
        parcel.writeInt(this.f573g);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IntentSenderRequest(Parcel parcel) {
        this((IntentSender) r0, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        h.f(parcel, "parcel");
        Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        h.c(readParcelable);
    }
}
