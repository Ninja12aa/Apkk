package com.easytrip.user;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.databinding.ActivityHomeBindingImpl;
import com.easytrip.user.databinding.ActivityOnboardingBindingImpl;
import com.easytrip.user.databinding.ActivitySplashScreenBindingImpl;
import com.easytrip.user.databinding.ActivityTermsAndConditionsUpdatedBindingImpl;
import com.easytrip.user.databinding.AlertLayoutBindingImpl;
import com.easytrip.user.databinding.AppBarHomeBindingImpl;
import com.easytrip.user.databinding.ContentMapMyRouteBindingImpl;
import com.easytrip.user.databinding.FragmentAccountTypeBindingImpl;
import com.easytrip.user.databinding.FragmentActiveInitialBalanceBindingImpl;
import com.easytrip.user.databinding.FragmentActiveNewTagBindingImpl;
import com.easytrip.user.databinding.FragmentAddAddressesBindingImpl;
import com.easytrip.user.databinding.FragmentAddAddressesInvoicesBindingImpl;
import com.easytrip.user.databinding.FragmentAddNewCardBindingImpl;
import com.easytrip.user.databinding.FragmentAddressesBindingImpl;
import com.easytrip.user.databinding.FragmentAddressesInvoicesBindingImpl;
import com.easytrip.user.databinding.FragmentAutomaticRechargeBindingImpl;
import com.easytrip.user.databinding.FragmentAutomaticRechargeConfigBindingImpl;
import com.easytrip.user.databinding.FragmentBillDetailBindingImpl;
import com.easytrip.user.databinding.FragmentBottomSheetCustomizeBindingImpl;
import com.easytrip.user.databinding.FragmentCancelTagBindingImpl;
import com.easytrip.user.databinding.FragmentChangePasswordBindingImpl;
import com.easytrip.user.databinding.FragmentConfigAutomaticBillingBindingImpl;
import com.easytrip.user.databinding.FragmentCustomerServiceBindingImpl;
import com.easytrip.user.databinding.FragmentDeleteAccountBindingImpl;
import com.easytrip.user.databinding.FragmentDeletePaymentsMethodsBindingImpl;
import com.easytrip.user.databinding.FragmentDisputeReasonsBindingImpl;
import com.easytrip.user.databinding.FragmentEditAccountBindingImpl;
import com.easytrip.user.databinding.FragmentEditAddressBindingImpl;
import com.easytrip.user.databinding.FragmentEditAddressInvoiceBindingImpl;
import com.easytrip.user.databinding.FragmentEditCorporateAccountBindingImpl;
import com.easytrip.user.databinding.FragmentEditTagBindingImpl;
import com.easytrip.user.databinding.FragmentFilterMyTagsBindingImpl;
import com.easytrip.user.databinding.FragmentFilterTripBindingImpl;
import com.easytrip.user.databinding.FragmentForgotPasswordBindingImpl;
import com.easytrip.user.databinding.FragmentHomeBindingImpl;
import com.easytrip.user.databinding.FragmentInvoicePurchasesRechargesBindingImpl;
import com.easytrip.user.databinding.FragmentLimitConsumptionBindingImpl;
import com.easytrip.user.databinding.FragmentLoginBindingImpl;
import com.easytrip.user.databinding.FragmentMyAccountBindingImpl;
import com.easytrip.user.databinding.FragmentMyBillingBindingImpl;
import com.easytrip.user.databinding.FragmentMyCardsBindingImpl;
import com.easytrip.user.databinding.FragmentMyHistoryBillingBindingImpl;
import com.easytrip.user.databinding.FragmentMyRouteBindingImpl;
import com.easytrip.user.databinding.FragmentMyTagsBindingImpl;
import com.easytrip.user.databinding.FragmentMyTripsBindingImpl;
import com.easytrip.user.databinding.FragmentNotificationsBindingImpl;
import com.easytrip.user.databinding.FragmentOxxoRechargeBindingImpl;
import com.easytrip.user.databinding.FragmentPaymentMethodsBindingImpl;
import com.easytrip.user.databinding.FragmentPaypalBindingImpl;
import com.easytrip.user.databinding.FragmentPurchasesRechargesBindingImpl;
import com.easytrip.user.databinding.FragmentRegisterBindingImpl;
import com.easytrip.user.databinding.FragmentRegisterSocialBindingImpl;
import com.easytrip.user.databinding.FragmentSearchPlaceBindingImpl;
import com.easytrip.user.databinding.FragmentSingleMyTripsBindingImpl;
import com.easytrip.user.databinding.FragmentSingleRechargeBindingImpl;
import com.easytrip.user.databinding.FragmentSpeiCancelRechargeDialogBindingImpl;
import com.easytrip.user.databinding.FragmentSpeiDialogBindingImpl;
import com.easytrip.user.databinding.FragmentSpeiHaveMoneyRechargeDialogBindingImpl;
import com.easytrip.user.databinding.FragmentSpeiRechargeBindingImpl;
import com.easytrip.user.databinding.FragmentTermsAndContidionsUpdatedBindingImpl;
import com.easytrip.user.databinding.FragmentWebviewPayPalBindingImpl;
import com.easytrip.user.databinding.ItemAccountCardBindingImpl;
import com.easytrip.user.databinding.ItemAccountCardDeleteBindingImpl;
import com.easytrip.user.databinding.ItemAddressBindingImpl;
import com.easytrip.user.databinding.ItemAddressInvoiceBindingImpl;
import com.easytrip.user.databinding.ItemAddressSelectForInvoicesBindingImpl;
import com.easytrip.user.databinding.ItemBannerBindingImpl;
import com.easytrip.user.databinding.ItemBillingInvoiceBindingImpl;
import com.easytrip.user.databinding.ItemCasetasAdapterBindingImpl;
import com.easytrip.user.databinding.ItemIndicationsAdapterBindingImpl;
import com.easytrip.user.databinding.ItemLatestTripsBindingImpl;
import com.easytrip.user.databinding.ItemMyBillingRechargesBindingImpl;
import com.easytrip.user.databinding.ItemMyTripsBindingImpl;
import com.easytrip.user.databinding.ItemNotificationsAdapterBindingImpl;
import com.easytrip.user.databinding.ItemPurchasesRechargesBindingImpl;
import com.easytrip.user.databinding.ItemRechargesBindingImpl;
import com.easytrip.user.databinding.ItemSearchPlacesAdapterBindingImpl;
import com.easytrip.user.databinding.ItemTagsActivedBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetAliasBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetAutomaticRechargeInfoBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetAutomaticRechargeTypesBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetDigitalTagBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetInstalattionsBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetRechargeConfigMenuBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetTooltipOrderNumberBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetTooltipRfcBindingImpl;
import com.easytrip.user.databinding.LayoutCustomSheetTooltipYearMonthBindingImpl;
import com.easytrip.user.databinding.LayoutSheetCustomCvvBindingImpl;
import com.easytrip.user.databinding.LayoutSheetCustomTagMenuBindingImpl;
import com.easytrip.user.databinding.LayoutSheetsCustomBindingImpl;
import com.easytrip.user.databinding.LayoutTitleMarkerMapBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYHOME = 1;
    private static final int LAYOUT_ACTIVITYONBOARDING = 2;
    private static final int LAYOUT_ACTIVITYSPLASHSCREEN = 3;
    private static final int LAYOUT_ACTIVITYTERMSANDCONDITIONSUPDATED = 4;
    private static final int LAYOUT_ALERTLAYOUT = 5;
    private static final int LAYOUT_APPBARHOME = 6;
    private static final int LAYOUT_CONTENTMAPMYROUTE = 7;
    private static final int LAYOUT_FRAGMENTACCOUNTTYPE = 8;
    private static final int LAYOUT_FRAGMENTACTIVEINITIALBALANCE = 9;
    private static final int LAYOUT_FRAGMENTACTIVENEWTAG = 10;
    private static final int LAYOUT_FRAGMENTADDADDRESSES = 11;
    private static final int LAYOUT_FRAGMENTADDADDRESSESINVOICES = 12;
    private static final int LAYOUT_FRAGMENTADDNEWCARD = 13;
    private static final int LAYOUT_FRAGMENTADDRESSES = 14;
    private static final int LAYOUT_FRAGMENTADDRESSESINVOICES = 15;
    private static final int LAYOUT_FRAGMENTAUTOMATICRECHARGE = 16;
    private static final int LAYOUT_FRAGMENTAUTOMATICRECHARGECONFIG = 17;
    private static final int LAYOUT_FRAGMENTBILLDETAIL = 18;
    private static final int LAYOUT_FRAGMENTBOTTOMSHEETCUSTOMIZE = 19;
    private static final int LAYOUT_FRAGMENTCANCELTAG = 20;
    private static final int LAYOUT_FRAGMENTCHANGEPASSWORD = 21;
    private static final int LAYOUT_FRAGMENTCONFIGAUTOMATICBILLING = 22;
    private static final int LAYOUT_FRAGMENTCUSTOMERSERVICE = 23;
    private static final int LAYOUT_FRAGMENTDELETEACCOUNT = 24;
    private static final int LAYOUT_FRAGMENTDELETEPAYMENTSMETHODS = 25;
    private static final int LAYOUT_FRAGMENTDISPUTEREASONS = 26;
    private static final int LAYOUT_FRAGMENTEDITACCOUNT = 27;
    private static final int LAYOUT_FRAGMENTEDITADDRESS = 28;
    private static final int LAYOUT_FRAGMENTEDITADDRESSINVOICE = 29;
    private static final int LAYOUT_FRAGMENTEDITCORPORATEACCOUNT = 30;
    private static final int LAYOUT_FRAGMENTEDITTAG = 31;
    private static final int LAYOUT_FRAGMENTFILTERMYTAGS = 32;
    private static final int LAYOUT_FRAGMENTFILTERTRIP = 33;
    private static final int LAYOUT_FRAGMENTFORGOTPASSWORD = 34;
    private static final int LAYOUT_FRAGMENTHOME = 35;
    private static final int LAYOUT_FRAGMENTINVOICEPURCHASESRECHARGES = 36;
    private static final int LAYOUT_FRAGMENTLIMITCONSUMPTION = 37;
    private static final int LAYOUT_FRAGMENTLOGIN = 38;
    private static final int LAYOUT_FRAGMENTMYACCOUNT = 39;
    private static final int LAYOUT_FRAGMENTMYBILLING = 40;
    private static final int LAYOUT_FRAGMENTMYCARDS = 41;
    private static final int LAYOUT_FRAGMENTMYHISTORYBILLING = 42;
    private static final int LAYOUT_FRAGMENTMYROUTE = 43;
    private static final int LAYOUT_FRAGMENTMYTAGS = 44;
    private static final int LAYOUT_FRAGMENTMYTRIPS = 45;
    private static final int LAYOUT_FRAGMENTNOTIFICATIONS = 46;
    private static final int LAYOUT_FRAGMENTOXXORECHARGE = 47;
    private static final int LAYOUT_FRAGMENTPAYMENTMETHODS = 48;
    private static final int LAYOUT_FRAGMENTPAYPAL = 49;
    private static final int LAYOUT_FRAGMENTPURCHASESRECHARGES = 50;
    private static final int LAYOUT_FRAGMENTREGISTER = 51;
    private static final int LAYOUT_FRAGMENTREGISTERSOCIAL = 52;
    private static final int LAYOUT_FRAGMENTSEARCHPLACE = 53;
    private static final int LAYOUT_FRAGMENTSINGLEMYTRIPS = 54;
    private static final int LAYOUT_FRAGMENTSINGLERECHARGE = 55;
    private static final int LAYOUT_FRAGMENTSPEICANCELRECHARGEDIALOG = 56;
    private static final int LAYOUT_FRAGMENTSPEIDIALOG = 57;
    private static final int LAYOUT_FRAGMENTSPEIHAVEMONEYRECHARGEDIALOG = 58;
    private static final int LAYOUT_FRAGMENTSPEIRECHARGE = 59;
    private static final int LAYOUT_FRAGMENTTERMSANDCONTIDIONSUPDATED = 60;
    private static final int LAYOUT_FRAGMENTWEBVIEWPAYPAL = 61;
    private static final int LAYOUT_ITEMACCOUNTCARD = 62;
    private static final int LAYOUT_ITEMACCOUNTCARDDELETE = 63;
    private static final int LAYOUT_ITEMADDRESS = 64;
    private static final int LAYOUT_ITEMADDRESSINVOICE = 65;
    private static final int LAYOUT_ITEMADDRESSSELECTFORINVOICES = 66;
    private static final int LAYOUT_ITEMBANNER = 67;
    private static final int LAYOUT_ITEMBILLINGINVOICE = 68;
    private static final int LAYOUT_ITEMCASETASADAPTER = 69;
    private static final int LAYOUT_ITEMINDICATIONSADAPTER = 70;
    private static final int LAYOUT_ITEMLATESTTRIPS = 71;
    private static final int LAYOUT_ITEMMYBILLINGRECHARGES = 72;
    private static final int LAYOUT_ITEMMYTRIPS = 73;
    private static final int LAYOUT_ITEMNOTIFICATIONSADAPTER = 74;
    private static final int LAYOUT_ITEMPURCHASESRECHARGES = 75;
    private static final int LAYOUT_ITEMRECHARGES = 76;
    private static final int LAYOUT_ITEMSEARCHPLACESADAPTER = 77;
    private static final int LAYOUT_ITEMTAGSACTIVED = 78;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETALIAS = 79;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETAUTOMATICRECHARGEINFO = 80;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETAUTOMATICRECHARGETYPES = 81;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETDIGITALTAG = 82;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETINSTALATTIONS = 83;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETRECHARGECONFIGMENU = 84;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETTOOLTIPORDERNUMBER = 85;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETTOOLTIPRFC = 86;
    private static final int LAYOUT_LAYOUTCUSTOMSHEETTOOLTIPYEARMONTH = 87;
    private static final int LAYOUT_LAYOUTSHEETCUSTOMCVV = 88;
    private static final int LAYOUT_LAYOUTSHEETCUSTOMTAGMENU = 89;
    private static final int LAYOUT_LAYOUTSHEETSCUSTOM = 90;
    private static final int LAYOUT_LAYOUTTITLEMARKERMAP = 91;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(91);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.activity_home, 1);
        sparseIntArray.put(R.layout.activity_onboarding, 2);
        sparseIntArray.put(R.layout.activity_splash_screen, 3);
        sparseIntArray.put(R.layout.activity_terms_and_conditions_updated, 4);
        sparseIntArray.put(R.layout.alert_layout, 5);
        sparseIntArray.put(R.layout.app_bar_home, 6);
        sparseIntArray.put(R.layout.content_map_my_route, 7);
        sparseIntArray.put(R.layout.fragment_account_type, 8);
        sparseIntArray.put(R.layout.fragment_active_initial_balance, 9);
        sparseIntArray.put(R.layout.fragment_active_new_tag, 10);
        sparseIntArray.put(R.layout.fragment_add_addresses, 11);
        sparseIntArray.put(R.layout.fragment_add_addresses_invoices, 12);
        sparseIntArray.put(R.layout.fragment_add_new_card, 13);
        sparseIntArray.put(R.layout.fragment_addresses, 14);
        sparseIntArray.put(R.layout.fragment_addresses_invoices, 15);
        sparseIntArray.put(R.layout.fragment_automatic_recharge, 16);
        sparseIntArray.put(R.layout.fragment_automatic_recharge_config, 17);
        sparseIntArray.put(R.layout.fragment_bill_detail, 18);
        sparseIntArray.put(R.layout.fragment_bottom_sheet_customize, 19);
        sparseIntArray.put(R.layout.fragment_cancel_tag, 20);
        sparseIntArray.put(R.layout.fragment_change_password, 21);
        sparseIntArray.put(R.layout.fragment_config_automatic_billing, 22);
        sparseIntArray.put(R.layout.fragment_customer_service, 23);
        sparseIntArray.put(R.layout.fragment_delete_account, 24);
        sparseIntArray.put(R.layout.fragment_delete_payments_methods, 25);
        sparseIntArray.put(R.layout.fragment_dispute_reasons, 26);
        sparseIntArray.put(R.layout.fragment_edit_account, 27);
        sparseIntArray.put(R.layout.fragment_edit_address, 28);
        sparseIntArray.put(R.layout.fragment_edit_address_invoice, 29);
        sparseIntArray.put(R.layout.fragment_edit_corporate_account, 30);
        sparseIntArray.put(R.layout.fragment_edit_tag, 31);
        sparseIntArray.put(R.layout.fragment_filter_my_tags, 32);
        sparseIntArray.put(R.layout.fragment_filter_trip, 33);
        sparseIntArray.put(R.layout.fragment_forgot_password, 34);
        sparseIntArray.put(R.layout.fragment_home, 35);
        sparseIntArray.put(R.layout.fragment_invoice_purchases_recharges, 36);
        sparseIntArray.put(R.layout.fragment_limit_consumption, 37);
        sparseIntArray.put(R.layout.fragment_login, 38);
        sparseIntArray.put(R.layout.fragment_my_account, 39);
        sparseIntArray.put(R.layout.fragment_my_billing, 40);
        sparseIntArray.put(R.layout.fragment_my_cards, 41);
        sparseIntArray.put(R.layout.fragment_my_history_billing, 42);
        sparseIntArray.put(R.layout.fragment_my_route, 43);
        sparseIntArray.put(R.layout.fragment_my_tags, 44);
        sparseIntArray.put(R.layout.fragment_my_trips, 45);
        sparseIntArray.put(R.layout.fragment_notifications, 46);
        sparseIntArray.put(R.layout.fragment_oxxo_recharge, 47);
        sparseIntArray.put(R.layout.fragment_payment_methods, 48);
        sparseIntArray.put(R.layout.fragment_paypal, 49);
        sparseIntArray.put(R.layout.fragment_purchases_recharges, 50);
        sparseIntArray.put(R.layout.fragment_register, 51);
        sparseIntArray.put(R.layout.fragment_register_social, 52);
        sparseIntArray.put(R.layout.fragment_search_place, 53);
        sparseIntArray.put(R.layout.fragment_single_my_trips, 54);
        sparseIntArray.put(R.layout.fragment_single_recharge, 55);
        sparseIntArray.put(R.layout.fragment_spei_cancel_recharge_dialog, 56);
        sparseIntArray.put(R.layout.fragment_spei_dialog, 57);
        sparseIntArray.put(R.layout.fragment_spei_have_money_recharge_dialog, 58);
        sparseIntArray.put(R.layout.fragment_spei_recharge, 59);
        sparseIntArray.put(R.layout.fragment_terms_and_contidions_updated, 60);
        sparseIntArray.put(R.layout.fragment_webview_pay_pal, 61);
        sparseIntArray.put(R.layout.item_account_card, 62);
        sparseIntArray.put(R.layout.item_account_card_delete, 63);
        sparseIntArray.put(R.layout.item_address, 64);
        sparseIntArray.put(R.layout.item_address_invoice, 65);
        sparseIntArray.put(R.layout.item_address_select_for_invoices, 66);
        sparseIntArray.put(R.layout.item_banner, 67);
        sparseIntArray.put(R.layout.item_billing_invoice, 68);
        sparseIntArray.put(R.layout.item_casetas_adapter, 69);
        sparseIntArray.put(R.layout.item_indications_adapter, 70);
        sparseIntArray.put(R.layout.item_latest_trips, 71);
        sparseIntArray.put(R.layout.item_my_billing_recharges, 72);
        sparseIntArray.put(R.layout.item_my_trips, 73);
        sparseIntArray.put(R.layout.item_notifications_adapter, 74);
        sparseIntArray.put(R.layout.item_purchases_recharges, 75);
        sparseIntArray.put(R.layout.item_recharges, 76);
        sparseIntArray.put(R.layout.item_search_places_adapter, 77);
        sparseIntArray.put(R.layout.item_tags_actived, 78);
        sparseIntArray.put(R.layout.layout_custom_sheet_alias, 79);
        sparseIntArray.put(R.layout.layout_custom_sheet_automatic_recharge_info, 80);
        sparseIntArray.put(R.layout.layout_custom_sheet_automatic_recharge_types, 81);
        sparseIntArray.put(R.layout.layout_custom_sheet_digital_tag, 82);
        sparseIntArray.put(R.layout.layout_custom_sheet_instalattions, 83);
        sparseIntArray.put(R.layout.layout_custom_sheet_recharge_config_menu, 84);
        sparseIntArray.put(R.layout.layout_custom_sheet_tooltip_order_number, 85);
        sparseIntArray.put(R.layout.layout_custom_sheet_tooltip_rfc, 86);
        sparseIntArray.put(R.layout.layout_custom_sheet_tooltip_year_month, 87);
        sparseIntArray.put(R.layout.layout_sheet_custom_cvv, 88);
        sparseIntArray.put(R.layout.layout_sheet_custom_tag_menu, 89);
        sparseIntArray.put(R.layout.layout_sheets_custom, 90);
        sparseIntArray.put(R.layout.layout_title_marker_map, 91);
    }

    private final ViewDataBinding internalGetViewDataBinding0(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        switch (i) {
            case 1:
                if ("layout/activity_home_0".equals(obj)) {
                    return new ActivityHomeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_home is invalid. Received: " + obj);
            case 2:
                if ("layout/activity_onboarding_0".equals(obj)) {
                    return new ActivityOnboardingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_onboarding is invalid. Received: " + obj);
            case 3:
                if ("layout/activity_splash_screen_0".equals(obj)) {
                    return new ActivitySplashScreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_splash_screen is invalid. Received: " + obj);
            case 4:
                if ("layout/activity_terms_and_conditions_updated_0".equals(obj)) {
                    return new ActivityTermsAndConditionsUpdatedBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_terms_and_conditions_updated is invalid. Received: " + obj);
            case 5:
                if ("layout/alert_layout_0".equals(obj)) {
                    return new AlertLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for alert_layout is invalid. Received: " + obj);
            case 6:
                if ("layout/app_bar_home_0".equals(obj)) {
                    return new AppBarHomeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for app_bar_home is invalid. Received: " + obj);
            case 7:
                if ("layout/content_map_my_route_0".equals(obj)) {
                    return new ContentMapMyRouteBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for content_map_my_route is invalid. Received: " + obj);
            case 8:
                if ("layout/fragment_account_type_0".equals(obj)) {
                    return new FragmentAccountTypeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_account_type is invalid. Received: " + obj);
            case 9:
                if ("layout/fragment_active_initial_balance_0".equals(obj)) {
                    return new FragmentActiveInitialBalanceBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_active_initial_balance is invalid. Received: " + obj);
            case 10:
                if ("layout/fragment_active_new_tag_0".equals(obj)) {
                    return new FragmentActiveNewTagBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_active_new_tag is invalid. Received: " + obj);
            case 11:
                if ("layout/fragment_add_addresses_0".equals(obj)) {
                    return new FragmentAddAddressesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_add_addresses is invalid. Received: " + obj);
            case 12:
                if ("layout/fragment_add_addresses_invoices_0".equals(obj)) {
                    return new FragmentAddAddressesInvoicesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_add_addresses_invoices is invalid. Received: " + obj);
            case 13:
                if ("layout/fragment_add_new_card_0".equals(obj)) {
                    return new FragmentAddNewCardBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_add_new_card is invalid. Received: " + obj);
            case 14:
                if ("layout/fragment_addresses_0".equals(obj)) {
                    return new FragmentAddressesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_addresses is invalid. Received: " + obj);
            case 15:
                if ("layout/fragment_addresses_invoices_0".equals(obj)) {
                    return new FragmentAddressesInvoicesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_addresses_invoices is invalid. Received: " + obj);
            case 16:
                if ("layout/fragment_automatic_recharge_0".equals(obj)) {
                    return new FragmentAutomaticRechargeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_automatic_recharge is invalid. Received: " + obj);
            case 17:
                if ("layout/fragment_automatic_recharge_config_0".equals(obj)) {
                    return new FragmentAutomaticRechargeConfigBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_automatic_recharge_config is invalid. Received: " + obj);
            case 18:
                if ("layout/fragment_bill_detail_0".equals(obj)) {
                    return new FragmentBillDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bill_detail is invalid. Received: " + obj);
            case 19:
                if ("layout/fragment_bottom_sheet_customize_0".equals(obj)) {
                    return new FragmentBottomSheetCustomizeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bottom_sheet_customize is invalid. Received: " + obj);
            case 20:
                if ("layout/fragment_cancel_tag_0".equals(obj)) {
                    return new FragmentCancelTagBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_cancel_tag is invalid. Received: " + obj);
            case 21:
                if ("layout/fragment_change_password_0".equals(obj)) {
                    return new FragmentChangePasswordBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_change_password is invalid. Received: " + obj);
            case 22:
                if ("layout/fragment_config_automatic_billing_0".equals(obj)) {
                    return new FragmentConfigAutomaticBillingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_config_automatic_billing is invalid. Received: " + obj);
            case 23:
                if ("layout/fragment_customer_service_0".equals(obj)) {
                    return new FragmentCustomerServiceBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_customer_service is invalid. Received: " + obj);
            case 24:
                if ("layout/fragment_delete_account_0".equals(obj)) {
                    return new FragmentDeleteAccountBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_delete_account is invalid. Received: " + obj);
            case 25:
                if ("layout/fragment_delete_payments_methods_0".equals(obj)) {
                    return new FragmentDeletePaymentsMethodsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_delete_payments_methods is invalid. Received: " + obj);
            case 26:
                if ("layout/fragment_dispute_reasons_0".equals(obj)) {
                    return new FragmentDisputeReasonsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_dispute_reasons is invalid. Received: " + obj);
            case 27:
                if ("layout/fragment_edit_account_0".equals(obj)) {
                    return new FragmentEditAccountBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_edit_account is invalid. Received: " + obj);
            case 28:
                if ("layout/fragment_edit_address_0".equals(obj)) {
                    return new FragmentEditAddressBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_edit_address is invalid. Received: " + obj);
            case 29:
                if ("layout/fragment_edit_address_invoice_0".equals(obj)) {
                    return new FragmentEditAddressInvoiceBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_edit_address_invoice is invalid. Received: " + obj);
            case 30:
                if ("layout/fragment_edit_corporate_account_0".equals(obj)) {
                    return new FragmentEditCorporateAccountBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_edit_corporate_account is invalid. Received: " + obj);
            case 31:
                if ("layout/fragment_edit_tag_0".equals(obj)) {
                    return new FragmentEditTagBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_edit_tag is invalid. Received: " + obj);
            case 32:
                if ("layout/fragment_filter_my_tags_0".equals(obj)) {
                    return new FragmentFilterMyTagsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_filter_my_tags is invalid. Received: " + obj);
            case 33:
                if ("layout/fragment_filter_trip_0".equals(obj)) {
                    return new FragmentFilterTripBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_filter_trip is invalid. Received: " + obj);
            case 34:
                if ("layout/fragment_forgot_password_0".equals(obj)) {
                    return new FragmentForgotPasswordBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_forgot_password is invalid. Received: " + obj);
            case 35:
                if ("layout/fragment_home_0".equals(obj)) {
                    return new FragmentHomeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_home is invalid. Received: " + obj);
            case 36:
                if ("layout/fragment_invoice_purchases_recharges_0".equals(obj)) {
                    return new FragmentInvoicePurchasesRechargesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_invoice_purchases_recharges is invalid. Received: " + obj);
            case 37:
                if ("layout/fragment_limit_consumption_0".equals(obj)) {
                    return new FragmentLimitConsumptionBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_limit_consumption is invalid. Received: " + obj);
            case 38:
                if ("layout/fragment_login_0".equals(obj)) {
                    return new FragmentLoginBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_login is invalid. Received: " + obj);
            case 39:
                if ("layout/fragment_my_account_0".equals(obj)) {
                    return new FragmentMyAccountBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_my_account is invalid. Received: " + obj);
            case 40:
                if ("layout/fragment_my_billing_0".equals(obj)) {
                    return new FragmentMyBillingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_my_billing is invalid. Received: " + obj);
            case 41:
                if ("layout/fragment_my_cards_0".equals(obj)) {
                    return new FragmentMyCardsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_my_cards is invalid. Received: " + obj);
            case 42:
                if ("layout/fragment_my_history_billing_0".equals(obj)) {
                    return new FragmentMyHistoryBillingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_my_history_billing is invalid. Received: " + obj);
            case 43:
                if ("layout/fragment_my_route_0".equals(obj)) {
                    return new FragmentMyRouteBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_my_route is invalid. Received: " + obj);
            case 44:
                if ("layout/fragment_my_tags_0".equals(obj)) {
                    return new FragmentMyTagsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_my_tags is invalid. Received: " + obj);
            case 45:
                if ("layout/fragment_my_trips_0".equals(obj)) {
                    return new FragmentMyTripsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_my_trips is invalid. Received: " + obj);
            case 46:
                if ("layout/fragment_notifications_0".equals(obj)) {
                    return new FragmentNotificationsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_notifications is invalid. Received: " + obj);
            case 47:
                if ("layout/fragment_oxxo_recharge_0".equals(obj)) {
                    return new FragmentOxxoRechargeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_oxxo_recharge is invalid. Received: " + obj);
            case 48:
                if ("layout/fragment_payment_methods_0".equals(obj)) {
                    return new FragmentPaymentMethodsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_payment_methods is invalid. Received: " + obj);
            case 49:
                if ("layout/fragment_paypal_0".equals(obj)) {
                    return new FragmentPaypalBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_paypal is invalid. Received: " + obj);
            case 50:
                if ("layout/fragment_purchases_recharges_0".equals(obj)) {
                    return new FragmentPurchasesRechargesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_purchases_recharges is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final ViewDataBinding internalGetViewDataBinding1(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        switch (i) {
            case 51:
                if ("layout/fragment_register_0".equals(obj)) {
                    return new FragmentRegisterBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_register is invalid. Received: " + obj);
            case 52:
                if ("layout/fragment_register_social_0".equals(obj)) {
                    return new FragmentRegisterSocialBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_register_social is invalid. Received: " + obj);
            case 53:
                if ("layout/fragment_search_place_0".equals(obj)) {
                    return new FragmentSearchPlaceBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_search_place is invalid. Received: " + obj);
            case 54:
                if ("layout/fragment_single_my_trips_0".equals(obj)) {
                    return new FragmentSingleMyTripsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_single_my_trips is invalid. Received: " + obj);
            case 55:
                if ("layout/fragment_single_recharge_0".equals(obj)) {
                    return new FragmentSingleRechargeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_single_recharge is invalid. Received: " + obj);
            case 56:
                if ("layout/fragment_spei_cancel_recharge_dialog_0".equals(obj)) {
                    return new FragmentSpeiCancelRechargeDialogBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_spei_cancel_recharge_dialog is invalid. Received: " + obj);
            case 57:
                if ("layout/fragment_spei_dialog_0".equals(obj)) {
                    return new FragmentSpeiDialogBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_spei_dialog is invalid. Received: " + obj);
            case 58:
                if ("layout/fragment_spei_have_money_recharge_dialog_0".equals(obj)) {
                    return new FragmentSpeiHaveMoneyRechargeDialogBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_spei_have_money_recharge_dialog is invalid. Received: " + obj);
            case 59:
                if ("layout/fragment_spei_recharge_0".equals(obj)) {
                    return new FragmentSpeiRechargeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_spei_recharge is invalid. Received: " + obj);
            case 60:
                if ("layout/fragment_terms_and_contidions_updated_0".equals(obj)) {
                    return new FragmentTermsAndContidionsUpdatedBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_terms_and_contidions_updated is invalid. Received: " + obj);
            case 61:
                if ("layout/fragment_webview_pay_pal_0".equals(obj)) {
                    return new FragmentWebviewPayPalBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_webview_pay_pal is invalid. Received: " + obj);
            case 62:
                if ("layout/item_account_card_0".equals(obj)) {
                    return new ItemAccountCardBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_account_card is invalid. Received: " + obj);
            case 63:
                if ("layout/item_account_card_delete_0".equals(obj)) {
                    return new ItemAccountCardDeleteBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_account_card_delete is invalid. Received: " + obj);
            case 64:
                if ("layout/item_address_0".equals(obj)) {
                    return new ItemAddressBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_address is invalid. Received: " + obj);
            case 65:
                if ("layout/item_address_invoice_0".equals(obj)) {
                    return new ItemAddressInvoiceBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_address_invoice is invalid. Received: " + obj);
            case 66:
                if ("layout/item_address_select_for_invoices_0".equals(obj)) {
                    return new ItemAddressSelectForInvoicesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_address_select_for_invoices is invalid. Received: " + obj);
            case 67:
                if ("layout/item_banner_0".equals(obj)) {
                    return new ItemBannerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_banner is invalid. Received: " + obj);
            case 68:
                if ("layout/item_billing_invoice_0".equals(obj)) {
                    return new ItemBillingInvoiceBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_billing_invoice is invalid. Received: " + obj);
            case 69:
                if ("layout/item_casetas_adapter_0".equals(obj)) {
                    return new ItemCasetasAdapterBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_casetas_adapter is invalid. Received: " + obj);
            case 70:
                if ("layout/item_indications_adapter_0".equals(obj)) {
                    return new ItemIndicationsAdapterBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_indications_adapter is invalid. Received: " + obj);
            case 71:
                if ("layout/item_latest_trips_0".equals(obj)) {
                    return new ItemLatestTripsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_latest_trips is invalid. Received: " + obj);
            case 72:
                if ("layout/item_my_billing_recharges_0".equals(obj)) {
                    return new ItemMyBillingRechargesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_my_billing_recharges is invalid. Received: " + obj);
            case 73:
                if ("layout/item_my_trips_0".equals(obj)) {
                    return new ItemMyTripsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_my_trips is invalid. Received: " + obj);
            case 74:
                if ("layout/item_notifications_adapter_0".equals(obj)) {
                    return new ItemNotificationsAdapterBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_notifications_adapter is invalid. Received: " + obj);
            case 75:
                if ("layout/item_purchases_recharges_0".equals(obj)) {
                    return new ItemPurchasesRechargesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_purchases_recharges is invalid. Received: " + obj);
            case 76:
                if ("layout/item_recharges_0".equals(obj)) {
                    return new ItemRechargesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_recharges is invalid. Received: " + obj);
            case 77:
                if ("layout/item_search_places_adapter_0".equals(obj)) {
                    return new ItemSearchPlacesAdapterBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_places_adapter is invalid. Received: " + obj);
            case 78:
                if ("layout/item_tags_actived_0".equals(obj)) {
                    return new ItemTagsActivedBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_tags_actived is invalid. Received: " + obj);
            case 79:
                if ("layout/layout_custom_sheet_alias_0".equals(obj)) {
                    return new LayoutCustomSheetAliasBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_alias is invalid. Received: " + obj);
            case 80:
                if ("layout/layout_custom_sheet_automatic_recharge_info_0".equals(obj)) {
                    return new LayoutCustomSheetAutomaticRechargeInfoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_automatic_recharge_info is invalid. Received: " + obj);
            case 81:
                if ("layout/layout_custom_sheet_automatic_recharge_types_0".equals(obj)) {
                    return new LayoutCustomSheetAutomaticRechargeTypesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_automatic_recharge_types is invalid. Received: " + obj);
            case 82:
                if ("layout/layout_custom_sheet_digital_tag_0".equals(obj)) {
                    return new LayoutCustomSheetDigitalTagBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_digital_tag is invalid. Received: " + obj);
            case 83:
                if ("layout/layout_custom_sheet_instalattions_0".equals(obj)) {
                    return new LayoutCustomSheetInstalattionsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_instalattions is invalid. Received: " + obj);
            case 84:
                if ("layout/layout_custom_sheet_recharge_config_menu_0".equals(obj)) {
                    return new LayoutCustomSheetRechargeConfigMenuBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_recharge_config_menu is invalid. Received: " + obj);
            case 85:
                if ("layout/layout_custom_sheet_tooltip_order_number_0".equals(obj)) {
                    return new LayoutCustomSheetTooltipOrderNumberBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_tooltip_order_number is invalid. Received: " + obj);
            case 86:
                if ("layout/layout_custom_sheet_tooltip_rfc_0".equals(obj)) {
                    return new LayoutCustomSheetTooltipRfcBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_tooltip_rfc is invalid. Received: " + obj);
            case 87:
                if ("layout/layout_custom_sheet_tooltip_year_month_0".equals(obj)) {
                    return new LayoutCustomSheetTooltipYearMonthBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_custom_sheet_tooltip_year_month is invalid. Received: " + obj);
            case 88:
                if ("layout/layout_sheet_custom_cvv_0".equals(obj)) {
                    return new LayoutSheetCustomCvvBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_sheet_custom_cvv is invalid. Received: " + obj);
            case 89:
                if ("layout/layout_sheet_custom_tag_menu_0".equals(obj)) {
                    return new LayoutSheetCustomTagMenuBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_sheet_custom_tag_menu is invalid. Received: " + obj);
            case 90:
                if ("layout/layout_sheets_custom_0".equals(obj)) {
                    return new LayoutSheetsCustomBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_sheets_custom is invalid. Received: " + obj);
            case 91:
                if ("layout/layout_title_marker_map_0".equals(obj)) {
                    return new LayoutTitleMarkerMapBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_title_marker_map is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i3 = (i2 - 1) / 50;
        if (i3 == 0) {
            return internalGetViewDataBinding0(dataBindingComponent, view, i2, tag);
        }
        if (i3 != 1) {
            return null;
        }
        return internalGetViewDataBinding1(dataBindingComponent, view, i2, tag);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        return InnerBrLookup.sKeys.get(i);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    /* loaded from: classes3.dex */
    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewModel");
        }
    }

    /* loaded from: classes3.dex */
    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> hashMap = new HashMap<>(91);
            sKeys = hashMap;
            hashMap.put("layout/activity_home_0", Integer.valueOf(R.layout.activity_home));
            hashMap.put("layout/activity_onboarding_0", Integer.valueOf(R.layout.activity_onboarding));
            hashMap.put("layout/activity_splash_screen_0", Integer.valueOf(R.layout.activity_splash_screen));
            hashMap.put("layout/activity_terms_and_conditions_updated_0", Integer.valueOf(R.layout.activity_terms_and_conditions_updated));
            hashMap.put("layout/alert_layout_0", Integer.valueOf(R.layout.alert_layout));
            hashMap.put("layout/app_bar_home_0", Integer.valueOf(R.layout.app_bar_home));
            hashMap.put("layout/content_map_my_route_0", Integer.valueOf(R.layout.content_map_my_route));
            hashMap.put("layout/fragment_account_type_0", Integer.valueOf(R.layout.fragment_account_type));
            hashMap.put("layout/fragment_active_initial_balance_0", Integer.valueOf(R.layout.fragment_active_initial_balance));
            hashMap.put("layout/fragment_active_new_tag_0", Integer.valueOf(R.layout.fragment_active_new_tag));
            hashMap.put("layout/fragment_add_addresses_0", Integer.valueOf(R.layout.fragment_add_addresses));
            hashMap.put("layout/fragment_add_addresses_invoices_0", Integer.valueOf(R.layout.fragment_add_addresses_invoices));
            hashMap.put("layout/fragment_add_new_card_0", Integer.valueOf(R.layout.fragment_add_new_card));
            hashMap.put("layout/fragment_addresses_0", Integer.valueOf(R.layout.fragment_addresses));
            hashMap.put("layout/fragment_addresses_invoices_0", Integer.valueOf(R.layout.fragment_addresses_invoices));
            hashMap.put("layout/fragment_automatic_recharge_0", Integer.valueOf(R.layout.fragment_automatic_recharge));
            hashMap.put("layout/fragment_automatic_recharge_config_0", Integer.valueOf(R.layout.fragment_automatic_recharge_config));
            hashMap.put("layout/fragment_bill_detail_0", Integer.valueOf(R.layout.fragment_bill_detail));
            hashMap.put("layout/fragment_bottom_sheet_customize_0", Integer.valueOf(R.layout.fragment_bottom_sheet_customize));
            hashMap.put("layout/fragment_cancel_tag_0", Integer.valueOf(R.layout.fragment_cancel_tag));
            hashMap.put("layout/fragment_change_password_0", Integer.valueOf(R.layout.fragment_change_password));
            hashMap.put("layout/fragment_config_automatic_billing_0", Integer.valueOf(R.layout.fragment_config_automatic_billing));
            hashMap.put("layout/fragment_customer_service_0", Integer.valueOf(R.layout.fragment_customer_service));
            hashMap.put("layout/fragment_delete_account_0", Integer.valueOf(R.layout.fragment_delete_account));
            hashMap.put("layout/fragment_delete_payments_methods_0", Integer.valueOf(R.layout.fragment_delete_payments_methods));
            hashMap.put("layout/fragment_dispute_reasons_0", Integer.valueOf(R.layout.fragment_dispute_reasons));
            hashMap.put("layout/fragment_edit_account_0", Integer.valueOf(R.layout.fragment_edit_account));
            hashMap.put("layout/fragment_edit_address_0", Integer.valueOf(R.layout.fragment_edit_address));
            hashMap.put("layout/fragment_edit_address_invoice_0", Integer.valueOf(R.layout.fragment_edit_address_invoice));
            hashMap.put("layout/fragment_edit_corporate_account_0", Integer.valueOf(R.layout.fragment_edit_corporate_account));
            hashMap.put("layout/fragment_edit_tag_0", Integer.valueOf(R.layout.fragment_edit_tag));
            hashMap.put("layout/fragment_filter_my_tags_0", Integer.valueOf(R.layout.fragment_filter_my_tags));
            hashMap.put("layout/fragment_filter_trip_0", Integer.valueOf(R.layout.fragment_filter_trip));
            hashMap.put("layout/fragment_forgot_password_0", Integer.valueOf(R.layout.fragment_forgot_password));
            hashMap.put("layout/fragment_home_0", Integer.valueOf(R.layout.fragment_home));
            hashMap.put("layout/fragment_invoice_purchases_recharges_0", Integer.valueOf(R.layout.fragment_invoice_purchases_recharges));
            hashMap.put("layout/fragment_limit_consumption_0", Integer.valueOf(R.layout.fragment_limit_consumption));
            hashMap.put("layout/fragment_login_0", Integer.valueOf(R.layout.fragment_login));
            hashMap.put("layout/fragment_my_account_0", Integer.valueOf(R.layout.fragment_my_account));
            hashMap.put("layout/fragment_my_billing_0", Integer.valueOf(R.layout.fragment_my_billing));
            hashMap.put("layout/fragment_my_cards_0", Integer.valueOf(R.layout.fragment_my_cards));
            hashMap.put("layout/fragment_my_history_billing_0", Integer.valueOf(R.layout.fragment_my_history_billing));
            hashMap.put("layout/fragment_my_route_0", Integer.valueOf(R.layout.fragment_my_route));
            hashMap.put("layout/fragment_my_tags_0", Integer.valueOf(R.layout.fragment_my_tags));
            hashMap.put("layout/fragment_my_trips_0", Integer.valueOf(R.layout.fragment_my_trips));
            hashMap.put("layout/fragment_notifications_0", Integer.valueOf(R.layout.fragment_notifications));
            hashMap.put("layout/fragment_oxxo_recharge_0", Integer.valueOf(R.layout.fragment_oxxo_recharge));
            hashMap.put("layout/fragment_payment_methods_0", Integer.valueOf(R.layout.fragment_payment_methods));
            hashMap.put("layout/fragment_paypal_0", Integer.valueOf(R.layout.fragment_paypal));
            hashMap.put("layout/fragment_purchases_recharges_0", Integer.valueOf(R.layout.fragment_purchases_recharges));
            hashMap.put("layout/fragment_register_0", Integer.valueOf(R.layout.fragment_register));
            hashMap.put("layout/fragment_register_social_0", Integer.valueOf(R.layout.fragment_register_social));
            hashMap.put("layout/fragment_search_place_0", Integer.valueOf(R.layout.fragment_search_place));
            hashMap.put("layout/fragment_single_my_trips_0", Integer.valueOf(R.layout.fragment_single_my_trips));
            hashMap.put("layout/fragment_single_recharge_0", Integer.valueOf(R.layout.fragment_single_recharge));
            hashMap.put("layout/fragment_spei_cancel_recharge_dialog_0", Integer.valueOf(R.layout.fragment_spei_cancel_recharge_dialog));
            hashMap.put("layout/fragment_spei_dialog_0", Integer.valueOf(R.layout.fragment_spei_dialog));
            hashMap.put("layout/fragment_spei_have_money_recharge_dialog_0", Integer.valueOf(R.layout.fragment_spei_have_money_recharge_dialog));
            hashMap.put("layout/fragment_spei_recharge_0", Integer.valueOf(R.layout.fragment_spei_recharge));
            hashMap.put("layout/fragment_terms_and_contidions_updated_0", Integer.valueOf(R.layout.fragment_terms_and_contidions_updated));
            hashMap.put("layout/fragment_webview_pay_pal_0", Integer.valueOf(R.layout.fragment_webview_pay_pal));
            hashMap.put("layout/item_account_card_0", Integer.valueOf(R.layout.item_account_card));
            hashMap.put("layout/item_account_card_delete_0", Integer.valueOf(R.layout.item_account_card_delete));
            hashMap.put("layout/item_address_0", Integer.valueOf(R.layout.item_address));
            hashMap.put("layout/item_address_invoice_0", Integer.valueOf(R.layout.item_address_invoice));
            hashMap.put("layout/item_address_select_for_invoices_0", Integer.valueOf(R.layout.item_address_select_for_invoices));
            hashMap.put("layout/item_banner_0", Integer.valueOf(R.layout.item_banner));
            hashMap.put("layout/item_billing_invoice_0", Integer.valueOf(R.layout.item_billing_invoice));
            hashMap.put("layout/item_casetas_adapter_0", Integer.valueOf(R.layout.item_casetas_adapter));
            hashMap.put("layout/item_indications_adapter_0", Integer.valueOf(R.layout.item_indications_adapter));
            hashMap.put("layout/item_latest_trips_0", Integer.valueOf(R.layout.item_latest_trips));
            hashMap.put("layout/item_my_billing_recharges_0", Integer.valueOf(R.layout.item_my_billing_recharges));
            hashMap.put("layout/item_my_trips_0", Integer.valueOf(R.layout.item_my_trips));
            hashMap.put("layout/item_notifications_adapter_0", Integer.valueOf(R.layout.item_notifications_adapter));
            hashMap.put("layout/item_purchases_recharges_0", Integer.valueOf(R.layout.item_purchases_recharges));
            hashMap.put("layout/item_recharges_0", Integer.valueOf(R.layout.item_recharges));
            hashMap.put("layout/item_search_places_adapter_0", Integer.valueOf(R.layout.item_search_places_adapter));
            hashMap.put("layout/item_tags_actived_0", Integer.valueOf(R.layout.item_tags_actived));
            hashMap.put("layout/layout_custom_sheet_alias_0", Integer.valueOf(R.layout.layout_custom_sheet_alias));
            hashMap.put("layout/layout_custom_sheet_automatic_recharge_info_0", Integer.valueOf(R.layout.layout_custom_sheet_automatic_recharge_info));
            hashMap.put("layout/layout_custom_sheet_automatic_recharge_types_0", Integer.valueOf(R.layout.layout_custom_sheet_automatic_recharge_types));
            hashMap.put("layout/layout_custom_sheet_digital_tag_0", Integer.valueOf(R.layout.layout_custom_sheet_digital_tag));
            hashMap.put("layout/layout_custom_sheet_instalattions_0", Integer.valueOf(R.layout.layout_custom_sheet_instalattions));
            hashMap.put("layout/layout_custom_sheet_recharge_config_menu_0", Integer.valueOf(R.layout.layout_custom_sheet_recharge_config_menu));
            hashMap.put("layout/layout_custom_sheet_tooltip_order_number_0", Integer.valueOf(R.layout.layout_custom_sheet_tooltip_order_number));
            hashMap.put("layout/layout_custom_sheet_tooltip_rfc_0", Integer.valueOf(R.layout.layout_custom_sheet_tooltip_rfc));
            hashMap.put("layout/layout_custom_sheet_tooltip_year_month_0", Integer.valueOf(R.layout.layout_custom_sheet_tooltip_year_month));
            hashMap.put("layout/layout_sheet_custom_cvv_0", Integer.valueOf(R.layout.layout_sheet_custom_cvv));
            hashMap.put("layout/layout_sheet_custom_tag_menu_0", Integer.valueOf(R.layout.layout_sheet_custom_tag_menu));
            hashMap.put("layout/layout_sheets_custom_0", Integer.valueOf(R.layout.layout_sheets_custom));
            hashMap.put("layout/layout_title_marker_map_0", Integer.valueOf(R.layout.layout_title_marker_map));
        }
    }
}
