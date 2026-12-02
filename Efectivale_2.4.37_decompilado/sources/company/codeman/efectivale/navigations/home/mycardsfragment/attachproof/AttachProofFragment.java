package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof;

import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.viewpager.widget.ViewPager;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.UploadFileResponse;
import company.codeman.efectivale.navigations.home.cardmanagement.beans.DecimalsInputFilter;
import company.codeman.efectivale.navigations.home.mycardsfragment.adapter.ViewPagerAdapterVoucher;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.beans.AssignReceiptData;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.ui.EfectivaleViewPager;
import company.codeman.efectivale.utils.DialogBuilder;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AttachProofFragment extends BaseFragmentMVP<BaseModelEmpty, AttachProofView, AttachProofPresenter> implements AttachProofView {
    private int actualPosition;
    private ViewPagerAdapterVoucher adapterVoucher;
    private List<Bitmap> bitmapList;
    private List<String> bitmapPathList;

    @BindView
    Button btnCancel;

    @BindView
    Button btnSalve;
    private ImageView[] dots;

    @BindView
    EfectivaleEditText etAmount;

    @BindView
    EfectivaleEditText etNameVoucher;
    private int idReceipt;
    private int idTransacion;

    @BindView
    LinearLayout llErrorEmptyAmount;

    @BindView
    LinearLayout llErrorEmptyNameVoucher;

    @BindView
    LinearLayout llIndicators;
    private String mCurrentPhotoPath;
    private ProgressDialog progressDialog;

    @BindView
    TextInputLayout tilAmount;

    @BindView
    TextInputLayout tilNameVoucher;

    @BindView
    EfectivaleTextView tvAddImage;

    @BindView
    EfectivaleTextView tvDeleteImage;

    @BindView
    EfectivaleViewPager vpVoucher;
    private int previousPosition = 0;
    private int nextBitmap = 0;
    private boolean isAddFile = false;
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.btn_cancel_attach_proof /* 2131361928 */:
                    DialogBuilder.g(AttachProofFragment.this.getString(R.string.label_cancel_upload_file), AttachProofFragment.this.getString(R.string.action_acept), AttachProofFragment.this.getString(R.string.action_cancels), AttachProofFragment.this.getActivity(), false, AttachProofFragment.this.actionCancelBack);
                    return;
                case R.id.btn_salve_attach_proof /* 2131361953 */:
                    if (AttachProofFragment.this.isValidateForm()) {
                        AttachProofFragment.this.showLoading();
                        AttachProofPresenter attachProofPresenter = (AttachProofPresenter) AttachProofFragment.this.getPresenter();
                        AttachProofFragment attachProofFragment = AttachProofFragment.this;
                        attachProofPresenter.uploadFile(attachProofFragment.bitmapToBase64((Bitmap) attachProofFragment.bitmapList.get(0)), true, null, AttachProofFragment.this.etNameVoucher.getText().toString(), Float.parseFloat(AttachProofFragment.this.etAmount.getText().toString()));
                        return;
                    }
                    return;
                case R.id.tv_add_image /* 2131362928 */:
                    if (AttachProofFragment.this.bitmapList.size() < 10) {
                        if (ContextCompat.a(((BaseFragmentMVP) AttachProofFragment.this).context, "android.permission.CAMERA") != -1 && ContextCompat.a(((BaseFragmentMVP) AttachProofFragment.this).context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                            AttachProofFragment.this.openCamera();
                            return;
                        } else {
                            ActivityCompat.r(((BaseFragmentMVP) AttachProofFragment.this).context, new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, 20001);
                            return;
                        }
                    }
                    DialogBuilder.h(AttachProofFragment.this.getString(R.string.toast_max_photo));
                    return;
                case R.id.tv_delete_image /* 2131362968 */:
                    if (AttachProofFragment.this.isAddFile) {
                        DialogBuilder.g(AttachProofFragment.this.getString(R.string.label_delete_file), AttachProofFragment.this.getString(R.string.action_acept), AttachProofFragment.this.getString(R.string.action_cancels), AttachProofFragment.this.getActivity(), false, AttachProofFragment.this.actionDeleteFile);
                        return;
                    } else {
                        DialogBuilder.h(AttachProofFragment.this.getString(R.string.toast_not_photo));
                        return;
                    }
                default:
                    return;
            }
        }
    };
    public ViewPager.OnPageChangeListener viewPagerListener = new ViewPager.OnPageChangeListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment.2
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i6) {
            AttachProofFragment.this.actualPosition = i6;
            try {
                if (AttachProofFragment.this.previousPosition < i6) {
                    AttachProofFragment.this.dots[i6 - 1].setImageResource(2131230998);
                } else {
                    AttachProofFragment.this.dots[i6 + 1].setImageResource(2131230998);
                }
                AttachProofFragment.this.dots[i6].setImageResource(2131230925);
                AttachProofFragment.this.previousPosition = i6;
            } catch (Exception unused) {
                AttachProofFragment.this.dots[i6].setImageResource(2131230925);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i6) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i6, float f6, int i7) {
        }
    };
    private TextWatcher onTextWatcherListener = new TextWatcher() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment.3
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (!AttachProofFragment.this.etNameVoucher.getText().toString().isEmpty() && AttachProofFragment.this.etNameVoucher.getText().toString().length() >= 10) {
                q activity = AttachProofFragment.this.getActivity();
                AttachProofFragment attachProofFragment = AttachProofFragment.this;
                h.b(activity, attachProofFragment.llErrorEmptyNameVoucher, attachProofFragment.tilNameVoucher, attachProofFragment.etNameVoucher);
            } else {
                q activity2 = AttachProofFragment.this.getActivity();
                AttachProofFragment attachProofFragment2 = AttachProofFragment.this;
                h.c(activity2, attachProofFragment2.llErrorEmptyNameVoucher, attachProofFragment2.tilNameVoucher, attachProofFragment2.etNameVoucher);
            }
            if (!AttachProofFragment.this.etAmount.getText().toString().equals(".")) {
                if (!AttachProofFragment.this.etAmount.getText().toString().isEmpty() && AttachProofFragment.this.etAmount.getText().toString().length() >= 2) {
                    q activity3 = AttachProofFragment.this.getActivity();
                    AttachProofFragment attachProofFragment3 = AttachProofFragment.this;
                    h.b(activity3, attachProofFragment3.llErrorEmptyAmount, attachProofFragment3.tilAmount, attachProofFragment3.etAmount);
                    return;
                } else {
                    q activity4 = AttachProofFragment.this.getActivity();
                    AttachProofFragment attachProofFragment4 = AttachProofFragment.this;
                    h.c(activity4, attachProofFragment4.llErrorEmptyAmount, attachProofFragment4.tilAmount, attachProofFragment4.etAmount);
                    return;
                }
            }
            q activity5 = AttachProofFragment.this.getActivity();
            AttachProofFragment attachProofFragment5 = AttachProofFragment.this;
            h.b(activity5, attachProofFragment5.llErrorEmptyAmount, attachProofFragment5.tilAmount, attachProofFragment5.etAmount);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    };
    private DialogBuilder.AlertAction actionCancelBack = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment.4
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            Iterator it = AttachProofFragment.this.bitmapPathList.iterator();
            while (it.hasNext()) {
                AttachProofFragment.this.deletePicture((String) it.next());
            }
            AttachProofFragment.this.getActivity().finish();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };
    private DialogBuilder.AlertAction actionRetryUploadFile = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment.5
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
            Iterator it = AttachProofFragment.this.bitmapPathList.iterator();
            while (it.hasNext()) {
                AttachProofFragment.this.deletePicture((String) it.next());
            }
            AttachProofFragment.this.getActivity().finish();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            AttachProofFragment attachProofFragment = AttachProofFragment.this;
            attachProofFragment.progressDialog = DialogBuilder.f(attachProofFragment.getString(R.string.uploading_wait_moment), AttachProofFragment.this.getContext(), AttachProofFragment.this.bitmapList.size());
            AttachProofFragment.this.progressDialog.setProgress(AttachProofFragment.this.nextBitmap);
            if (AttachProofFragment.this.idReceipt > 0) {
                AttachProofPresenter attachProofPresenter = (AttachProofPresenter) AttachProofFragment.this.getPresenter();
                AttachProofFragment attachProofFragment2 = AttachProofFragment.this;
                attachProofPresenter.uploadFile(attachProofFragment2.bitmapToBase64((Bitmap) attachProofFragment2.bitmapList.get(AttachProofFragment.this.nextBitmap)), false, String.valueOf(AttachProofFragment.this.idReceipt), AttachProofFragment.this.etNameVoucher.getText().toString(), Float.parseFloat(AttachProofFragment.this.etAmount.getText().toString()));
            } else {
                AttachProofPresenter attachProofPresenter2 = (AttachProofPresenter) AttachProofFragment.this.getPresenter();
                AttachProofFragment attachProofFragment3 = AttachProofFragment.this;
                attachProofPresenter2.uploadFile(attachProofFragment3.bitmapToBase64((Bitmap) attachProofFragment3.bitmapList.get(0)), true, null, AttachProofFragment.this.etNameVoucher.getText().toString(), Float.parseFloat(AttachProofFragment.this.etAmount.getText().toString()));
            }
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };
    private DialogBuilder.AlertAction actionRetryAssignReceipt = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment.6
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
            AttachProofFragment.this.getActivity().finish();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            AttachProofFragment.this.assignReceipt();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };
    private DialogBuilder.AlertAction actionDeleteFile = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment.7
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            if (AttachProofFragment.this.actualPosition >= 0) {
                if (AttachProofFragment.this.actualPosition >= AttachProofFragment.this.bitmapList.size()) {
                    AttachProofFragment attachProofFragment = AttachProofFragment.this;
                    attachProofFragment.actualPosition--;
                }
                AttachProofFragment attachProofFragment2 = AttachProofFragment.this;
                attachProofFragment2.deletePicture((String) attachProofFragment2.bitmapPathList.get(AttachProofFragment.this.actualPosition));
                AttachProofFragment.this.bitmapList.remove(AttachProofFragment.this.actualPosition);
                AttachProofFragment.this.bitmapPathList.remove(AttachProofFragment.this.actualPosition);
                if (AttachProofFragment.this.bitmapList.size() > 0) {
                    AttachProofFragment.this.adapterVoucher.update(AttachProofFragment.this.bitmapList);
                    AttachProofFragment.this.adapterVoucher.notifyDataSetChanged();
                    AttachProofFragment attachProofFragment3 = AttachProofFragment.this;
                    attachProofFragment3.setUiPageViewController(attachProofFragment3.bitmapList.size());
                    AttachProofFragment attachProofFragment4 = AttachProofFragment.this;
                    attachProofFragment4.vpVoucher.setCurrentItem(attachProofFragment4.actualPosition);
                    AttachProofFragment.this.dots[AttachProofFragment.this.actualPosition].setImageResource(2131230925);
                    return;
                }
                AttachProofFragment.this.vpVoucher.setVisibility(8);
                AttachProofFragment.this.llIndicators.setVisibility(8);
                AttachProofFragment.this.isAddFile = false;
                return;
            }
            AttachProofFragment.this.vpVoucher.setVisibility(8);
            AttachProofFragment.this.llIndicators.setVisibility(8);
            AttachProofFragment.this.isAddFile = false;
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void assignReceipt() {
        AssignReceiptData assignReceiptData = new AssignReceiptData();
        ArrayList arrayList = new ArrayList();
        assignReceiptData.setIdReceipt(this.idReceipt);
        assignReceiptData.setAmount(Float.parseFloat(this.etAmount.getText().toString()));
        assignReceiptData.setDescription(this.etNameVoucher.getText().toString());
        arrayList.add(assignReceiptData);
        ((AttachProofPresenter) getPresenter()).assignReceipt(arrayList, this.idTransacion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String bitmapToBase64(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    private void closeActivity() {
        hideLoading();
        Intent intent = getActivity().getIntent();
        intent.putExtra("ARG_ID_TRANSACTION_SEND", this.idTransacion);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deletePicture(String str) {
        File file = getFile(str);
        if (file != null && file.delete()) {
            this.context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
        }
    }

    private File getFile(String str) {
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            cursor = this.context.getContentResolver().query(Uri.parse(str), new String[]{"_data"}, null, null, null);
        } catch (Exception unused) {
            cursor = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            cursor.moveToFirst();
            File file = new File(cursor.getString(0));
            cursor.close();
            return file;
        } catch (Exception unused2) {
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    private Bitmap getPicture() {
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            cursor = this.context.getContentResolver().query(Uri.parse(this.mCurrentPhotoPath), new String[]{"_data"}, null, null, null);
            try {
                cursor.moveToFirst();
                Bitmap decodeFile = BitmapFactory.decodeFile(new File(cursor.getString(0)).getPath());
                cursor.close();
                return decodeFile;
            } catch (Exception unused) {
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidateForm() {
        if (!this.etNameVoucher.getText().toString().isEmpty() && this.etNameVoucher.getText().toString().length() >= 2) {
            h.b(getActivity(), this.llErrorEmptyNameVoucher, this.tilNameVoucher, this.etNameVoucher);
            if (!this.etAmount.getText().toString().isEmpty() && !this.etAmount.getText().toString().equals(".") && this.etAmount.getText().toString().length() >= 2 && Float.parseFloat(this.etAmount.getText().toString()) > 0.0f) {
                h.b(getActivity(), this.llErrorEmptyAmount, this.tilAmount, this.etAmount);
                if (this.bitmapList.size() >= 1) {
                    return true;
                }
                DialogBuilder.h(getString(R.string.toast_add_photo));
                return false;
            }
            h.c(getActivity(), this.llErrorEmptyAmount, this.tilAmount, this.etAmount);
            return false;
        }
        h.c(getActivity(), this.llErrorEmptyNameVoucher, this.tilNameVoucher, this.etNameVoucher);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCamera() {
        String str;
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("mime_type", "image/jpg");
        Uri insert = this.context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(this.context.getPackageManager()) != null) {
            if (insert != null) {
                str = insert.toString();
            } else {
                str = "";
            }
            this.mCurrentPhotoPath = str;
            intent.putExtra("output", insert);
            intent.addFlags(1);
            intent.addFlags(2);
            startActivityForResult(intent, 10002);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiPageViewController(int i6) {
        this.llIndicators.removeAllViewsInLayout();
        this.dots = new ImageView[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            this.dots[i7] = new ImageView(getContext());
            this.dots[i7].setImageDrawable(getResources().getDrawable(2131230998));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(12, 0, 12, 0);
            this.llIndicators.addView(this.dots[i7], layoutParams);
        }
        if (i6 > 1) {
            this.dots[0].setImageDrawable(getResources().getDrawable(2131230998));
        } else {
            this.dots[0].setImageDrawable(getResources().getDrawable(2131230925));
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_attach_proof;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        this.bitmapList = new ArrayList();
        this.bitmapPathList = new ArrayList();
        if (getArguments() != null) {
            this.idTransacion = getArguments().getInt("ARG_ID_TRANSACTION_SEND");
        }
        ViewPagerAdapterVoucher viewPagerAdapterVoucher = new ViewPagerAdapterVoucher(getActivity(), new ArrayList());
        this.adapterVoucher = viewPagerAdapterVoucher;
        this.vpVoucher.setAdapter(viewPagerAdapterVoucher);
        this.vpVoucher.setCurrentItem(0);
        this.vpVoucher.b(this.viewPagerListener);
        this.vpVoucher.setVisibility(8);
        this.tvAddImage.setOnClickListener(this.onClickListener);
        this.tvDeleteImage.setOnClickListener(this.onClickListener);
        this.btnSalve.setOnClickListener(this.onClickListener);
        this.btnCancel.setOnClickListener(this.onClickListener);
        this.etNameVoucher.addTextChangedListener(this.onTextWatcherListener);
        this.etAmount.addTextChangedListener(this.onTextWatcherListener);
        this.etAmount.setFilters(new InputFilter[]{new DecimalsInputFilter(5, 2, 99999.99d)});
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i6, int i7, Intent intent) {
        Bitmap picture;
        if (i6 != 10002) {
            List<Fragment> w02 = getChildFragmentManager().w0();
            if (w02 != null) {
                for (Fragment fragment : w02) {
                    if (fragment != null) {
                        fragment.onActivityResult(i6, i7, intent);
                    }
                }
            }
            super.onActivityResult(i6, i7, intent);
            return;
        }
        if (intent != null && (picture = getPicture()) != null) {
            this.bitmapList.add(picture);
            this.bitmapPathList.add(this.mCurrentPhotoPath);
            if (this.bitmapList.size() > 0) {
                if (this.vpVoucher.getVisibility() == 8 || this.llIndicators.getVisibility() == 8) {
                    this.vpVoucher.setVisibility(0);
                    this.llIndicators.setVisibility(0);
                }
                this.adapterVoucher.update(this.bitmapList);
                setUiPageViewController(this.bitmapList.size());
                this.vpVoucher.setCurrentItem(this.bitmapList.size());
            }
            this.isAddFile = true;
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofView
    public void onErrorAssignReceipt(String str) {
        hideLoading();
        DialogBuilder.g(getString(R.string.error_upload_file), getString(R.string.action_acept), getString(R.string.action_cancels), getActivity(), false, this.actionRetryAssignReceipt);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofView
    public void onErrorUploadFile(String str) {
        hideLoading();
        DialogBuilder.g(getString(R.string.error_upload_file), getString(R.string.action_retry), getString(R.string.action_cancels), getActivity(), false, this.actionRetryUploadFile);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (i6 != 20001) {
            List<Fragment> w02 = getChildFragmentManager().w0();
            if (w02 != null) {
                for (Fragment fragment : w02) {
                    if (fragment != null) {
                        fragment.onRequestPermissionsResult(i6, strArr, iArr);
                    }
                }
            }
            super.onRequestPermissionsResult(i6, strArr, iArr);
            return;
        }
        if (ContextCompat.a(this.context, "android.permission.CAMERA") == 0 && ContextCompat.a(this.context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            openCamera();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofView
    public void onSuccessAssignReceipt(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            closeActivity();
        } else {
            hideLoading();
            DialogBuilder.g(getString(R.string.error_upload_file), getString(R.string.action_acept), getString(R.string.action_cancels), getActivity(), false, this.actionRetryAssignReceipt);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofView
    public void onSuccessUploadFile(UploadFileResponse uploadFileResponse) {
        if (uploadFileResponse.getCodeResponse() == 0) {
            if (this.idReceipt == 0) {
                this.idReceipt = uploadFileResponse.getData().getIdReceipt();
            }
            if (this.bitmapList.size() > 1) {
                deletePicture(this.bitmapPathList.get(this.nextBitmap));
                int i6 = this.nextBitmap + 1;
                this.nextBitmap = i6;
                if (i6 < this.bitmapList.size()) {
                    this.progressDialog.incrementProgressBy(this.nextBitmap + 1);
                    ((AttachProofPresenter) getPresenter()).uploadFile(bitmapToBase64(this.bitmapList.get(this.nextBitmap)), false, String.valueOf(this.idReceipt), this.etNameVoucher.getText().toString(), Float.parseFloat(this.etAmount.getText().toString()));
                    return;
                } else {
                    assignReceipt();
                    return;
                }
            }
            this.progressDialog.incrementProgressBy(1);
            assignReceipt();
            return;
        }
        hideLoading();
        DialogBuilder.g(getString(R.string.error_upload_file), getString(R.string.action_retry), getString(R.string.action_cancels), getActivity(), false, this.actionRetryUploadFile);
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            return;
        }
        ProgressDialog f6 = DialogBuilder.f(getString(R.string.uploading_wait_moment), getActivity(), this.bitmapList.size());
        this.progressDialog = f6;
        f6.setProgress(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public BaseModelEmpty createPresentationModel() {
        return new BaseModelEmpty();
    }
}
