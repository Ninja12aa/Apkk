package com.easytrip.user.core.network;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.models.AccountResponse;
import com.easytrip.user.core.models.ActiveNewTagRequest;
import com.easytrip.user.core.models.ActiveNewTagResponse;
import com.easytrip.user.core.models.ActiveTagRequest;
import com.easytrip.user.core.models.ActiveTagResponse;
import com.easytrip.user.core.models.BussinessTypesResponse;
import com.easytrip.user.core.models.CancelTagRequest;
import com.easytrip.user.core.models.CancelTagResponse;
import com.easytrip.user.core.models.CarModel;
import com.easytrip.user.core.models.CardsResponse;
import com.easytrip.user.core.models.ChangePasswordRequest;
import com.easytrip.user.core.models.ChangePasswordResponse;
import com.easytrip.user.core.models.CorporativeAccountUpdateRequest;
import com.easytrip.user.core.models.CorporativeAccountUpdateResponse;
import com.easytrip.user.core.models.DashboardResponse;
import com.easytrip.user.core.models.DeleteCardResponse;
import com.easytrip.user.core.models.DesactiveTagRequest;
import com.easytrip.user.core.models.DesactiveTagResponse;
import com.easytrip.user.core.models.LoginRequest;
import com.easytrip.user.core.models.LoginResponse;
import com.easytrip.user.core.models.LogoutResponse;
import com.easytrip.user.core.models.NewCardResponse;
import com.easytrip.user.core.models.PersonalAccountUpdateRequest;
import com.easytrip.user.core.models.PersonalAccountUpdateResponse;
import com.easytrip.user.core.models.RechargeCardConfirmationRequest;
import com.easytrip.user.core.models.RechargeCardConfirmationResponse;
import com.easytrip.user.core.models.RechargeCardRequest;
import com.easytrip.user.core.models.RechargeCardResponse;
import com.easytrip.user.core.models.RechargesResponse;
import com.easytrip.user.core.models.RegisterRequest;
import com.easytrip.user.core.models.RegisterResponse;
import com.easytrip.user.core.models.ResetPasswordRequest;
import com.easytrip.user.core.models.ResetPasswordResponse;
import com.easytrip.user.core.models.TagDetailResponse;
import com.easytrip.user.core.models.UpdateTagRequest;
import com.easytrip.user.core.models.UpdateTagResponse;
import com.easytrip.user.core.models.activeInitialBalance.ActiveInitialBalanceRequest;
import com.easytrip.user.core.models.activeInitialBalance.ActiveInitialBalanceResponse;
import com.easytrip.user.core.models.addresses.create.CreateAddressResponse;
import com.easytrip.user.core.models.addresses.delete.DeleteAddressResponse;
import com.easytrip.user.core.models.addresses.get.AddressesResponse;
import com.easytrip.user.core.models.addresses.update.UpdateAddressResponse;
import com.easytrip.user.core.models.addressesInvoices.create.CreateAddressInvoiceResponse;
import com.easytrip.user.core.models.addressesInvoices.delete.DeleteAddressInvoiceResponse;
import com.easytrip.user.core.models.addressesInvoices.get.AddressesInvoicesResponse;
import com.easytrip.user.core.models.addressesInvoices.update.UpdateAddressInvoiceResponse;
import com.easytrip.user.core.models.appnotices.AppNoticesResponse;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeRequest;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeResponse;
import com.easytrip.user.core.models.balance.BalanceResponse;
import com.easytrip.user.core.models.bill.BillRequest;
import com.easytrip.user.core.models.bill.BillResponse;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticDeleteResponse;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticResponse;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticStatusResponse;
import com.easytrip.user.core.models.billAutomaticPeriods.BillAutomaticPeriodsResponse;
import com.easytrip.user.core.models.billCancel.CancelBillResponse;
import com.easytrip.user.core.models.billingInvoices.BillingInvoicesResponse;
import com.easytrip.user.core.models.billingRFC.BillingRFCResponse;
import com.easytrip.user.core.models.cancelReasons.CancelReasonsResponse;
import com.easytrip.user.core.models.cfdi.CFDIResponse;
import com.easytrip.user.core.models.countries.CountriesResponse;
import com.easytrip.user.core.models.deleteAccount.DeleteAccountRequest;
import com.easytrip.user.core.models.deleteAccount.DeleteAccountResponse;
import com.easytrip.user.core.models.deleteAutomaticRecharge.DeleteAutomaticRechargeResponse;
import com.easytrip.user.core.models.fiscalRegimes.FiscalRegimesResponse;
import com.easytrip.user.core.models.gettokengoogle.GetTokenGoogleRequest;
import com.easytrip.user.core.models.gettokengoogle.GetTokenGoogleResponse;
import com.easytrip.user.core.models.instalattionmanuals.InstalattionManualsResponse;
import com.easytrip.user.core.models.invoicesCancelReasons.InvoicesCancelReasonsResponse;
import com.easytrip.user.core.models.limitBalance.LimitBalanceRequest;
import com.easytrip.user.core.models.limitBalance.LimitBalanceResponse;
import com.easytrip.user.core.models.loginsocialfacebook.LoginRequestFacebook;
import com.easytrip.user.core.models.loginsocialfacebook.LoginResponseFacebook;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteResponse;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteStoreRequestResponse;
import com.easytrip.user.core.models.myroute.searchplace.SearchPlaceResponse;
import com.easytrip.user.core.models.mytrips.AddDisputeRequest;
import com.easytrip.user.core.models.mytrips.AddDisputeResponse;
import com.easytrip.user.core.models.mytrips.DisputeReasonsResponse;
import com.easytrip.user.core.models.mytrips.MyTripsResponse;
import com.easytrip.user.core.models.notifications.NotificationsResponse;
import com.easytrip.user.core.models.operationsStatus.OperationsStatusResponse;
import com.easytrip.user.core.models.oxxoRecharges.OxxoRechargeRequest;
import com.easytrip.user.core.models.oxxoRecharges.OxxoRechargeResponse;
import com.easytrip.user.core.models.paypalRecharges.CheckBillingAgreementResponse;
import com.easytrip.user.core.models.paypalRecharges.CloseBillingAgreementResponse;
import com.easytrip.user.core.models.paypalRecharges.PaypalRechargeRequest;
import com.easytrip.user.core.models.paypalRecharges.PaypalRechargeResponse;
import com.easytrip.user.core.models.paypalRecharges.PerformBillingAgreementResponse;
import com.easytrip.user.core.models.rechargeStatus.RechargeStatusResponse;
import com.easytrip.user.core.models.recharges.PointsOfSaleResponse;
import com.easytrip.user.core.models.registerDevice.RegisterDeviceRequest;
import com.easytrip.user.core.models.registerDevice.RegisterDeviceResponse;
import com.easytrip.user.core.models.registersocialfacebook.RegisterFacebookRequest;
import com.easytrip.user.core.models.removeDevice.RemoveDeviceRequest;
import com.easytrip.user.core.models.removeDevice.RemoveDeviceResponse;
import com.easytrip.user.core.models.speiRecharges.SpeiRechargeRequest;
import com.easytrip.user.core.models.speiRecharges.SpeiRechargeResponse;
import com.easytrip.user.core.models.states.StatesResponse;
import com.easytrip.user.core.models.tags.CategoriesCarResponse;
import com.easytrip.user.core.models.tags.TagsResponse;
import com.easytrip.user.core.models.updatetermsandconditions.UpdateTermsAndConditionsRequest;
import com.easytrip.user.core.models.updatetermsandconditions.UpdateTermsAndConditionsResponse;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* compiled from: ApiService.kt */
@Metadata(d1 = {"\u0000â\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011J(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0014\u001a\u00020\u0015H§@¢\u0006\u0002\u0010\u0016J2\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u00062\b\b\u0001\u0010\u001a\u001a\u00020\u001bH§@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u001f\u001a\u00020 H§@¢\u0006\u0002\u0010!J(\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010$\u001a\u00020%H§@¢\u0006\u0002\u0010&J2\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010)\u001a\u00020\u00062\b\b\u0001\u0010*\u001a\u00020\u0006H§@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J<\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u00100\u001a\u00020\u00062\b\b\u0001\u00101\u001a\u00020\u00062\b\b\u0001\u00102\u001a\u00020\u0006H§@¢\u0006\u0002\u00103J6\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010+J\u001e\u00108\u001a\b\u0012\u0004\u0012\u0002090\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020?H§@¢\u0006\u0002\u0010@J$\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010H\u001a\u00020IH§@¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010Q\u001a\u00020RH§@¢\u0006\u0002\u0010SJf\u0010T\u001a\b\u0012\u0004\u0012\u00020U0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010V\u001a\u00020\u00062\b\b\u0001\u0010W\u001a\u00020\u00062\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010Y\u001a\u00020\u00062\b\b\u0001\u0010Z\u001a\u00020\u00062\b\b\u0001\u0010[\u001a\u00020\u00062\b\b\u0001\u0010\\\u001a\u00020\u0006H§@¢\u0006\u0002\u0010]J\u0084\u0001\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010`\u001a\u00020\u00062\b\b\u0001\u0010)\u001a\u00020\u00062\b\b\u0001\u0010a\u001a\u00020\u00062\b\b\u0001\u0010b\u001a\u00020\u00062\b\b\u0001\u0010W\u001a\u00020\u00062\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010Y\u001a\u00020\u00062\b\b\u0001\u0010Z\u001a\u00020\u00062\b\b\u0001\u0010[\u001a\u00020\u00062\b\b\u0001\u0010\\\u001a\u00020\u0006H§@¢\u0006\u0002\u0010cJ(\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010f\u001a\u00020gH§@¢\u0006\u0002\u0010hJ(\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010k\u001a\u00020\u0006H§@¢\u0006\u0002\u0010lJ(\u0010m\u001a\b\u0012\u0004\u0012\u00020n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010o\u001a\u00020\u0006H§@¢\u0006\u0002\u0010lJ\u001e\u0010p\u001a\b\u0012\u0004\u0012\u00020q0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J(\u0010t\u001a\b\u0012\u0004\u0012\u00020u0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010v\u001a\u00020\u0006H§@¢\u0006\u0002\u0010lJ(\u0010w\u001a\b\u0012\u0004\u0012\u00020x0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010y\u001a\u00020zH§@¢\u0006\u0002\u0010{J\u001e\u0010|\u001a\b\u0012\u0004\u0012\u00020}0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010~\u001a\b\u0012\u0004\u0012\u00020\u007f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J+\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u0006H§@¢\u0006\u0002\u0010lJM\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\t\b\u0001\u0010\u008b\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u008c\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u008d\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u008f\u0001JM\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\t\b\u0001\u0010\u008b\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u008c\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u008d\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u008f\u0001J \u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0097\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J8\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010+JE\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u00062\u000b\b\u0003\u0010¥\u0001\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u00103J-\u0010¦\u0001\u001a\t\u0012\u0005\u0012\u00030§\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u000b\b\u0003\u0010¥\u0001\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010lJ \u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030©\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030«\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J+\u0010¬\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\t\b\u0001\u0010®\u0001\u001a\u00020\u0006H§@¢\u0006\u0002\u0010lJ \u0010¯\u0001\u001a\t\u0012\u0005\u0012\u00030°\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J#\u0010±\u0001\u001a\t\u0012\u0005\u0012\u00030²\u00010\u00032\n\b\u0001\u0010³\u0001\u001a\u00030´\u0001H§@¢\u0006\u0003\u0010µ\u0001J#\u0010¶\u0001\u001a\t\u0012\u0005\u0012\u00030·\u00010\u00032\n\b\u0001\u0010³\u0001\u001a\u00030¸\u0001H§@¢\u0006\u0003\u0010¹\u0001J8\u0010º\u0001\u001a\t\u0012\u0005\u0012\u00030»\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\t\b\u0001\u0010¼\u0001\u001a\u00020\u00062\n\b\u0001\u0010½\u0001\u001a\u00030¾\u0001H§@¢\u0006\u0003\u0010¿\u0001J#\u0010À\u0001\u001a\t\u0012\u0005\u0012\u00030Á\u00010\u00032\n\b\u0001\u0010³\u0001\u001a\u00030Â\u0001H§@¢\u0006\u0003\u0010Ã\u0001J \u0010Ä\u0001\u001a\t\u0012\u0005\u0012\u00030Å\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010Æ\u0001\u001a\t\u0012\u0005\u0012\u00030Ç\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J-\u0010È\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010Ê\u0001\u001a\u00030Ë\u0001H§@¢\u0006\u0003\u0010Ì\u0001J-\u0010Í\u0001\u001a\t\u0012\u0005\u0012\u00030Î\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010Ï\u0001\u001a\u00030Ð\u0001H§@¢\u0006\u0003\u0010Ñ\u0001J \u0010Ò\u0001\u001a\t\u0012\u0005\u0012\u00030Ó\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J-\u0010Ô\u0001\u001a\t\u0012\u0005\u0012\u00030Õ\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010Ö\u0001\u001a\u00030×\u0001H§@¢\u0006\u0003\u0010Ø\u0001J-\u0010Ù\u0001\u001a\t\u0012\u0005\u0012\u00030Ú\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010Û\u0001\u001a\u00030Ü\u0001H§@¢\u0006\u0003\u0010Ý\u0001J-\u0010Þ\u0001\u001a\t\u0012\u0005\u0012\u00030ß\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010à\u0001\u001a\u00030á\u0001H§@¢\u0006\u0003\u0010â\u0001J \u0010ã\u0001\u001a\t\u0012\u0005\u0012\u00030ä\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007JE\u0010å\u0001\u001a\t\u0012\u0005\u0012\u00030æ\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u00062\u000b\b\u0003\u0010ç\u0001\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u00103J#\u0010è\u0001\u001a\t\u0012\u0005\u0012\u00030é\u00010\u00032\n\b\u0001\u0010ê\u0001\u001a\u00030ë\u0001H§@¢\u0006\u0003\u0010ì\u0001J-\u0010í\u0001\u001a\t\u0012\u0005\u0012\u00030î\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010ï\u0001\u001a\u00030ð\u0001H§@¢\u0006\u0003\u0010ñ\u0001J#\u0010ò\u0001\u001a\t\u0012\u0005\u0012\u00030é\u00010\u00032\n\b\u0001\u0010ó\u0001\u001a\u00030ô\u0001H§@¢\u0006\u0003\u0010õ\u0001J-\u0010ö\u0001\u001a\t\u0012\u0005\u0012\u00030÷\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010ø\u0001\u001a\u00030ù\u0001H§@¢\u0006\u0003\u0010ú\u0001J#\u0010û\u0001\u001a\t\u0012\u0005\u0012\u00030ü\u00010\u00032\n\b\u0001\u0010ý\u0001\u001a\u00030þ\u0001H§@¢\u0006\u0003\u0010ÿ\u0001J-\u0010\u0080\u0002\u001a\t\u0012\u0005\u0012\u00030\u0081\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0082\u0002\u001a\u00030\u0083\u0002H§@¢\u0006\u0003\u0010\u0084\u0002J+\u0010\u0085\u0002\u001a\t\u0012\u0005\u0012\u00030\u0086\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\t\b\u0001\u0010\u0087\u0002\u001a\u00020\u0006H§@¢\u0006\u0002\u0010lJ:\u0010\u0088\u0002\u001a\t\u0012\u0005\u0012\u00030\u0089\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u000b\b\u0003\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u00062\u000b\b\u0003\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010+Js\u0010\u008c\u0002\u001a\t\u0012\u0005\u0012\u00030\u008d\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010k\u001a\u00020\u00062\b\b\u0001\u0010V\u001a\u00020\u00062\b\b\u0001\u0010W\u001a\u00020\u00062\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010Y\u001a\u00020\u00062\b\b\u0001\u0010Z\u001a\u00020\u00062\b\b\u0001\u0010[\u001a\u00020\u00062\b\b\u0001\u0010\\\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u008e\u0002J\u0092\u0001\u0010\u008f\u0002\u001a\t\u0012\u0005\u0012\u00030\u0090\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010o\u001a\u00020\u00062\b\b\u0001\u0010`\u001a\u00020\u00062\t\b\u0001\u0010\u0091\u0002\u001a\u00020\u00062\b\b\u0001\u0010a\u001a\u00020\u00062\b\b\u0001\u0010b\u001a\u00020\u00062\b\b\u0001\u0010W\u001a\u00020\u00062\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010Y\u001a\u00020\u00062\b\b\u0001\u0010Z\u001a\u00020\u00062\b\b\u0001\u0010[\u001a\u00020\u00062\b\b\u0001\u0010\\\u001a\u00020\u0006H§@¢\u0006\u0003\u0010\u0092\u0002J8\u0010\u0093\u0002\u001a\t\u0012\u0005\u0012\u00030\u0094\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\t\b\u0001\u0010\u0095\u0002\u001a\u00020\u00062\n\b\u0001\u0010\u0096\u0002\u001a\u00030\u0097\u0002H§@¢\u0006\u0003\u0010\u0098\u0002J-\u0010\u0099\u0002\u001a\t\u0012\u0005\u0012\u00030\u009a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010³\u0001\u001a\u00030\u009b\u0002H§@¢\u0006\u0003\u0010\u009c\u0002¨\u0006\u009d\u0002"}, d2 = {"Lcom/easytrip/user/core/network/ApiService;", "", "account", "Lretrofit2/Response;", "Lcom/easytrip/user/core/models/AccountResponse;", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activeBalance", "Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceResponse;", "activeInitialBalanceRequest", "Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/activeInitialBalance/ActiveInitialBalanceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activeNewTag", "Lcom/easytrip/user/core/models/ActiveNewTagResponse;", "activeNewTagRequest", "Lcom/easytrip/user/core/models/ActiveNewTagRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/ActiveNewTagRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activeTag", "Lcom/easytrip/user/core/models/ActiveTagResponse;", "activeTagRequest", "Lcom/easytrip/user/core/models/ActiveTagRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/ActiveTagRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addDispute", "Lcom/easytrip/user/core/models/mytrips/AddDisputeResponse;", "passageId", "addDisputeRequest", "Lcom/easytrip/user/core/models/mytrips/AddDisputeRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/mytrips/AddDisputeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "automaticRecharge", "Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeResponse;", "automaticRechargeRequest", "Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bill", "Lcom/easytrip/user/core/models/bill/BillResponse;", "billRequest", "Lcom/easytrip/user/core/models/bill/BillRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/bill/BillRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "billAutomatic", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticResponse;", "rfc", TypedValues.CycleType.S_WAVE_PERIOD, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "billAutomaticPeriods", "Lcom/easytrip/user/core/models/billAutomaticPeriods/BillAutomaticPeriodsResponse;", "billCancel", "Lcom/easytrip/user/core/models/billCancel/CancelBillResponse;", "id", "reason", "comment", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "billingInvoices", "Lcom/easytrip/user/core/models/billingInvoices/BillingInvoicesResponse;", "from", "to", "billingRFC", "Lcom/easytrip/user/core/models/billingRFC/BillingRFCResponse;", "bussinessTypes", "Lcom/easytrip/user/core/models/BussinessTypesResponse;", "cancelTag", "Lcom/easytrip/user/core/models/CancelTagResponse;", "cancelTagRequest", "Lcom/easytrip/user/core/models/CancelTagRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/CancelTagRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "carModels", "", "Lcom/easytrip/user/core/models/CarModel;", "cards", "Lcom/easytrip/user/core/models/CardsResponse;", "changePassword", "Lcom/easytrip/user/core/models/ChangePasswordResponse;", "changePasswordRequest", "Lcom/easytrip/user/core/models/ChangePasswordRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/ChangePasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkBillingAgreementRecharge", "Lcom/easytrip/user/core/models/paypalRecharges/CheckBillingAgreementResponse;", "closeBillingAgreement", "Lcom/easytrip/user/core/models/paypalRecharges/CloseBillingAgreementResponse;", "corporateAccountUpdate", "Lcom/easytrip/user/core/models/CorporativeAccountUpdateResponse;", "corporativeAccountUpdateRequest", "Lcom/easytrip/user/core/models/CorporativeAccountUpdateRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/CorporativeAccountUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAddress", "Lcom/easytrip/user/core/models/addresses/create/CreateAddressResponse;", "alias", "address", "references", "postcode", ServerProtocol.DIALOG_PARAM_STATE, "city", "suburb", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAddressInvoice", "Lcom/easytrip/user/core/models/addressesInvoices/create/CreateAddressInvoiceResponse;", "businessName", "fiscalRegimen", "cfdi", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAccount", "Lcom/easytrip/user/core/models/deleteAccount/DeleteAccountResponse;", "deleteAccountRequest", "Lcom/easytrip/user/core/models/deleteAccount/DeleteAccountRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/deleteAccount/DeleteAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAddress", "Lcom/easytrip/user/core/models/addresses/delete/DeleteAddressResponse;", "addressId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAddressInvoice", "Lcom/easytrip/user/core/models/addressesInvoices/delete/DeleteAddressInvoiceResponse;", "rfcId", "deleteAutomaticRecharge", "Lcom/easytrip/user/core/models/deleteAutomaticRecharge/DeleteAutomaticRechargeResponse;", "deleteBillAutomatic", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticDeleteResponse;", "deleteCard", "Lcom/easytrip/user/core/models/DeleteCardResponse;", "cardID", "desactiveTag", "Lcom/easytrip/user/core/models/DesactiveTagResponse;", "desactiveTagRequest", "Lcom/easytrip/user/core/models/DesactiveTagRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/DesactiveTagRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAddresses", "Lcom/easytrip/user/core/models/addresses/get/AddressesResponse;", "getAddressesInvoices", "Lcom/easytrip/user/core/models/addressesInvoices/get/AddressesInvoicesResponse;", "getAppNotices", "Lcom/easytrip/user/core/models/appnotices/AppNoticesResponse;", "getBalance", "Lcom/easytrip/user/core/models/balance/BalanceResponse;", "getBillAutomatic", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusResponse;", "getCFDIs", "Lcom/easytrip/user/core/models/cfdi/CFDIResponse;", "getCalculateRoute", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteResponse;", "uuid", "startX", "startY", "endX", "endY", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCalculateRouteStoreRequest", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestResponse;", "getCancelReasonsAccount", "Lcom/easytrip/user/core/models/cancelReasons/CancelReasonsResponse;", "getCategoriesCar", "Lcom/easytrip/user/core/models/tags/CategoriesCarResponse;", "getCountries", "Lcom/easytrip/user/core/models/countries/CountriesResponse;", "getDashboard", "Lcom/easytrip/user/core/models/DashboardResponse;", "getDisputeReasons", "Lcom/easytrip/user/core/models/mytrips/DisputeReasonsResponse;", "getFiscalRegimes", "Lcom/easytrip/user/core/models/fiscalRegimes/FiscalRegimesResponse;", "getInstalattionManuals", "Lcom/easytrip/user/core/models/instalattionmanuals/InstalattionManualsResponse;", "getInvoicesCancelReasons", "Lcom/easytrip/user/core/models/invoicesCancelReasons/InvoicesCancelReasonsResponse;", "getMyTrips", "Lcom/easytrip/user/core/models/mytrips/MyTripsResponse;", "getMyTripsPaginated", "numberPage", "getNotifications", "Lcom/easytrip/user/core/models/notifications/NotificationsResponse;", "getOperationsStatus", "Lcom/easytrip/user/core/models/operationsStatus/OperationsStatusResponse;", "getPointsOfSale", "Lcom/easytrip/user/core/models/recharges/PointsOfSaleResponse;", "getSearchPlace", "Lcom/easytrip/user/core/models/myroute/searchplace/SearchPlaceResponse;", "paramSearch", "getStates", "Lcom/easytrip/user/core/models/states/StatesResponse;", "getToken", "Lcom/easytrip/user/core/models/LoginResponse;", SDKConstants.PARAM_A2U_BODY, "Lcom/easytrip/user/core/models/LoginRequest;", "(Lcom/easytrip/user/core/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTokenGoogle", "Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleResponse;", "Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleRequest;", "(Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "limiteBalance", "Lcom/easytrip/user/core/models/limitBalance/LimitBalanceResponse;", "tagID", "limitBalanceRequest", "Lcom/easytrip/user/core/models/limitBalance/LimitBalanceRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/limitBalance/LimitBalanceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginFacebook", "Lcom/easytrip/user/core/models/loginsocialfacebook/LoginResponseFacebook;", "Lcom/easytrip/user/core/models/loginsocialfacebook/LoginRequestFacebook;", "(Lcom/easytrip/user/core/models/loginsocialfacebook/LoginRequestFacebook;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "Lcom/easytrip/user/core/models/LogoutResponse;", "newCard", "Lcom/easytrip/user/core/models/NewCardResponse;", "oxxoRecharge", "Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeResponse;", "oxxoRechargeRequest", "Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paypalRecharge", "Lcom/easytrip/user/core/models/paypalRecharges/PaypalRechargeResponse;", "paypalRechargeRequest", "Lcom/easytrip/user/core/models/paypalRecharges/PaypalRechargeRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/paypalRecharges/PaypalRechargeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performBillingAgreement", "Lcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementResponse;", "personalAccountUpdate", "Lcom/easytrip/user/core/models/PersonalAccountUpdateResponse;", "personalAccountUpdateRequest", "Lcom/easytrip/user/core/models/PersonalAccountUpdateRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/PersonalAccountUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rechargeCardConfirmation", "Lcom/easytrip/user/core/models/RechargeCardConfirmationResponse;", "rechargeCardConfirmationRequest", "Lcom/easytrip/user/core/models/RechargeCardConfirmationRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/RechargeCardConfirmationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rechargeCardIntent", "Lcom/easytrip/user/core/models/RechargeCardResponse;", "rechargeCardRequest", "Lcom/easytrip/user/core/models/RechargeCardRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/RechargeCardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rechargeStatus", "Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusResponse;", "recharges", "Lcom/easytrip/user/core/models/RechargesResponse;", "status", "register", "Lcom/easytrip/user/core/models/RegisterResponse;", "registerRequest", "Lcom/easytrip/user/core/models/RegisterRequest;", "(Lcom/easytrip/user/core/models/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDevice", "Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceResponse;", "registerDeviceRequest", "Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/registerDevice/RegisterDeviceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerFacebook", "registerFacebookRequest", "Lcom/easytrip/user/core/models/registersocialfacebook/RegisterFacebookRequest;", "(Lcom/easytrip/user/core/models/registersocialfacebook/RegisterFacebookRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeDevice", "Lcom/easytrip/user/core/models/removeDevice/RemoveDeviceResponse;", "removeDeviceRequest", "Lcom/easytrip/user/core/models/removeDevice/RemoveDeviceRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/removeDevice/RemoveDeviceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "Lcom/easytrip/user/core/models/ResetPasswordResponse;", "resetPasswordRequest", "Lcom/easytrip/user/core/models/ResetPasswordRequest;", "(Lcom/easytrip/user/core/models/ResetPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speiRecharge", "Lcom/easytrip/user/core/models/speiRecharges/SpeiRechargeResponse;", "speiRechargeRequest", "Lcom/easytrip/user/core/models/speiRecharges/SpeiRechargeRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/speiRecharges/SpeiRechargeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tagDetail", "Lcom/easytrip/user/core/models/TagDetailResponse;", "tagPan", "tags", "Lcom/easytrip/user/core/models/tags/TagsResponse;", "page", JWKParameterNames.RSA_SECOND_PRIME_FACTOR, "updateAddress", "Lcom/easytrip/user/core/models/addresses/update/UpdateAddressResponse;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAddressInvoice", "Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceResponse;", "newRfc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTag", "Lcom/easytrip/user/core/models/UpdateTagResponse;", "tagId", "updateTagRequest", "Lcom/easytrip/user/core/models/UpdateTagRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/easytrip/user/core/models/UpdateTagRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTermsAndConditions", "Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsResponse;", "Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsRequest;", "(Ljava/lang/String;Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface ApiService {
    @Headers({"Accept: application/json"})
    @GET("api/v1/account")
    Object account(@Header("Authorization") String str, Continuation<? super Response<AccountResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/ecommerce/register")
    Object activeBalance(@Header("Authorization") String str, @Body ActiveInitialBalanceRequest activeInitialBalanceRequest, Continuation<? super Response<ActiveInitialBalanceResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/tags/assign")
    Object activeNewTag(@Header("Authorization") String str, @Body ActiveNewTagRequest activeNewTagRequest, Continuation<? super Response<ActiveNewTagResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/tags/activate")
    Object activeTag(@Header("Authorization") String str, @Body ActiveTagRequest activeTagRequest, Continuation<? super Response<ActiveTagResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/trips/{PassageId}/dispute")
    Object addDispute(@Header("Authorization") String str, @Path("PassageId") String str2, @Body AddDisputeRequest addDisputeRequest, Continuation<? super Response<AddDisputeResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/automatic")
    Object automaticRecharge(@Header("Authorization") String str, @Body AutomaticRechargeRequest automaticRechargeRequest, Continuation<? super Response<AutomaticRechargeResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/operations/bill")
    Object bill(@Header("Authorization") String str, @Body BillRequest billRequest, Continuation<? super Response<BillResponse>> continuation);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/billing/automatic")
    Object billAutomatic(@Header("Authorization") String str, @Field("rfc") String str2, @Field("period") String str3, Continuation<? super Response<BillAutomaticResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/billing/periods")
    Object billAutomaticPeriods(@Header("Authorization") String str, Continuation<? super Response<BillAutomaticPeriodsResponse>> continuation);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/billing/invoices/{ID}/cancel")
    Object billCancel(@Header("Authorization") String str, @Path("ID") String str2, @Field("reason") String str3, @Field("comment") String str4, Continuation<? super Response<CancelBillResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/billing/invoices")
    Object billingInvoices(@Header("Authorization") String str, @Query("from") String str2, @Query("to") String str3, Continuation<? super Response<BillingInvoicesResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/billing/rfc")
    Object billingRFC(@Header("Authorization") String str, Continuation<? super Response<BillingRFCResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/business-types")
    Object bussinessTypes(@Header("Authorization") String str, Continuation<? super Response<BussinessTypesResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/tags/cancel")
    Object cancelTag(@Header("Authorization") String str, @Body CancelTagRequest cancelTagRequest, Continuation<? super Response<CancelTagResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/auto-models")
    Object carModels(@Header("Authorization") String str, Continuation<? super Response<List<CarModel>>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/cards")
    Object cards(@Header("Authorization") String str, Continuation<? super Response<CardsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/change-password")
    Object changePassword(@Header("Authorization") String str, @Body ChangePasswordRequest changePasswordRequest, Continuation<? super Response<ChangePasswordResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/paypal/check-billing-agreement")
    Object checkBillingAgreementRecharge(@Header("Authorization") String str, Continuation<? super Response<CheckBillingAgreementResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/paypal/close-billing-agreement")
    Object closeBillingAgreement(@Header("Authorization") String str, Continuation<? super Response<CloseBillingAgreementResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/account")
    Object corporateAccountUpdate(@Header("Authorization") String str, @Body CorporativeAccountUpdateRequest corporativeAccountUpdateRequest, Continuation<? super Response<CorporativeAccountUpdateResponse>> continuation);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/addresses/shipping/")
    Object createAddress(@Header("Authorization") String str, @Field("alias") String str2, @Field("address") String str3, @Field("references") String str4, @Field("postcode") String str5, @Field("state") String str6, @Field("city") String str7, @Field("suburb") String str8, Continuation<? super Response<CreateAddressResponse>> continuation);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/addresses/invoicing/")
    Object createAddressInvoice(@Header("Authorization") String str, @Field("business_name") String str2, @Field("rfc") String str3, @Field("fiscal_regime") String str4, @Field("cfdi") String str5, @Field("address") String str6, @Field("references") String str7, @Field("postcode") String str8, @Field("state") String str9, @Field("city") String str10, @Field("suburb") String str11, Continuation<? super Response<CreateAddressInvoiceResponse>> continuation);

    @Headers({"Accept: application/json"})
    @HTTP(hasBody = true, method = "DELETE", path = "api/v1/account")
    Object deleteAccount(@Header("Authorization") String str, @Body DeleteAccountRequest deleteAccountRequest, Continuation<? super Response<DeleteAccountResponse>> continuation);

    @DELETE("api/v1/addresses/shipping/{addressId}")
    @Headers({"Accept: application/json"})
    Object deleteAddress(@Header("Authorization") String str, @Path("addressId") String str2, Continuation<? super Response<DeleteAddressResponse>> continuation);

    @DELETE("api/v1/addresses/invoicing/{rfcId}")
    @Headers({"Accept: application/json"})
    Object deleteAddressInvoice(@Header("Authorization") String str, @Path("rfcId") String str2, Continuation<? super Response<DeleteAddressInvoiceResponse>> continuation);

    @DELETE("api/v1/recharges/automatic")
    @Headers({"Accept: application/json"})
    Object deleteAutomaticRecharge(@Header("Authorization") String str, Continuation<? super Response<DeleteAutomaticRechargeResponse>> continuation);

    @DELETE("api/v1/billing/automatic")
    @Headers({"Accept: application/json"})
    Object deleteBillAutomatic(@Header("Authorization") String str, Continuation<? super Response<BillAutomaticDeleteResponse>> continuation);

    @DELETE("api/v1/cards/{cardID}")
    @Headers({"Accept: application/json"})
    Object deleteCard(@Header("Authorization") String str, @Path("cardID") String str2, Continuation<? super Response<DeleteCardResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/tags/deactivate")
    Object desactiveTag(@Header("Authorization") String str, @Body DesactiveTagRequest desactiveTagRequest, Continuation<? super Response<DesactiveTagResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/addresses/shipping")
    Object getAddresses(@Header("Authorization") String str, Continuation<? super Response<AddressesResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/addresses/invoicing")
    Object getAddressesInvoices(@Header("Authorization") String str, Continuation<? super Response<AddressesInvoicesResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/apps-notices")
    Object getAppNotices(@Header("Authorization") String str, Continuation<? super Response<AppNoticesResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @GET("api/v1/balance")
    Object getBalance(@Header("Authorization") String str, Continuation<? super Response<BalanceResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/billing/automatic")
    Object getBillAutomatic(@Header("Authorization") String str, Continuation<? super Response<BillAutomaticStatusResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/cfdi-list")
    Object getCFDIs(@Header("Authorization") String str, Continuation<? super Response<CFDIResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/my-route/calculate-route")
    Object getCalculateRoute(@Header("Authorization") String str, @Query("start_x") String str2, @Query("start_y") String str3, @Query("end_x") String str4, @Query("end_y") String str5, Continuation<? super Response<CalculateRouteResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/polling/get-request")
    Object getCalculateRoute(@Header("Authorization") String str, @Query("uuid") String str2, Continuation<? super Response<CalculateRouteResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/polling/calculate_route/store-request")
    Object getCalculateRouteStoreRequest(@Header("Authorization") String str, @Query("start_x") String str2, @Query("start_y") String str3, @Query("end_x") String str4, @Query("end_y") String str5, Continuation<? super Response<CalculateRouteStoreRequestResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/account/cancel-reasons")
    Object getCancelReasonsAccount(@Header("Authorization") String str, Continuation<? super Response<CancelReasonsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/tags/vehicle-classes")
    Object getCategoriesCar(@Header("Authorization") String str, Continuation<? super Response<CategoriesCarResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/countries")
    Object getCountries(@Header("Authorization") String str, Continuation<? super Response<CountriesResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @GET("api/v1/dashboard")
    Object getDashboard(@Header("Authorization") String str, Continuation<? super Response<DashboardResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/trips/dispute-reasons")
    Object getDisputeReasons(@Header("Authorization") String str, Continuation<? super Response<DisputeReasonsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/fiscal-regimes")
    Object getFiscalRegimes(@Header("Authorization") String str, Continuation<? super Response<FiscalRegimesResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/tags/installation-manuals")
    Object getInstalattionManuals(@Header("Authorization") String str, Continuation<? super Response<InstalattionManualsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/invoices/cancel-reasons")
    Object getInvoicesCancelReasons(@Header("Authorization") String str, Continuation<? super Response<InvoicesCancelReasonsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/trips")
    Object getMyTrips(@Header("Authorization") String str, @Query("from") String str2, @Query("to") String str3, Continuation<? super Response<MyTripsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/trips-paginated")
    Object getMyTripsPaginated(@Header("Authorization") String str, @Query("from") String str2, @Query("to") String str3, @Query("page") String str4, Continuation<? super Response<MyTripsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/notifications")
    Object getNotifications(@Header("Authorization") String str, @Query("page") String str2, Continuation<? super Response<NotificationsResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/operations/status")
    Object getOperationsStatus(@Header("Authorization") String str, Continuation<? super Response<OperationsStatusResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/points-of-sale")
    Object getPointsOfSale(@Header("Authorization") String str, Continuation<? super Response<PointsOfSaleResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/my-route/search-place")
    Object getSearchPlace(@Header("Authorization") String str, @Query("q") String str2, Continuation<? super Response<SearchPlaceResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/resources/states")
    Object getStates(@Header("Authorization") String str, Continuation<? super Response<StatesResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("api/v1/login")
    Object getToken(@Body LoginRequest loginRequest, Continuation<? super Response<LoginResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST(Constants.URL_TOKEN_GOOGLE)
    Object getTokenGoogle(@Body GetTokenGoogleRequest getTokenGoogleRequest, Continuation<? super Response<GetTokenGoogleResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/tags/{tadID}/limit")
    Object limiteBalance(@Header("Authorization") String str, @Path("tadID") String str2, @Body LimitBalanceRequest limitBalanceRequest, Continuation<? super Response<LimitBalanceResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("api/v1/login/social")
    Object loginFacebook(@Body LoginRequestFacebook loginRequestFacebook, Continuation<? super Response<LoginResponseFacebook>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/logout")
    Object logout(@Header("Authorization") String str, Continuation<? super Response<LogoutResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/cards/new")
    Object newCard(@Header("Authorization") String str, Continuation<? super Response<NewCardResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/oxxo")
    Object oxxoRecharge(@Header("Authorization") String str, @Body OxxoRechargeRequest oxxoRechargeRequest, Continuation<? super Response<OxxoRechargeResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/paypal/perform-recharge")
    Object paypalRecharge(@Header("Authorization") String str, @Body PaypalRechargeRequest paypalRechargeRequest, Continuation<? super Response<PaypalRechargeResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/paypal/perform-billing-agreement")
    Object performBillingAgreement(@Header("Authorization") String str, Continuation<? super Response<PerformBillingAgreementResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/account")
    Object personalAccountUpdate(@Header("Authorization") String str, @Body PersonalAccountUpdateRequest personalAccountUpdateRequest, Continuation<? super Response<PersonalAccountUpdateResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/card/confirm")
    Object rechargeCardConfirmation(@Header("Authorization") String str, @Body RechargeCardConfirmationRequest rechargeCardConfirmationRequest, Continuation<? super Response<RechargeCardConfirmationResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/card/intent")
    Object rechargeCardIntent(@Header("Authorization") String str, @Body RechargeCardRequest rechargeCardRequest, Continuation<? super Response<RechargeCardResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/recharges/status")
    Object rechargeStatus(@Header("Authorization") String str, Continuation<? super Response<RechargeStatusResponse>> continuation);

    @Headers({"Accept: application/json"})
    @GET("api/v1/operations")
    Object recharges(@Header("Authorization") String str, @Query("from") String str2, @Query("to") String str3, @Query("status") String str4, Continuation<? super Response<RechargesResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("api/v1/register")
    Object register(@Body RegisterRequest registerRequest, Continuation<? super Response<RegisterResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/devices/register")
    Object registerDevice(@Header("Authorization") String str, @Body RegisterDeviceRequest registerDeviceRequest, Continuation<? super Response<RegisterDeviceResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("api/v1/register")
    Object registerFacebook(@Body RegisterFacebookRequest registerFacebookRequest, Continuation<? super Response<RegisterResponse>> continuation);

    @Headers({"Accept: application/json"})
    @HTTP(hasBody = true, method = "DELETE", path = "api/v1/devices")
    Object removeDevice(@Header("Authorization") String str, @Body RemoveDeviceRequest removeDeviceRequest, Continuation<? super Response<RemoveDeviceResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST("api/v1/reset-password")
    Object resetPassword(@Body ResetPasswordRequest resetPasswordRequest, Continuation<? super Response<ResetPasswordResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/recharges/spei")
    Object speiRecharge(@Header("Authorization") String str, @Body SpeiRechargeRequest speiRechargeRequest, Continuation<? super Response<SpeiRechargeResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @GET("api/v1/tags/{tagPan}")
    Object tagDetail(@Header("Authorization") String str, @Path("tagPan") String str2, Continuation<? super Response<TagDetailResponse>> continuation);

    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @GET("api/v1/tags-paginated")
    Object tags(@Header("Authorization") String str, @Query("page") String str2, @Query("q") String str3, Continuation<? super Response<TagsResponse>> continuation);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/addresses/shipping/{addressId}")
    Object updateAddress(@Header("Authorization") String str, @Path("addressId") String str2, @Field("alias") String str3, @Field("address") String str4, @Field("references") String str5, @Field("postcode") String str6, @Field("state") String str7, @Field("city") String str8, @Field("suburb") String str9, Continuation<? super Response<UpdateAddressResponse>> continuation);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("api/v1/addresses/invoicing/{rfcId}")
    Object updateAddressInvoice(@Header("Authorization") String str, @Path("rfcId") String str2, @Field("business_name") String str3, @Field("new_rfc") String str4, @Field("fiscal_regime") String str5, @Field("cfdi") String str6, @Field("address") String str7, @Field("references") String str8, @Field("postcode") String str9, @Field("state") String str10, @Field("city") String str11, @Field("suburb") String str12, Continuation<? super Response<UpdateAddressInvoiceResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/tags/update/{tagId}")
    Object updateTag(@Header("Authorization") String str, @Path("tagId") String str2, @Body UpdateTagRequest updateTagRequest, Continuation<? super Response<UpdateTagResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("api/v1/configure/updated-terms")
    Object updateTermsAndConditions(@Header("Authorization") String str, @Body UpdateTermsAndConditionsRequest updateTermsAndConditionsRequest, Continuation<? super Response<UpdateTermsAndConditionsResponse>> continuation);

    /* compiled from: ApiService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object tags$default(ApiService apiService, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tags");
            }
            if ((i & 2) != 0) {
                str2 = "1";
            }
            if ((i & 4) != 0) {
                str3 = "";
            }
            return apiService.tags(str, str2, str3, continuation);
        }

        public static /* synthetic */ Object recharges$default(ApiService apiService, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return apiService.recharges(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recharges");
        }

        public static /* synthetic */ Object getMyTrips$default(ApiService apiService, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyTrips");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            return apiService.getMyTrips(str, str2, str3, continuation);
        }

        public static /* synthetic */ Object getMyTripsPaginated$default(ApiService apiService, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyTripsPaginated");
            }
            String str5 = (i & 2) != 0 ? null : str2;
            String str6 = (i & 4) != 0 ? null : str3;
            if ((i & 8) != 0) {
                str4 = "1";
            }
            return apiService.getMyTripsPaginated(str, str5, str6, str4, continuation);
        }

        public static /* synthetic */ Object billingInvoices$default(ApiService apiService, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: billingInvoices");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            return apiService.billingInvoices(str, str2, str3, continuation);
        }

        public static /* synthetic */ Object createAddress$default(ApiService apiService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return apiService.createAddress(str, str2, str3, (i & 8) != 0 ? null : str4, str5, str6, str7, str8, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAddress");
        }

        public static /* synthetic */ Object createAddressInvoice$default(ApiService apiService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return apiService.createAddressInvoice(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? null : str7, str8, str9, str10, str11, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAddressInvoice");
        }

        public static /* synthetic */ Object updateAddress$default(ApiService apiService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return apiService.updateAddress(str, str2, str3, str4, (i & 16) != 0 ? null : str5, str6, str7, str8, str9, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAddress");
        }

        public static /* synthetic */ Object updateAddressInvoice$default(ApiService apiService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return apiService.updateAddressInvoice(str, str2, str3, str4, str5, str6, str7, (i & 128) != 0 ? null : str8, str9, str10, str11, str12, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAddressInvoice");
        }

        public static /* synthetic */ Object getNotifications$default(ApiService apiService, String str, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNotifications");
            }
            if ((i & 2) != 0) {
                str2 = "1";
            }
            return apiService.getNotifications(str, str2, continuation);
        }
    }
}
