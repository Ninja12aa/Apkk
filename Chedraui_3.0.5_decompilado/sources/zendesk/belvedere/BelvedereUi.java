package zendesk.belvedere;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import zendesk.belvedere.PermissionManager;

/* loaded from: classes3.dex */
public class BelvedereUi {
    private static final String EXTRA_MEDIA_INTENT = "extra_intent";
    private static final String FRAGMENT_TAG = "BelvedereDialog";
    private static final String FRAGMENT_TAG_POPUP = "belvedere_image_stream";

    public static ImageStreamBuilder imageStream(Context context) {
        return new ImageStreamBuilder(context);
    }

    public static ImageStream install(AppCompatActivity appCompatActivity) {
        ImageStream imageStream;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag(FRAGMENT_TAG_POPUP);
        if (findFragmentByTag instanceof ImageStream) {
            imageStream = (ImageStream) findFragmentByTag;
        } else {
            imageStream = new ImageStream();
            supportFragmentManager.beginTransaction().add(imageStream, FRAGMENT_TAG_POPUP).commitNow();
        }
        imageStream.setKeyboardHelper(KeyboardHelper.inject(appCompatActivity));
        return imageStream;
    }

    /* loaded from: classes3.dex */
    public static class ImageStreamBuilder {
        private final Context context;
        private List<MediaResult> extraItems;
        private boolean fullScreenOnly;
        private long maxFileSize;
        private List<MediaIntent> mediaIntents;
        private boolean resolveMedia;
        private List<MediaResult> selectedItems;
        private List<Integer> touchableItems;

        private ImageStreamBuilder(Context context) {
            this.resolveMedia = true;
            this.mediaIntents = new ArrayList();
            this.selectedItems = new ArrayList();
            this.extraItems = new ArrayList();
            this.touchableItems = new ArrayList();
            this.maxFileSize = -1L;
            this.fullScreenOnly = false;
            this.context = context;
        }

        public ImageStreamBuilder withCameraIntent() {
            this.mediaIntents.add(Belvedere.from(this.context).camera().build());
            return this;
        }

        public ImageStreamBuilder withDocumentIntent(String str, boolean z) {
            this.mediaIntents.add(Belvedere.from(this.context).document().allowMultiple(z).contentType(str).build());
            return this;
        }

        public ImageStreamBuilder withDocumentIntent(List<String> list, boolean z) {
            this.mediaIntents.add(Belvedere.from(this.context).document().allowMultiple(z).contentTypes(list).build());
            return this;
        }

        public ImageStreamBuilder withSelectedItems(List<MediaResult> list) {
            this.selectedItems = new ArrayList(list);
            return this;
        }

        public ImageStreamBuilder withExtraItems(List<MediaResult> list) {
            this.extraItems = new ArrayList(list);
            return this;
        }

