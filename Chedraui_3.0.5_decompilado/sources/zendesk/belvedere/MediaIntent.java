package zendesk.belvedere;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class MediaIntent implements Parcelable {
    public static final Parcelable.Creator<MediaIntent> CREATOR = new Parcelable.Creator<MediaIntent>() { // from class: zendesk.belvedere.MediaIntent.1
        @Override // android.os.Parcelable.Creator
        public MediaIntent createFromParcel(Parcel parcel) {
            return new MediaIntent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MediaIntent[] newArray(int i) {
            return new MediaIntent[i];
        }
    };
    static final int TARGET_CAMERA = 2;
    static final int TARGET_DOCUMENT = 1;
    private final Intent intent;
    private final boolean isAvailable;
    private final String permission;
    private final int requestCode;
    private final int target;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaIntent notAvailable() {
        return new MediaIntent(-1, null, null, false, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaIntent(int i, Intent intent, String str, boolean z, int i2) {
        this.requestCode = i;
        this.intent = intent;
        this.permission = str;
        this.isAvailable = z;
        this.target = i2;
    }

    public void open(Fragment fragment) {
        fragment.startActivityForResult(this.intent, this.requestCode);
    }

    public void open(Activity activity) {
        activity.startActivityForResult(this.intent, this.requestCode);
    }

    public String getPermission() {
        return this.permission;
    }

    public Intent getIntent() {
        return this.intent;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public int getTarget() {
        return this.target;
    }

    int getRequestCode() {
        return this.requestCode;
    }

    /* loaded from: classes3.dex */
    public static class DocumentIntentBuilder {
        private final MediaSource mediaSource;
        private final int requestCode;
        String contentType = "*/*";
        List<String> additionalTypes = new ArrayList();
        boolean allowMultiple = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        public DocumentIntentBuilder(int i, MediaSource mediaSource) {
            this.mediaSource = mediaSource;
            this.requestCode = i;
        }

        public MediaIntent build() {
            return this.mediaSource.getGalleryIntent(this.requestCode, this.contentType, this.allowMultiple, this.additionalTypes);
        }

        public DocumentIntentBuilder contentType(String str) {
            this.contentType = str;
            this.additionalTypes = new ArrayList();
            return this;
        }

        public DocumentIntentBuilder contentTypes(List<String> list) {
            this.contentType = "*/*";
            ArrayList arrayList = new ArrayList();
            this.additionalTypes = arrayList;
            arrayList.addAll(list);
            return this;
        }

        public DocumentIntentBuilder allowMultiple(boolean z) {
            this.allowMultiple = z;
            return this;
        }

        public void open(Fragment fragment) {
            build().open(fragment);
        }

        public void open(Activity activity) {
            build().open(activity);
        }
    }

    /* loaded from: classes3.dex */
    public static class CameraIntentBuilder {
        private final IntentRegistry intentRegistry;
        private final MediaSource mediaSource;
        private final int requestCode;
        private boolean video = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        public CameraIntentBuilder(int i, MediaSource mediaSource, IntentRegistry intentRegistry) {
            this.requestCode = i;
            this.mediaSource = mediaSource;
            this.intentRegistry = intentRegistry;
        }

        public MediaIntent build() {
            Pair<MediaIntent, MediaResult> cameraIntent = this.mediaSource.getCameraIntent(this.requestCode);
            MediaIntent mediaIntent = cameraIntent.first;
            MediaResult mediaResult = cameraIntent.second;
            if (mediaIntent.isAvailable()) {
                this.intentRegistry.updateRequestCode(this.requestCode, mediaResult);
            }
            return mediaIntent;
        }

        public void open(Fragment fragment) {
            build().open(fragment);
        }

        public void open(Activity activity) {
            build().open(activity);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.requestCode);
        parcel.writeParcelable(this.intent, i);
        parcel.writeString(this.permission);
        parcel.writeBooleanArray(new boolean[]{this.isAvailable});
        parcel.writeInt(this.target);
    }

    MediaIntent(Parcel parcel) {
        this.requestCode = parcel.readInt();
        this.intent = (Intent) parcel.readParcelable(MediaIntent.class.getClassLoader());
        this.permission = parcel.readString();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.isAvailable = zArr[0];
        this.target = parcel.readInt();
    }
}
