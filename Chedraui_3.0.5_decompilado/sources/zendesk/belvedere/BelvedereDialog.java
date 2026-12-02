package zendesk.belvedere;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class BelvedereDialog extends AppCompatDialogFragment {
    private static final int REQUEST_ID = 1212;
    private static final String STATE_WAITING_FOR_PERMISSION = "waiting_for_permission";
    private ListView listView;
    private List<MediaIntent> mediaIntents;
    private PermissionStorage preferences;
    private MediaIntent waitingForPermission;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public interface StartActivity {
        Context getContext();

        void startActivity(MediaIntent mediaIntent);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(zendesk.belvedere.ui.R.layout.belvedere_dialog, viewGroup, false);
        this.listView = (ListView) inflate.findViewById(zendesk.belvedere.ui.R.id.belvedere_dialog_listview);
        return inflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.preferences = new PermissionStorage(requireContext());
        if (bundle != null) {
            this.waitingForPermission = (MediaIntent) bundle.getParcelable(STATE_WAITING_FOR_PERMISSION);
        }
        setStyle(1, getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        List<MediaIntent> mediaIntents = getMediaIntents();
        this.mediaIntents = mediaIntents;
        fillList(mediaIntents);
    }

    private void askForPermission(MediaIntent mediaIntent) {
        this.waitingForPermission = mediaIntent;
        requestPermissions(new String[]{mediaIntent.getPermission()}, REQUEST_ID);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        MediaIntent mediaIntent;
        if (i == REQUEST_ID && (mediaIntent = this.waitingForPermission) != null && !TextUtils.isEmpty(mediaIntent.getPermission())) {
            if (strArr.length <= 0 || !strArr[0].equals(this.waitingForPermission.getPermission())) {
                return;
            }
            if (iArr.length > 0 && iArr[0] == 0) {
                if (getParentFragment() != null) {
                    this.waitingForPermission.open(getParentFragment());
                } else if (getActivity() != null) {
                    this.waitingForPermission.open(getActivity());
                }
                dismissAllowingStateLoss();
            } else if (iArr.length > 0 && iArr[0] == -1 && !shouldShowRequestPermissionRationale(this.waitingForPermission.getPermission())) {
                this.preferences.neverEverAskForThatPermissionAgain(this.waitingForPermission.getPermission());
                List<MediaIntent> mediaIntents = getMediaIntents();
                this.mediaIntents = mediaIntents;
                fillList(mediaIntents);
            }
            this.waitingForPermission = null;
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(STATE_WAITING_FOR_PERMISSION, this.waitingForPermission);
    }

    private void fillList(List<MediaIntent> list) {
        if (getParentFragment() != null) {
            final Fragment parentFragment = getParentFragment();
            fillListView(new StartActivity() { // from class: zendesk.belvedere.BelvedereDialog.1
                @Override // zendesk.belvedere.BelvedereDialog.StartActivity
                public void startActivity(MediaIntent mediaIntent) {
                    mediaIntent.open(parentFragment);
                }

                @Override // zendesk.belvedere.BelvedereDialog.StartActivity
                public Context getContext() {
                    return parentFragment.getContext();
                }
            }, list);
        } else if (getActivity() != null) {
            final FragmentActivity activity = getActivity();
            fillListView(new StartActivity() { // from class: zendesk.belvedere.BelvedereDialog.2
                @Override // zendesk.belvedere.BelvedereDialog.StartActivity
                public void startActivity(MediaIntent mediaIntent) {
                    mediaIntent.open(activity);
                }

                @Override // zendesk.belvedere.BelvedereDialog.StartActivity
                public Context getContext() {
                    return activity;
                }
            }, list);
        } else if (isAdded()) {
            dismiss();
        }
    }

    private void fillListView(final StartActivity startActivity, List<MediaIntent> list) {
        this.listView.setAdapter((ListAdapter) new Adapter(startActivity.getContext(), zendesk.belvedere.ui.R.layout.belvedere_dialog_row, list));
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: zendesk.belvedere.BelvedereDialog.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (view.getTag() instanceof MediaIntent) {
                    BelvedereDialog.this.openBelvedereIntent((MediaIntent) view.getTag(), startActivity);
                }
            }
        });
        if (list.size() == 0) {
            dismissAllowingStateLoss();
        } else if (list.size() == 1) {
            openBelvedereIntent(list.get(0), startActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openBelvedereIntent(MediaIntent mediaIntent, StartActivity startActivity) {
        if (TextUtils.isEmpty(mediaIntent.getPermission())) {
            startActivity.startActivity(mediaIntent);
            dismiss();
        } else {
            askForPermission(mediaIntent);
        }
    }

    private List<MediaIntent> getMediaIntents() {
        List<MediaIntent> intents = BelvedereUi.getUiConfig(requireArguments()).getIntents();
        ArrayList arrayList = new ArrayList();
        for (MediaIntent mediaIntent : intents) {
            if (TextUtils.isEmpty(mediaIntent.getPermission()) || !this.preferences.shouldINeverEverAskForThatPermissionAgain(mediaIntent.getPermission()) || mediaIntent.isAvailable()) {
                arrayList.add(mediaIntent);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class Adapter extends ArrayAdapter<MediaIntent> {
        private Context context;

        Adapter(Context context, int i, List<MediaIntent> list) {
            super(context, i, list);
            this.context = context;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(this.context).inflate(zendesk.belvedere.ui.R.layout.belvedere_dialog_row, viewGroup, false);
            }
            MediaIntent item = getItem(i);
            AttachmentSource from = AttachmentSource.from(item, this.context);
            ((ImageView) view.findViewById(zendesk.belvedere.ui.R.id.belvedere_dialog_row_image)).setImageDrawable(ContextCompat.getDrawable(this.context, from.getDrawable()));
            ((TextView) view.findViewById(zendesk.belvedere.ui.R.id.belvedere_dialog_row_text)).setText(from.getText());
            view.setTag(item);
            return view;
        }
    }

    /* loaded from: classes3.dex */
    private static class AttachmentSource {
        private final int drawable;
        private final String text;

        public static AttachmentSource from(MediaIntent mediaIntent, Context context) {
            if (mediaIntent.getTarget() == 2) {
                return new AttachmentSource(zendesk.belvedere.ui.R.drawable.belvedere_ic_camera, context.getString(zendesk.belvedere.ui.R.string.belvedere_dialog_camera));
            }
            if (mediaIntent.getTarget() == 1) {
                return new AttachmentSource(zendesk.belvedere.ui.R.drawable.belvedere_ic_image, context.getString(zendesk.belvedere.ui.R.string.belvedere_dialog_gallery));
            }
            return new AttachmentSource(-1, "");
        }

        private AttachmentSource(int i, String str) {
            this.drawable = i;
            this.text = str;
        }

        public int getDrawable() {
            return this.drawable;
        }

        public String getText() {
            return this.text;
        }
    }
}