        public ImageStreamBuilder withTouchableItems(int... iArr) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i : iArr) {
                arrayList.add(Integer.valueOf(i));
            }
            this.touchableItems = arrayList;
            return this;
        }

        public ImageStreamBuilder withMaxFileSize(long j) {
            this.maxFileSize = j;
            return this;
        }

        public ImageStreamBuilder withFullScreenOnly(boolean z) {
            this.fullScreenOnly = z;
            return this;
        }

        public void showPopup(AppCompatActivity appCompatActivity) {
            final ImageStream install = BelvedereUi.install(appCompatActivity);
            install.handlePermissions(this.mediaIntents, new PermissionManager.PermissionCallback() { // from class: zendesk.belvedere.BelvedereUi.ImageStreamBuilder.1
                @Override // zendesk.belvedere.PermissionManager.PermissionCallback
                public void onPermissionsGranted(final List<MediaIntent> list) {
                    final FragmentActivity activity = install.getActivity();
                    if (activity == null || activity.isChangingConfigurations()) {
                        return;
                    }
                    final ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
                    viewGroup.post(new Runnable() { // from class: zendesk.belvedere.BelvedereUi.ImageStreamBuilder.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            UiConfig uiConfig = new UiConfig(list, ImageStreamBuilder.this.selectedItems, ImageStreamBuilder.this.extraItems, ImageStreamBuilder.this.resolveMedia, ImageStreamBuilder.this.touchableItems, ImageStreamBuilder.this.maxFileSize, ImageStreamBuilder.this.fullScreenOnly);
                            install.setImageStreamUi(ImageStreamUi.show(activity, viewGroup, install, uiConfig), uiConfig);
                        }
                    });
                }

                @Override // zendesk.belvedere.PermissionManager.PermissionCallback
                public void onPermissionsDenied() {
                    FragmentActivity activity = install.getActivity();
                    if (activity != null) {
                        Toast.makeText(activity, zendesk.belvedere.ui.R.string.belvedere_permissions_denied, 0).show();
                    }
                }
            });
        }
    }

    public static void showDialog(FragmentManager fragmentManager, List<MediaIntent> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        BelvedereDialog belvedereDialog = new BelvedereDialog();
        belvedereDialog.setArguments(getBundle(list, new ArrayList(0), new ArrayList(0), true, new ArrayList(0)));
        belvedereDialog.show(fragmentManager, FRAGMENT_TAG);
    }

    public static void showDialog(FragmentManager fragmentManager, MediaIntent... mediaIntentArr) {
        if (mediaIntentArr == null || mediaIntentArr.length == 0) {
            return;
        }
        showDialog(fragmentManager, (List<MediaIntent>) Arrays.asList(mediaIntentArr));
    }

    private static Bundle getBundle(List<MediaIntent> list, List<MediaResult> list2, List<MediaResult> list3, boolean z, List<Integer> list4) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        if (list3 != null) {
            arrayList3.addAll(list3);
        }
        UiConfig uiConfig = new UiConfig(arrayList, arrayList2, arrayList3, z, list4, -1L, false);
        Bundle bundle = new Bundle();
        bundle.putParcelable(EXTRA_MEDIA_INTENT, uiConfig);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static UiConfig getUiConfig(Bundle bundle) {
        UiConfig uiConfig = (UiConfig) bundle.getParcelable(EXTRA_MEDIA_INTENT);
        return uiConfig == null ? new UiConfig() : uiConfig;
    }

    /* loaded from: classes3.dex */
    public static class UiConfig implements Parcelable {
        public static final Parcelable.Creator<UiConfig> CREATOR = new Parcelable.Creator<UiConfig>() { // from class: zendesk.belvedere.BelvedereUi.UiConfig.1
            @Override // android.os.Parcelable.Creator
            public UiConfig createFromParcel(Parcel parcel) {
                return new UiConfig(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public UiConfig[] newArray(int i) {
                return new UiConfig[i];
            }
        };
        private final List<MediaResult> extraItems;
        private final boolean fullScreenOnly;
        private final List<MediaIntent> intents;
        private final long maxFileSize;
        private final boolean resolveMedia;
        private final List<MediaResult> selectedItems;
        private final List<Integer> touchableElements;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        UiConfig() {
            this.intents = new ArrayList();
            this.selectedItems = new ArrayList();
            this.extraItems = new ArrayList();
            this.touchableElements = new ArrayList();
            this.resolveMedia = true;
            this.maxFileSize = -1L;
            this.fullScreenOnly = false;
        }

        UiConfig(List<MediaIntent> list, List<MediaResult> list2, List<MediaResult> list3, boolean z, List<Integer> list4, long j, boolean z2) {
            this.intents = list;
            this.selectedItems = list2;
            this.extraItems = list3;
            this.resolveMedia = z;
            this.touchableElements = list4;
            this.maxFileSize = j;
            this.fullScreenOnly = z2;
        }

        UiConfig(Parcel parcel) {
            this.intents = parcel.createTypedArrayList(MediaIntent.CREATOR);
            this.selectedItems = parcel.createTypedArrayList(MediaResult.CREATOR);
            this.extraItems = parcel.createTypedArrayList(MediaResult.CREATOR);
            ArrayList arrayList = new ArrayList();
            this.touchableElements = arrayList;
            parcel.readList(arrayList, Integer.class.getClassLoader());
            this.resolveMedia = parcel.readInt() == 1;
            this.maxFileSize = parcel.readLong();
            this.fullScreenOnly = parcel.readInt() == 1;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<MediaIntent> getIntents() {
            return this.intents;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<MediaResult> getSelectedItems() {
            return this.selectedItems;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<MediaResult> getExtraItems() {
            return this.extraItems;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<Integer> getTouchableElements() {
            return this.touchableElements;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public long getMaxFileSize() {
            return this.maxFileSize;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean showFullScreenOnly() {
            return this.fullScreenOnly;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeTypedList(this.intents);
            parcel.writeTypedList(this.selectedItems);
            parcel.writeTypedList(this.extraItems);
            parcel.writeList(this.touchableElements);
            parcel.writeInt(this.resolveMedia ? 1 : 0);
            parcel.writeLong(this.maxFileSize);
            parcel.writeInt(this.fullScreenOnly ? 1 : 0);
        }
    }
}
