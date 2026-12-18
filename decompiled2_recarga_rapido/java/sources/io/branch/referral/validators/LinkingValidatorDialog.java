package io.branch.referral.validators;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.facebook.internal.ServerProtocol;
import io.branch.referral.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class LinkingValidatorDialog extends Dialog implements AdapterView.OnItemSelectedListener {
    private final Button ctaButton;
    private final LinearLayout customKVPField;
    private final Spinner linkingValidatorDropdownMenu;
    private final EditText linkingValidatorEditText;
    private final LinearLayout linkingValidatorRowsLayout;
    private final TextView linkingValidatorText;
    private String routingKey;
    private ROUTING_TYPE routingType;
    private String routingValue;
    private LinkingValidatorDialogRowItem row1;
    private LinkingValidatorDialogRowItem row2;
    private LinkingValidatorDialogRowItem row3;
    private LinkingValidatorDialogRowItem row4;
    private LinkingValidatorDialogRowItem row5;
    private LinkingValidatorDialogRowItem row6;
    private int step;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public enum ROUTING_TYPE {
        CANONICAL_URL,
        DEEPLINK_PATH,
        CUSTOM
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public LinkingValidatorDialog(Context context) {
        super(context);
        this.step = 1;
        this.routingKey = "";
        this.routingValue = "";
        requestWindowFeature(1);
        setContentView(R.layout.dialog_linking_validator);
        Spinner spinner = (Spinner) findViewById(R.id.linkingValidatorDropdownMenu);
        this.linkingValidatorDropdownMenu = spinner;
        ArrayList arrayList = new ArrayList();
        arrayList.add(LinkingValidatorConstants.canonicalUrlKey);
        arrayList.add("$deeplink_path");
        arrayList.add("other (custom)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(this);
        Button button = (Button) findViewById(R.id.linkingValidatorButton);
        this.ctaButton = button;
        button.setText(LinkingValidatorConstants.step1ButtonText);
        button.setOnClickListener(new View.OnClickListener() { // from class: io.branch.referral.validators.LinkingValidatorDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkingValidatorDialog.this.m828xee9830e7(view);
            }
        });
        this.linkingValidatorText = (TextView) findViewById(R.id.linkingValidatorText);
        EditText editText = (EditText) findViewById(R.id.linkingValidatorEditText);
        this.linkingValidatorEditText = editText;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.customKVPField);
        this.customKVPField = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.linkingValidatorRows);
        this.linkingValidatorRowsLayout = linearLayout2;
        editText.setVisibility(8);
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(8);
        this.routingType = ROUTING_TYPE.CANONICAL_URL;
        this.row1 = (LinkingValidatorDialogRowItem) findViewById(R.id.linkingValidatorRow1);
        this.row2 = (LinkingValidatorDialogRowItem) findViewById(R.id.linkingValidatorRow2);
        this.row3 = (LinkingValidatorDialogRowItem) findViewById(R.id.linkingValidatorRow3);
        this.row4 = (LinkingValidatorDialogRowItem) findViewById(R.id.linkingValidatorRow4);
        this.row5 = (LinkingValidatorDialogRowItem) findViewById(R.id.linkingValidatorRow5);
        this.row6 = (LinkingValidatorDialogRowItem) findViewById(R.id.linkingValidatorRow6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$new$0$io-branch-referral-validators-LinkingValidatorDialog, reason: not valid java name */
    public /* synthetic */ void m828xee9830e7(View view) {
        int i = this.step;
        if (i == 1) {
            LoadStep2Screen();
        } else if (i == 2) {
            GenerateBranchLinks();
        } else {
            if (i != 3) {
                return;
            }
            CloseDialog();
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        String obj = adapterView.getItemAtPosition(i).toString();
        obj.hashCode();
        char c = 65535;
        switch (obj.hashCode()) {
            case -1332004672:
                if (obj.equals("other (custom)")) {
                    c = 0;
                    break;
                }
                break;
            case 889094202:
                if (obj.equals("$deeplink_path")) {
                    c = 1;
                    break;
                }
                break;
            case 1102666240:
                if (obj.equals(LinkingValidatorConstants.canonicalUrlKey)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.routingType = ROUTING_TYPE.CUSTOM;
                return;
            case 1:
                this.routingType = ROUTING_TYPE.DEEPLINK_PATH;
                return;
            case 2:
                this.routingType = ROUTING_TYPE.CANONICAL_URL;
                return;
            default:
                return;
        }
    }

    void LoadStep2Screen() {
        this.step++;
        this.ctaButton.setText(LinkingValidatorConstants.step2ButtonText);
        this.linkingValidatorDropdownMenu.setVisibility(8);
        int ordinal = this.routingType.ordinal();
        if (ordinal == 0) {
            this.linkingValidatorEditText.setVisibility(0);
            this.linkingValidatorText.setText(LinkingValidatorConstants.canonicalURLPromptText);
        } else if (ordinal == 1) {
            this.linkingValidatorEditText.setVisibility(0);
            this.linkingValidatorText.setText(LinkingValidatorConstants.deeplinkPathPromptText);
        } else {
            if (ordinal != 2) {
                return;
            }
            this.customKVPField.setVisibility(0);
            this.linkingValidatorText.setText(LinkingValidatorConstants.customKeyPromptText);
        }
    }

    void GenerateBranchLinks() {
        int ordinal = this.routingType.ordinal();
        if (ordinal == 0) {
            this.routingKey = LinkingValidatorConstants.canonicalUrlKey;
            this.routingValue = this.linkingValidatorEditText.getText().toString();
        } else if (ordinal == 1) {
            this.routingKey = "$deeplink_path";
            this.routingValue = this.linkingValidatorEditText.getText().toString();
        }
        this.step++;
        this.linkingValidatorEditText.setVisibility(8);
        this.customKVPField.setVisibility(8);
        this.linkingValidatorText.setVisibility(8);
        this.ctaButton.setText(LinkingValidatorConstants.step3ButtonText);
        this.linkingValidatorRowsLayout.setVisibility(0);
        EditText editText = (EditText) findViewById(R.id.keyEditText);
        EditText editText2 = (EditText) findViewById(R.id.valueEditText);
        if (this.routingKey.isEmpty()) {
            this.routingKey = editText.getText().toString();
            this.routingValue = editText2.getText().toString();
        }
        this.row1.InitializeRow(LinkingValidatorConstants.linkingValidatorRow1Title, LinkingValidatorConstants.infoButton1Text, LinkingValidatorConstants.debugButton1Text, this.routingKey, this.routingValue, "regularBranchLink", true, 0, new String[0]);
        this.row2.InitializeRow(LinkingValidatorConstants.linkingValidatorRow2Title, LinkingValidatorConstants.infoButton2Text, LinkingValidatorConstants.debugButton2Text, this.routingKey, this.routingValue, "uriFallbackBranchLink", true, 1, "$uri_redirect_mode", "2");
        this.row3.InitializeRow(LinkingValidatorConstants.linkingValidatorRow3Title, LinkingValidatorConstants.infoButton3Text, LinkingValidatorConstants.debugButton3Text, this.routingKey, this.routingValue, "webOnlyBranchLink", true, 2, "$web_only", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        this.row4.InitializeRow(LinkingValidatorConstants.linkingValidatorRow4Title, LinkingValidatorConstants.infoButton4Text, LinkingValidatorConstants.debugButton4Text, this.routingKey, "", "missingDataBranchLink", true, 3, new String[0]);
        this.row5.InitializeRow(LinkingValidatorConstants.linkingValidatorRow5Title, LinkingValidatorConstants.infoButton5Text, LinkingValidatorConstants.debugButton5Text, this.routingKey, this.routingValue, "warmStartUseCase", false, 4, new String[0]);
        this.row6.InitializeRow(LinkingValidatorConstants.linkingValidatorRow6Title, LinkingValidatorConstants.infoButton6Text, LinkingValidatorConstants.debugButton6Text, this.routingKey, this.routingValue, "foregroundClickUseCase", false, 5, new String[0]);
    }

    private void CloseDialog() {
        dismiss();
    }
}
