package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final IntentSender f941a;

    /* renamed from: b, reason: collision with root package name */
    private final Intent f942b;

    /* renamed from: c, reason: collision with root package name */
    private final int f943c;

    /* renamed from: d, reason: collision with root package name */
    private final int f944d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private IntentSender f945a;

        /* renamed from: b, reason: collision with root package name */
        private Intent f946b;

        /* renamed from: c, reason: collision with root package name */
        private int f947c;

        /* renamed from: d, reason: collision with root package name */
        private int f948d;

        public b(IntentSender intentSender) {
            this.f945a = intentSender;
        }

        public e a() {
            return new e(this.f945a, this.f946b, this.f947c, this.f948d);
        }

        public b b(Intent intent) {
            this.f946b = intent;
            return this;
        }

        public b c(int i10, int i11) {
            this.f948d = i10;
            this.f947c = i11;
            return this;
        }
    }

    e(IntentSender intentSender, Intent intent, int i10, int i11) {
        this.f941a = intentSender;
        this.f942b = intent;
        this.f943c = i10;
        this.f944d = i11;
    }

    public Intent a() {
        return this.f942b;
    }

    public int b() {
        return this.f943c;
    }

    public int c() {
        return this.f944d;
    }

    public IntentSender d() {
        return this.f941a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f941a, i10);
        parcel.writeParcelable(this.f942b, i10);
        parcel.writeInt(this.f943c);
        parcel.writeInt(this.f944d);
    }

    e(Parcel parcel) {
        this.f941a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f942b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f943c = parcel.readInt();
        this.f944d = parcel.readInt();
    }
}
